package com.thinkup.expressad.advanced.o;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.kuaishou.weapon.p0.am;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.o0no;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.core.common.ooo.no;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.oom;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o {
    protected static final String o = "BaseDeviceInfo";
    public String m0;
    public String mm;
    public String mn;
    public String mo;
    public String n0;
    public String nm;
    public String nn;
    public String no;
    public String o00;
    public String o0m;
    public String o0n;
    public String o0o;
    public String om;
    public String oo;
    public int oo0;
    public int ooo;
    public String o0 = "android";
    public String m = nm.n();
    public String n = nm.o0();
    public String on = no.om();

    public o(Context context) {
        this.om = no.o0(context);
        int iM = nm.m();
        this.mo = String.valueOf(iM);
        this.mm = nm.o(context, iM);
        this.mn = no.m0();
        this.n0 = com.thinkup.expressad.foundation.m.m.n().on();
        this.no = com.thinkup.expressad.foundation.m.m.n().om();
        this.nm = String.valueOf(oom.om(context));
        this.nn = String.valueOf(oom.oo(context));
        this.o0o = String.valueOf(oom.n(context));
        if (context.getResources().getConfiguration().orientation == 2) {
            this.o00 = "landscape";
        } else {
            this.o00 = "portrait";
        }
        o0m o0mVarN = o0n.m().n();
        String strFillCDataParam = o0mVarN != null ? o0mVarN.fillCDataParam("at_device1|||at_device2|||at_device3") : "";
        if (TextUtils.isEmpty(strFillCDataParam)) {
            this.oo = "";
            this.m0 = "";
        } else {
            String[] strArrSplit = strFillCDataParam.split("\\|\\|\\|");
            try {
                this.oo = strArrSplit[0];
            } catch (Throwable unused) {
            }
            try {
                this.m0 = strArrSplit[2];
            } catch (Throwable unused2) {
            }
        }
        this.o0m = nm.om();
        this.o0n = com.thinkup.expressad.foundation.m0.o0.o();
    }

    public final JSONObject o() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device", this.m);
            jSONObject.put("system_version", this.n);
            jSONObject.put("network_type", this.mo);
            jSONObject.put("network_type_str", this.mm);
            jSONObject.put("device_ua", this.mn);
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
            jSONObject.put("plantform", this.o0);
            jSONObject.put(mn.m("ZGV2aWNlX2ltZWk="), this.oo);
            jSONObject.put("android_id", this.om);
            jSONObject.put("google_ad_id", this.on);
            jSONObject.put("oaid", this.m0);
            jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPKEY, this.n0);
            jSONObject.put(com.thinkup.expressad.videocommon.oo.m.ooo, this.no);
            jSONObject.put("screen_width", this.nm);
            jSONObject.put("screen_height", this.nn);
            jSONObject.put("orientation", this.o00);
            jSONObject.put(TextureRenderKeys.KEY_IS_SCALE, this.o0o);
            if (nm.mn() != 0) {
                jSONObject.put(am.a, nm.mn());
            }
            jSONObject.put("f", this.o0m);
            if (!TUSDK.isCnSDK()) {
                jSONObject.put("re_domain", "1");
            }
            return jSONObject;
        } catch (Throwable th) {
            th.getMessage();
            return jSONObject;
        }
    }
}
