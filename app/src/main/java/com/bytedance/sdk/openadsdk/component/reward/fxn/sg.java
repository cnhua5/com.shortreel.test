package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class sg extends jq implements Handler.Callback {
    boolean bh;
    private int dx;
    boolean fxn;
    int gff;
    int hm;
    long kg;
    int rb;
    private final Handler ud;

    public sg(fxn fxnVar) {
        super(fxnVar);
        this.ud = new Handler(this);
        this.fxn = false;
        this.kg = 0L;
        this.gff = 0;
        this.hm = 0;
        this.rb = 0;
        this.bh = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xdg() {
        boolean z = false;
        boolean z2 = (1.0f - (((float) this.gff) / ((float) this.hm))) * 100.0f >= ((float) com.bytedance.sdk.openadsdk.core.rmu.hm().uhw(String.valueOf(this.dgx.bh)).bh);
        int iFxn = com.bytedance.sdk.openadsdk.core.rmu.hm().fxn(String.valueOf(this.dgx.bh));
        if (iFxn == 0) {
            com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.rmu;
            boolean zBh = fxnVar != null ? fxnVar.bh() : false;
            if (this.zu) {
                zBh = true;
            }
            if (z2 && zBh) {
                z = true;
            }
        } else if (iFxn == 1) {
            z = z2;
        }
        if (z) {
            this.dgx.ei.kg(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public void bh() {
        if (this.rlu && !this.ckl) {
            super.bh();
            this.ud.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public void gff() throws JSONException {
        if (this.rlu) {
            this.f20088sg = true;
            this.rmu.fxn();
            if (ggo.tw(this.jq)) {
                this.dgx.ils.bh();
            }
            this.hm = this.jq.vrf();
            this.rb = this.jq.my();
            this.kg = System.currentTimeMillis();
            if (!this.dgx.bfa) {
                Handler handler = this.ud;
                handler.sendMessage(handler.obtainMessage(900, this.hm, 0));
            }
            this.dgx.ei.rmu();
            com.bytedance.sdk.openadsdk.component.reward.dgx dgxVar = this.dgx.fa;
            if (dgxVar != null) {
                dgxVar.fxn(this.hm);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 900 && this.f20088sg && ggo.gff(this.dgx.kg) && !this.je.get()) {
            int i = message.arg1;
            if (i > 0) {
                this.dgx.yws.hm(true);
                int i2 = this.rb - (this.hm - i);
                if (i2 == i) {
                    this.dgx.yws.fxn(String.valueOf(i), null);
                } else if (i2 > 0) {
                    this.dgx.yws.fxn(String.valueOf(i), String.format(jz.fxn(this.dgx.zk.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(i2)));
                } else {
                    this.bh = true;
                    if (ggo.tw(this.dgx.kg)) {
                        this.dgx.yws.gff();
                        this.dgx.yws.rb(true);
                    } else {
                        this.dgx.ud.set(true);
                        this.dgx.afz.ckl();
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 900;
                int i3 = i - 1;
                messageObtain.arg1 = i3;
                this.ud.sendMessageDelayed(messageObtain, 1000L);
                this.gff = i3;
                this.dx = i;
            } else {
                this.bh = true;
                if (!ggo.tw(this.jq) || (ggo.ud(this.jq) && this.rmu.rb())) {
                    this.dgx.yws.hm(false);
                    this.dgx.ud.set(true);
                    this.dgx.afz.ckl();
                } else {
                    this.dgx.yws.gff();
                    this.dgx.yws.rb(true);
                }
                com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.rmu;
                if (fxnVar == null || fxnVar.rb()) {
                    this.zu = true;
                }
                this.dx = 0;
            }
            xdg();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public boolean hie() {
        return this.bh;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public void hm() throws JSONException {
        com.bytedance.sdk.openadsdk.core.widget.kg kgVar;
        if (this.rlu) {
            super.hm();
            if (DeviceUtils.sg() == 0) {
                this.dgx.pjf = true;
            }
            fxn fxnVar = this.dgx;
            if (fxnVar.pjf) {
                fxnVar.yws.kg(true);
                gff(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar2 = this.dgx.afz;
            if ((kgVar2 == null || (kgVar = kgVar2.rlu) == null || !kgVar.isShowing()) && dgx() && sg() > 0) {
                fxn(0L);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public void jq() {
        if (this.rlu) {
            this.ud.removeMessages(900);
            this.ud.removeMessages(600);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public com.bytedance.sdk.openadsdk.mvp.bh kg() {
        return new com.bytedance.sdk.openadsdk.mvp.bh() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.sg.1
            @Override // com.bytedance.sdk.openadsdk.mvp.bh
            public void fxn() {
                sg.this.xdg();
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public void rb() throws JSONException {
        if (this.rlu) {
            super.rb();
            if (ggo.gff(this.dgx.kg)) {
                this.dgx.ps.removeMessages(600);
            }
            this.ud.removeMessages(900);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public int sg() {
        return this.gff;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public int tw() {
        return this.dx;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public void fxn() {
        if (this.rlu && !this.mvp) {
            super.fxn();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public void fxn(boolean z) {
        if (this.xdg != null) {
            try {
                com.bytedance.sdk.openadsdk.dx.fxn.kg kgVarFxn = com.bytedance.sdk.openadsdk.dx.fxn.hm.fxn().fxn(this.jq, this.xdg, kg());
                this.rmu = kgVarFxn;
                kgVarFxn.fxn(this.dgx.ei);
            } catch (Throwable th) {
                dx.gff("RVIVPlayableNewManager", "PreRender injection exception" + th.getMessage());
            }
            if (this.rmu == null) {
                super.fxn(z);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public void fxn(int i) {
        this.gff = i;
        this.dx = i;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.jq
    public void fxn(long j) {
        if (this.rlu && this.f20088sg && !this.dgx.dgx.get()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            messageObtain.arg1 = sg();
            this.ud.sendMessageDelayed(messageObtain, j);
        }
    }
}
