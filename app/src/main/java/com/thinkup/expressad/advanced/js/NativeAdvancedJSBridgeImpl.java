package com.thinkup.expressad.advanced.js;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.advanced.o.m;
import com.thinkup.expressad.advanced.o0.o;
import com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp;
import com.thinkup.expressad.atsignalcommon.bridge.CommonJSBridgeImpUtils;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o.om;
import com.thinkup.expressad.om.n;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class NativeAdvancedJSBridgeImpl extends CommonBannerJSBridgeImp {
    private int m0;
    private o mm;
    private NativeAdvancedExpandDialog mn;
    private WeakReference<Context> n;
    private List<o0> o0;
    private String om;
    private int on;
    private String oo;
    private String m = "NativeAdvancedJSBridgeImpl";
    private int mo = 5;

    public NativeAdvancedJSBridgeImpl(Context context, String str, String str2) {
        this.om = str;
        this.oo = str2;
        this.n = new WeakReference<>(context);
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void click(Object obj, String str) {
        try {
            List<o0> list = this.o0;
            o0 o0Var = (list == null || list.size() <= 0) ? null : this.o0.get(0);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObjectO = o0.o(o0Var);
                JSONObject jSONObject = new JSONObject(str).getJSONObject("pt");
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

    @Override // com.thinkup.core.express.m.m
    public void close() {
        try {
            o oVar = this.mm;
            if (oVar != null) {
                oVar.oo();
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
            WeakReference<Context> weakReference = this.n;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            NativeAdvancedExpandDialog nativeAdvancedExpandDialog = this.mn;
            if (nativeAdvancedExpandDialog == null || !nativeAdvancedExpandDialog.isShowing()) {
                NativeAdvancedExpandDialog nativeAdvancedExpandDialog2 = new NativeAdvancedExpandDialog(this.n.get(), bundle, this.mm);
                this.mn = nativeAdvancedExpandDialog2;
                nativeAdvancedExpandDialog2.setCampaignList(this.oo, this.o0);
                this.mn.show();
                o oVar = this.mm;
                if (oVar != null) {
                    oVar.o(true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void getFileInfo(Object obj, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            CommonJSBridgeImpUtils.callbackExcep(obj, "params is empty");
            return;
        }
        try {
            NativeAdvancedJsUtils.getFileInfo(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.mraid.IMraidJSBridge
    public o0 getMraidCampaign() {
        List<o0> list = this.o0;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.o0.get(0);
    }

    public List<o0> getmCampaignList() {
        return this.o0;
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void init(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            m mVar = new m(o0n.m().on());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.on);
            jSONObject2.put("customURLScheme", 1);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put("device", mVar.o());
            jSONObject.put("campaignList", o0.m(this.o0));
            com.thinkup.expressad.om.m.o();
            n nVarO0 = com.thinkup.expressad.om.m.o0(com.thinkup.expressad.foundation.m.m.n().om(), this.oo);
            if (nVarO0 == null) {
                nVarO0 = n.omo();
            }
            if (!TextUtils.isEmpty(this.om)) {
                nVarO0.oo(this.om);
            }
            nVarO0.o(this.oo);
            nVarO0.m(this.mo);
            nVarO0.o(this.m0);
            jSONObject.put("unitSetting", nVarO0.o0n());
            jSONObject.put("appSetting", new JSONObject());
            jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.SDK_INFO, com.thinkup.expressad.atsignalcommon.o.o.o);
            jSONObject.toString();
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void install(Object obj, String str) {
        try {
            List<o0> list = this.o0;
            o0 o0Var = (list == null || list.size() <= 0) ? null : this.o0.get(0);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObjectO = o0.o(o0Var);
                JSONObject jSONObject = new JSONObject(str).getJSONObject("pt");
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

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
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
            oVar.o(str);
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void readyStatus(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        try {
            if (!(obj instanceof com.thinkup.expressad.atsignalcommon.windvane.m) || (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) == null) {
                return;
            }
            try {
                windVaneWebView.getWebViewListener().readyState(windVaneWebView, new JSONObject(str).getInt("isReady"));
            } catch (Exception unused) {
                windVaneWebView.getWebViewListener().readyState(windVaneWebView, 2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void release() {
        if (this.mm != null) {
            this.mm = null;
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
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
                    List<o0> list = this.o0;
                    o0 o0Var = list != null ? list.get(0) : null;
                    if (iOptInt == 0) {
                        z = false;
                    }
                    com.thinkup.expressad.m.o.o(contextOn, o0Var, "", strO, z);
                } else {
                    Context contextOn2 = o0n.m().on();
                    List<o0> list2 = this.o0;
                    com.thinkup.expressad.m.o.o(contextOn2, list2 != null ? list2.get(0) : null, "", strO, false, iOptInt != 0, iOptInt2);
                }
            }
            m0.o().o(obj, CommonJSBridgeImpUtils.codeToJsonString(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void resetCountdown(Object obj, String str) throws JSONException {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            new JSONObject(str).getInt(com.thinkup.expressad.om.o.m.non0);
            o oVar = this.mm;
            if (oVar != null) {
                oVar.n();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void sendImpressions(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = jSONArray.getString(i);
                for (o0 o0Var : this.o0) {
                    if (o0Var.on00().equals(string)) {
                        om.o(this.oo, o0Var, om.on);
                        arrayList.add(string);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void setAllowSkip(int i) {
        this.m0 = i;
    }

    public void setCampaignList(List<o0> list) {
        this.o0 = list;
    }

    public void setCountdownS(int i) {
        this.mo = i;
    }

    public void setDevCloseBtnStatus(int i) {
        this.on = i;
    }

    public void setNativeAdvancedBridgeListener(o oVar) {
        if (oVar != null) {
            this.mm = oVar;
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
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

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void triggerCloseBtn(Object obj, String str) throws JSONException {
        if (this.mm != null) {
            NativeAdvancedJsUtils.callbackSuccess(obj);
            this.mm.o();
        }
    }

    @Override // com.thinkup.core.express.m.m
    public void unload() {
        close();
    }

    public void updateContext(Context context) {
        this.n = new WeakReference<>(context);
    }

    @Override // com.thinkup.core.express.m.m
    public void useCustomClose(boolean z) {
        try {
            if (this.m0 == -1) {
                int i = z ? 2 : 1;
                o oVar = this.mm;
                if (oVar != null) {
                    oVar.o(i);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
