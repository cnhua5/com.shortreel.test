package com.bytedance.sdk.openadsdk.bx.fxn;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.tw;

/* loaded from: classes4.dex */
public class fxn {
    private static Handler fxn;
    private static HandlerThread kg;

    public static Handler fxn() {
        try {
            HandlerThread handlerThread = kg;
            if (handlerThread == null || !handlerThread.isAlive()) {
                synchronized (fxn.class) {
                    try {
                        HandlerThread handlerThread2 = kg;
                        if (handlerThread2 == null || !handlerThread2.isAlive()) {
                            kg = tw.fxn("csj_ev");
                            fxn = new Handler(kg.getLooper());
                        }
                    } finally {
                    }
                }
            } else if (fxn == null) {
                synchronized (fxn.class) {
                    try {
                        if (fxn == null) {
                            fxn = new Handler(kg.getLooper());
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return fxn;
    }
}
