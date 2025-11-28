package com.thinkup.expressad.mbbanner.o.o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp;
import com.thinkup.expressad.atsignalcommon.bridge.CommonJSBridgeImpUtils;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.m0.ooo;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o.om;
import com.thinkup.expressad.videocommon.m.no;
import com.thinkup.expressad.videocommon.m.on;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n extends CommonBannerJSBridgeImp {
    private static final String m = "BannerJSBridgeImpl";
    private com.thinkup.expressad.mbbanner.o.n.o m0;
    private boolean mm = false;
    private m mo;
    private WeakReference<Context> n;
    private List<o0> o0;
    private String om;
    private int on;
    private String oo;

    public n(Context context, String str, String str2) {
        this.oo = str;
        this.om = str2;
        this.n = new WeakReference<>(context);
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public final void click(Object obj, String str) {
        try {
            List<o0> list = this.o0;
            if (list == null) {
                return;
            }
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
            com.thinkup.expressad.mbbanner.o.n.o oVar = this.m0;
            if (oVar != null) {
                oVar.o(o0Var);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.core.express.m.m
    public final void close() {
        try {
            com.thinkup.expressad.mbbanner.o.n.o oVar = this.m0;
            if (oVar != null) {
                oVar.m();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.core.express.m.m
    public final void expand(String str, boolean z) {
        Context context;
        try {
            String strO00 = "";
            if (getMraidCampaign() != null) {
                if (TextUtils.isEmpty(getMraidCampaign().o0o())) {
                    strO00 = getMraidCampaign().o00();
                } else {
                    strO00 = "file:////" + getMraidCampaign().o0o();
                }
            }
            Bundle bundle = new Bundle();
            if (TextUtils.isEmpty(str)) {
                str = strO00;
            }
            bundle.putString("url", str);
            bundle.putBoolean("shouldUseCustomClose", z);
            WeakReference<Context> weakReference = this.n;
            if (weakReference != null && (context = weakReference.get()) != null) {
                m mVar = this.mo;
                if (mVar != null && mVar.isShowing()) {
                    return;
                }
                m mVar2 = new m(context, bundle, this.m0);
                this.mo = mVar2;
                mVar2.o(this.om, this.o0);
                this.mo.show();
            }
            com.thinkup.expressad.mbbanner.o.n.o oVar = this.m0;
            if (oVar != null) {
                oVar.o(true);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public final void getFileInfo(Object obj, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            CommonJSBridgeImpUtils.callbackExcep(obj, "params is empty");
            return;
        }
        try {
            o(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.mraid.IMraidJSBridge
    public final o0 getMraidCampaign() {
        List<o0> list = this.o0;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.o0.get(0);
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public final void init(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            com.thinkup.expressad.foundation.m0.n nVar = new com.thinkup.expressad.foundation.m0.n(o0n.m().on());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.on);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put("device", nVar.o());
            jSONObject.put("campaignList", o0.m(this.o0));
            com.thinkup.expressad.om.m.o();
            com.thinkup.expressad.om.n nVarN = com.thinkup.expressad.om.m.n(com.thinkup.expressad.foundation.m.m.n().om(), this.om);
            if (nVarN == null) {
                nVarN = com.thinkup.expressad.om.n.n(this.om);
            }
            if (!TextUtils.isEmpty(this.oo)) {
                nVarN.oo(this.oo);
            }
            jSONObject.put("unitSetting", nVarN.o0n());
            jSONObject.put("appSetting", new JSONObject());
            jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.SDK_INFO, com.thinkup.expressad.atsignalcommon.o.o.o);
            jSONObject.toString();
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable unused) {
        }
    }

    public final void o(com.thinkup.expressad.mbbanner.o.n.o oVar) {
        if (oVar != null) {
            this.m0 = oVar;
        }
    }

    @Override // com.thinkup.core.express.m.m
    public final void open(String str) {
        try {
            if (this.o0.size() > 1) {
                o0n.m().on().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                str = null;
            }
            com.thinkup.expressad.mbbanner.o.n.o oVar = this.m0;
            if (oVar != null) {
                oVar.o(true, str);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public final void readyStatus(Object obj, String str) {
        if (obj != null) {
            try {
                int iOptInt = new JSONObject(str).optInt("isReady", 1);
                m0.o().o(obj, CommonJSBridgeImpUtils.codeToJsonString(0));
                com.thinkup.expressad.mbbanner.o.n.o oVar = this.m0;
                if (oVar != null) {
                    oVar.m(iOptInt);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public final void reportUrls(Object obj, String str) throws JSONException {
        super.reportUrls(obj, str);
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
            m0.o().o(obj, CommonJSBridgeImpUtils.codeToJsonString(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public final void sendImpressions(Object obj, String str) {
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
                        om.o(this.om, o0Var, "banner");
                        arrayList.add(string);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public final void toggleCloseBtn(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("state");
            com.thinkup.expressad.mbbanner.o.n.o oVar = this.m0;
            if (oVar != null) {
                oVar.o(iOptInt);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.thinkup.expressad.atsignalcommon.bridge.IBannerJSBridge
    public final void triggerCloseBtn(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            new JSONObject(str).optString("state");
            com.thinkup.expressad.mbbanner.o.n.o oVar = this.m0;
            if (oVar != null) {
                oVar.o();
            }
            m0.o().o(obj, CommonJSBridgeImpUtils.codeToJsonString(0));
        } catch (Throwable unused) {
            m0.o().o(obj, CommonJSBridgeImpUtils.codeToJsonString(-1));
        }
    }

    @Override // com.thinkup.core.express.m.m
    public final void unload() {
        close();
    }

    @Override // com.thinkup.core.express.m.m
    public final void useCustomClose(boolean z) {
        int i = z ? 2 : 1;
        try {
            com.thinkup.expressad.mbbanner.o.n.o oVar = this.m0;
            if (oVar != null) {
                oVar.o(i);
            }
        } catch (Throwable unused) {
        }
    }

    public final void o(List<o0> list) {
        this.o0 = list;
    }

    public final void o(int i) {
        this.on = i;
    }

    public final void o() {
        if (this.m0 != null) {
            this.m0 = null;
        }
        if (this.mo != null) {
            this.mo = null;
        }
    }

    private static void o(Object obj, JSONObject jSONObject) throws JSONException {
        int i;
        int i2;
        boolean z;
        File file;
        JSONObject jSONObject2 = new JSONObject();
        int i3 = 1;
        try {
            jSONObject2.put("code", 0);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "");
            JSONArray jSONArray = jSONObject.getJSONArray("resource");
            if (jSONArray != null && jSONArray.length() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                int length = jSONArray.length();
                int i4 = 0;
                while (i4 < length) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i4);
                    String strOptString = jSONObject3.optString("ref", "");
                    int i5 = jSONObject3.getInt("type");
                    JSONObject jSONObject4 = new JSONObject();
                    if (i5 == i3 && !TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject5 = new JSONObject();
                        no.o();
                        com.thinkup.core.common.o.nm nmVarM = no.m(strOptString);
                        if (nmVarM != null) {
                            jSONObject5.put("type", i3);
                            i = length;
                            i2 = i4;
                            jSONObject5.put("videoDataLength", nmVarM.o0());
                            String strM = nmVarM.m();
                            if (TextUtils.isEmpty(strM)) {
                                jSONObject5.put("path", "");
                                jSONObject5.put("path4Web", "");
                            } else {
                                jSONObject5.put("path", strM);
                                jSONObject5.put("path4Web", strM);
                            }
                            if (nmVarM.n() == 100) {
                                jSONObject5.put("downloaded", 1);
                                z = false;
                            } else {
                                z = false;
                                jSONObject5.put("downloaded", 0);
                            }
                            jSONObject4.put(strOptString, jSONObject5);
                            jSONArray2.put(jSONObject4);
                        } else {
                            i = length;
                            i2 = i4;
                            z = false;
                        }
                    } else {
                        i = length;
                        i2 = i4;
                        z = false;
                        if (i5 == 2 && !TextUtils.isEmpty(strOptString)) {
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("type", 2);
                            jSONObject6.put("path", on.o().o(strOptString) == null ? "" : on.o().m(strOptString));
                            jSONObject4.put(strOptString, jSONObject6);
                            jSONArray2.put(jSONObject4);
                        } else if (i5 == 3 && !TextUtils.isEmpty(strOptString)) {
                            try {
                                file = new File(strOptString);
                            } catch (Throwable th) {
                                if (com.thinkup.expressad.m.o) {
                                    th.printStackTrace();
                                }
                            }
                            String strConcat = (file.exists() && file.isFile() && file.canRead()) ? "file:////".concat(String.valueOf(strOptString)) : "";
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("type", 3);
                            jSONObject7.put("path", strConcat);
                            jSONObject4.put(strOptString, jSONObject7);
                            jSONArray2.put(jSONObject4);
                        } else if (i5 == 4 && !TextUtils.isEmpty(strOptString)) {
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("type", 4);
                            jSONObject8.put("path", ooo.o(strOptString) == null ? "" : ooo.o(strOptString));
                            jSONObject4.put(strOptString, jSONObject8);
                            jSONArray2.put(jSONObject4);
                        }
                    }
                    i4 = i2 + 1;
                    length = i;
                    i3 = 1;
                }
                jSONObject2.put("resource", jSONArray2);
                m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            }
            try {
                jSONObject2.put("code", 1);
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "resource is null");
                m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e) {
                e.getMessage();
                return;
            }
        } catch (Throwable th2) {
            jSONObject2.put("code", 1);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, th2.getLocalizedMessage());
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        }
        try {
            jSONObject2.put("code", 1);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, th2.getLocalizedMessage());
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (JSONException e2) {
            e2.getMessage();
        }
    }
}
