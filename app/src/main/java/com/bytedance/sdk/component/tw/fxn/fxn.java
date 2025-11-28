package com.bytedance.sdk.component.tw.fxn;

import android.os.Handler;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.component.utils.tw;

/* loaded from: classes3.dex */
public class fxn {
    private final hm<kg> fxn;
    private Handler kg;

    /* renamed from: com.bytedance.sdk.component.tw.fxn.fxn$fxn, reason: collision with other inner class name */
    public static class C0167fxn {
        private static final fxn fxn = new fxn();
    }

    public Handler kg() {
        if (this.kg == null) {
            synchronized (fxn.class) {
                try {
                    if (this.kg == null) {
                        this.kg = fxn("csj_io_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.kg;
    }

    private fxn() {
        this.fxn = hm.fxn(2);
    }

    public static fxn fxn() {
        return C0167fxn.fxn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(final Handler handler, final Handler handler2) {
        if (handler.getLooper().getQueue().isIdle()) {
            handler.removeCallbacksAndMessages(null);
            handler.getLooper().quit();
        } else {
            handler2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.tw.fxn.fxn.1
                @Override // java.lang.Runnable
                public void run() {
                    fxn.this.fxn(handler, handler2);
                }
            }, 1000L);
        }
    }

    private kg kg(mve.fxn fxnVar, String str) {
        return new kg(tw.fxn(str), fxnVar);
    }

    public mve fxn(mve.fxn fxnVar, final String str) {
        kg kgVar = (kg) this.fxn.fxn();
        if (kgVar != null) {
            kgVar.fxn(fxnVar);
            kgVar.post(new Runnable() { // from class: com.bytedance.sdk.component.tw.fxn.fxn.2
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName(str);
                }
            });
            return kgVar;
        }
        return kg(fxnVar, str);
    }

    public mve fxn(String str) {
        return fxn((mve.fxn) null, str);
    }

    public boolean fxn(mve mveVar) {
        if (!(mveVar instanceof kg)) {
            return false;
        }
        kg kgVar = (kg) mveVar;
        if (this.fxn.fxn((hm<kg>) kgVar)) {
            return true;
        }
        kgVar.kg();
        return true;
    }
}
