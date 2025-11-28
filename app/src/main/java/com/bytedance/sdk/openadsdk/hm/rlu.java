package com.bytedance.sdk.openadsdk.hm;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class rlu {
    private static volatile rlu fxn;
    private Map<String, Object> bh;
    private final Handler gff;
    private HandlerThread kg;
    private final Executor hm = Executors.newCachedThreadPool();
    private kg rb = kg.fxn();

    public static class fxn implements Serializable, Runnable {
        public jz gff;
        public String hm;
        public Map<String, Object> rb;
        public final AtomicInteger fxn = new AtomicInteger(0);
        public final AtomicBoolean kg = new AtomicBoolean(false);
        private final long bh = SystemClock.elapsedRealtime();

        public fxn(jz jzVar, String str, Map<String, Object> map) {
            this.gff = jzVar;
            this.hm = str;
            this.rb = map;
        }

        public static fxn fxn(jz jzVar, String str, Map<String, Object> map) {
            return new fxn(jzVar, str, map);
        }

        public void kg() {
            this.fxn.incrementAndGet();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.gff == null || TextUtils.isEmpty(this.hm)) {
                return;
            }
            String str = this.kg.get() ? "dpl_success" : "dpl_failed";
            if (this.rb == null) {
                this.rb = new HashMap();
            }
            jz jzVar = this.gff;
            if (jzVar != null && jzVar.bc() == 0) {
                Map<String, Object> map = this.rb;
                jz jzVar2 = this.gff;
                map.put("auto_click", Boolean.valueOf((jzVar2 == null || jzVar2.ckl()) ? false : true));
            }
            this.rb.put("lifeCycleInit", Boolean.valueOf(com.bytedance.sdk.openadsdk.core.ckl.fxn().gff()));
            this.rb.put("duration", Long.valueOf(SystemClock.elapsedRealtime() - this.bh));
            gff.fxn(this.gff, this.hm, str, this.rb);
        }

        public fxn fxn(boolean z) {
            this.kg.set(z);
            return this;
        }

        public int fxn() {
            return this.fxn.get();
        }
    }

    public static class kg {
        public int fxn = 300;
        public int kg = 6000;

        private kg() {
        }

        public static kg fxn() {
            return new kg();
        }
    }

    private rlu() {
        if (this.kg == null) {
            this.kg = com.bytedance.sdk.component.utils.tw.fxn("OpenAppSuccEvent_HandlerThread", 10);
        }
        this.gff = new Handler(this.kg.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.hm.rlu.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 100) {
                    return true;
                }
                Object obj = message.obj;
                fxn fxnVar = (obj == null || !(obj instanceof fxn)) ? null : (fxn) obj;
                if (fxnVar == null) {
                    return true;
                }
                rlu.this.kg(fxnVar);
                return true;
            }
        });
    }

    private void gff(fxn fxnVar) {
        if (fxnVar == null) {
            return;
        }
        this.hm.execute(fxnVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(fxn fxnVar) {
        if (fxnVar == null) {
            return;
        }
        boolean zHm = com.bytedance.sdk.openadsdk.core.ckl.fxn().hm();
        boolean zFxn = com.bytedance.sdk.openadsdk.core.ckl.fxn().fxn(true);
        if (!zHm && zFxn) {
            fxn(fxnVar);
            return;
        }
        if (fxnVar.rb == null) {
            fxnVar.rb = new HashMap();
        }
        fxnVar.rb.put("is_background", Boolean.valueOf(zHm));
        fxnVar.rb.put("has_focus", Boolean.valueOf(zFxn));
        gff(fxnVar.fxn(true));
    }

    public static rlu fxn() {
        if (fxn == null) {
            synchronized (rlu.class) {
                try {
                    if (fxn == null) {
                        fxn = new rlu();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public rlu fxn(Map<String, Object> map) {
        this.bh = map;
        return fxn();
    }

    public void fxn(jz jzVar, String str) {
        Message messageObtainMessage = this.gff.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = fxn.fxn(jzVar, str, this.bh);
        messageObtainMessage.sendToTarget();
    }

    private void fxn(fxn fxnVar) {
        if (fxnVar == null) {
            return;
        }
        fxnVar.kg();
        int iFxn = fxnVar.fxn();
        kg kgVar = this.rb;
        if (iFxn * kgVar.fxn > kgVar.kg) {
            gff(fxnVar.fxn(false));
            return;
        }
        Message messageObtainMessage = this.gff.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = fxnVar;
        this.gff.sendMessageDelayed(messageObtainMessage, this.rb.fxn);
    }
}
