package com.bytedance.sdk.openadsdk.core.jq.fxn;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.dgx.sg.gff;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.model.je;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.rz;
import com.bytedance.sdk.openadsdk.core.model.ud;
import com.bytedance.sdk.openadsdk.core.mvp;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.thinkup.expressad.foundation.o0.oo0;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {
    public static String fxn = "https://pag_open_icon_id/appicon.png";
    private static String kg = "";

    public static String fxn() {
        return kg;
    }

    public static boolean gff() {
        return true;
    }

    public static JSONObject kg() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("language", mvp.kg());
            jSONObject.put("xSetting", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            ils.kg(jSONObject3);
            jSONObject3.put("platform", "android");
            jSONObject.put("xAppInfo", jSONObject3);
            return jSONObject;
        } catch (Exception e) {
            dx.gff("TemplateUtils", e.getMessage());
            return jSONObject;
        }
    }

    public static JSONObject fxn(float f, float f2, boolean z, @NonNull jz jzVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", "android");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", f);
            jSONObject2.put("height", f2);
            if (z) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            jSONObject.put(oo0.oo0m, fxn(false, jzVar));
            jSONObject.put("template_Plugin", kg(jzVar.hx()));
            jSONObject.put("diff_template_Plugin", fxn(jzVar.hx()));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private static JSONObject gff(jz jzVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            ils.fxn(jSONObject, jzVar);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static String kg(jz.fxn fxnVar) {
        com.bytedance.sdk.component.adexpress.fxn.gff.kg kgVarGff;
        if (fxnVar != null) {
            String strSg = fxnVar.sg();
            return (!TextUtils.isEmpty(strSg) || (kgVarGff = com.bytedance.sdk.component.adexpress.fxn.kg.kg.gff(fxnVar.hm())) == null) ? strSg : kgVarGff.rb();
        }
        return "";
    }

    public static JSONObject fxn(jz jzVar) {
        return fxn(jzVar, false, (JSONObject) null);
    }

    public static JSONObject fxn(jz jzVar, boolean z, JSONObject jSONObject) {
        JSONObject jSONObjectFxn = null;
        if (jzVar == null) {
            return null;
        }
        try {
            jSONObjectFxn = fxn(jzVar, false, z);
            if (jSONObjectFxn == null) {
                jSONObjectFxn = new JSONObject();
            }
            JSONObject jSONObject2 = new JSONObject();
            ils.kg(jSONObject2);
            jSONObject2.put("platform", "android");
            jSONObjectFxn.put("xAppInfo", jSONObject2);
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectFxn.put(next, jSONObject.get(next));
                }
            }
            JSONObject jSONObjectKg = ils.kg(jzVar);
            jSONObjectKg.put("language", mvp.kg());
            jSONObjectFxn.put("xSetting", jSONObjectKg);
            return jSONObjectFxn;
        } catch (Throwable th) {
            th.getMessage();
            return jSONObjectFxn;
        }
    }

    public static Map<String, String> kg(jz jzVar) {
        HashMap map = null;
        if (jzVar == null) {
            return null;
        }
        List<je> listMq = jzVar.mq();
        if (listMq != null && listMq.size() > 0) {
            map = new HashMap();
            for (je jeVar : listMq) {
                if (jeVar != null) {
                    map.put(jeVar.fxn(), jeVar.sg());
                }
            }
            je jeVarIb = jzVar.ib();
            if (jeVarIb != null) {
                map.put(jeVarIb.fxn(), jeVarIb.sg());
            }
        }
        return map;
    }

    private static JSONObject fxn(jz jzVar, boolean z, boolean z2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = null;
        if (jzVar != null) {
            try {
                String strKut = jzVar.kut();
                if (strKut != null) {
                    JSONObject jSONObject2 = new JSONObject(strKut);
                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("creatives");
                    if (!z && !z2) {
                        jSONObject = new JSONObject();
                    } else {
                        JSONObject jSONObject3 = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= jzVar.gff() || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(jzVar.gff())) == null) ? null : new JSONObject(jSONObjectOptJSONObject.toString());
                        if (jSONObject3 == null) {
                            return null;
                        }
                        jSONObject = jSONObject3;
                    }
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 1) {
                        jSONArrayOptJSONArray.remove(0);
                        jSONObject.put("xRestCreatives", jSONArrayOptJSONArray);
                    }
                    jSONObject2.remove("creatives");
                    jSONObject.put("xRestResponse", jSONObject2);
                }
            } catch (Throwable th) {
                dx.fxn("TemplateUtils", "filterTemplateInfo", th);
                return jSONObject;
            }
        }
        return jSONObject;
    }

    public static JSONObject fxn(float f, float f2, boolean z, jz jzVar, String str, gff gffVar) throws JSONException {
        kg = "";
        JSONObject jSONObject = null;
        if (jzVar == null) {
            return null;
        }
        try {
            JSONObject jSONObjectFxn = fxn(jzVar, true, true);
            if (jSONObjectFxn == null) {
                return null;
            }
            try {
                fxn(jSONObjectFxn, jzVar, str);
                JSONObject jSONObjectKg = ils.kg(jzVar);
                jSONObjectKg.put("language", mvp.kg());
                jSONObjectFxn.put("xSetting", jSONObjectKg);
                jSONObjectFxn.put("xAdInfo", fxn(str, gff(jzVar), jzVar));
                JSONObject jSONObject2 = new JSONObject();
                ils.kg(jSONObject2);
                jSONObject2.put("platform", "android");
                jSONObjectFxn.put("xAppInfo", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("width", f);
                jSONObject3.put("height", f2);
                if (z) {
                    jSONObject3.put("isLandscape", true);
                }
                jSONObjectFxn.put("xSize", jSONObject3);
                if (gffVar != null) {
                    gffVar.fxn("adv3");
                }
                rz rzVarJt = jzVar.jt();
                if (rzVarJt != null) {
                    String strHm = rzVarJt.hm();
                    if (!TextUtils.isEmpty(strHm)) {
                        jSONObjectFxn.put("xTemplate", new JSONObject(strHm));
                        kg = "getTemplate success by local data";
                        if (gffVar != null) {
                            gffVar.kg("local");
                            return jSONObjectFxn;
                        }
                    } else {
                        String strFxn = com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn().fxn("adv3", rzVarJt.fxn(), rzVarJt.kg());
                        if (!TextUtils.isEmpty(strFxn)) {
                            jSONObjectFxn.put("xTemplate", new JSONObject(strFxn));
                            kg = "getTemplate success by db data";
                            if (gffVar != null) {
                                gffVar.kg("local");
                                return jSONObjectFxn;
                            }
                        } else {
                            String str2 = "local db data is null id is " + rzVarJt.fxn() + " md5 is " + rzVarJt.kg();
                            kg = str2;
                            if (gffVar != null) {
                                gffVar.fxn(3, str2, "net");
                            }
                        }
                    }
                }
                return jSONObjectFxn;
            } catch (Exception e) {
                e = e;
                jSONObject = jSONObjectFxn;
                String str3 = "load template exception " + e.getMessage();
                kg = str3;
                if (gffVar != null) {
                    gffVar.fxn(3, str3, "net");
                }
                return jSONObject;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static void fxn(JSONObject jSONObject, jz jzVar, String str) throws JSONException {
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc;
        if (jzVar == null || jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("h265_video")) {
                jSONObject.remove("h265_video");
            }
            if (!jSONObject.has("video") || (kgVarZc = jzVar.zc()) == null) {
                return;
            }
            JSONObject jSONObjectJe = kgVarZc.je();
            if (jSONObjectJe != null) {
                if ("open_ad".equals(str)) {
                    jSONObjectJe.put("video_duration", rmu.hm().iwp(String.valueOf(jzVar.xs())));
                } else {
                    jSONObjectJe.put("video_duration", kgVarZc.bh() * kgVarZc.iwp());
                }
            }
            jSONObject.put("video", jSONObjectJe);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static JSONObject fxn(String str, JSONObject jSONObject, jz jzVar) throws JSONException {
        if (jzVar != null) {
            try {
                if ("open_ad".equals(str)) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("app_name", jq.kg().tw());
                    int iJq = jq.kg().jq();
                    if (iJq != 0) {
                        int iBfa = jzVar.bfa();
                        if (9 == iBfa) {
                            jSONObject2.put("app_icon", fxn);
                        } else if (10 == iBfa) {
                            jSONObject2.put("app_icon", "@".concat(String.valueOf(iJq)));
                        }
                    }
                    jSONObject.put("open_app_info", jSONObject2);
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    public static JSONObject fxn(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject3;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("keys");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (jSONObject.has(strOptString)) {
                        jSONObject3.put(strOptString, jSONObject.opt(strOptString));
                    }
                }
                jSONObject3.put("xSetting", jSONObject.opt("xSetting"));
                jSONObject3.put("xAdInfo", jSONObject.opt("xAdInfo"));
                jSONObject3.put("xAppInfo", jSONObject.opt("xAppInfo"));
                jSONObject3.put("xSize", jSONObject.opt("xSize"));
                jSONObject3.put("dynamic_configs", jSONObject.opt("dynamic_configs"));
                jSONObject3.put("xTemplate", jSONObject.opt("xTemplate"));
                jSONObject3.put("xRestCreatives", jSONObject.opt("xRestCreatives"));
                jSONObject3.put("xRestResponse", jSONObject.opt("xRestResponse"));
                return jSONObject3;
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static String fxn(jz.fxn fxnVar) {
        if (fxnVar != null) {
            return fxnVar.tw();
        }
        return "";
    }

    public static JSONObject fxn(boolean z, @NonNull jz jzVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", jzVar.rp());
            if (jzVar.ib() != null) {
                if (jzVar.ib() != null && !TextUtils.isEmpty(jzVar.ib().fxn())) {
                    jSONObject.put("icon", jzVar.ib().fxn());
                } else {
                    jSONObject.put("icon", "");
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (jzVar.mq() != null) {
                for (int i = 0; i < jzVar.mq().size(); i++) {
                    je jeVar = jzVar.mq().get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", jeVar.gff());
                    jSONObject2.put("width", jeVar.kg());
                    jSONObject2.put("url", jeVar.fxn());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", jzVar.pfi());
            jSONObject.put("interaction_type", jzVar.lu());
            jSONObject.put("interaction_method", jzVar.ln());
            jSONObject.put("is_compliance_template", gff());
            jSONObject.put("title", jzVar.ta());
            jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, jzVar.ctw());
            jSONObject.put("source", jzVar.qx());
            JSONObject jSONObject3 = new JSONObject();
            ud udVarIwp = jzVar.iwp();
            if (udVarIwp == null) {
                udVarIwp = new ud();
            }
            jSONObject3.put("ceiling_time", udVarIwp.hm());
            jSONObject3.put("ceiling_ratio", udVarIwp.rb());
            jSONObject3.put("expand_ratio", udVarIwp.bh());
            jSONObject.put("interaction_params", jSONObject3);
            if (jzVar.bz() != null) {
                jSONObject.put("comment_num", jzVar.bz().rb());
                jSONObject.put("score", jzVar.bz().hm());
                jSONObject.put("app_size", jzVar.bz().bh());
                jSONObject.put("app", jzVar.bz().tw());
            }
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc = jzVar.zc();
            if (kgVarZc != null) {
                JSONObject jSONObjectJe = kgVarZc.je();
                jSONObjectJe.put("video_duration", kgVarZc.bh() * kgVarZc.iwp());
                jSONObject.put("video", jSONObjectJe);
            }
            if (jzVar.hx() != null) {
                jSONObject.put("dynamic_creative", jzVar.hx().jq());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String fxn(jz jzVar, String str) {
        List<je> listMq;
        if (jzVar != null && (listMq = jzVar.mq()) != null && listMq.size() > 0) {
            for (je jeVar : listMq) {
                if (jeVar != null && TextUtils.equals(str, jeVar.fxn())) {
                    return jeVar.sg();
                }
            }
        }
        return null;
    }
}
