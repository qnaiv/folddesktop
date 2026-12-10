package com.qnaiv.folddesktop;

import kotlin.Metadata;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J\u001e\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\u001c\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001a\u0010\u001f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000f¨\u0006*"}, d2 = {"Lcom/qnaiv/folddesktop/SwipeLockState;", "", "<init>", "()V", "dir", "", "getDir", "()I", "setDir", "(I)V", "active", "", "getActive", "()Z", "setActive", "(Z)V", "netDx", "", "getNetDx", "()F", "setNetDx", "(F)V", "netDy", "getNetDy", "setNetDy", "fromAppsGrid", "getFromAppsGrid", "setFromAppsGrid", "fromVertZone", "getFromVertZone", "setFromVertZone", "fromHorizZone", "getFromHorizZone", "setFromHorizZone", "beginGesture", "", "endGesture", "update", "dx", "dy", "thresholdPx", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SwipeLockState {
    public static final int HORIZONTAL = 1;
    public static final int NONE = 0;
    public static final int VERTICAL = 2;
    private boolean active;
    private int dir;
    private boolean fromAppsGrid;
    private boolean fromHorizZone;
    private boolean fromVertZone;
    private float netDx;
    private float netDy;
    public static final int $stable = 8;

    public final int getDir() {
        return this.dir;
    }

    public final void setDir(int i) {
        this.dir = i;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final void setActive(boolean z) {
        this.active = z;
    }

    public final float getNetDx() {
        return this.netDx;
    }

    public final void setNetDx(float f) {
        this.netDx = f;
    }

    public final float getNetDy() {
        return this.netDy;
    }

    public final void setNetDy(float f) {
        this.netDy = f;
    }

    public final boolean getFromAppsGrid() {
        return this.fromAppsGrid;
    }

    public final void setFromAppsGrid(boolean z) {
        this.fromAppsGrid = z;
    }

    public final boolean getFromVertZone() {
        return this.fromVertZone;
    }

    public final void setFromVertZone(boolean z) {
        this.fromVertZone = z;
    }

    public final boolean getFromHorizZone() {
        return this.fromHorizZone;
    }

    public final void setFromHorizZone(boolean z) {
        this.fromHorizZone = z;
    }

    public final void beginGesture() {
        this.dir = 0;
        this.active = true;
        this.netDx = 0.0f;
        this.netDy = 0.0f;
        this.fromAppsGrid = false;
        this.fromVertZone = false;
        this.fromHorizZone = false;
    }

    public final void endGesture() {
        this.active = false;
    }

    public final void update(float dx, float dy, float thresholdPx) {
        int i;
        this.netDx = dx;
        this.netDy = dy;
        if (this.dir != 0) {
            return;
        }
        float ax = Math.abs(dx);
        float ay = Math.abs(dy);
        if ((ax > ay ? ax : ay) < thresholdPx) {
            return;
        }
        if (ay >= 0.6f * ax) {
            i = 2;
        } else {
            i = ax > 1.7f * ay ? 1 : 0;
        }
        this.dir = i;
    }
}
