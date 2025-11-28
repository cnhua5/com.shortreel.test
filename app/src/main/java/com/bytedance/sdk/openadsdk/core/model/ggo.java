package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ggo {
    private String bh;
    private String ckl;
    private int dgx;
    private int fxn;
    private boolean gff;
    private boolean hie;
    private int hm;
    private int jq;
    private int kg;
    private int mvp;
    private String rb;
    private int rlu;
    private String rmu;

    /* renamed from: sg */
    private int f20137sg;
    private int tw;
    private String xdg;
    private int zu;

    public ggo(JSONObject jSONObject) {
        this.dgx = 5;
        this.mvp = 5;
        this.rlu = 10;
        this.zu = 20;
        this.ckl = "Next Ad";
        this.xdg = "Next ad in %1$ds";
        this.rmu = "Play Now";
        if (jSONObject == null) {
            return;
        }
        this.gff = jSONObject.optBoolean("is_playable");
        this.hm = jSONObject.optInt("playable_type", 0);
        this.rb = jSONObject.optString("playable_style");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("playable");
        if (jSONObjectOptJSONObject != null) {
            this.bh = jSONObjectOptJSONObject.optString("playable_url", "");
            this.f20137sg = jSONObjectOptJSONObject.optInt("playable_orientation", 0);
            this.kg = jSONObjectOptJSONObject.optInt("new_style", 0);
            this.fxn = jSONObjectOptJSONObject.optInt("close_2_app", 0);
            int iFxn = fxn(this.hm);
            this.tw = jSONObjectOptJSONObject.optInt("playable_webview_timeout", iFxn);
            this.jq = jSONObjectOptJSONObject.optInt("playable_js_timeout", iFxn);
            this.hie = jSONObjectOptJSONObject.optInt("playable_backup_enable", 0) == 1;
            this.dgx = jSONObjectOptJSONObject.optInt("wait_tips_time", 5);
            this.mvp = jSONObjectOptJSONObject.optInt("auto_to_next_time", 5);
            this.rlu = jSONObjectOptJSONObject.optInt("next_ad_tips_show_time", 10);
            this.zu = jSONObjectOptJSONObject.optInt("max_show_time", 20);
            this.xdg = jSONObjectOptJSONObject.optString("next_ad_in_xs");
            this.ckl = jSONObjectOptJSONObject.optString("next_ad_text");
            this.rmu = jSONObjectOptJSONObject.optString("play_now_text");
        }
    }

    public static int bx(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        if (ggoVarMve == null) {
            return 0;
        }
        return ggoVarMve.kg();
    }

    public static boolean ckl(jz jzVar) {
        return false;
    }

    public static String dgx(jz jzVar) {
        if (jzVar == null) {
            return null;
        }
        ggo ggoVarFqt = jzVar.fqt();
        if (ggoVarFqt != null && ggoVarFqt.gff) {
            String str = ggoVarFqt.bh;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (jzVar.fe() == 20) {
            return jzVar.rhk();
        }
        if (jzVar.zc() != null) {
            return jzVar.zc().mvp();
        }
        return null;
    }

    public static int dx(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        if (ggoVarMve == null) {
            return 0;
        }
        return ggoVarMve.fxn();
    }

    private static int fxn(int i) {
        return i == 1 ? 10 : 5;
    }

    public static String hie(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        if (ggoVarMve == null) {
            return null;
        }
        return ggoVarMve.bh;
    }

    public static String iwp(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        if (ggoVarMve == null) {
            return null;
        }
        return ggoVarMve.sg();
    }

    public static long je(jz jzVar) {
        if (mve(jzVar) == null) {
            return 5L;
        }
        return r2.jq();
    }

    public static String jq(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        if (ggoVarMve == null) {
            return null;
        }
        return ggoVarMve.rb;
    }

    public static String jz(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        if (ggoVarMve == null) {
            return null;
        }
        return ggoVarMve.bh();
    }

    public static int ke(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        if (ggoVarMve == null) {
            return 0;
        }
        return ggoVarMve.hm();
    }

    private static ggo mve(jz jzVar) {
        if (jzVar == null) {
            return null;
        }
        return jzVar.fqt();
    }

    public static boolean mvp(jz jzVar) {
        return true;
    }

    public static boolean rlu(jz jzVar) {
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc = jzVar.zc();
        return kgVarZc != null && kgVarZc.dx() == 1;
    }

    public static long rmu(jz jzVar) {
        if (mve(jzVar) == null) {
            return 5L;
        }
        return r2.tw();
    }

    public static boolean tw(jz jzVar) {
        ggo ggoVarFqt = jzVar.fqt();
        return ggoVarFqt != null && jzVar.hz() && ggoVarFqt.gff && ggoVarFqt.kg == 1;
    }

    public static boolean ud(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        return ggoVarMve != null && ggoVarMve.hie();
    }

    public static int uhw(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        if (ggoVarMve == null) {
            return 0;
        }
        return ggoVarMve.gff();
    }

    public static String ums(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        if (ggoVarMve == null) {
            return null;
        }
        return ggoVarMve.rb();
    }

    public static long xdg(jz jzVar) {
        return Math.max(rmu(jzVar), je(jzVar));
    }

    private static int zn(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        if (ggoVarMve == null) {
            return 0;
        }
        return ggoVarMve.hm;
    }

    public static int zu(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        if (ggoVarMve == null) {
            return 0;
        }
        return ggoVarMve.f20137sg;
    }

    public String bh() {
        return this.xdg;
    }

    public int gff() {
        return this.rlu;
    }

    public int hm() {
        return this.zu;
    }

    public int kg() {
        return this.mvp;
    }

    public String rb() {
        return this.ckl;
    }

    public String sg() {
        return this.rmu;
    }

    public static boolean bh(jz jzVar) {
        return rb(jzVar) && zn(jzVar) == 1;
    }

    public static boolean gff(jz jzVar) {
        return kg(jzVar) && zn(jzVar) == 1;
    }

    public static boolean hm(jz jzVar) {
        return gff(jzVar) && !sg(jzVar);
    }

    public static boolean kg(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        return (ggoVarMve == null || !ggoVarMve.gff || TextUtils.isEmpty(dgx(jzVar))) ? false : true;
    }

    public static boolean rb(jz jzVar) {
        ggo ggoVarMve = mve(jzVar);
        return ggoVarMve != null && jzVar.hz() && ggoVarMve.gff && !TextUtils.isEmpty(dgx(jzVar));
    }

    public static boolean sg(jz jzVar) {
        ggo ggoVarFqt = jzVar.fqt();
        return ggoVarFqt != null && ggoVarFqt.gff && ggoVarFqt.kg == 1;
    }

    public int fxn() {
        return this.dgx;
    }

    public static int fxn(jz jzVar) {
        int i;
        ggo ggoVarFqt = jzVar.fqt();
        if (ggoVarFqt != null && (i = ggoVarFqt.fxn) >= 0 && i <= 100) {
            return i;
        }
        return 0;
    }

    public boolean hie() {
        return this.hie;
    }

    public int jq() {
        return this.jq;
    }

    public int tw() {
        return this.tw;
    }

    public void fxn(JSONObject jSONObject) {
        try {
            jSONObject.put("is_playable", this.gff);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.dx.gff("PlayableModel", e.getMessage());
        }
        if (!TextUtils.isEmpty(this.bh)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("playable_url", this.bh);
                jSONObject2.put("playable_orientation", this.f20137sg);
                jSONObject2.put("new_style", this.kg);
                jSONObject2.put("close_2_app", this.fxn);
                jSONObject2.put("playable_webview_timeout", this.tw);
                jSONObject2.put("playable_js_timeout", this.jq);
                jSONObject2.put("playable_backup_enable", this.hie ? 1 : 0);
                jSONObject2.put("wait_tips_time", this.dgx);
                jSONObject2.put("auto_to_next_time", this.mvp);
                jSONObject2.put("next_ad_tips_show_time", this.rlu);
                jSONObject2.put("max_show_time", this.zu);
                jSONObject2.put("next_ad_in_xs", this.xdg);
                jSONObject2.put("play_now_text", this.rmu);
                jSONObject2.put("next_ad_text", this.ckl);
                jSONObject.put("playable", jSONObject2);
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.dx.gff("PlayableModel", e2.getMessage());
            }
        }
        try {
            jSONObject.put("playable_type", this.hm);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.dx.gff("PlayableModel", e3.getMessage());
        }
        try {
            jSONObject.put("playable_style", this.rb);
        } catch (JSONException e4) {
            com.bytedance.sdk.component.utils.dx.gff("PlayableModel", e4.getMessage());
        }
    }
}
