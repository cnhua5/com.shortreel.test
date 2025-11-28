package com.thinkup.expressad.video.signal.o;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.kuaishou.weapon.p0.am;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.om0;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.oo0;
import com.thinkup.expressad.video.signal.n;
import com.thinkup.expressad.video.signal.o.n;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class mm extends n {
    private static final String omm = "camp_position";
    private static final String ooo = "mm";
    private String om0;
    private com.thinkup.expressad.foundation.o0.o0 omn;
    private Context omo;
    private List<com.thinkup.expressad.foundation.o0.o0> on0;
    private int ono;
    private Activity oom;
    private String oon;
    private String onm = "";
    private String onn = "";
    private boolean m00 = false;
    private boolean m0o = false;
    private boolean m0m = true;

    public mm(Activity activity, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.oom = activity;
        this.omn = o0Var;
    }

    private void n(boolean z) {
        this.m0m = z;
    }

    private boolean o0n() {
        return this.m0m;
    }

    private JSONObject om0() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(this.nn)) {
                return jSONObject;
            }
            jSONObject.put("unit_id", this.nn);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    private JSONObject omm() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            com.thinkup.expressad.videocommon.oo.o0 o0Var = this.o00;
            if (o0Var == null) {
                return jSONObject;
            }
            jSONObject.put("unitSetting", o0Var.mn0());
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    private static JSONObject omn() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device", new com.thinkup.expressad.foundation.m0.n(o0n.m().on()).o());
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    private static JSONObject omo() {
        JSONObject jSONObject = new JSONObject();
        try {
            String strOm = com.thinkup.expressad.foundation.m.m.n().om();
            com.thinkup.expressad.om.m.o();
            String strO = com.thinkup.expressad.om.m.o(strOm);
            if (!TextUtils.isEmpty(strO)) {
                jSONObject.put("appSetting", new JSONObject(strO));
                return jSONObject;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private JSONObject on0() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("playVideoMute", this.oo0);
            jSONObject2.put("instanceId", this.onm);
            jSONObject.put("sdkSetting", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    private static JSONObject onm() {
        JSONObject jSONObject = new JSONObject();
        com.thinkup.expressad.videocommon.oo.o oVarM = com.thinkup.expressad.videocommon.oo.n.o().m();
        return oVarM != null ? oVarM.mm() : jSONObject;
    }

    private static boolean onn() {
        return false;
    }

    private JSONObject ono() {
        JSONObject jSONObject = new JSONObject();
        com.thinkup.expressad.videocommon.oo.o0 o0Var = this.o00;
        return o0Var != null ? o0Var.mn0() : jSONObject;
    }

    private void oo(String str) {
        List<com.thinkup.expressad.foundation.o0.o0> list;
        if (this.omn == null || (list = this.on0) == null || list.size() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(omm)) {
                this.omn = this.on0.get(jSONObject.getInt(omm));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private String oo0() {
        JSONObject jSONObject = new JSONObject();
        com.thinkup.expressad.foundation.m0.n nVar = new com.thinkup.expressad.foundation.m0.n(o0n.m().on());
        try {
            jSONObject.put("unit_id", this.nn);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("instanceId", this.onm);
            jSONObject2.put("rootViewInstanceId", this.onn);
            jSONObject2.put("isRootTemplateWebView", this.m00);
            jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.SDK_INFO, com.thinkup.expressad.out.nn.o + ",3.0.1");
            jSONObject2.put("playVideoMute", this.oo0);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put("device", nVar.o());
            JSONArray jSONArray = new JSONArray();
            List<com.thinkup.expressad.foundation.o0.o0> list = this.on0;
            if (list == null || list.size() <= 0) {
                jSONArray.put(com.thinkup.expressad.foundation.o0.o0.o(this.omn));
            } else {
                for (com.thinkup.expressad.foundation.o0.o0 o0Var : this.on0) {
                    jSONArray.put(com.thinkup.expressad.foundation.o0.o0.o(o0Var, o0Var.o0mm(), n(o0Var)));
                }
            }
            jSONObject.put("campaignList", jSONArray);
            jSONObject.put("unitSetting", ono());
            String strOm = com.thinkup.expressad.foundation.m.m.n().om();
            com.thinkup.expressad.om.m.o();
            String strO = com.thinkup.expressad.om.m.o(strOm);
            if (!TextUtils.isEmpty(strO)) {
                JSONObject jSONObject3 = new JSONObject(strO);
                o(jSONObject3);
                com.thinkup.expressad.om.m.o();
                String strM = com.thinkup.expressad.om.m.m(this.nn);
                if (!TextUtils.isEmpty(strM)) {
                    jSONObject3.put("ivreward", new JSONObject(strM));
                }
                jSONObject.put("appSetting", jSONObject3);
            }
            jSONObject.put("rewardSetting", onm());
            if (!TextUtils.isEmpty(this.nn)) {
                jSONObject.put("unit_id", this.nn);
            }
            jSONObject.put("rw_plus", this.m0o ? "1" : "0");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    private JSONObject oom() {
        JSONObject jSONObject = new JSONObject();
        com.thinkup.expressad.foundation.m0.n nVar = new com.thinkup.expressad.foundation.m0.n(o0n.m().on());
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("playVideoMute", this.oo0);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put("device", nVar.o());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(com.thinkup.expressad.foundation.o0.o0.o(this.omn));
            jSONObject.put("campaignList", jSONArray);
            jSONObject.put("unitSetting", ono());
            String strOm = com.thinkup.expressad.foundation.m.m.n().om();
            com.thinkup.expressad.om.m.o();
            String strO = com.thinkup.expressad.om.m.o(strOm);
            if (!TextUtils.isEmpty(strO)) {
                JSONObject jSONObject3 = new JSONObject(strO);
                o(jSONObject3);
                com.thinkup.expressad.om.m.o();
                String strM = com.thinkup.expressad.om.m.m(this.nn);
                if (!TextUtils.isEmpty(strM)) {
                    jSONObject3.put("ivreward", strM);
                }
                jSONObject.put("appSetting", jSONObject3.toString());
            }
            jSONObject.put("rewardSetting", onm());
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return jSONObject;
        }
    }

    private static JSONObject oon() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.SDK_INFO, com.thinkup.expressad.out.nn.o + ",3.0.1");
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    private com.thinkup.expressad.m.o ooo() {
        if (this.o0m == null) {
            this.o0m = new com.thinkup.expressad.m.o(o0n.m().on(), this.nn);
        }
        return this.o0m;
    }

    @Override // com.thinkup.expressad.video.signal.o.n, com.thinkup.expressad.video.signal.o0
    public void click(int i, String str) {
        String queryParameter;
        com.thinkup.expressad.oo.o.n nVarO;
        List<com.thinkup.expressad.foundation.o0.o0> list;
        int iO00;
        List<com.thinkup.expressad.foundation.o0.o0> list2;
        super.click(i, str);
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.omn;
        if (o0Var != null && o0Var.mn() == 5 && this.omn != null && (list2 = this.on0) != null && list2.size() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(omm)) {
                    this.omn = this.on0.get(jSONObject.getInt(omm));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        boolean z = true;
        try {
            if (i != 1) {
                if (i != 3) {
                    return;
                }
                com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.omn;
                if (o0Var2 == null || o0Var2.om() <= -2) {
                    com.thinkup.expressad.videocommon.oo.o0 o0Var3 = this.o00;
                    iO00 = o0Var3 != null ? o0Var3.o00() : 1;
                } else {
                    iO00 = this.omn.om();
                }
                if (iO00 == -1) {
                    o(new n.m(this, this.o0n));
                }
                click(1, str);
                return;
            }
            if (this.omn == null && (list = this.on0) != null && list.size() > 0) {
                this.omn = this.on0.get(0);
            }
            com.thinkup.expressad.foundation.o0.o0 o0Var4 = this.omn;
            if (o0Var4 == null) {
                return;
            }
            com.thinkup.expressad.foundation.o0.o0 o0VarO = o(str, o0Var4);
            if (o0VarO != null && (nVarO = com.thinkup.expressad.oo.o.o.o().o(o0VarO)) != null) {
                nVarO.o(true);
                com.thinkup.expressad.oo.o.o.o().o(nVarO, o0VarO);
            }
            try {
                queryParameter = Uri.parse(o0VarO.nnm()).getQueryParameter(com.thinkup.expressad.foundation.on.o.mmom);
            } catch (Throwable unused) {
            }
            int i2 = !TextUtils.isEmpty(queryParameter) ? Integer.parseInt(queryParameter) : 0;
            n.o oVar = this.o0n;
            if (i2 != 2) {
                z = false;
            }
            oVar.o(o0VarO, z);
            ooo().o(this.o0n);
            ooo();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.n, com.thinkup.expressad.video.signal.o0
    public void handlerH5Exception(int i, String str) {
        super.handlerH5Exception(i, str);
        try {
            this.o0n.o(i, str);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void m(boolean z) {
        this.m0o = z;
    }

    @Override // com.thinkup.expressad.video.signal.o.n, com.thinkup.expressad.video.signal.n
    public final String m0(int i) {
        switch (i) {
            case 1:
                return oon().toString();
            case 2:
                return om0().toString();
            case 3:
                return omo().toString();
            case 4:
                return omm().toString();
            case 5:
                return omn().toString();
            case 6:
                return on0().toString();
            default:
                return oom().toString();
        }
    }

    public final void mm(int i) {
        this.ono = i;
    }

    @Override // com.thinkup.expressad.video.signal.o.n, com.thinkup.expressad.video.signal.n
    public final String mo() {
        this.o0n.o();
        this.om = true;
        if (TextUtils.isEmpty(this.oon)) {
            this.oon = oo0();
        } else {
            String str = this.oon;
            StringBuilder sb = new StringBuilder();
            sb.append(com.thinkup.expressad.foundation.m0.nm.mn());
            this.oon = oom.m(str, am.a, sb.toString());
        }
        return this.oon;
    }

    @Override // com.thinkup.expressad.video.signal.o.n, com.thinkup.expressad.video.signal.n
    public final void n0() {
        super.n0();
        n.o oVar = this.o0n;
        if (oVar != null) {
            oVar.o0();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.n, com.thinkup.expressad.video.signal.n
    public final String nn() {
        return this.om0;
    }

    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.omn = o0Var;
    }

    public final void o0(String str) {
        this.onn = str;
    }

    public final void o00() {
        this.m00 = true;
    }

    public final int o0m() {
        return this.ono;
    }

    public final void o0o() {
        this.oon = "";
    }

    private void m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        String queryParameter;
        try {
            queryParameter = Uri.parse(o0Var.nnm()).getQueryParameter(com.thinkup.expressad.foundation.on.o.mmom);
        } catch (Throwable unused) {
        }
        this.o0n.o(o0Var, (!TextUtils.isEmpty(queryParameter) ? Integer.parseInt(queryParameter) : 0) == 2);
        ooo().o(this.o0n);
        ooo();
    }

    @Override // com.thinkup.expressad.video.signal.o.n, com.thinkup.expressad.video.signal.n
    public final void mm() {
        super.mm();
        try {
            Activity activity = this.oom;
            if (activity != null) {
                activity.finish();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void n(String str) {
        this.onm = str;
    }

    public final void o(List<com.thinkup.expressad.foundation.o0.o0> list) {
        this.on0 = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean n(com.thinkup.expressad.foundation.o0.o0 r7) {
        /*
            com.thinkup.expressad.foundation.m.m r0 = com.thinkup.expressad.foundation.m.m.n()     // Catch: java.lang.Exception -> L37
            java.lang.String r0 = r0.om()     // Catch: java.lang.Exception -> L37
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L37
            r1 = 0
            if (r0 != 0) goto L21
            com.thinkup.expressad.om.m.o()     // Catch: java.lang.Exception -> L37
            com.thinkup.expressad.om.o r0 = com.thinkup.expressad.om.m.m()     // Catch: java.lang.Exception -> L37
            if (r0 == 0) goto L21
            long r3 = r0.n0()     // Catch: java.lang.Exception -> L37
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            goto L22
        L21:
            r3 = r1
        L22:
            com.thinkup.expressad.videocommon.oo.n r0 = com.thinkup.expressad.videocommon.oo.n.o()     // Catch: java.lang.Exception -> L37
            com.thinkup.expressad.videocommon.oo.o r0 = r0.m()     // Catch: java.lang.Exception -> L37
            if (r0 == 0) goto L30
            long r1 = r0.n()     // Catch: java.lang.Exception -> L37
        L30:
            if (r7 == 0) goto L37
            boolean r7 = r7.o(r1, r3)     // Catch: java.lang.Exception -> L37
            return r7
        L37:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.signal.o.mm.n(com.thinkup.expressad.foundation.o0.o0):boolean");
    }

    private void o(JSONObject jSONObject) throws JSONException {
        try {
            Context contextOo = com.thinkup.expressad.foundation.m.m.n().oo();
            String string = om0.m(contextOo, "TU_ConfirmTitle" + this.nn, "").toString();
            String string2 = om0.m(contextOo, "TU_ConfirmContent" + this.nn, "").toString();
            String string3 = om0.m(contextOo, "TU_CancelText" + this.nn, "").toString();
            String string4 = om0.m(contextOo, "TU_ConfirmText" + this.nn, "").toString();
            if (!TextUtils.isEmpty(string)) {
                jSONObject.put(com.thinkup.expressad.om.o.m.mn0o, string);
            }
            if (!TextUtils.isEmpty(string2)) {
                jSONObject.put(com.thinkup.expressad.om.o.m.mn0m, string2);
            }
            if (!TextUtils.isEmpty(string3)) {
                jSONObject.put(com.thinkup.expressad.om.o.m.mn0n, string3);
            }
            if (!TextUtils.isEmpty(string4)) {
                jSONObject.put(com.thinkup.expressad.om.o.m.mnoo, string4);
            }
            if (TextUtils.isEmpty(string4)) {
                return;
            }
            jSONObject.put(com.thinkup.expressad.om.o.m.mno0, string4);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public mm(Activity activity, com.thinkup.expressad.foundation.o0.o0 o0Var, List<com.thinkup.expressad.foundation.o0.o0> list) {
        this.oom = activity;
        this.omn = o0Var;
        this.on0 = list;
    }

    @Override // com.thinkup.expressad.video.signal.o.n, com.thinkup.expressad.video.signal.n
    public final void m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.om0 = str;
    }

    private com.thinkup.expressad.foundation.o0.o0 o(String str, com.thinkup.expressad.foundation.o0.o0 o0Var) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return o0Var;
        }
        if (TextUtils.isEmpty(str) && o0Var == null) {
            return null;
        }
        if (!str.contains("notice")) {
            try {
                JSONObject jSONObjectO = com.thinkup.expressad.foundation.o0.o0.o(o0Var);
                com.thinkup.expressad.foundation.o0.o0 o0VarM = com.thinkup.expressad.foundation.o0.o0.m(jSONObjectO);
                if (o0VarM == null) {
                    o0VarM = o0Var;
                }
                if (!TextUtils.isEmpty(str)) {
                    o(jSONObjectO, o0VarM);
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(com.thinkup.expressad.foundation.on.o.mmoo);
                    if (jSONObjectOptJSONObject != null) {
                        String.valueOf(oom.m(this.oom, Integer.valueOf(jSONObjectOptJSONObject.getString(com.thinkup.expressad.foundation.on.o.mm0n)).intValue()));
                        String.valueOf(oom.m(this.oom, Integer.valueOf(jSONObjectOptJSONObject.getString(com.thinkup.expressad.foundation.on.o.mmo0)).intValue()));
                    }
                    o0VarM.o00(o0VarM.nmm());
                    String strNnm = o0VarM.nnm();
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        StringBuilder sb = new StringBuilder();
                        while (itKeys.hasNext()) {
                            sb.append("&");
                            String next = itKeys.next();
                            String strOptString = jSONObjectOptJSONObject.optString(next);
                            if (com.thinkup.expressad.foundation.on.o.mm0n.equals(next) || com.thinkup.expressad.foundation.on.o.mmo0.equals(next)) {
                                strOptString = String.valueOf(oom.m(this.oom, Integer.valueOf(strOptString).intValue()));
                            }
                            sb.append(next);
                            sb.append("=");
                            sb.append(strOptString);
                        }
                        o0VarM.o0m(strNnm + ((Object) sb));
                    }
                }
                return o0VarM;
            } catch (JSONException e) {
                e.printStackTrace();
                return o0Var;
            } catch (Throwable th) {
                th.printStackTrace();
                return o0Var;
            }
        }
        try {
            JSONObject jSONObjectO2 = com.thinkup.expressad.foundation.o0.o0.o(o0Var);
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.opt(com.thinkup.expressad.foundation.o0.mm.n00o) == null) {
                jSONObject.put(com.thinkup.expressad.foundation.o0.mm.n00o, "");
            }
            try {
                if (!jSONObject.has("deep_link")) {
                    jSONObjectO2.put("deep_link", "");
                }
            } catch (Exception unused) {
            }
            Iterator<String> itKeys2 = jSONObject.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                jSONObjectO2.put(next2, jSONObject.getString(next2));
            }
            com.thinkup.expressad.foundation.o0.o0 o0VarM2 = com.thinkup.expressad.foundation.o0.o0.m(jSONObjectO2);
            o(jSONObjectO2, o0VarM2);
            return o0VarM2;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return o0Var;
        }
    }

    private static void o(JSONObject jSONObject, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        try {
            String strOptString = jSONObject.optString("unitId");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            o0Var.n0(strOptString);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.n, com.thinkup.expressad.video.signal.n
    public final void o(int i, String str) {
        super.o(i, str);
        if (i != 2) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("event", "event");
            String strOptString2 = jSONObject.optString("template", PerfUtils.NATIVE_SECURITY_SESSION_ID);
            String strOptString3 = jSONObject.optString("layout", PerfUtils.NATIVE_SECURITY_SESSION_ID);
            String strOptString4 = jSONObject.optString("unit_id", this.nn);
            this.oom.getApplication();
            int iM = com.thinkup.expressad.foundation.m0.nm.m();
            new oo0(oo0.mm, strOptString, strOptString2, strOptString3, strOptString4, this.omn.on00(), iM, com.thinkup.expressad.foundation.m0.nm.o(this.oom.getApplication(), iM));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.n, com.thinkup.expressad.video.signal.n
    public final void o(Activity activity) {
        this.oom = activity;
    }

    @Override // com.thinkup.expressad.video.signal.o.n, com.thinkup.expressad.video.signal.n
    public final void o(Context context) {
        this.omo = context;
    }
}
