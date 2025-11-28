package com.bytedance.sdk.component.bh.fxn.sg;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.bh.fxn.rb;
import com.bytedance.sdk.component.bh.fxn.tw;

/* loaded from: classes3.dex */
public class fxn {
    private static volatile HandlerThread fxn = null;
    private static int gff = 3000;
    private static volatile Handler kg;

    static {
        gff();
    }

    public static Handler fxn() {
        if (fxn == null || !fxn.isAlive()) {
            synchronized (fxn.class) {
                try {
                    if (fxn == null || !fxn.isAlive()) {
                        gff();
                        kg = new Handler(fxn.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (kg == null) {
            synchronized (fxn.class) {
                try {
                    if (kg == null) {
                        kg = new Handler(fxn.getLooper());
                    }
                } finally {
                }
            }
        }
        return kg;
    }

    private static void gff() {
        HandlerThread handlerThreadFxn;
        rb rbVarXdg = tw.sg().xdg();
        if (rbVarXdg != null && (handlerThreadFxn = rbVarXdg.fxn("csj_ad_log", 10)) != null) {
            fxn = handlerThreadFxn;
            return;
        }
        HandlerThread handlerThread = new HandlerThread("csj_ad_log", 10);
        fxn = handlerThread;
        handlerThread.start();
    }

    public static int kg() {
        if (gff <= 0) {
            gff = 3000;
        }
        return gff;
    }
}
