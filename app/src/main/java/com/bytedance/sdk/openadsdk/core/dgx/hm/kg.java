package com.bytedance.sdk.openadsdk.core.dgx.hm;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.rlu;
import com.bytedance.adsdk.ugeno.core.xdg;
import com.bytedance.adsdk.ugeno.kg.gff;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.dgx.fxn.kg;
import com.bytedance.sdk.openadsdk.core.dgx.hm.fxn;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.yws;
import com.bytedance.sdk.openadsdk.ud.fxn.fxn.hm;
import com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.thinkup.expressad.foundation.on.on.o.m;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg implements xdg, fxn.InterfaceC0182fxn {
    protected static int fxn = 8;
    private String bh;
    private float ckl;
    private com.bytedance.sdk.openadsdk.core.dgx.sg.fxn dgx;
    private boolean dx = true;
    private final Activity gff;
    private final com.bytedance.sdk.openadsdk.core.dgx.sg.kg hie;
    private final jz hm;
    private long je;
    private JSONObject jq;
    private fxn kg;
    private String mvp;
    private final com.bytedance.sdk.openadsdk.core.dgx.tw.fxn rb;
    private View rlu;
    private float rmu;

    /* renamed from: sg, reason: collision with root package name */
    private String f20107sg;
    private String tw;
    private long ud;
    private float xdg;
    private float zu;

    public kg(Activity activity, jz jzVar, com.bytedance.sdk.openadsdk.core.dgx.tw.fxn fxnVar, String str, com.bytedance.sdk.openadsdk.core.dgx.sg.kg kgVar) {
        this.gff = activity;
        this.mvp = str;
        this.hm = jzVar;
        this.hie = kgVar;
        this.rb = fxnVar;
    }

    private void kg() {
        int iLu = this.hm.lu();
        if (iLu != 2 && iLu != 3) {
            if (iLu == 4) {
                sg.fxn(this.gff, this.mvp).gff(this.hm);
                return;
            } else {
                if (iLu != 5) {
                    return;
                }
                qhf.kg(this.gff, this.hm.izz());
                return;
            }
        }
        if (iLu == 3) {
            String strRhk = this.hm.rhk();
            if (!TextUtils.isEmpty(strRhk) && strRhk.contains("play.google.com/store")) {
                if (hm.fxn(this.gff, strRhk, strRhk.substring(strRhk.indexOf("?id=") + 4), this.mvp, this.hm)) {
                    return;
                }
            }
        }
        Activity activity = this.gff;
        jz jzVar = this.hm;
        int iFxn = qhf.fxn(this.mvp);
        String str = this.mvp;
        yws.fxn(activity, jzVar, iFxn, null, null, str, sg.fxn(this.gff, str), true, 0);
    }

    public void fxn() {
        if (this.hm == null) {
            this.hie.fxn(1, "material is null", "net");
            return;
        }
        if (this.rb == null) {
            this.hie.fxn(1, "material ugen template is null", "net");
            return;
        }
        this.kg = new fxn(this.gff);
        this.tw = this.rb.gff();
        this.bh = this.rb.fxn();
        this.f20107sg = this.rb.kg();
        this.jq = this.hm.jf();
        this.hie.fxn("endcard");
        com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn().fxn("endcard", this.tw, this.bh, this.f20107sg, "", new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.core.dgx.hm.kg.1
            @Override // com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn
            public void fxn(JSONObject jSONObject, String str) throws JSONException {
                kg kgVar = kg.this;
                kgVar.fxn(jSONObject, kgVar.jq);
                kg.this.hie.kg(str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn
            public void fxn(int i, String str, String str2) {
                kg.this.hie.fxn(i, str, str2);
            }
        });
    }

    public void fxn(View view) {
        this.rlu = view;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.dgx.sg.fxn fxnVar) {
        this.dgx = fxnVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        this.kg.fxn((fxn.InterfaceC0182fxn) this);
        this.kg.fxn((xdg) this);
        this.hie.fxn();
        this.kg.fxn(jSONObject, jSONObject2, new com.bytedance.sdk.openadsdk.core.dgx.sg.hm() { // from class: com.bytedance.sdk.openadsdk.core.dgx.hm.kg.2
            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.hm
            public void fxn(int i, String str) {
                if (kg.this.hie != null) {
                    kg.this.hie.fxn(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.hm
            public void fxn(gff<View> gffVar) {
                if (kg.this.hie != null) {
                    kg.this.hie.fxn(gffVar);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.hm.fxn.InterfaceC0182fxn
    public void fxn(rlu rluVar) throws JSONException {
        String strOptString = rluVar.gff().optString("type");
        strOptString.getClass();
        switch (strOptString) {
            case "privacy":
                if (this.gff != null && !TextUtils.isEmpty(rmu.hm().ax())) {
                    TTWebsiteActivity.fxn(this.gff, this.hm, this.mvp);
                    break;
                }
                break;
            case "close":
                com.bytedance.sdk.openadsdk.core.dgx.sg.fxn fxnVar = this.dgx;
                if (fxnVar != null) {
                    fxnVar.kg();
                    break;
                }
                break;
            case "creative":
                if (this.gff != null && this.hm != null) {
                    kg();
                    ComponentCallbacks2 componentCallbacks2 = this.gff;
                    if (componentCallbacks2 instanceof com.bytedance.sdk.openadsdk.core.rlu.hm.kg) {
                        ((com.bytedance.sdk.openadsdk.core.rlu.hm.kg) componentCallbacks2).zz();
                    }
                    fxn(rluVar, this.hm);
                    break;
                }
                break;
        }
    }

    private void fxn(rlu rluVar, jz jzVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("down_x", this.zu);
            jSONObject.put("down_y", this.ckl);
            jSONObject.put("down_time", this.je);
            jSONObject.put("up_x", this.xdg);
            jSONObject.put("up_y", this.rmu);
            jSONObject.put("up_time", this.ud);
            View viewDgx = rluVar.fxn().dgx();
            int i = 1;
            if (viewDgx != null) {
                JSONObject jSONObject2 = new JSONObject();
                int[] iArr = new int[2];
                float width = viewDgx.getWidth();
                float height = viewDgx.getHeight();
                viewDgx.getLocationOnScreen(iArr);
                float f = iArr[0];
                float f2 = iArr[1];
                jSONObject2.put("width", width);
                jSONObject2.put("height", height);
                jSONObject2.put("left", f);
                jSONObject2.put("top", f2);
                jSONObject.put("rectInfo", jSONObject2);
            }
            View view = this.rlu;
            if (view != null) {
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                jSONObject.put("button_x", iArr2[0]);
                jSONObject.put("button_y", iArr2[1]);
                jSONObject.put("button_width", this.rlu.getWidth());
                jSONObject.put("button_height", this.rlu.getHeight());
            }
            View viewFindViewById = this.gff.findViewById(R.id.content);
            if (viewFindViewById != null) {
                int[] iArr3 = new int[2];
                viewFindViewById.getLocationOnScreen(iArr3);
                jSONObject.put("ad_x", iArr3[0]);
                jSONObject.put("ad_y", iArr3[1]);
                jSONObject.put("width", viewFindViewById.getWidth());
                jSONObject.put("height", viewFindViewById.getHeight());
            }
            jSONObject.put("click_area_type", rluVar.fxn().ij());
            jSONObject.put("brick_id", rluVar.fxn().ils());
            jSONObject.put(m.non, this.bh);
            jSONObject.put("click_scence", 2);
            if (!this.dx) {
                i = 2;
            }
            jSONObject.put("user_behavior_type", i);
            com.bytedance.sdk.openadsdk.core.dgx.sg.fxn fxnVar = this.dgx;
            if (fxnVar != null) {
                jSONObject.put("endcard_type", fxnVar.fxn());
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, this.mvp, "click", jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.xdg
    public void fxn(gff gffVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.je = System.currentTimeMillis();
            this.zu = motionEvent.getRawX();
            this.ckl = motionEvent.getRawY();
            this.dx = true;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            if (Math.abs(motionEvent.getRawX() - this.zu) >= fxn || Math.abs(motionEvent.getRawY() - this.ckl) >= fxn) {
                this.dx = false;
                return;
            }
            return;
        }
        this.xdg = motionEvent.getRawX();
        this.rmu = motionEvent.getRawY();
        if (Math.abs(this.xdg - this.zu) >= fxn || Math.abs(this.rmu - this.ckl) >= fxn) {
            this.dx = false;
        }
        this.ud = System.currentTimeMillis();
    }
}
