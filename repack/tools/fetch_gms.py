#!/usr/bin/env python3
"""Fetch Google Play services auth and its dependencies for the repack build.

The app is rebuilt from a released APK with apktool, so there is no Gradle
build to pull libraries in. This script resolves the Maven POMs itself
(highest version wins), downloads each artifact and writes:

  OUT/jars/*.jar       classes of every artifact (classes.jar and libs/*.jar of AARs)
  OUT/rtxt/<pkg>.txt   R.txt of each AAR, named by the AAR's manifest package
  OUT/gms_version      value of @integer/google_play_services_version

Usage: fetch_gms.py OUT group:artifact:version [...]
"""
import io
import os
import re
import sys
import urllib.error
import urllib.request
import xml.etree.ElementTree as ET
import zipfile

REPOS = [
    "https://dl.google.com/dl/android/maven2/",
    "https://repo1.maven.org/maven2/",
]
# Already in the base APK (Kotlin app) and not worth resolving from Maven.
SKIP_GROUP_PREFIXES = ("org.jetbrains.kotlin", "org.jetbrains.kotlinx", "org.jetbrains")
SKIP_SCOPES = {"test", "provided", "system"}


def fetch(path):
    for repo in REPOS:
        try:
            with urllib.request.urlopen(repo + path, timeout=60) as r:
                return r.read()
        except urllib.error.HTTPError as e:
            if e.code != 404:
                raise
    return None


def base_path(g, a, v):
    return "%s/%s/%s/%s-%s" % (g.replace(".", "/"), a, v, a, v)


def vkey(v):
    parts = re.split(r"[.\-]", v)
    out = []
    for p in parts:
        out.append((0, int(p), "") if p.isdigit() else (1, 0, p))
    return out


def clean_version(v):
    if not v:
        return None
    v = v.strip()
    m = re.match(r"^[\[\(]\s*([^,\]\)]*)", v)
    if m:
        v = m.group(1).strip()
    return v or None


def strip_ns(tree):
    for el in tree.iter():
        if "}" in el.tag:
            el.tag = el.tag.split("}", 1)[1]
    return tree


POMS = {}


def pom(g, a, v):
    key = (g, a, v)
    if key not in POMS:
        data = fetch(base_path(g, a, v) + ".pom")
        POMS[key] = strip_ns(ET.fromstring(data)) if data else None
    return POMS[key]


def props(root):
    out = {}
    p = root.find("properties")
    if p is not None:
        for c in p:
            out[c.tag] = (c.text or "").strip()
    v = root.findtext("version") or (root.findtext("parent/version") or "")
    out["project.version"] = v.strip()
    return out


def deps(g, a, v):
    root = pom(g, a, v)
    if root is None:
        return "jar", []
    packaging = (root.findtext("packaging") or "jar").strip()
    pr = props(root)
    out = []
    for d in root.findall("dependencies/dependency"):
        dg = (d.findtext("groupId") or "").strip()
        da = (d.findtext("artifactId") or "").strip()
        dv = (d.findtext("version") or "").strip()
        scope = (d.findtext("scope") or "compile").strip()
        optional = (d.findtext("optional") or "false").strip() == "true"
        if scope in SKIP_SCOPES or optional or not dg or not da:
            continue
        dv = re.sub(r"\$\{([^}]+)\}", lambda m: pr.get(m.group(1), m.group(0)), dv)
        dv = clean_version(dv)
        if not dv or "${" in dv:
            continue
        out.append((dg, da, dv))
    return packaging, out


def resolve(roots):
    chosen = {}
    queue = list(roots)
    while queue:
        g, a, v = queue.pop(0)
        if g.startswith(SKIP_GROUP_PREFIXES):
            continue
        cur = chosen.get((g, a))
        if cur is not None and vkey(cur) >= vkey(v):
            continue
        chosen[(g, a)] = v
        _, ds = deps(g, a, v)
        queue.extend(ds)
    return chosen


def main():
    out = sys.argv[1]
    roots = []
    for spec in sys.argv[2:]:
        g, a, v = spec.split(":")
        roots.append((g, a, v))
    chosen = resolve(roots)
    os.makedirs(os.path.join(out, "jars"), exist_ok=True)
    os.makedirs(os.path.join(out, "rtxt"), exist_ok=True)
    gms_version = None
    for (g, a), v in sorted(chosen.items()):
        packaging, _ = deps(g, a, v)
        name = "%s__%s__%s" % (g, a, v)
        data = None
        if packaging == "aar":
            data = fetch(base_path(g, a, v) + ".aar")
        if data is None:
            data = fetch(base_path(g, a, v) + ".jar")
            if data is not None and data[:2] == b"PK":
                with open(os.path.join(out, "jars", name + ".jar"), "wb") as f:
                    f.write(data)
                print("jar  %s:%s:%s" % (g, a, v))
                continue
            data = fetch(base_path(g, a, v) + ".aar")
        if data is None:
            print("skip %s:%s:%s (no artifact)" % (g, a, v))
            continue
        z = zipfile.ZipFile(io.BytesIO(data))
        names = z.namelist()
        if "classes.jar" in names:
            with open(os.path.join(out, "jars", name + ".jar"), "wb") as f:
                f.write(z.read("classes.jar"))
        for n in names:
            if n.startswith("libs/") and n.endswith(".jar"):
                with open(os.path.join(out, "jars", name + "__" + os.path.basename(n)), "wb") as f:
                    f.write(z.read(n))
        pkg = None
        if "AndroidManifest.xml" in names:
            m = re.search(rb'package="([^"]+)"', z.read("AndroidManifest.xml"))
            pkg = m.group(1).decode() if m else None
        if pkg and "R.txt" in names:
            with open(os.path.join(out, "rtxt", pkg + ".txt"), "wb") as f:
                f.write(z.read("R.txt"))
        for n in names:
            if n.startswith("res/values/") and n.endswith(".xml"):
                m = re.search(rb'<integer name="google_play_services_version">(\d+)</integer>', z.read(n))
                if m:
                    gms_version = m.group(1).decode()
        print("aar  %s:%s:%s (%s)" % (g, a, v, pkg))
    if not gms_version:
        sys.exit("google_play_services_version not found")
    with open(os.path.join(out, "gms_version"), "w") as f:
        f.write(gms_version)
    print("google_play_services_version=" + gms_version)


if __name__ == "__main__":
    main()
