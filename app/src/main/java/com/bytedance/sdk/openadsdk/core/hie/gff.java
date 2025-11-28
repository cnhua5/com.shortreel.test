package com.bytedance.sdk.openadsdk.core.hie;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.rb;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gff {
    private static boolean fxn = false;

    public static String bh() {
        if (rmu.hm().zk()) {
            return kg.kg().hm();
        }
        return null;
    }

    public static void fxn() {
        if (!fxn && rmu.hm().zk()) {
            kg.kg();
            fxn = kg.kg().gff();
        }
    }

    public static String gff() {
        return rmu.hm().zk() ? kg.kg().rb() : "";
    }

    public static long hm() {
        if (rmu.hm().zk()) {
            return kg.kg().bh();
        }
        return 0L;
    }

    public static void kg(String str) {
        if (TextUtils.isEmpty(str) || !rmu.hm().zk()) {
            return;
        }
        kg.kg().kg(str);
    }

    public static int rb() {
        if (rmu.hm().zk()) {
            return kg.kg().sg();
        }
        return 6;
    }

    public static void kg() {
        if (rmu.hm().zk()) {
            kg.kg().fxn();
        }
    }

    public static void fxn(String str) {
        if (rmu.hm().zk()) {
            kg.kg().fxn(str);
        }
    }

    public static void fxn(jz jzVar, String str) {
        long jOptLong;
        long jOptLong2;
        long jOptLong3;
        Object obj;
        if (rmu.hm().zk()) {
            HashMap map = new HashMap();
            map.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            map.put("au_show", str);
            if (jzVar != null) {
                String strEtc = jzVar.etc();
                boolean zIsEmpty = TextUtils.isEmpty(strEtc);
                String strOptString = PerfUtils.NATIVE_SECURITY_SESSION_ID;
                if (!zIsEmpty) {
                    map.put("request_id", strEtc);
                } else {
                    map.put("request_id", PerfUtils.NATIVE_SECURITY_SESSION_ID);
                }
                try {
                    long j = -1;
                    if (jzVar.wj() != null) {
                        jOptLong = jzVar.wj().optLong("ad_id", -1L);
                        jOptLong2 = jzVar.wj().optLong("rit", -1L);
                        jOptLong3 = jzVar.wj().optLong("ad_slot_type", -1L);
                        strOptString = jzVar.wj().optString("ad_type", PerfUtils.NATIVE_SECURITY_SESSION_ID);
                    } else {
                        jOptLong = -1;
                        jOptLong2 = -1;
                        jOptLong3 = -1;
                    }
                    map.put("ad_id", Long.valueOf(jOptLong));
                    map.put("rit", Long.valueOf(jOptLong2));
                    map.put("ad_slot_type", Long.valueOf(jOptLong3));
                    map.put("ad_type", strOptString);
                    Map<String, Object> mapOf = jzVar.of();
                    if (mapOf != null && (obj = mapOf.get(TTAdConstant.SDK_BIDDING_TYPE)) != null) {
                        j = Long.parseLong(obj.toString());
                    }
                    map.put(TTAdConstant.SDK_BIDDING_TYPE, Long.valueOf(j));
                    kg.kg().fxn("AdShow", map);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static Map<String, String> fxn(String str, String str2) {
        if (rmu.hm().zk()) {
            return kg.kg().fxn(str, str2 != null ? str2.getBytes() : new byte[0]);
        }
        return new HashMap();
    }

    public static void fxn(MotionEvent motionEvent) {
        if (rmu.hm().zk()) {
            kg.kg().fxn(motionEvent);
        }
    }

    public static void fxn(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        try {
            if (rmu.hm().zk()) {
                fxn();
                if (rb() == 0) {
                    jSONObject.put("sec_did", kg.kg().hm());
                    String strFxn = rb.fxn(jSONObject.toString());
                    Map<String, String> mapFxn = kg.kg().fxn("https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250", strFxn != null ? strFxn.getBytes() : new byte[0]);
                    if (mapFxn != null && mapFxn.size() > 0) {
                        for (String str : mapFxn.keySet()) {
                            jSONObject.put(str, mapFxn.get(str));
                        }
                        jSONObject.put("url", "https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250");
                        jSONObject.put("pangle_m", strFxn);
                    } else {
                        jSONObject.put("pglx", "8");
                    }
                    jSONObject.put("ec", kg.kg().bh());
                    return;
                }
                jSONObject.put("pglx", String.valueOf(rb()));
                return;
            }
            jSONObject.put("pglx", "6");
        } catch (Throwable th) {
            dx.gff("SecSdkHelperUtil", th.getMessage());
            try {
                jSONObject.put("pglx", "7");
            } catch (JSONException unused) {
            }
        }
    }
}
