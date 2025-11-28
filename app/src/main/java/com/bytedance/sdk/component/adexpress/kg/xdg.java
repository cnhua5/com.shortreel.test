package com.bytedance.sdk.component.adexpress.kg;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.kg.hie;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class xdg implements hie {
    private AtomicBoolean bh = new AtomicBoolean(false);
    private Context fxn;
    private tw gff;
    private rlu hm;
    private com.bytedance.sdk.component.adexpress.rb.fxn kg;
    private ScheduledFuture<?> rb;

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
                xdg.this.kg.fxn(true);
                xdg.this.fxn(this.fxn, 107, null);
            }
        }
    }

    public xdg(Context context, rlu rluVar, com.bytedance.sdk.component.adexpress.rb.fxn fxnVar, tw twVar) {
        this.fxn = context;
        this.hm = rluVar;
        this.gff = twVar;
        this.kg = fxnVar;
        fxnVar.fxn(this.gff);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff() {
        try {
            ScheduledFuture<?> scheduledFuture = this.rb;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.rb.cancel(false);
            this.rb = null;
        } catch (Throwable unused) {
        }
    }

    public com.bytedance.sdk.component.adexpress.rb.fxn kg() {
        return this.kg;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie
    public boolean fxn(final hie.fxn fxnVar) {
        int iBh = this.hm.bh();
        if (iBh < 0) {
            fxn(fxnVar, 107, "time is ".concat(String.valueOf(iBh)));
        } else {
            this.rb = com.bytedance.sdk.component.adexpress.hm.hm.fxn(new fxn(1, fxnVar), iBh, TimeUnit.MILLISECONDS);
            this.kg.fxn(new sg() { // from class: com.bytedance.sdk.component.adexpress.kg.xdg.1
                @Override // com.bytedance.sdk.component.adexpress.kg.sg
                public void fxn(View view, zu zuVar) {
                    ckl cklVarKg;
                    xdg.this.gff();
                    if (fxnVar.gff() || (cklVarKg = fxnVar.kg()) == null) {
                        return;
                    }
                    cklVarKg.fxn(xdg.this.kg, zuVar);
                    fxnVar.fxn(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.kg.sg
                public void fxn(int i, String str) {
                    xdg.this.fxn(fxnVar, i, str);
                }
            });
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hie
    public void fxn() {
        this.kg.hm();
        gff();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(hie.fxn fxnVar, int i, String str) {
        ckl cklVarKg;
        if (fxnVar.gff() || this.bh.get()) {
            return;
        }
        gff();
        this.hm.rb().fxn(i, str);
        if (fxnVar.kg(this)) {
            fxnVar.fxn(this);
        } else {
            if (fxnVar.gff() || (cklVarKg = fxnVar.kg()) == null) {
                return;
            }
            fxnVar.fxn(true);
            cklVarKg.a_(i);
        }
        this.bh.getAndSet(true);
    }
}
