package com.bytedance.sdk.component.adexpress.fxn.kg;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.fxn.gff.fxn;
import com.bytedance.sdk.component.utils.ums;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public class rb extends gff {
    private static File fxn;
    private static volatile rb kg;
    private AtomicBoolean gff = new AtomicBoolean(true);
    private AtomicBoolean hm = new AtomicBoolean(false);
    private boolean rb = false;
    private AtomicBoolean bh = new AtomicBoolean(false);

    /* renamed from: sg, reason: collision with root package name */
    private AtomicInteger f19980sg = new AtomicInteger(0);
    private AtomicLong tw = new AtomicLong();

    private rb() {
        hie();
    }

    private void dgx() {
        if (this.f19980sg.getAndSet(0) <= 0 || System.currentTimeMillis() - this.tw.get() <= TTAdConstant.AD_MAX_EVENT_TIME) {
            return;
        }
        sg();
    }

    private void hie() {
        com.bytedance.sdk.component.adexpress.hm.hm.kg(new com.bytedance.sdk.component.tw.tw("init") { // from class: com.bytedance.sdk.component.adexpress.fxn.kg.rb.1
            @Override // java.lang.Runnable
            public void run() throws IOException {
                tw.fxn();
                rb.this.gff.set(false);
                rb.this.hm();
                rb.this.sg();
                if (com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff() == null || !ums.fxn(com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff().kg()) || com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff() == null) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff().hm();
            }
        }, 10);
    }

    public static rb kg() {
        if (kg == null) {
            synchronized (rb.class) {
                try {
                    if (kg == null) {
                        kg = new rb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kg;
    }

    public static File tw() {
        if (fxn == null) {
            try {
                File file = new File(new File(hm.fxn(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                fxn = file;
            } catch (Throwable unused) {
            }
        }
        return fxn;
    }

    public com.bytedance.sdk.component.adexpress.fxn.gff.fxn bh() {
        return tw.kg();
    }

    public void gff() {
        hie();
    }

    public void hm() {
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarKg = tw.kg();
        if (fxnVarKg == null || !fxnVarKg.tw()) {
            return;
        }
        boolean zFxn = fxn(fxnVarKg);
        if (!zFxn) {
            tw.hm();
        }
        this.rb = zFxn;
    }

    public void jq() {
        this.bh.set(true);
        this.rb = false;
        this.hm.set(false);
    }

    public boolean rb() {
        return this.rb;
    }

    public void sg() {
        fxn(false);
    }

    public boolean fxn(com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVar) {
        if (fxnVar == null) {
            return false;
        }
        return fxn(fxnVar.fxn()) || fxn(fxnVar.rb()) || fxn(fxnVar.bh());
    }

    @Override // com.bytedance.sdk.component.adexpress.fxn.kg.gff
    public File fxn() {
        return tw();
    }

    public void fxn(boolean z) {
        List<fxn.C0153fxn> listFxn;
        boolean z2;
        if (this.gff.get()) {
            return;
        }
        try {
            if (this.hm.get()) {
                if (z) {
                    this.f19980sg.getAndIncrement();
                    return;
                }
                return;
            }
            boolean z3 = true;
            this.hm.set(true);
            com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarRb = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff().rb();
            com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarKg = tw.kg();
            if (fxnVarRb != null && fxnVarRb.tw()) {
                if (!tw.kg(fxnVarRb)) {
                    this.hm.set(false);
                    this.tw.set(System.currentTimeMillis());
                    return;
                }
                if (com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff() != null) {
                    com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff().gff().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.fxn.kg.rb.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.adexpress.rb.rb.fxn().kg();
                        }
                    });
                }
                tw.fxn(fxnVarRb);
                boolean zFxn = (fxnVarRb.rb() == null || TextUtils.isEmpty(fxnVarRb.rb().fxn())) ? false : fxn(fxnVarRb.rb().fxn());
                if (fxnVarRb.fxn().size() != 0) {
                    listFxn = fxn(fxnVarRb, fxnVarKg);
                    z2 = listFxn != null;
                } else {
                    listFxn = null;
                    z2 = zFxn;
                }
                if (!zFxn) {
                    List<fxn.C0153fxn> listKg = kg(fxnVarRb, fxnVarKg);
                    if (listFxn == null || listKg == null) {
                        listFxn = listKg;
                    } else {
                        listFxn.addAll(listKg);
                    }
                    if (listKg == null) {
                        z3 = false;
                    }
                    if (listKg == null) {
                        this.hm.set(false);
                    }
                    z2 = z3;
                }
                if (z2 && fxn(fxnVarRb)) {
                    tw.fxn(fxnVarRb);
                    tw.gff();
                    kg(listFxn);
                }
                hm();
                this.hm.set(false);
                this.tw.set(System.currentTimeMillis());
                dgx();
                return;
            }
            this.hm.set(false);
            fxn(109);
        } catch (Throwable unused) {
        }
    }

    public void kg(boolean z) {
        this.bh.set(z);
    }
}
