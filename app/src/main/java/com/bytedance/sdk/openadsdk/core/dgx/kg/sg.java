package com.bytedance.sdk.openadsdk.core.dgx.kg;

import android.content.Context;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.rmu;
import com.bytedance.sdk.component.adexpress.kg.hie;
import com.bytedance.sdk.component.adexpress.kg.rlu;
import com.bytedance.sdk.component.adexpress.kg.tw;
import com.bytedance.sdk.component.adexpress.kg.zu;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.jq.ckl;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class sg implements hie {
    private ckl bh;
    private Context fxn;
    private rlu gff;
    private ScheduledFuture<?> hm;
    private com.bytedance.sdk.openadsdk.core.dgx.bh.hm kg;
    private AtomicBoolean rb = new AtomicBoolean(false);

    public class fxn implements Runnable {
        hie.fxn fxn;
        private int gff;

        public fxn(int i, hie.fxn fxnVar) {
            this.gff = i;
            this.fxn = fxnVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.gff == 1) {
                sg.this.kg.fxn(true);
                sg.this.fxn(this.fxn, 137, "real time out" + sg.this.gff.bh());
            }
        }
    }

    public sg(Context context, com.bytedance.sdk.openadsdk.core.dgx.bh.hm hmVar, tw twVar, rlu rluVar) {
        this.fxn = context;
        this.kg = hmVar;
        this.gff = rluVar;
        this.kg.fxn(twVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie
    public void fxn() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg() {
        try {
            ScheduledFuture<?> scheduledFuture = this.hm;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.hm.cancel(false);
            this.hm = null;
        } catch (Throwable th) {
            dx.gff("RenderInterceptor", "remove ugen time out task fail", th.getMessage());
        }
    }

    public void fxn(ckl cklVar) {
        this.bh = cklVar;
        this.kg.fxn(cklVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie
    public boolean fxn(final hie.fxn fxnVar) {
        int iBh = this.gff.bh();
        if (iBh < 0) {
            fxn(fxnVar, 137, "time is ".concat(String.valueOf(iBh)));
        } else {
            this.hm = yws.fxn().schedule(new fxn(1, fxnVar), iBh, TimeUnit.MILLISECONDS);
            this.kg.fxn(new com.bytedance.sdk.component.adexpress.kg.sg() { // from class: com.bytedance.sdk.openadsdk.core.dgx.kg.sg.1
                @Override // com.bytedance.sdk.component.adexpress.kg.sg
                public void fxn(View view, zu zuVar) {
                    sg.this.kg();
                    if (fxnVar.gff()) {
                        return;
                    }
                    rmu rmuVar = new rmu();
                    rmuVar.fxn(0);
                    ((com.bytedance.sdk.openadsdk.core.dgx.bh.fxn) sg.this.gff).rz().fxn(rmuVar);
                    sg.this.gff.rb().hie();
                    com.bytedance.sdk.component.adexpress.kg.ckl cklVarKg = fxnVar.kg();
                    if (cklVarKg == null) {
                        return;
                    }
                    cklVarKg.fxn(sg.this.kg, zuVar);
                    fxnVar.fxn(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.kg.sg
                public void fxn(int i, String str) {
                    sg.this.fxn(fxnVar, i, str);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(hie.fxn fxnVar, int i, String str) {
        com.bytedance.sdk.component.adexpress.kg.ckl cklVarKg;
        if (fxnVar.gff() || this.rb.get()) {
            return;
        }
        kg();
        rmu rmuVar = new rmu();
        rmuVar.fxn(i);
        rmuVar.fxn(str);
        ((com.bytedance.sdk.openadsdk.core.dgx.bh.fxn) this.gff).rz().fxn(rmuVar);
        if (fxnVar.kg(this)) {
            fxnVar.fxn(this);
        } else {
            if (fxnVar.gff() || (cklVarKg = fxnVar.kg()) == null) {
                return;
            }
            fxnVar.fxn(true);
            cklVarKg.a_(i);
        }
        this.rb.getAndSet(true);
    }
}
