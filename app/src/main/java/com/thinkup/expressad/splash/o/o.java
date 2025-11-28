package com.thinkup.expressad.splash.o;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.kuaishou.weapon.p0.am;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.o0no;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.core.common.ooo.no;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.o0;
import com.thinkup.expressad.foundation.m0.oom;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o {
    public String m0;
    public String mm;
    public String mn;
    public String mo;
    public String n0;
    public String nm;
    public String nn;
    public String no;
    public String o0;
    public String o00;
    public String o0m;
    public String o0o;
    public String on;
    public String oo;
    public String n = "android";
    public String o = nm.n();
    public String m = nm.o0();
    public String om = no.om();

    public o(Context context) {
        this.oo = no.o0(context);
        int iM = nm.m();
        this.m0 = String.valueOf(iM);
        this.mo = nm.o(context, iM);
        this.mm = no.m0();
        this.mn = com.thinkup.expressad.foundation.m.m.n().on();
        this.n0 = com.thinkup.expressad.foundation.m.m.n().om();
        this.no = String.valueOf(oom.om(context));
        this.nm = String.valueOf(oom.oo(context));
        this.o00 = String.valueOf(oom.n(context));
        if (context.getResources().getConfiguration().orientation == 2) {
            this.nn = "landscape";
        } else {
            this.nn = "portrait";
        }
        o0m o0mVarN = o0n.m().n();
        String strFillCDataParam = o0mVarN != null ? o0mVarN.fillCDataParam("at_device1|||at_device2|||at_device3") : "";
        if (TextUtils.isEmpty(strFillCDataParam)) {
            this.o0 = "";
            this.on = "";
        } else {
            String[] strArrSplit = strFillCDataParam.split("\\|\\|\\|");
            try {
                this.o0 = strArrSplit[0];
            } catch (Throwable unused) {
            }
            try {
                this.on = strArrSplit[2];
            } catch (Throwable unused2) {
            }
        }
        this.o0o = nm.om();
        this.o0m = o0.o();
    }

    public final JSONObject o() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device", this.o);
            jSONObject.put("system_version", this.m);
            jSONObject.put("network_type", this.m0);
            jSONObject.put("network_type_str", this.mo);
            jSONObject.put("device_ua", this.mm);
            o0no o0noVarMn0 = o0n.m().mn0();
            if (o0noVarMn0 != null) {
                jSONObject.put("has_wx", o0noVarMn0.o());
                jSONObject.put("integrated_wx", o0noVarMn0.m());
                StringBuilder sb = new StringBuilder();
                sb.append(o0noVarMn0.n());
                jSONObject.put("opensdk_ver", sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(o0noVarMn0.o0());
                jSONObject.put("wx_api_ver", sb2.toString());
            }
            jSONObject.put("mnc", no.n(o0n.m().on()));
            jSONObject.put("mcc", no.m(o0n.m().on()));
            jSONObject.put("plantform", this.n);
            jSONObject.put(mn.m("ZGV2aWNlX2ltZWk="), this.o0);
            jSONObject.put("android_id", this.oo);
            jSONObject.put("google_ad_id", this.om);
            jSONObject.put("oaid", this.on);
            jSONObject.put("az_aid_info", this.o0m);
            jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPKEY, this.mn);
            jSONObject.put(com.thinkup.expressad.videocommon.oo.m.ooo, this.n0);
            jSONObject.put("screen_width", this.no);
            jSONObject.put("screen_height", this.nm);
            jSONObject.put("orientation", this.nn);
            jSONObject.put(TextureRenderKeys.KEY_IS_SCALE, this.o00);
            if (nm.mn() != 0) {
                jSONObject.put(am.a, nm.mn());
            }
            jSONObject.put("f", this.o0o);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }
}
