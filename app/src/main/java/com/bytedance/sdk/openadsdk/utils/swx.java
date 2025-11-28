package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* loaded from: classes4.dex */
public class swx {
    public long fxn;
    private long kg;

    private swx(boolean z) {
        if (z) {
            rb();
        }
    }

    public static swx gff() {
        return new swx(false);
    }

    public static swx kg() {
        return new swx(true);
    }

    public boolean bh() {
        return this.kg > 0;
    }

    public long fxn() {
        return this.kg;
    }

    public long hm() {
        return SystemClock.elapsedRealtime() - this.kg;
    }

    public void rb() {
        this.fxn = System.currentTimeMillis();
        this.kg = SystemClock.elapsedRealtime();
    }

    public String toString() {
        return String.valueOf(this.fxn);
    }

    public long fxn(swx swxVar) {
        return Math.abs(swxVar.kg - this.kg);
    }
}
