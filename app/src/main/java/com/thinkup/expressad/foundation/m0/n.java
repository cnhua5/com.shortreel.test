package com.thinkup.expressad.foundation.m0;

import android.content.Context;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.kuaishou.weapon.p0.am;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.common.on.o0no;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n {
    private static final String omm = "portrait";
    private static final String omn = "landscape";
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
    public String o0n;
    public String o0o;
    public String om0;
    public JSONObject omo;
    public String on;
    public String oo;
    public String oo0;
    public int oom;
    public String oon;
    public String ooo;
    public String n = "android";
    public String o = nm.n();
    public String m = nm.o0();
    public String om = com.thinkup.core.common.ooo.no.om();

    public n(Context context) {
        this.o0 = com.thinkup.core.common.ooo.no.o0(context);
        int iM = nm.m();
        this.on = String.valueOf(iM);
        this.m0 = nm.o(context, iM);
        this.mo = com.thinkup.core.common.ooo.no.m0();
        this.mm = com.thinkup.expressad.foundation.m.m.n().on();
        this.mn = com.thinkup.expressad.foundation.m.m.n().om();
        this.n0 = String.valueOf(oom.om(context));
        this.no = String.valueOf(oom.oo(context));
        this.o0m = String.valueOf(oom.n(context));
        this.o0n = com.thinkup.expressad.foundation.m.m.n().mm().toString();
        this.ooo = com.thinkup.core.common.ooo.no.m();
        this.oom = com.thinkup.core.common.nn.o().n();
        if (context.getResources().getConfiguration().orientation == 2) {
            this.nm = omn;
        } else {
            this.nm = omm;
        }
        com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
        String[] strArrSplit = (o0mVarN != null ? o0mVarN.fillCDataParam("at_device1|||at_device2|||at_device3") : "|||").split("\\|\\|\\|");
        if (strArrSplit != null) {
            this.oo = strArrSplit.length > 0 ? strArrSplit[0] : "";
            this.oon = strArrSplit.length > 1 ? strArrSplit[1] : "";
            this.o0o = strArrSplit.length > 2 ? strArrSplit[2] : "";
        }
        this.nn = com.thinkup.expressad.foundation.on.o.mmnn;
        this.o00 = com.thinkup.expressad.foundation.on.o.mn00;
        this.oo0 = nm.om();
        this.om0 = o0.o();
        this.omo = m();
    }

    private JSONObject m() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(nm.mm());
            jSONObject.put("cid", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(nm.on());
            jSONObject.put("dmt", sb2.toString());
            jSONObject.put("dmf", nm.m0());
            jSONObject.put(com.thinkup.expressad.om.o.m.nmmo, nm.mo());
            jSONObject.put(com.thinkup.core.common.ooo.mn.m("aW1laQ=="), this.oo);
            jSONObject.put(com.thinkup.core.common.ooo.mn.m("bWFj"), this.oon);
            jSONObject.put("oaid", this.o0o);
            jSONObject.put("android_id", this.o0);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public JSONObject o() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device", this.o);
            jSONObject.put("system_version", this.m);
            jSONObject.put("network_type", this.on);
            jSONObject.put("network_type_str", this.m0);
            jSONObject.put("device_ua", this.mo);
            o0no o0noVarMn0 = com.thinkup.core.common.n.o0n.m().mn0();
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
            jSONObject.put("brand", this.ooo);
            jSONObject.put("mnc", com.thinkup.core.common.ooo.no.n(com.thinkup.core.common.n.o0n.m().on()));
            jSONObject.put("mcc", com.thinkup.core.common.ooo.no.m(com.thinkup.core.common.n.o0n.m().on()));
            jSONObject.put("plantform", this.n);
            jSONObject.put(com.thinkup.core.common.ooo.mn.m("ZGV2aWNlX2ltZWk="), this.oo);
            jSONObject.put("android_id", this.o0);
            jSONObject.put("google_ad_id", this.om);
            jSONObject.put("oaid", this.o0o);
            jSONObject.put("az_aid_info", this.om0);
            jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPKEY, this.mm);
            jSONObject.put(com.thinkup.expressad.videocommon.oo.m.ooo, this.mn);
            jSONObject.put("screen_width", this.n0);
            jSONObject.put("screen_height", this.no);
            jSONObject.put("orientation", this.nm);
            jSONObject.put(TextureRenderKeys.KEY_IS_SCALE, this.o0m);
            jSONObject.put("b", this.nn);
            jSONObject.put("c", this.o00);
            jSONObject.put("web_env", this.o0n);
            jSONObject.put("f", this.oo0);
            jSONObject.put("misk_spt", this.oom);
            if (nm.mn() != 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(nm.mn());
                jSONObject.put(am.a, sb3.toString());
            }
            jSONObject.put("dvi", com.thinkup.core.express.o.o.o(this.omo.toString()));
            boolean zM = com.thinkup.core.common.ooo.o00.m();
            jSONObject.put(com.thinkup.expressad.foundation.on.om.m0.m.o0, (com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00()).ono() == 2 && zM) ? "1" : "0");
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }
}
