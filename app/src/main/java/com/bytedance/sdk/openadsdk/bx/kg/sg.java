package com.bytedance.sdk.openadsdk.bx.kg;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.dx;

/* loaded from: classes4.dex */
public class sg {
    private static fxn fxn;
    private static HandlerThread kg;

    public static class fxn extends Handler {
        public fxn(Looper looper) {
            super(looper);
        }

        public void fxn(kg kgVar) {
            if (kgVar == null) {
                return;
            }
            int iIntValue = kgVar.dgx().intValue();
            if (hasMessages(iIntValue)) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = iIntValue;
            messageObtain.obj = kgVar;
            sendMessageDelayed(messageObtain, kgVar.bh());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            kg kgVar = (kg) message.obj;
            if (kgVar == null) {
                return;
            }
            int iKg = kgVar.kg();
            if (iKg == 1) {
                kgVar.sg();
            } else {
                if (iKg != 2) {
                    rb.kg(kgVar.dgx());
                    return;
                }
                kgVar.tw();
            }
            if (kgVar.jq()) {
                rb.kg(kgVar.dgx());
            } else if (kgVar.mvp()) {
                fxn(kgVar);
            }
        }
    }

    public static void fxn() {
    }

    public static void kg(kg kgVar) {
        if (kgVar == null || fxn == null) {
            return;
        }
        try {
            int iIntValue = kgVar.dgx().intValue();
            if (fxn.hasMessages(iIntValue)) {
                fxn.removeMessages(iIntValue);
            }
        } catch (Exception unused) {
        }
    }

    public static void fxn(kg kgVar) {
        if (kgVar == null) {
            return;
        }
        kg();
        fxn fxnVar = fxn;
        if (fxnVar != null) {
            fxnVar.fxn(kgVar);
        }
    }

    public static void kg() {
        if (fxn != null) {
            return;
        }
        try {
            HandlerThread handlerThread = kg;
            if (handlerThread != null && handlerThread.isAlive()) {
                return;
            }
            synchronized (sg.class) {
                try {
                    HandlerThread handlerThread2 = kg;
                    if (handlerThread2 == null || !handlerThread2.isAlive()) {
                        kg = com.bytedance.sdk.component.utils.tw.fxn("csj_MRC");
                        fxn = new fxn(kg.getLooper());
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            dx.gff("MRC", th.getMessage());
        }
    }
}
