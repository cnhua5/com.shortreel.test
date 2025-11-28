package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.hm.kg;
import com.bytedance.sdk.openadsdk.utils.iwp;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rb {
    private final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxn;
    private fxn gff;
    private final com.bytedance.sdk.openadsdk.component.reward.view.tw kg;

    public interface fxn {
        void fxn(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar, int i);
    }

    public rb(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.fxn = fxnVar;
        this.kg = new com.bytedance.sdk.openadsdk.component.reward.view.tw(fxnVar);
    }

    private int bh() {
        int iTyi = this.fxn.kg.tyi();
        if (iTyi <= 5000 && iTyi >= 0) {
            if (iTyi < 1000) {
                iTyi += 1000;
            }
            int iFxn = com.bytedance.sdk.openadsdk.core.rmu.hm().fxn(this.fxn.kg.xs());
            if (iFxn <= 5000 && iFxn >= 0) {
                if (iFxn < 1000) {
                    iFxn += 1000;
                }
                return Math.min(iTyi, iFxn);
            }
        }
        return -1;
    }

    public void fxn() {
        this.kg.fxn();
    }

    public void gff() {
        this.kg.hm();
    }

    public void hm() {
        fxn(true);
    }

    public void kg() {
        this.kg.gff();
    }

    public boolean rb() {
        return this.kg.rb();
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.gff.rb rbVar) {
        this.kg.fxn(rbVar);
    }

    public boolean kg(com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar) {
        boolean z;
        this.fxn.tw = bh();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        int i = fxnVar.tw;
        if (fxnVar.kg.xdg()) {
            return false;
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.fxn;
        int i2 = fxnVar2.tw;
        if (i2 != -1) {
            if (i2 >= 0) {
                fxnVar2.ums.set(false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.fxn;
                messageObtain.arg1 = fxnVar3.tw;
                fxnVar3.ps.sendMessage(messageObtain);
                if (!ggo.sg(this.fxn.kg)) {
                    z = true;
                }
            }
            z = false;
        } else if (fxnVar2.gs == null && ggo.tw(fxnVar2.kg) && this.fxn.ils.rlu()) {
            kgVar.jz();
            z = false;
        } else {
            kgVar.ckl();
            z = true;
        }
        if (this.fxn.ils.dx() ? false : z) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar4 = this.fxn;
            if (fxnVar4.ncz == null || !fxnVar4.hm()) {
                return true;
            }
            this.fxn.ncz.fxn(r6.tw);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(boolean r11, boolean r12, boolean r13, com.bytedance.sdk.openadsdk.component.reward.kg.kg r14, int r15) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.fxn.rb.fxn(boolean, boolean, boolean, com.bytedance.sdk.openadsdk.component.reward.kg.kg, int):void");
    }

    private boolean kg(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.view.hm hmVarFxn;
        if (!dx.gff(this.fxn.kg) || (hmVarFxn = this.fxn.mve.fxn()) == null || hmVarFxn.hm != 0 || z) {
            return true;
        }
        this.fxn.yws.gff(false);
        return false;
    }

    private void fxn(boolean z, boolean z2, boolean z3, int i) {
        int i2;
        HashMap map = new HashMap();
        if (this.fxn.ils.zn()) {
            i2 = 1;
        } else {
            i2 = !this.fxn.ils.zu() ? -1 : 2;
        }
        map.put("webview_state", Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        com.bytedance.sdk.openadsdk.hm.gff.fxn(fxnVar.kg, fxnVar.rb, z, z2, z3, fxnVar.zk.isFinishing(), i, map);
    }

    public void fxn(boolean z, com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar) {
        rlu rluVar;
        this.fxn.je.set(z);
        kgVar.zu();
        this.fxn.kg.ew();
        this.fxn.yws.hm(false);
        this.fxn.yws.gff(false);
        this.fxn.ils.jz();
        dx dxVar = this.fxn.qhf.ckl;
        if (dxVar != null) {
            dxVar.rb();
        }
        this.fxn.qhf.gff();
        com.bytedance.sdk.openadsdk.component.reward.view.hie hieVar = this.fxn.mve;
        if (hieVar != null) {
            hieVar.bh();
        }
        tw twVar = this.fxn.ke;
        if (twVar != null) {
            twVar.hm(tw.kg);
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        if (!TextUtils.isEmpty(jz.fxn(fxnVar.kee, fxnVar.kg))) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.fxn;
            iwp.fxn(fxnVar2.zk, ggo.dgx(fxnVar2.kg), this.fxn.kg, kg.fxn.gff);
            return;
        }
        if (jz.gff(this.fxn.kg) && (rluVar = this.fxn.ij) != null) {
            rluVar.bh();
        }
        if (!jz.fxn(this.fxn.kg) && (jz.gff(this.fxn.kg) || !this.fxn.ils.ax())) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.fxn;
            if (jz.fxn(fxnVar3.kg, fxnVar3.ils.rlu(), this.fxn.ils.ils(), this.fxn.ij.mvp(), this.fxn.ils.bx())) {
                if (!jz.hm(this.fxn.kg) && !jz.gff(this.fxn.kg)) {
                    this.fxn.ils.fxn(true, 0, (String) null);
                }
                kg(kgVar);
                fxn(kgVar);
                return;
            }
        }
        hm();
    }

    public void fxn(com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar) {
        if (!jz.gff(this.fxn.kg)) {
            this.fxn.ij.fxn(8);
            this.fxn.ils.fxn(0);
            this.fxn.ils.ci();
        } else {
            this.fxn.ils.fxn(8);
            this.fxn.ij.fxn(0);
            this.fxn.ij.sg();
        }
        if (this.fxn.f20087sg) {
            wc.fxn((View) kgVar.zu, 0);
            this.fxn.qhf.bh(8);
        }
        this.fxn.qhf.hm(8);
        this.fxn.qhf.sg();
        if (jz.gff(this.fxn.kg)) {
            this.fxn.ps.sendEmptyMessageDelayed(800, 100L);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        fxnVar.ils.fxn(fxnVar.pjf, true);
        this.fxn.ils.gff(true);
        this.fxn.ils.kg(true);
        ils ilsVarJq = this.fxn.ils.jq();
        if (ilsVarJq != null) {
            ilsVarJq.fxn("prerender_page_show", (JSONObject) null);
        }
        if (!ggo.kg(this.fxn.kg)) {
            this.fxn.yws.gff(false);
        }
        com.bytedance.sdk.component.jq.bh bhVarTw = this.fxn.ils.tw();
        if (bhVarTw == null || bhVarTw.getWebView() == null) {
            return;
        }
        bhVarTw.rlu();
        bhVarTw.getWebView().resumeTimers();
    }

    public void fxn(boolean z) {
        if (!jz.hm(this.fxn.kg)) {
            this.fxn.ils.fxn(false, 408, "end_card_timeout");
        }
        this.fxn.ils.uhw();
        this.fxn.ils.fxn(8);
        this.fxn.ij.fxn(8);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        if (fxnVar.f20087sg) {
            wc.fxn((View) fxnVar.afz.zu, 8);
            this.fxn.qhf.bh(0);
        }
        this.fxn.qhf.hm(8);
        if (this.fxn.kg.ew()) {
            if (!this.kg.fxn(this.fxn.bx)) {
                this.fxn.zk.finish();
            }
        } else {
            com.bytedance.sdk.openadsdk.activity.tw twVar = this.fxn.gs;
            if (twVar != null) {
                this.kg.fxn(twVar.ps().sg());
            }
            this.kg.kg();
        }
        this.fxn.qhf.sg();
        if (z) {
            kg(this.fxn.afz);
        }
        this.fxn.yws.gff(false);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.fxn;
        fxnVar2.ggo.fxn(fxnVar2.kg.xap());
    }

    public void fxn(fxn fxnVar) {
        this.gff = fxnVar;
    }
}
