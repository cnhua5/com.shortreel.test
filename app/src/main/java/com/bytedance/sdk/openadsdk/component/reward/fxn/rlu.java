package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class rlu {
    private volatile long bh;
    final jz fxn;
    private FrameLayout gff;
    private String jq;
    private final fxn kg;
    private com.bytedance.adsdk.ugeno.kg.gff rlu;
    private boolean rmu;

    /* renamed from: sg, reason: collision with root package name */
    private volatile long f20089sg;
    private volatile long tw;
    private com.bytedance.adsdk.ugeno.kg.gff zu;
    private final AtomicBoolean hm = new AtomicBoolean(false);
    private final AtomicBoolean rb = new AtomicBoolean(false);
    private final AtomicBoolean hie = new AtomicBoolean(false);
    private long dgx = 0;
    private long mvp = 0;
    private String ckl = null;
    private boolean xdg = false;

    public rlu(fxn fxnVar) {
        this.kg = fxnVar;
        this.fxn = fxnVar.kg;
        this.jq = fxnVar.rb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zu() {
        com.bytedance.sdk.openadsdk.core.dgx.tw.fxn fxnVarAx;
        jz jzVar = this.fxn;
        if (jzVar == null || (fxnVarAx = jzVar.ax()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.dgx.hm.kg kgVar = new com.bytedance.sdk.openadsdk.core.dgx.hm.kg(this.kg.zk, this.fxn, fxnVarAx, this.jq, new com.bytedance.sdk.openadsdk.core.dgx.sg.kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.rlu.3
            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.kg
            public void fxn() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.gff
            public void kg(String str) {
                rlu rluVar = rlu.this;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(rluVar.fxn, true, rluVar.jq, "success", SystemClock.elapsedRealtime() - rlu.this.mvp, str, "endcard", 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.gff
            public void fxn(String str) {
                rlu.this.mvp = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.gff
            public void fxn(int i, String str, String str2) {
                rlu.this.rb.set(false);
                rlu rluVar = rlu.this;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(rluVar.fxn, true, rluVar.jq, "fail", SystemClock.elapsedRealtime() - rlu.this.mvp, str2, "endcard", i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.kg
            public void fxn(int i, String str) {
                rlu.this.rb.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.kg
            public void fxn(com.bytedance.adsdk.ugeno.kg.gff<View> gffVar) {
                rlu.this.zu = gffVar;
                rlu.this.rb.set(true);
            }
        });
        kgVar.fxn(new com.bytedance.sdk.openadsdk.core.dgx.sg.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.rlu.4
            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.fxn
            public String fxn() {
                return "overlay";
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.fxn
            public void kg() {
                rlu.this.xdg = true;
                rlu.this.kg.qhf.hie().performClick();
            }
        });
        kgVar.fxn();
        kgVar.fxn(this.kg.qhf.hie());
    }

    public void dgx() {
        com.bytedance.sdk.openadsdk.hm.gff.fxn(SystemClock.elapsedRealtime() - this.tw, this.fxn, this.jq);
    }

    public void hie() {
        com.bytedance.sdk.openadsdk.hm.gff.gff(this.fxn, this.jq);
    }

    public boolean mvp() {
        return this.hm.get();
    }

    public boolean rlu() {
        return this.rb.get();
    }

    public void bh() {
        this.tw = SystemClock.elapsedRealtime();
    }

    public boolean hm() {
        return this.xdg;
    }

    public void jq() {
        if (this.tw <= 0 || this.f20089sg <= 0 || this.hie.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.f20089sg - this.tw, this.fxn, this.jq, this.ckl);
    }

    public void rb() {
        this.bh = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.hm.gff.fxn(this.fxn, this.jq);
    }

    public void sg() {
        hie();
        jq();
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.rlu;
        if (gffVar != null) {
            this.gff.addView(gffVar.dgx(), new FrameLayout.LayoutParams(this.rlu.yws(), this.rlu.swx()));
        }
    }

    public void tw() {
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.zu;
        if (gffVar != null) {
            this.gff.addView(gffVar.dgx(), new FrameLayout.LayoutParams(this.zu.yws(), this.zu.swx()));
        }
    }

    public void gff() {
        com.bytedance.sdk.openadsdk.core.dgx.tw.fxn fxnVarGgo;
        jz jzVar = this.fxn;
        if (jzVar == null || (fxnVarGgo = jzVar.ggo()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.dgx.hm.kg kgVar = new com.bytedance.sdk.openadsdk.core.dgx.hm.kg(this.kg.zk, this.fxn, fxnVarGgo, this.jq, new com.bytedance.sdk.openadsdk.core.dgx.sg.kg() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.rlu.1
            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.gff
            public void fxn(String str) {
                rlu.this.dgx = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.gff
            public void kg(String str) {
                rlu.this.ckl = str;
                rlu rluVar = rlu.this;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(rluVar.fxn, false, rluVar.jq, "success", SystemClock.elapsedRealtime() - rlu.this.dgx, str, "endcard", 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.gff
            public void fxn(int i, String str, String str2) {
                rlu.this.ckl = str2;
                rlu.this.hm.set(false);
                rlu rluVar = rlu.this;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(rluVar.fxn, false, rluVar.jq, "fail", SystemClock.elapsedRealtime() - rlu.this.dgx, str2, "endcard", i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.kg
            public void fxn() {
                rlu.this.rb();
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.kg
            public void fxn(int i, String str) {
                rlu.this.hm.set(false);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                rlu rluVar = rlu.this;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(rluVar.fxn, rluVar.jq, jElapsedRealtime - rlu.this.bh, i, str, (String) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.kg
            public void fxn(com.bytedance.adsdk.ugeno.kg.gff<View> gffVar) {
                rlu.this.rlu = gffVar;
                rlu.this.hm.set(true);
                rlu.this.f20089sg = SystemClock.elapsedRealtime();
                if (rlu.this.kg.ils.dx()) {
                    View viewHie = rlu.this.kg.qhf.hie();
                    if (viewHie instanceof com.bytedance.sdk.openadsdk.core.bh.hm) {
                        ((com.bytedance.sdk.openadsdk.core.bh.hm) viewHie).setImageResource(com.bytedance.sdk.component.utils.jz.hm(rlu.this.kg.kee, "tt_skip_btn"));
                    }
                }
                rlu.this.zu();
                rlu.this.jq();
                rlu rluVar = rlu.this;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(rluVar.fxn, rluVar.jq, rlu.this.f20089sg - rlu.this.bh);
            }
        });
        if (this.fxn.ax() != null) {
            kgVar.fxn(new com.bytedance.sdk.openadsdk.core.dgx.sg.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.rlu.2
                @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.fxn
                public String fxn() {
                    return Constants.NORMAL;
                }

                @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.fxn
                public void kg() {
                }
            });
        }
        kgVar.fxn();
        kgVar.fxn(this.kg.qhf.hie());
    }

    public void kg() {
        this.gff = (FrameLayout) this.kg.wc.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ckl);
    }

    public void fxn() {
        if (this.rmu) {
            return;
        }
        this.rmu = true;
        kg();
    }

    public void fxn(int i) {
        wc.fxn((View) this.gff, i);
    }
}
