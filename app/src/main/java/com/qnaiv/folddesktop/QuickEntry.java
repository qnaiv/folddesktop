package com.qnaiv.folddesktop;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Folders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/qnaiv/folddesktop/QuickEntry;", "", "AppE", "FolderE", "ScE", "SetE", "Lcom/qnaiv/folddesktop/QuickEntry$AppE;", "Lcom/qnaiv/folddesktop/QuickEntry$FolderE;", "Lcom/qnaiv/folddesktop/QuickEntry$ScE;", "Lcom/qnaiv/folddesktop/QuickEntry$SetE;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface QuickEntry {

    /* JADX INFO: compiled from: Folders.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÇ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH×\u0003J\t\u0010\u000e\u001a\u00020\u000fH×\u0001J\t\u0010\u0010\u001a\u00020\u0011H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/qnaiv/folddesktop/QuickEntry$AppE;", "Lcom/qnaiv/folddesktop/QuickEntry;", "app", "Lcom/qnaiv/folddesktop/AppEntry;", "<init>", "(Lcom/qnaiv/folddesktop/AppEntry;)V", "getApp", "()Lcom/qnaiv/folddesktop/AppEntry;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class AppE implements QuickEntry {
        public static final int $stable = 8;
        private final AppEntry app;

        public static /* synthetic */ AppE copy$default(AppE appE, AppEntry appEntry, int i, Object obj) {
            if ((i & 1) != 0) {
                appEntry = appE.app;
            }
            return appE.copy(appEntry);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AppEntry getApp() {
            return this.app;
        }

        public final AppE copy(AppEntry app) {
            Intrinsics.checkNotNullParameter(app, "app");
            return new AppE(app);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AppE) && Intrinsics.areEqual(this.app, ((AppE) other).app);
        }

        public int hashCode() {
            return this.app.hashCode();
        }

        public String toString() {
            return "AppE(app=" + this.app + ")";
        }

        public AppE(AppEntry app) {
            Intrinsics.checkNotNullParameter(app, "app");
            this.app = app;
        }

        public final AppEntry getApp() {
            return this.app;
        }
    }

    /* JADX INFO: compiled from: Folders.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÇ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H×\u0003J\t\u0010\u0014\u001a\u00020\u0015H×\u0001J\t\u0010\u0016\u001a\u00020\u0017H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/qnaiv/folddesktop/QuickEntry$FolderE;", "Lcom/qnaiv/folddesktop/QuickEntry;", "folder", "Lcom/qnaiv/folddesktop/QuickFolder;", HomeBlocks.APPS, "", "Lcom/qnaiv/folddesktop/AppEntry;", "<init>", "(Lcom/qnaiv/folddesktop/QuickFolder;Ljava/util/List;)V", "getFolder", "()Lcom/qnaiv/folddesktop/QuickFolder;", "getApps", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FolderE implements QuickEntry {
        public static final int $stable = 8;
        private final List<AppEntry> apps;
        private final QuickFolder folder;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FolderE copy$default(FolderE folderE, QuickFolder quickFolder, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                quickFolder = folderE.folder;
            }
            if ((i & 2) != 0) {
                list = folderE.apps;
            }
            return folderE.copy(quickFolder, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QuickFolder getFolder() {
            return this.folder;
        }

        public final List<AppEntry> component2() {
            return this.apps;
        }

        public final FolderE copy(QuickFolder folder, List<AppEntry> apps) {
            Intrinsics.checkNotNullParameter(folder, "folder");
            Intrinsics.checkNotNullParameter(apps, "apps");
            return new FolderE(folder, apps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FolderE)) {
                return false;
            }
            FolderE folderE = (FolderE) other;
            return Intrinsics.areEqual(this.folder, folderE.folder) && Intrinsics.areEqual(this.apps, folderE.apps);
        }

        public int hashCode() {
            return (this.folder.hashCode() * 31) + this.apps.hashCode();
        }

        public String toString() {
            return "FolderE(folder=" + this.folder + ", apps=" + this.apps + ")";
        }

        public FolderE(QuickFolder folder, List<AppEntry> apps) {
            Intrinsics.checkNotNullParameter(folder, "folder");
            Intrinsics.checkNotNullParameter(apps, "apps");
            this.folder = folder;
            this.apps = apps;
        }

        public final List<AppEntry> getApps() {
            return this.apps;
        }

        public final QuickFolder getFolder() {
            return this.folder;
        }
    }

    /* JADX INFO: compiled from: Folders.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÇ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH×\u0003J\t\u0010\u000e\u001a\u00020\u000fH×\u0001J\t\u0010\u0010\u001a\u00020\u0011H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/qnaiv/folddesktop/QuickEntry$ScE;", "Lcom/qnaiv/folddesktop/QuickEntry;", "sc", "Lcom/qnaiv/folddesktop/WebShortcut;", "<init>", "(Lcom/qnaiv/folddesktop/WebShortcut;)V", "getSc", "()Lcom/qnaiv/folddesktop/WebShortcut;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ScE implements QuickEntry {
        public static final int $stable = 0;
        private final WebShortcut sc;

        public static /* synthetic */ ScE copy$default(ScE scE, WebShortcut webShortcut, int i, Object obj) {
            if ((i & 1) != 0) {
                webShortcut = scE.sc;
            }
            return scE.copy(webShortcut);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WebShortcut getSc() {
            return this.sc;
        }

        public final ScE copy(WebShortcut sc) {
            Intrinsics.checkNotNullParameter(sc, "sc");
            return new ScE(sc);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScE) && Intrinsics.areEqual(this.sc, ((ScE) other).sc);
        }

        public int hashCode() {
            return this.sc.hashCode();
        }

        public String toString() {
            return "ScE(sc=" + this.sc + ")";
        }

        public ScE(WebShortcut sc) {
            Intrinsics.checkNotNullParameter(sc, "sc");
            this.sc = sc;
        }

        public final WebShortcut getSc() {
            return this.sc;
        }
    }

    /* JADX INFO: compiled from: Folders.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÇ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H×\u0003J\t\u0010\u0019\u001a\u00020\u0005H×\u0001J\t\u0010\u001a\u001a\u00020\u001bH×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/qnaiv/folddesktop/QuickEntry$SetE;", "Lcom/qnaiv/folddesktop/QuickEntry;", "set", "Lcom/qnaiv/folddesktop/SplitSet;", "index", "", HomeBlocks.APPS, "", "Lcom/qnaiv/folddesktop/AppEntry;", "<init>", "(Lcom/qnaiv/folddesktop/SplitSet;ILjava/util/List;)V", "getSet", "()Lcom/qnaiv/folddesktop/SplitSet;", "getIndex", "()I", "getApps", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SetE implements QuickEntry {
        public static final int $stable = 8;
        private final List<AppEntry> apps;
        private final int index;
        private final SplitSet set;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SetE copy$default(SetE setE, SplitSet splitSet, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                splitSet = setE.set;
            }
            if ((i2 & 2) != 0) {
                i = setE.index;
            }
            if ((i2 & 4) != 0) {
                list = setE.apps;
            }
            return setE.copy(splitSet, i, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SplitSet getSet() {
            return this.set;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final List<AppEntry> component3() {
            return this.apps;
        }

        public final SetE copy(SplitSet set, int index, List<AppEntry> apps) {
            Intrinsics.checkNotNullParameter(set, "set");
            Intrinsics.checkNotNullParameter(apps, "apps");
            return new SetE(set, index, apps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetE)) {
                return false;
            }
            SetE setE = (SetE) other;
            return Intrinsics.areEqual(this.set, setE.set) && this.index == setE.index && Intrinsics.areEqual(this.apps, setE.apps);
        }

        public int hashCode() {
            return (((this.set.hashCode() * 31) + Integer.hashCode(this.index)) * 31) + this.apps.hashCode();
        }

        public String toString() {
            return "SetE(set=" + this.set + ", index=" + this.index + ", apps=" + this.apps + ")";
        }

        public SetE(SplitSet set, int index, List<AppEntry> apps) {
            Intrinsics.checkNotNullParameter(set, "set");
            Intrinsics.checkNotNullParameter(apps, "apps");
            this.set = set;
            this.index = index;
            this.apps = apps;
        }

        public final List<AppEntry> getApps() {
            return this.apps;
        }

        public final int getIndex() {
            return this.index;
        }

        public final SplitSet getSet() {
            return this.set;
        }
    }
}
