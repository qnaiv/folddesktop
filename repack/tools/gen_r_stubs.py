#!/usr/bin/env python3
"""Write placeholder R classes for library packages the base APK lacks.

Library code reads its resource ids from <package>.R$<type> at run time. The
repack build does not merge library resources, so these classes only let the
library code load; every id is 0. Resource lookups happen on Play services
error screens, not on the normal sign-in path.

Usage: gen_r_stubs.py RTXT_DIR APKTOOL_OUT SRC_OUT
"""
import os
import re
import sys

KEYWORDS = {"default", "class", "int", "new", "package", "public", "static"}


def has_class(apktool_out, cls_path):
    for d in os.listdir(apktool_out):
        if d.startswith("smali") and os.path.exists(os.path.join(apktool_out, d, cls_path + ".smali")):
            return True
    return False


def main():
    rtxt_dir, apktool_out, src_out = sys.argv[1:4]
    made = 0
    for fn in sorted(os.listdir(rtxt_dir)):
        pkg = fn[:-4]
        if has_class(apktool_out, pkg.replace(".", "/") + "/R"):
            continue
        types = {}
        for line in open(os.path.join(rtxt_dir, fn), encoding="utf-8"):
            m = re.match(r"^(int|int\[\])\s+(\w+)\s+(\w+)\s", line)
            if not m:
                continue
            kind, rtype, name = m.groups()
            if name in KEYWORDS:
                continue
            types.setdefault(rtype, {})[name] = kind
        if not types:
            continue
        lines = ["package %s;" % pkg, "", "public final class R {"]
        for rtype in sorted(types):
            lines.append("    public static final class %s {" % rtype)
            for name, kind in sorted(types[rtype].items()):
                if kind == "int[]":
                    lines.append("        public static int[] %s = new int[0];" % name)
                else:
                    lines.append("        public static int %s = 0;" % name)
            lines.append("    }")
        lines.append("}")
        d = os.path.join(src_out, *pkg.split("."))
        os.makedirs(d, exist_ok=True)
        with open(os.path.join(d, "R.java"), "w", encoding="utf-8") as f:
            f.write("\n".join(lines) + "\n")
        made += 1
    print("R stubs written: %d" % made)


if __name__ == "__main__":
    main()
