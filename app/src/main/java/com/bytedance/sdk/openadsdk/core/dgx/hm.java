package com.bytedance.sdk.openadsdk.core.dgx;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm {
    private static String fxn = "";

    public static boolean fxn(int i) {
        return i == 10 || i == 9;
    }

    private static JSONArray gff(jz jzVar) {
        try {
            jz.fxn fxnVarHx = jzVar.hx();
            if (fxnVarHx == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(fxnVarHx.jq());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("original_price", Double.valueOf(jSONObject.optDouble("original_price", AudioStats.AUDIO_AMPLITUDE_NONE)));
            jSONObject2.putOpt("price_unit", jSONObject.optString("price_unit"));
            jSONObject2.putOpt("discount", Double.valueOf(jSONObject.optDouble("discount", AudioStats.AUDIO_AMPLITUDE_NONE)));
            jSONObject2.putOpt("product_name", jSONObject.optString("dpa_product_name"));
            jSONObject2.putOpt(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, jSONObject.optString("dpa_description"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dpa_images");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                jSONObject2.putOpt("image", jSONArrayOptJSONArray.get(0));
            }
            jSONObject2.putOpt("brand_name", jSONObject.optString("dpa_brand_name"));
            jSONObject2.putOpt("sale_price_i18n", Integer.valueOf(jSONObject.optInt("sale_price_i18n")));
            jSONObject2.putOpt("real_price", Double.valueOf(jSONObject.optDouble("real_price", AudioStats.AUDIO_AMPLITUDE_NONE)));
            jSONObject2.put("button_text", jzVar.rp());
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("dpa_related_products");
            if (jSONArrayOptJSONArray2 != null) {
                jSONArray.put(jSONObject2);
                for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                    try {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i);
                        jSONObject3.put("button_text", jzVar.rp());
                        jSONArray.put(jSONObject3);
                    } catch (Throwable unused) {
                    }
                }
            }
            return jSONArray;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static boolean kg(jz jzVar) {
        return jzVar != null && jzVar.bfa() == 10;
    }

    public static JSONObject fxn(jz jzVar, String str) throws JSONException {
        JSONObject jSONObjectJf = jzVar.jf();
        try {
            jSONObjectJf.put("show_dislike", jzVar.ly());
            jSONObjectJf.put("language", mvp.kg());
            if ("open_ad".equals(str)) {
                JSONObject jSONObject = new JSONObject();
                String strTw = jq.kg().tw();
                int iJq = jq.kg().jq();
                jSONObject.put("app_name", strTw);
                jSONObject.put("app_icon_id", "@".concat(String.valueOf(iJq)));
                jSONObjectJf.put("open_app_info", jSONObject);
            }
            jSONObjectJf.put("os", "Android");
            JSONArray jSONArrayGff = gff(jzVar);
            if (jSONArrayGff != null) {
                jSONObjectJf.put("dpa_data", jSONArrayGff);
            }
            return jSONObjectJf;
        } catch (Throwable th) {
            dx.gff("UgenUtils", "parseUGenDataInfo exception", th.getMessage());
            return jSONObjectJf;
        }
    }

    public static boolean fxn(jz jzVar) {
        return jzVar != null && jzVar.bfa() == 7;
    }

    public static String fxn() {
        return fxn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static JSONObject fxn(jz jzVar, com.bytedance.sdk.openadsdk.core.dgx.sg.gff gffVar) {
        gffVar.fxn("ad");
        String strCkl = "";
        fxn = "";
        ?? r4 = 0;
        try {
            jz.fxn fxnVarHx = jzVar.hx();
            if (fxnVarHx != null) {
                strCkl = fxnVarHx.ckl();
                if (TextUtils.isEmpty(strCkl) && !TextUtils.isEmpty(fxnVarHx.zu()) && !TextUtils.isEmpty(fxnVarHx.hm())) {
                    strCkl = com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn().fxn("ad", fxnVarHx.hm(), fxnVarHx.zu());
                }
            }
            try {
                if (!TextUtils.isEmpty(strCkl)) {
                    try {
                        JSONObject jSONObject = new JSONObject(strCkl);
                        try {
                            fxn = "getTemplate success";
                            gffVar.kg("local");
                            return jSONObject;
                        } catch (JSONException unused) {
                            String strConcat = "parse json exception data is ".concat(String.valueOf(strCkl));
                            fxn = strConcat;
                            gffVar.fxn(2, strConcat, "local");
                            return null;
                        }
                    } catch (JSONException unused2) {
                    }
                } else {
                    String str = "local data is null id is " + fxnVarHx.hm() + " md5 is " + fxnVarHx.zu();
                    fxn = str;
                    gffVar.fxn(3, str, "net");
                    return null;
                }
            } catch (Throwable th) {
                r4 = fxnVarHx;
                th = th;
                String str2 = "get template error " + th.getMessage();
                fxn = str2;
                gffVar.fxn(2, str2, "local");
                return r4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
