package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class uhw {
    private int bh;
    private boolean dgx;
    private int fxn;
    private int gff;
    private int hm;
    private rz je;
    private String jq;
    private JSONObject mvp;
    private int rb;
    private int rlu;

    /* renamed from: sg */
    private JSONObject f20146sg;
    private int zu;
    private int kg = 10;
    private int tw = 1;
    private fxn hie = new fxn();
    private int ckl = 1;
    private String xdg = "Next Ad";
    private String rmu = "Next ad in %1$ds";

    public static uhw fxn(String str) {
        uhw uhwVar = new uhw();
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                uhwVar.fxn = jSONObject.optInt("auto_switch");
                uhwVar.kg = jSONObject.optInt("playable_preload_count");
                uhwVar.gff = jSONObject.optInt("disable_on_interaction");
                uhwVar.hm = jSONObject.optInt("ceiling_type");
                uhwVar.rb = jSONObject.optInt("can_loop");
                uhwVar.bh = jSONObject.optInt("multi_skip_time", -1);
                uhwVar.tw = jSONObject.optInt("load_more_strategy");
                uhwVar.ckl = jSONObject.optInt("report_show_by_percent", 1);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gesture_tpl_info");
                uhwVar.f20146sg = jSONObjectOptJSONObject;
                if (jSONObjectOptJSONObject != null) {
                    rz rzVarFxn = rz.fxn(jSONObjectOptJSONObject);
                    uhwVar.je = rzVarFxn;
                    if (rzVarFxn != null && !TextUtils.isEmpty(rzVarFxn.gff())) {
                        com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn().fxn(new com.bytedance.sdk.openadsdk.core.dgx.tw.fxn().fxn(uhwVar.je.fxn()).kg(uhwVar.je.kg()).gff(uhwVar.je.gff()).hm(uhwVar.je.hm()), "guide");
                    }
                    int iOptInt = uhwVar.f20146sg.optInt("delay_show_time", 5);
                    uhwVar.rlu = iOptInt;
                    if (iOptInt < 0) {
                        uhwVar.rlu = 5;
                    }
                    int iOptInt2 = uhwVar.f20146sg.optInt("dismiss_after_idle_time", 3);
                    uhwVar.zu = iOptInt2;
                    if (iOptInt2 <= 0) {
                        uhwVar.zu = 3;
                    }
                }
                uhwVar.jq = jSONObject.optString("agg_endcard_url");
                uhwVar.dgx = jSONObject.optBoolean("has_more");
                uhwVar.mvp = jSONObject.optJSONObject("session_params");
                uhwVar.hie = fxn.fxn(jSONObject.optJSONObject("layout_config"));
            } catch (JSONException unused) {
            }
        }
        return uhwVar;
    }

    public fxn bh() {
        return this.hie;
    }

    public boolean ckl() {
        return this.fxn == 1;
    }

    public boolean dgx() {
        return this.hm == 1;
    }

    public JSONObject gff() {
        rz rzVar = this.je;
        if (rzVar == null) {
            return null;
        }
        return rzVar.rb();
    }

    public boolean hie() {
        return this.rb == 1;
    }

    public int hm() {
        return this.rlu;
    }

    public int jq() {
        return this.bh;
    }

    public JSONObject kg() {
        rz rzVar = this.je;
        if (rzVar == null) {
            return null;
        }
        try {
            String strHm = rzVar.hm();
            if (!TextUtils.isEmpty(strHm)) {
                return new JSONObject(strHm);
            }
            String strFxn = com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn().fxn("guide", this.je.fxn(), this.je.kg());
            if (TextUtils.isEmpty(strFxn)) {
                return null;
            }
            return new JSONObject(strFxn);
        } catch (JSONException unused) {
            return null;
        }
    }

    public JSONObject mvp() {
        return this.mvp;
    }

    public int rb() {
        return this.zu;
    }

    public boolean rlu() {
        return this.dgx;
    }

    public JSONObject rmu() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("auto_switch", this.fxn);
            jSONObject.put("playable_preload_count", this.kg);
            jSONObject.put("disable_on_interaction", this.gff);
            jSONObject.put("ceiling_type", this.hm);
            jSONObject.put("can_loop", this.rb);
            jSONObject.put("multi_skip_time", this.bh);
            jSONObject.put("load_more_strategy", this.tw);
            jSONObject.put("report_show_by_percent", this.ckl);
            jSONObject.put("gesture_tpl_info", this.f20146sg);
            jSONObject.put("agg_endcard_url", this.jq);
            jSONObject.put("layoutConfig", this.hie.bh());
            jSONObject.put("has_more", this.dgx);
            jSONObject.put("session_params", this.mvp);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String sg() {
        return this.jq;
    }

    public int tw() {
        return this.tw;
    }

    public int xdg() {
        return this.kg;
    }

    public boolean zu() {
        return this.gff == 1;
    }

    public static class fxn {
        private int fxn;
        private int gff;
        private int hm;
        private int kg;
        private int rb;

        public static fxn fxn(JSONObject jSONObject) {
            fxn fxnVar = new fxn();
            if (jSONObject == null) {
                return fxnVar;
            }
            fxnVar.fxn = Math.max(0, jSONObject.optInt("padding_left", 0));
            fxnVar.kg = Math.max(0, jSONObject.optInt("padding_right", 0));
            fxnVar.gff = Math.max(0, jSONObject.optInt("padding_top", 0));
            fxnVar.hm = Math.max(0, jSONObject.optInt("padding_bottom", 0));
            fxnVar.rb = Math.max(0, jSONObject.optInt("card_spacing", 0));
            return fxnVar;
        }

        public JSONObject bh() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("padding_left", this.fxn);
                jSONObject.put("padding_right", this.kg);
                jSONObject.put("padding_top", this.gff);
                jSONObject.put("padding_bottom", this.hm);
                jSONObject.put("card_spacing", this.rb);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }

        public int gff() {
            return this.fxn;
        }

        public int hm() {
            return this.kg;
        }

        public int kg() {
            return this.gff;
        }

        public int rb() {
            return this.rb;
        }

        public int fxn() {
            return this.hm;
        }
    }

    public boolean fxn() {
        return this.ckl == 1;
    }
}
