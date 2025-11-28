package com.bytedance.sdk.component.adexpress.dynamic.rb;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.rb.rb;
import com.bytedance.sdk.component.adexpress.kg.rlu;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.thinkup.core.common.n.mo;
import com.thinkup.expressad.video.dynview.o.o;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class bh {

    /* renamed from: sg, reason: collision with root package name */
    private static HashMap<String, String> f19975sg;
    private com.bytedance.sdk.component.adexpress.dynamic.hm.hm bh;
    private JSONObject fxn;
    private com.bytedance.sdk.component.adexpress.dynamic.hm.gff gff;
    private fxn hm;
    private JSONObject kg;
    private gff rb;

    public static class fxn {
        float fxn;
        boolean gff;
        float kg;

        public static fxn fxn(JSONObject jSONObject) {
            fxn fxnVar = new fxn();
            if (jSONObject != null) {
                fxnVar.fxn = (float) jSONObject.optDouble("width");
                fxnVar.kg = (float) jSONObject.optDouble("height");
                fxnVar.gff = jSONObject.optBoolean("isLandscape");
            }
            return fxnVar;
        }
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        f19975sg = map;
        map.put(MediaFormat.KEY_SUBTITLE, TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION);
        f19975sg.put("source", "source|app.app_name");
        f19975sg.put("screenshot", "dynamic_creative.screenshot");
    }

    public bh(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.fxn = jSONObject;
        this.kg = jSONObject2;
        this.gff = new com.bytedance.sdk.component.adexpress.dynamic.hm.gff(jSONObject2);
        this.hm = fxn.fxn(jSONObject3);
        this.bh = com.bytedance.sdk.component.adexpress.dynamic.hm.hm.fxn(jSONObject4);
    }

    private void kg(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        com.bytedance.sdk.component.adexpress.dynamic.hm.gff gffVar;
        Object objFxn;
        Object objFxn2;
        Object objFxn3;
        Object objFxn4;
        if (twVar == null || (gffVar = this.gff) == null || (objFxn = gffVar.fxn("image.0.url")) == null) {
            return;
        }
        String strValueOf = String.valueOf(objFxn);
        if (TextUtils.isEmpty(strValueOf) || (objFxn2 = this.gff.fxn("title")) == null) {
            return;
        }
        String strValueOf2 = String.valueOf(objFxn2);
        if (TextUtils.isEmpty(strValueOf2) || (objFxn3 = this.gff.fxn(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION)) == null) {
            return;
        }
        String strValueOf3 = String.valueOf(objFxn3);
        if (TextUtils.isEmpty(strValueOf3) || (objFxn4 = this.gff.fxn("icon")) == null) {
            return;
        }
        String strValueOf4 = String.valueOf(objFxn4);
        if (TextUtils.isEmpty(strValueOf4)) {
            return;
        }
        Object objFxn5 = this.gff.fxn("app.app_name");
        Object objFxn6 = this.gff.fxn("source");
        if (objFxn5 == null && objFxn6 == null) {
            return;
        }
        if (objFxn5 == null) {
            objFxn5 = objFxn6;
        }
        String strValueOf5 = String.valueOf(objFxn5);
        if (TextUtils.isEmpty(strValueOf5)) {
            return;
        }
        twVar.fxn("imageUrl", strValueOf);
        twVar.fxn("title", strValueOf2);
        twVar.fxn(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, strValueOf3);
        twVar.fxn("icon", strValueOf4);
        twVar.fxn("app_name", strValueOf5);
        twVar.fxn(true);
    }

    public com.bytedance.sdk.component.adexpress.dynamic.hm.tw fxn(double d, int i, double d2, String str, rlu rluVar) throws JSONException {
        JSONObject jSONObject;
        this.gff.fxn();
        try {
            jSONObject = new JSONObject(this.bh.kg);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVarFxn = fxn(hm.fxn(this.fxn, jSONObject), (com.bytedance.sdk.component.adexpress.dynamic.hm.tw) null);
        fxn(twVarFxn);
        rb rbVar = new rb(d, i, d2, str, rluVar);
        rb.fxn fxnVar = new rb.fxn();
        fxn fxnVar2 = this.hm;
        fxnVar.fxn = fxnVar2.fxn;
        fxnVar.kg = fxnVar2.kg;
        fxnVar.gff = 0.0f;
        rbVar.fxn(fxnVar);
        rbVar.fxn(twVarFxn, 0.0f, 0.0f);
        rbVar.fxn();
        com.bytedance.sdk.component.adexpress.dynamic.hm.kg kgVar = rbVar.fxn;
        if (kgVar.hm == 65536.0f) {
            return null;
        }
        return kgVar.bh;
    }

    private void fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        int iFxn;
        if (twVar == null) {
            return;
        }
        if (com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff() != null) {
            iFxn = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff().ckl();
        } else {
            iFxn = com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn());
        }
        int iKg = com.bytedance.sdk.component.adexpress.hm.sg.kg(com.bytedance.sdk.component.adexpress.hm.fxn(), iFxn);
        fxn fxnVar = this.hm;
        float fMin = fxnVar.gff ? fxnVar.fxn : Math.min(fxnVar.fxn, iKg);
        if (this.hm.kg == 0.0f) {
            twVar.rb(fMin);
            twVar.hie().rb().hie("auto");
            twVar.bh(0.0f);
        } else {
            twVar.rb(fMin);
            int iKg2 = com.bytedance.sdk.component.adexpress.hm.sg.kg(com.bytedance.sdk.component.adexpress.hm.fxn(), com.bytedance.sdk.component.adexpress.hm.sg.kg(com.bytedance.sdk.component.adexpress.hm.fxn()));
            fxn fxnVar2 = this.hm;
            twVar.bh(fxnVar2.gff ? fxnVar2.kg : Math.min(fxnVar2.kg, iKg2));
            twVar.hie().rb().hie("fixed");
        }
    }

    public com.bytedance.sdk.component.adexpress.dynamic.hm.tw fxn(JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) throws JSONException {
        int length;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("type");
        if (TextUtils.equals(strOptString, "custom-component-vessel")) {
            int iOptInt = jSONObject.optInt("componentId");
            if (this.bh != null) {
                gff gffVar = new gff();
                this.rb = gffVar;
                JSONObject jSONObjectFxn = gffVar.fxn(this.bh.fxn, iOptInt, jSONObject);
                if (jSONObjectFxn != null) {
                    jSONObject = jSONObjectFxn;
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVarFxn = fxn(jSONObject);
        twVarFxn.fxn(twVar);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray == null) {
            twVarFxn.fxn((List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>) null);
            return twVarFxn;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i);
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(strOptString, "tag-group")) {
                    length = twVarFxn.hie().rb().rns();
                } else {
                    length = jSONArrayOptJSONArray2.length();
                }
                for (int i2 = 0; i2 < length; i2++) {
                    com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVarFxn2 = fxn(jSONArrayOptJSONArray2.optJSONObject(i2), twVarFxn);
                    if (com.bytedance.sdk.component.adexpress.hm.kg() && "skip-with-time".equals(twVarFxn.hie().kg()) && !"transparent".equals(twVarFxn.jz()) && !TextUtils.isEmpty(twVarFxn.jz())) {
                        twVarFxn2.gff(twVarFxn.jz());
                    }
                    arrayList.add(twVarFxn2);
                    arrayList3.add(twVarFxn2);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            twVarFxn.fxn(arrayList);
        }
        if (arrayList2.size() > 0) {
            twVarFxn.kg(arrayList2);
        }
        return twVarFxn;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.hm.tw fxn(JSONObject jSONObject) throws JSONException {
        String strFxn;
        JSONObject jSONObject2;
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("id");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("values");
        jq.fxn(strOptString, jSONObjectOptJSONObject);
        JSONObject jSONObjectFxn = jq.fxn(strOptString, jq.fxn(jSONObject.optJSONArray("sceneValues")), jSONObjectOptJSONObject);
        com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar = new com.bytedance.sdk.component.adexpress.dynamic.hm.tw();
        if (TextUtils.isEmpty(strOptString2)) {
            twVar.kg(String.valueOf(twVar.hashCode()));
        } else {
            twVar.kg(strOptString2);
        }
        if (jSONObjectOptJSONObject != null) {
            kg(twVar);
            twVar.gff((float) jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_X));
            twVar.hm((float) jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_Y));
            twVar.rb((float) jSONObjectOptJSONObject.optDouble("width"));
            twVar.bh((float) jSONObjectOptJSONObject.optDouble("height"));
            twVar.sg(jSONObjectOptJSONObject.optInt("remainWidth"));
            com.bytedance.sdk.component.adexpress.dynamic.hm.rb rbVar = new com.bytedance.sdk.component.adexpress.dynamic.hm.rb();
            rbVar.fxn(strOptString);
            rbVar.kg(jSONObjectOptJSONObject.optString("data"));
            rbVar.gff(jSONObjectOptJSONObject.optString("dataExtraInfo"));
            com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVarFxn = com.bytedance.sdk.component.adexpress.dynamic.hm.bh.fxn(jSONObjectOptJSONObject);
            rbVar.fxn(bhVarFxn);
            com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVarFxn2 = com.bytedance.sdk.component.adexpress.dynamic.hm.bh.fxn(jSONObjectFxn);
            if (bhVarFxn2 == null) {
                rbVar.kg(bhVarFxn);
            } else {
                rbVar.kg(bhVarFxn2);
            }
            fxn(bhVarFxn);
            fxn(bhVarFxn2);
            if (TextUtils.equals(strOptString, "video-image-budget") && (jSONObject2 = this.kg) != null) {
                fxn(rbVar, jSONObject2.optInt("image_mode"));
            }
            String strKg = rbVar.kg();
            com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVarRb = rbVar.rb();
            if (f19975sg.containsKey(strKg) && !bhVarRb.fqt()) {
                bhVarRb.dx(f19975sg.get(strKg));
            }
            if (bhVarRb.fqt()) {
                strFxn = rbVar.gff();
            } else {
                strFxn = fxn(rbVar.gff());
            }
            if (com.bytedance.sdk.component.adexpress.hm.kg()) {
                if (TextUtils.equals(strKg, "star") || TextUtils.equals(strKg, "text_star")) {
                    strFxn = fxn("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(strKg, "score-count") || TextUtils.equals(strKg, "score-count-type-1") || TextUtils.equals(strKg, "score-count-type-2")) {
                    strFxn = fxn("dynamic_creative.comment_num_i18n|");
                }
                if ("root".equals(strKg) && bhVarFxn.jch()) {
                    strFxn = fxn("image.0.url");
                }
            }
            if (!TextUtils.isEmpty(fxn()) && (TextUtils.equals("logo-union", strOptString) || TextUtils.equals("logo", strOptString))) {
                rbVar.kg(strFxn + "adx:" + fxn());
            } else {
                rbVar.kg(strFxn);
            }
            twVar.fxn(rbVar);
        }
        return twVar;
    }

    private void fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.rb rbVar, int i) throws JSONException {
        int iLastIndexOf;
        if (i != 5 && i != 15 && i != 50 && i != 154) {
            rbVar.fxn("image");
            String strFxn = jq.fxn("image");
            com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVarRb = rbVar.rb();
            bhVarRb.dx(strFxn);
            rbVar.sg().dx(strFxn);
            String strFxn2 = jq.fxn("image", "clickArea");
            if (!TextUtils.isEmpty(strFxn2)) {
                bhVarRb.ckl(strFxn2);
                rbVar.sg().ckl(strFxn2);
            }
            JSONObject jSONObjectIb = bhVarRb.ib();
            if (jSONObjectIb != null) {
                bhVarRb.jz(jSONObjectIb.optString("imageLottieTosPath"));
                bhVarRb.mvp(jSONObjectIb.optBoolean("animationsLoop"));
                bhVarRb.ke(jSONObjectIb.optInt("lottieAppNameMaxLength"));
                bhVarRb.zn(jSONObjectIb.optInt("lottieAdDescMaxLength"));
                bhVarRb.mve(jSONObjectIb.optInt("lottieAdTitleMaxLength"));
            }
            rbVar.kg(strFxn);
            if (strFxn != null && (iLastIndexOf = strFxn.lastIndexOf(mo.on0)) > 0) {
                String strSubstring = strFxn.substring(0, iLastIndexOf);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("width", fxn(strSubstring + ".width"));
                    jSONObject.put("height", fxn(strSubstring + ".height"));
                } catch (JSONException unused) {
                }
                rbVar.gff(jSONObject.toString());
            }
            bhVarRb.mq();
            return;
        }
        rbVar.fxn("video");
        String strFxn3 = jq.fxn("video");
        rbVar.rb().dx(strFxn3);
        String strFxn4 = jq.fxn("video", "clickArea");
        if (!TextUtils.isEmpty(strFxn4)) {
            rbVar.rb().ckl(strFxn4);
            rbVar.sg().ckl(strFxn4);
        }
        rbVar.sg().dx(strFxn3);
        rbVar.kg(strFxn3);
        rbVar.rb().rhk();
    }

    private String fxn(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.gff.kg(str2)) {
                String strValueOf = String.valueOf(this.gff.fxn(str2));
                if (!TextUtils.isEmpty(strValueOf)) {
                    return strValueOf;
                }
            }
        }
        return "";
    }

    private String fxn() {
        Object objFxn;
        com.bytedance.sdk.component.adexpress.dynamic.hm.gff gffVar = this.gff;
        return (gffVar == null || (objFxn = gffVar.fxn("adx_name")) == null) ? "" : String.valueOf(objFxn);
    }

    private void fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVar) {
        if (bhVar == null) {
            return;
        }
        String strGgo = bhVar.ggo();
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            String strGff = com.bytedance.sdk.component.adexpress.hm.sg.gff(com.bytedance.sdk.component.adexpress.hm.fxn());
            if (o.mno.equals(strGff)) {
                strGff = "cn";
            }
            if (!TextUtils.isEmpty(strGff) && bhVar.bh() != null) {
                String strOptString = bhVar.bh().optString(strGff);
                if (!TextUtils.isEmpty(strOptString)) {
                    strGgo = strOptString;
                }
            }
        }
        if (TextUtils.isEmpty(strGgo)) {
            return;
        }
        int iIndexOf = strGgo.indexOf("{{");
        int iIndexOf2 = strGgo.indexOf("}}");
        if (iIndexOf >= 0 && iIndexOf2 >= 0 && iIndexOf2 >= iIndexOf) {
            String strFxn = fxn(strGgo.substring(iIndexOf + 2, iIndexOf2));
            StringBuilder sb = new StringBuilder(strGgo.substring(0, iIndexOf));
            if (!TextUtils.isEmpty(strFxn)) {
                sb.append(strFxn);
            }
            sb.append(strGgo.substring(iIndexOf2 + 2));
            bhVar.mvp(sb.toString());
            return;
        }
        bhVar.mvp(strGgo);
    }
}
