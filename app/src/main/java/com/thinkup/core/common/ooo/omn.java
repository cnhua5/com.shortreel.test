package com.thinkup.core.common.ooo;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.api.TUSDK;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class omn {
    public static final String m = "os_vn";
    public static final String m0 = "model";
    public static final String mm = "network_type";
    public static final String mn = "mnc";
    public static final String mo = "screen";
    public static final String n = "os_vc";
    public static final String n0 = "mcc";
    public static final String nm = "timezone";
    public static final String nn = "sdk_ver";
    public static final String no = "language";
    public static final String o = "platform";
    public static final String o0 = "package_name";
    public static final String o00 = "gp_ver";
    public static final String o0m = "ua";
    public static final String o0n = "orient";
    public static final String o0o = "nw_ver";
    public static final String om = "app_vc";
    public static final String om0 = "sub_channel";
    public static final String omm = "ps_id";
    public static final String omn = "it_src";
    public static final String omo = "upid";
    public static final String on = "brand";
    public static final String oo = "app_vn";
    public static final String oo0 = "system";
    public static final String oom = "gaid";
    public static final String oon = "channel";
    public static final String ooo = "android_id";

    private static JSONObject m() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Context contextOn = com.thinkup.core.common.n.o0n.m().on();
        try {
            jSONObject.put("platform", 1);
            jSONObject.put("os_vn", no.oo());
            jSONObject.put("os_vc", no.o0());
            jSONObject.put("package_name", no.no(contextOn));
            jSONObject.put("app_vn", no.mo(contextOn));
            jSONObject.put("app_vc", no.m0(contextOn));
            jSONObject.put("brand", no.m());
            jSONObject.put("model", no.o());
            jSONObject.put("screen", no.n0(contextOn));
            jSONObject.put("network_type", String.valueOf(no.nn(contextOn)));
            jSONObject.put("mnc", no.n(contextOn));
            jSONObject.put("mcc", no.m(contextOn));
            jSONObject.put("language", no.oo(contextOn));
            jSONObject.put("timezone", no.n());
            jSONObject.put("sdk_ver", o00.o());
            jSONObject.put("gp_ver", no.o00(contextOn));
            jSONObject.put("ua", no.m0());
            jSONObject.put("orient", no.om(contextOn));
            jSONObject.put("system", 1);
            if (!TextUtils.isEmpty(com.thinkup.core.common.n.o0n.m().nm())) {
                jSONObject.put("channel", com.thinkup.core.common.n.o0n.m().nm());
            }
            if (!TextUtils.isEmpty(com.thinkup.core.common.n.o0n.m().nn())) {
                jSONObject.put("sub_channel", com.thinkup.core.common.n.o0n.m().nn());
            }
            jSONObject.put("upid", com.thinkup.core.common.n.o0n.m().on0());
            jSONObject.put("ps_id", com.thinkup.core.common.n.o0n.m().o0m());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static JSONObject n() throws JSONException {
        String strMn0;
        Context contextOn = com.thinkup.core.common.n.o0n.m().on();
        JSONObject jSONObject = new JSONObject();
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(contextOn).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mVarM != null) {
            try {
                strMn0 = mVarM.mn0();
            } catch (Exception unused) {
            }
        } else {
            strMn0 = "";
        }
        boolean z = true;
        if (!TextUtils.isEmpty(strMn0)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strMn0);
                if (!jSONObject2.isNull("a")) {
                    if (jSONObject2.optInt("a") != 1) {
                        z = false;
                    }
                }
            } catch (Exception unused2) {
            }
        }
        jSONObject.put("android_id", z ? no.o0(contextOn) : "");
        jSONObject.put("gaid", no.om());
        com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
        if (o0mVarN != null) {
            o0mVarN.fillRequestData(jSONObject, mVarM);
        }
        if (TUSDK.isCnSDK()) {
            jSONObject.put("is_cn_sdk", "1");
        } else {
            jSONObject.put("is_cn_sdk", "0");
        }
        String strNm = no.nm(contextOn);
        jSONObject.put("it_src", TextUtils.isEmpty(strNm) ? "" : strNm);
        return jSONObject;
    }

    public static JSONObject o() throws JSONException {
        JSONObject jSONObjectM = m();
        JSONObject jSONObjectN = n();
        try {
            jSONObjectM.put("app_id", com.thinkup.core.common.n.o0n.m().o00());
            Iterator<String> itKeys = jSONObjectN.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectM.put(next, jSONObjectN.opt(next));
            }
        } catch (JSONException unused) {
        }
        return jSONObjectM;
    }
}
