package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rlu.hm.fxn;
import com.bytedance.sdk.openadsdk.hm.rb.kg.ckl;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class gff implements com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff {
    private final fxn fxn;
    private final com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn gff;
    private final jz kg;

    /* renamed from: sg, reason: collision with root package name */
    private long f20093sg;
    private fxn.InterfaceC0204fxn tw;
    private boolean hm = true;
    private long rb = 0;
    private boolean bh = false;

    public static class fxn implements com.bykv.vk.openvk.fxn.fxn.fxn.fxn {
        private CountDownTimer bh;
        private final long fxn;
        private final com.bytedance.sdk.openadsdk.hm.sg gff;
        private long hm;
        private long jq;
        private final com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn kg;
        private int rb = 0;

        /* renamed from: sg, reason: collision with root package name */
        private gff.fxn f20094sg;
        private long tw;

        public fxn(long j, com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn fxnVar, com.bytedance.sdk.openadsdk.hm.sg sgVar) {
            this.fxn = j;
            this.kg = fxnVar;
            this.gff = sgVar;
        }

        public int ckl() {
            return 0;
        }

        public void dgx() {
            if (this.rb == 1) {
                return;
            }
            this.rb = 1;
            final long jXdg = xdg();
            if (this.hm >= jXdg) {
                this.hm = 0L;
            }
            final long j = jXdg - this.hm;
            CountDownTimer countDownTimer = new CountDownTimer(j, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.gff.fxn.1
                @Override // android.os.CountDownTimer
                public void onFinish() throws JSONException {
                    if (fxn.this.f20094sg != null) {
                        gff.fxn fxnVar = fxn.this.f20094sg;
                        long j2 = jXdg;
                        fxnVar.fxn(j2, j2);
                    }
                    fxn.this.rb = 4;
                    fxn.this.tw = jXdg;
                    fxn.this.hm = jXdg;
                    if (fxn.this.f20094sg != null) {
                        fxn.this.f20094sg.fxn(fxn.this.rmu(), 100);
                    }
                    ckl.fxn fxnVar2 = new ckl.fxn();
                    fxnVar2.kg(jXdg);
                    fxnVar2.hm(jXdg);
                    fxnVar2.gff(fxn.this.zu());
                    fxnVar2.hm(fxn.this.ckl());
                    fxnVar2.fxn(fxn.this.jq());
                    com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.kg(fxn.this.kg, fxnVar2, fxn.this.gff);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j2) {
                    long j3 = (j - j2) + fxn.this.hm;
                    fxn.this.tw = j3;
                    if (fxn.this.f20094sg != null) {
                        fxn.this.f20094sg.fxn(j3, jXdg);
                    }
                }
            };
            this.bh = countDownTimer;
            countDownTimer.start();
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn
        public boolean fxn() {
            return false;
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn
        public boolean gff() {
            return false;
        }

        public void hie() {
            this.tw = 0L;
            dgx();
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn
        public int hm() {
            return 0;
        }

        public long jq() {
            return this.jq;
        }

        public void mvp() {
            this.rb = 2;
            this.hm = this.tw;
            CountDownTimer countDownTimer = this.bh;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.bh = null;
            }
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn
        public int rb() {
            return 0;
        }

        public void rlu() {
            this.rb = 0;
            CountDownTimer countDownTimer = this.bh;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.bh = null;
            }
            if (this.f20094sg != null) {
                this.f20094sg = null;
            }
        }

        public long rmu() {
            return this.tw;
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn
        public boolean sg() {
            return this.rb == 2;
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn
        public boolean tw() {
            return this.rb == 0;
        }

        public long xdg() {
            return this.fxn;
        }

        public long zu() {
            return 0L;
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn
        public boolean bh() {
            return this.rb == 1;
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn
        public boolean kg() {
            return this.rb == 4;
        }

        public void kg(long j) {
            this.hm = j;
        }

        public void fxn(long j) {
            this.jq = j;
        }

        public void fxn(gff.fxn fxnVar) {
            this.f20094sg = fxnVar;
        }
    }

    public gff(jz jzVar, com.bytedance.sdk.openadsdk.hm.sg sgVar) {
        com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn fxnVar = new com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.gff.1
        };
        this.gff = fxnVar;
        this.kg = jzVar;
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc = jzVar.zc();
        long j = 10;
        long jBh = kgVarZc != null ? (long) kgVarZc.bh() : 10L;
        if (jBh <= 0) {
            kgVarZc.fxn(10.0d);
        } else {
            j = jBh;
        }
        this.fxn = new fxn(j * 1000, fxnVar, sgVar);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public long bh() {
        return this.fxn.rmu();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public boolean ckl() {
        return false;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public com.bykv.vk.openvk.fxn.fxn.fxn.fxn dgx() {
        return this.fxn;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public boolean fxn(float f) {
        return false;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void gff() throws JSONException {
        this.fxn.dgx();
        ckl.fxn fxnVar = new ckl.fxn();
        fxnVar.kg(bh());
        fxnVar.hm(jq());
        fxnVar.gff(sg());
        com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.kg(this.gff, fxnVar);
        fxn.InterfaceC0204fxn interfaceC0204fxn = this.tw;
        if (interfaceC0204fxn != null) {
            interfaceC0204fxn.fxn(1);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public int hie() {
        return com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(this.fxn.tw, this.fxn.fxn);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void hm() {
        this.fxn.rlu();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public long jq() {
        return this.fxn.xdg();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void kg() throws JSONException {
        this.fxn.mvp();
        ckl.fxn fxnVar = new ckl.fxn();
        fxnVar.kg(bh());
        fxnVar.hm(jq());
        fxnVar.gff(sg());
        fxnVar.fxn(xdg());
        com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(this.gff, fxnVar);
        fxn.InterfaceC0204fxn interfaceC0204fxn = this.tw;
        if (interfaceC0204fxn != null) {
            interfaceC0204fxn.fxn(2);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg mvp() {
        return null;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void rb() {
        hm();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public boolean rlu() {
        return this.fxn.kg();
    }

    public com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn rmu() {
        return this.gff;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public long sg() {
        return 0L;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public int tw() {
        return 0;
    }

    public long xdg() {
        return this.f20093sg;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public boolean zu() {
        return false;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void fxn(long j) {
        this.f20093sg = j;
        fxn fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.fxn(j);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void fxn(boolean z, int i) {
        hm();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public boolean fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar) throws JSONException {
        this.bh = gffVar.dgx();
        if (gffVar.hie() > 0) {
            this.fxn.kg(gffVar.hie());
        }
        gffVar.kg(com.bytedance.sdk.openadsdk.ums.fxn.fxn("player_force_raw_url", 0) == 1);
        com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(this.kg, this.gff, gffVar);
        this.fxn.dgx();
        fxn.InterfaceC0204fxn interfaceC0204fxn = this.tw;
        if (interfaceC0204fxn != null) {
            interfaceC0204fxn.fxn(1);
        }
        return true;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void fxn(boolean z, String str) {
        this.bh = z;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void fxn(gff.fxn fxnVar) {
        this.fxn.fxn(fxnVar);
    }

    public void fxn(fxn.InterfaceC0204fxn interfaceC0204fxn) {
        this.tw = interfaceC0204fxn;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void fxn() {
        this.fxn.hie();
    }
}
