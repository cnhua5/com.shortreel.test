package com.thinkup.expressad.splash.js;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.omo;
import com.thinkup.expressad.atsignalcommon.bridge.CommonJSBridgeImpUtils;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o.om;
import com.thinkup.expressad.om.m;
import com.thinkup.expressad.om.n;
import com.thinkup.expressad.splash.o0.o;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class SplashJSBridgeImpl implements ISplashBridge {
    private WeakReference<Context> m;
    private o mm;
    private SplashExpandDialog mn;
    private int mo;
    private List<o0> n;
    private String o0;
    private int om;
    private int on;
    private String oo;
    private String o = "SplashJSBridgeImpl";
    private int m0 = 5;

    public SplashJSBridgeImpl(Context context, String str, String str2) {
        this.oo = str;
        this.o0 = str2;
        this.m = new WeakReference<>(context);
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void cai(Object obj, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            CommonJSBridgeImpUtils.callbackExcep(obj, "params is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            try {
                String strOptString = new JSONObject(str).optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
                if (TextUtils.isEmpty(strOptString)) {
                    CommonJSBridgeImpUtils.callbackExcep(obj, "packageName is empty");
                }
                int i = oom.o(o0n.m().on(), strOptString) ? 1 : 2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", CommonJSBridgeImpUtils.m);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i);
                    jSONObject.put("data", jSONObject2);
                    m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    CommonJSBridgeImpUtils.callbackExcep(obj, e.getMessage());
                    e.getMessage();
                }
            } catch (JSONException e2) {
                CommonJSBridgeImpUtils.callbackExcep(obj, "exception: " + e2.getLocalizedMessage());
            }
        } catch (Throwable th) {
            CommonJSBridgeImpUtils.callbackExcep(obj, "exception: " + th.getLocalizedMessage());
        }
    }

    @Override // com.thinkup.core.express.m.m
    public void close() {
        try {
            o oVar = this.mm;
            if (oVar != null) {
                oVar.n();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.core.express.m.m
    public void expand(String str, boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putBoolean("shouldUseCustomClose", z);
            WeakReference<Context> weakReference = this.m;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            SplashExpandDialog splashExpandDialog = this.mn;
            if (splashExpandDialog == null || !splashExpandDialog.isShowing()) {
                SplashExpandDialog splashExpandDialog2 = new SplashExpandDialog(this.m.get(), bundle, this.mm);
                this.mn = splashExpandDialog2;
                splashExpandDialog2.setCampaignList(this.o0, this.n);
                this.mn.show();
                o oVar = this.mm;
                if (oVar != null) {
                    oVar.o(true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.mraid.IMraidJSBridge
    public o0 getMraidCampaign() {
        List<o0> list = this.n;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.n.get(0);
    }

    public o getSplashBridgeListener() {
        return this.mm;
    }

    public List<o0> getmCampaignList() {
        return this.n;
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void gial(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", CommonJSBridgeImpUtils.m);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("packageNameList", new JSONArray());
            jSONObject.put("data", jSONObject2);
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            CommonJSBridgeImpUtils.callbackExcep(obj, e.getMessage());
            e.getMessage();
        } catch (Throwable th) {
            CommonJSBridgeImpUtils.callbackExcep(obj, th.getMessage());
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void handlerH5Exception(Object obj, String str) {
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void init(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            com.thinkup.expressad.splash.o.o oVar = new com.thinkup.expressad.splash.o.o(o0n.m().on());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.om);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put("device", oVar.o());
            jSONObject.put("campaignList", o0.m(this.n));
            m.o();
            n nVarN = m.n(com.thinkup.expressad.foundation.m.m.n().om(), this.o0);
            if (nVarN == null) {
                nVarN = n.n(this.o0);
            }
            if (!TextUtils.isEmpty(this.oo)) {
                nVarN.oo(this.oo);
            }
            nVarN.o(this.o0);
            nVarN.m(this.m0);
            nVarN.o(this.on);
            jSONObject.put("unitSetting", nVarN.o0n());
            m.o();
            String strO = m.o(com.thinkup.expressad.foundation.m.m.n().om());
            if (!TextUtils.isEmpty(strO)) {
                jSONObject.put("appSetting", new JSONObject(strO));
            }
            jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.SDK_INFO, com.thinkup.expressad.atsignalcommon.o.o.o);
            jSONObject.toString();
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void install(Object obj, String str) {
        try {
            List<o0> list = this.n;
            if (list == null) {
                return;
            }
            o0 o0Var = (list == null || list.size() <= 0) ? null : this.n.get(0);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObjectO = o0.o(o0Var);
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectO.put(next, jSONObject.getString(next));
                }
                o0 o0VarM = o0.m(jSONObjectO);
                String strOptString = jSONObjectO.optString("unitId");
                if (!TextUtils.isEmpty(strOptString)) {
                    o0VarM.n0(strOptString);
                }
                o0Var = o0VarM;
            } catch (JSONException e) {
                e.printStackTrace();
            }
            o oVar = this.mm;
            if (oVar != null) {
                oVar.o(o0Var);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void onJSBridgeConnect(Object obj, String str) {
        try {
            if (obj instanceof com.thinkup.expressad.atsignalcommon.windvane.m) {
                m0.o();
                com.thinkup.core.express.o0.o.o(((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.core.express.m.m
    public void open(String str) {
        o oVar = this.mm;
        if (oVar != null) {
            oVar.m(str);
        }
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void openURL(Object obj, String str) throws JSONException {
        WindVaneWebView windVaneWebView;
        if (TextUtils.isEmpty(str)) {
            CommonJSBridgeImpUtils.callbackExcep(obj, "params is null");
            return;
        }
        Context contextOn = o0n.m().on();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (contextOn == null) {
            try {
                if ((obj instanceof com.thinkup.expressad.atsignalcommon.windvane.m) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                    contextOn = windVaneWebView.getContext();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        if (contextOn == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            int iOptInt = jSONObject.optInt("type");
            if (iOptInt == 1) {
                omo.o(strOptString);
            } else if (iOptInt == 2) {
                omo.o(contextOn, strOptString);
            }
        } catch (JSONException e2) {
            e2.getMessage();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void pauseCountDown(Object obj, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 0);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Call pause count down success.");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(com.thinkup.expressad.om.o.m.non0, this.mo);
            jSONObject.put("data", jSONObject2);
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.getMessage();
        }
        o oVar = this.mm;
        if (oVar != null) {
            oVar.o(1, -1);
        }
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void readyStatus(Object obj, String str) {
    }

    public void release() {
        if (this.mm != null) {
            this.mm = null;
        }
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void reportData(Object obj, String str) {
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void reportUrls(Object obj, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            CommonJSBridgeImpUtils.callbackExcep(obj, "params is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                int iOptInt = jSONObject.optInt("type");
                String strOptString = jSONObject.optString("url");
                StringBuilder sb = new StringBuilder();
                sb.append(nm.mn());
                String strO = oom.o(strOptString, "&tun=", sb.toString());
                int iOptInt2 = jSONObject.optInt("report");
                boolean z = true;
                if (iOptInt2 == 0) {
                    Context contextOn = o0n.m().on();
                    if (iOptInt == 0) {
                        z = false;
                    }
                    com.thinkup.expressad.m.o.o(contextOn, (o0) null, "", strO, z);
                } else {
                    com.thinkup.expressad.m.o.o(o0n.m().on(), null, "", strO, false, iOptInt != 0, iOptInt2);
                }
            }
            m0.o().o(obj, SplashJsUtils.codeToJsonString(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void resetCountdown(Object obj, String str) throws JSONException {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int i = new JSONObject(str).getInt(com.thinkup.expressad.om.o.m.non0);
            o oVar = this.mm;
            if (oVar != null) {
                oVar.m(i);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void resumeCountDown(java.lang.Object r3, java.lang.String r4) {
        /*
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 != 0) goto L26
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L22
            r0.<init>(r4)     // Catch: java.lang.Exception -> L22
            java.lang.String r4 = "countdown"
            int r4 = r0.optInt(r4)     // Catch: java.lang.Exception -> L22
            com.thinkup.expressad.atsignalcommon.windvane.m0 r0 = com.thinkup.expressad.atsignalcommon.windvane.m0.o()     // Catch: java.lang.Exception -> L1f
            java.lang.String r1 = com.thinkup.expressad.splash.js.SplashJsUtils.codeToJsonString(r1)     // Catch: java.lang.Exception -> L1f
            r0.o(r3, r1)     // Catch: java.lang.Exception -> L1f
            r1 = r4
            goto L26
        L1f:
            r3 = move-exception
            r1 = r4
            goto L23
        L22:
            r3 = move-exception
        L23:
            r3.getMessage()
        L26:
            com.thinkup.expressad.splash.o0.o r3 = r2.mm
            if (r3 == 0) goto L2e
            r4 = 2
            r3.o(r4, r1)
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.splash.js.SplashJSBridgeImpl.resumeCountDown(java.lang.Object, java.lang.String):void");
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void sendImpressions(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = jSONArray.getString(i);
                for (o0 o0Var : this.n) {
                    if (o0Var.on00().equals(string)) {
                        om.o(this.o0, o0Var, om.om);
                        arrayList.add(string);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void setAllowSkip(int i) {
        this.on = i;
    }

    public void setCampaignList(List<o0> list) {
        this.n = list;
    }

    public void setCountdownS(int i) {
        this.m0 = i;
    }

    public void setDevCloseBtnStatus(int i) {
        this.om = i;
    }

    public void setSplashBridgeListener(o oVar) {
        if (oVar != null) {
            this.mm = oVar;
        }
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("state");
            o oVar = this.mm;
            if (oVar != null) {
                oVar.o(iOptInt);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.splash.js.ISplashBridge
    public void triggerCloseBtn(Object obj, String str) {
        o oVar = this.mm;
        if (oVar != null) {
            oVar.o();
        }
    }

    @Override // com.thinkup.core.express.m.m
    public void unload() {
        close();
    }

    public void updateContext(Context context) {
        this.m = new WeakReference<>(context);
    }

    public void updateCountDown(int i) {
        this.mo = i;
    }

    @Override // com.thinkup.core.express.m.m
    public void useCustomClose(boolean z) {
        int i = z ? 2 : 1;
        try {
            o oVar = this.mm;
            if (oVar != null) {
                oVar.o(i);
            }
        } catch (Throwable unused) {
        }
    }
}
