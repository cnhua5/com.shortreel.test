package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.core.dgx.gff.hm;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.ke;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.yws;
import com.bytedance.sdk.openadsdk.utils.qhf;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class je implements com.bytedance.sdk.openadsdk.core.dgx.gff.fxn, hm.fxn, com.bytedance.sdk.openadsdk.core.jq.ckl, ke {
    private ils bh;
    private boolean dgx;
    private final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxn;
    private final com.bytedance.sdk.openadsdk.core.dgx.gff.kg gff;
    private boolean hie;
    private final com.bytedance.sdk.openadsdk.core.bh.gff hm;
    private final fxn kg;
    private final com.bytedance.sdk.openadsdk.core.gff.fxn rb;
    private int tw;

    /* renamed from: sg, reason: collision with root package name */
    private int f20172sg = 0;
    private int jq = 1;

    public interface fxn {
        void bh();

        void fxn();

        void gff();

        int hm();

        void kg();

        void rb();
    }

    public je(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar, fxn fxnVar2) {
        this.fxn = fxnVar;
        this.kg = fxnVar2;
        this.hm = new com.bytedance.sdk.openadsdk.core.bh.gff(fxnVar.zk) { // from class: com.bytedance.sdk.openadsdk.core.widget.je.1
            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) throws JSONException {
                super.onWindowFocusChanged(z);
                je.this.fxn(z);
            }
        };
        com.bytedance.sdk.openadsdk.core.dgx.gff.kg kgVar = new com.bytedance.sdk.openadsdk.core.dgx.gff.kg(fxnVar.kee, fxnVar.kg, true);
        this.gff = kgVar;
        kgVar.fxn((com.bytedance.sdk.openadsdk.core.jq.ckl) this);
        kgVar.fxn((com.bytedance.sdk.openadsdk.core.dgx.gff.fxn) this);
        com.bytedance.sdk.openadsdk.core.dgx.gff.gff gffVarFxn = kgVar.fxn();
        if (gffVarFxn instanceof com.bytedance.sdk.openadsdk.core.dgx.gff.hm) {
            com.bytedance.sdk.openadsdk.core.dgx.gff.hm hmVar = (com.bytedance.sdk.openadsdk.core.dgx.gff.hm) gffVarFxn;
            hmVar.fxn((hm.fxn) this);
            ils ilsVarRb = hmVar.rb();
            this.bh = ilsVarRb;
            if (ilsVarRb != null) {
                ilsVarRb.fxn((ke) this);
                this.bh.kg(fxnVar.kg.rb());
            }
        }
        Context context = fxnVar.kee;
        jz jzVar = fxnVar.kg;
        com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.core.gff.fxn(context, jzVar, jzVar.rb(), qhf.kg(fxnVar.kg));
        this.rb = fxnVar3;
        fxnVar3.fxn(com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), fxnVar.kg.rb()));
        HashMap map = new HashMap();
        if (ggo.kg(fxnVar.kg)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 2);
        }
        fxnVar3.fxn(map);
    }

    private void dgx() throws JSONException {
        this.f20172sg++;
        fxn fxnVar = this.kg;
        if (fxnVar != null) {
            fxnVar.gff();
        }
        fxn(true);
        ils ilsVar = this.bh;
        if (ilsVar != null) {
            ilsVar.fxn("popupDidShow", (JSONObject) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            fxn fxnVar2 = this.kg;
            if (fxnVar2 != null) {
                jSONObject2.put("click_countdown_remaining", Math.max(fxnVar2.hm(), 0));
            }
            jSONObject2.put("popup_sequence", this.f20172sg);
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.dx.gff("UserIdleAskDialog", e.getMessage());
        }
        jz jzVar = this.fxn.kg;
        com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, jzVar.rb(), "show_popup", jSONObject);
    }

    private boolean mvp() {
        return this.hm.isAttachedToWindow() && this.hm.getVisibility() == 0;
    }

    private void rlu() {
        this.hm.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public void bh() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public long gff() {
        return 0L;
    }

    public boolean hie() {
        if (this.hie || !mvp()) {
            return false;
        }
        l_();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public long hm() {
        return 0L;
    }

    public void jq() {
        this.hie = true;
        ViewParent parent = this.hm.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.hm);
        }
        com.bytedance.sdk.openadsdk.core.dgx.gff.kg kgVar = this.gff;
        if (kgVar != null) {
            kgVar.hm();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ke
    public void k_() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public void kg() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ke
    public void l_() {
        if (this.hie || !mvp()) {
            return;
        }
        rlu();
        fxn fxnVar = this.kg;
        if (fxnVar != null) {
            fxnVar.kg();
        }
        fxn(false);
        ils ilsVar = this.bh;
        if (ilsVar != null) {
            ilsVar.fxn("popupDidDismiss", (JSONObject) null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ke
    public int m_() {
        fxn fxnVar = this.kg;
        if (fxnVar != null) {
            return fxnVar.hm();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ke
    public void n_() {
        fxn fxnVar = this.kg;
        if (fxnVar != null) {
            fxnVar.rb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ke
    public void o_() {
        fxn fxnVar = this.kg;
        if (fxnVar != null) {
            fxnVar.bh();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ke
    public void p_() {
        this.jq = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public int rb() {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.gff.hm.fxn
    public void sg() {
        if (this.tw != 1) {
            return;
        }
        this.tw = 3;
        View viewGff = this.gff.gff();
        if (viewGff != null) {
            ViewGroup viewGroup = (ViewGroup) viewGff.getParent();
            if (viewGroup != null) {
                if (viewGroup == this.hm) {
                    return;
                } else {
                    viewGroup.removeView(viewGff);
                }
            }
            if (this.hm != null) {
                viewGff.setVisibility(0);
                this.hm.addView(viewGff, new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.gff.hm.fxn
    public void tw() {
        this.tw = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public void kg(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(int i, com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public boolean kg(JSONObject jSONObject) {
        return false;
    }

    private boolean kg(Activity activity) {
        if (!this.hm.isAttachedToWindow()) {
            Window window = activity.getWindow();
            if (window == null) {
                this.dgx = false;
                return false;
            }
            this.dgx = true;
            window.addContentView(this.hm, new WindowManager.LayoutParams(-1, -1));
        }
        this.hm.setVisibility(0);
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(int i, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(boolean z, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public boolean fxn(JSONObject jSONObject) {
        return false;
    }

    public void fxn(ViewGroup viewGroup) {
        View viewGff = this.gff.gff();
        if (viewGff == null) {
            return;
        }
        viewGff.setVisibility(4);
        viewGroup.addView(viewGff, new ViewGroup.LayoutParams(-1, -1));
        this.gff.kg();
        this.tw = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(boolean z) throws JSONException {
        com.bytedance.sdk.openadsdk.core.dgx.gff.gff gffVarFxn = this.gff.fxn();
        if (gffVarFxn instanceof com.bytedance.sdk.openadsdk.core.dgx.gff.hm) {
            ((com.bytedance.sdk.openadsdk.core.dgx.gff.hm) gffVarFxn).fxn(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.ckl
    public void fxn(String str, JSONObject jSONObject) {
        fxn fxnVar;
        if (!"skipToNextAd".equals(str) || (fxnVar = this.kg) == null) {
            return;
        }
        fxnVar.fxn();
    }

    public boolean fxn(Activity activity) {
        if (!this.hie && activity != null && !activity.isFinishing()) {
            if (this.tw == 3 && this.jq == 2) {
                if (this.hm.isAttachedToWindow() && this.hm.getVisibility() == 0) {
                    return true;
                }
                if (kg(activity)) {
                    dgx();
                    return true;
                }
            }
            try {
                HashMap map = new HashMap();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("webview_status", this.tw);
                jSONObject.put("js_finish", this.jq);
                jSONObject.put("has_window", this.dgx ? 1 : 0);
                map.put("pag_json_data", jSONObject.toString());
                jz jzVar = this.fxn.kg;
                com.bytedance.sdk.openadsdk.hm.gff.fxn("show_popup_fail", jzVar, jzVar.rb(), map);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.gff.fxn
    public void fxn(View view, int i, com.bytedance.sdk.component.adexpress.gff gffVar) {
        if (i == 2) {
            com.bytedance.sdk.openadsdk.core.model.xdg xdgVar = (com.bytedance.sdk.openadsdk.core.model.xdg) gffVar;
            String str = xdgVar.f20147sg;
            if (xdgVar.mvp > 0) {
                yws.fxn(true);
            }
            this.rb.fxn(str);
            this.rb.fxn(view, xdgVar.fxn, xdgVar.kg, xdgVar.gff, xdgVar.hm, xdgVar.hie, xdgVar.dgx);
            this.fxn.ei.zz();
            yws.fxn(false);
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this.fxn.kg, 9);
        }
    }
}
