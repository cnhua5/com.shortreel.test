package com.thinkup.expressad.video.signal.communication;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.omo;
import com.thinkup.expressad.atsignalcommon.bridge.CommonJSBridgeImpUtils;
import com.thinkup.expressad.atsignalcommon.windvane.AbsFeedBackForH5;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.atsignalcommon.windvane.m;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.on;
import com.thinkup.expressad.foundation.on.o;
import com.thinkup.expressad.video.bt.o.n;
import com.thinkup.expressad.video.signal.factory.IJSFactory;
import com.thinkup.expressad.video.signal.o.mm;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class BaseVideoBridge extends AbsFeedBackForH5 implements IVideoBridge {
    private static final int mm = 1;
    private static final int mn = 2;
    private static final String n0 = "showTransparent";
    private static final String nm = "closeType";
    private static final String nn = "orientationType";
    private static final String no = "mute";
    protected static final String o = "JS-Video-Brigde";
    private static final String o00 = "type";
    private static final String o0m = "webfront";
    private static final String o0n = "showAlertRole";
    private static final String o0o = "h5cbp";
    protected IJSFactory mo;

    private static String m(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String o(int i) {
        switch (i) {
            case 1:
                return TUAdConst.NETWORK_REQUEST_PARAMS_KEY.SDK_INFO;
            case 2:
                return "unit_id";
            case 3:
                return "appSetting";
            case 4:
                return "unitSetting";
            case 5:
                return "device";
            case 6:
                return "sdkSetting";
            default:
                return "";
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void appendSubView(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().mo(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void appendViewTo(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().mm(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void bringViewToFront(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().no(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void broadcast(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().mon(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void cai(Object obj, String str) throws JSONException {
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
            } catch (Throwable th) {
                CommonJSBridgeImpUtils.callbackExcep(obj, "exception: " + th.getLocalizedMessage());
            }
        } catch (JSONException e2) {
            CommonJSBridgeImpUtils.callbackExcep(obj, "exception: " + e2.getLocalizedMessage());
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void clearAllCache(Object obj, String str) {
        try {
            o0n.m().on().getSharedPreferences(o.oo0, 0).edit().clear().apply();
            if (obj != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 0);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Success");
                m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void click(Object obj, String str) {
        String strOptString;
        int iOptInt;
        mm mmVar;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                iOptInt = jSONObject.optInt("type");
                strOptString = jSONObject.optString("pt");
            } catch (JSONException e) {
                strOptString = "";
                e.printStackTrace();
                iOptInt = 1;
            }
            IJSFactory iJSFactory = this.mo;
            if (iJSFactory != null) {
                iJSFactory.getJSCommon().click(iOptInt, strOptString);
                return;
            }
            if (obj != null) {
                m mVar = (m) obj;
                if (!(mVar.o.getObject() instanceof mm) || (mmVar = (mm) mVar.o.getObject()) == null) {
                    return;
                }
                mmVar.click(iOptInt, strOptString);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void closeAd(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().mom(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void closeVideoOperte(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.mo.getJSVideoModule().closeVideoOperate(jSONObject.optInt("close"), jSONObject.optInt("view_visible"));
            m0.o().o(obj, m(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void closeWeb(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str) || this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("status");
            this.mo.getJSContainerModule().hideAlertWebview();
            this.mo.getJSVideoModule().hideAlertView(iOptInt);
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void createNativeEC(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().mmn(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void createPlayerView(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().n(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void createSubPlayTemplateView(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().o0(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void createView(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().o(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void createWebview(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().m(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void destroyComponent(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().oo(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x006b A[Catch: all -> 0x006f, TRY_ENTER, TryCatch #2 {all -> 0x006f, blocks: (B:50:0x0058, B:53:0x006b, B:58:0x0078, B:56:0x0071), top: B:66:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0071 A[Catch: all -> 0x006f, TryCatch #2 {all -> 0x006f, blocks: (B:50:0x0058, B:53:0x006b, B:58:0x0078, B:56:0x0071), top: B:66:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0078 A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #2 {all -> 0x006f, blocks: (B:50:0x0058, B:53:0x006b, B:58:0x0078, B:56:0x0071), top: B:66:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void getAllCache(java.lang.Object r5, java.lang.String r6) {
        /*
            r4 = this;
            r6 = 0
            r0 = 0
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Throwable -> L40
            android.content.Context r1 = r1.on()     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = "thinkup_h5_cachesp"
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r6)     // Catch: java.lang.Throwable -> L40
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L40
            r2.<init>()     // Catch: java.lang.Throwable -> L40
            java.util.Map r0 = r1.getAll()     // Catch: java.lang.Throwable -> L3b
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L3b
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L3b
        L21:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L3b
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L3b
            r2.put(r3, r1)     // Catch: java.lang.Throwable -> L3b
            goto L21
        L3b:
            r0 = move-exception
            goto L43
        L3d:
            java.lang.String r0 = "getAllCache Success"
            goto L58
        L40:
            r1 = move-exception
            r2 = r0
            r0 = r1
        L43:
            r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "getAllCache Error, reason is : "
            r1.<init>(r3)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L58:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L6f
            r1.<init>()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r3 = "code"
            r1.put(r3, r6)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r6 = "message"
            r1.put(r6, r0)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r6 = "data"
            if (r2 == 0) goto L71
            r1.put(r6, r2)     // Catch: java.lang.Throwable -> L6f
            goto L76
        L6f:
            r5 = move-exception
            goto L8d
        L71:
            java.lang.String r0 = "{}"
            r1.put(r6, r0)     // Catch: java.lang.Throwable -> L6f
        L76:
            if (r5 == 0) goto L8c
            com.thinkup.expressad.atsignalcommon.windvane.m0 r6 = com.thinkup.expressad.atsignalcommon.windvane.m0.o()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L6f
            byte[] r0 = r0.getBytes()     // Catch: java.lang.Throwable -> L6f
            r1 = 2
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)     // Catch: java.lang.Throwable -> L6f
            r6.o(r5, r0)     // Catch: java.lang.Throwable -> L6f
        L8c:
            return
        L8d:
            r5.toString()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.signal.communication.BaseVideoBridge.getAllCache(java.lang.Object, java.lang.String):void");
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void getAppSetting(Object obj, String str) {
        JSONObject jSONObject;
        try {
            String strOptString = new JSONObject(str).optString("appid", "");
            JSONObject jSONObject2 = new JSONObject();
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject2.put("code", 1);
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Get App Setting error, because must give a appId.");
            } else {
                com.thinkup.expressad.om.m.o();
                String strO = com.thinkup.expressad.om.m.o(strOptString);
                if (TextUtils.isEmpty(strO)) {
                    com.thinkup.expressad.om.m.o();
                    jSONObject = new JSONObject(com.thinkup.expressad.om.m.n().mmn());
                } else {
                    jSONObject = new JSONObject(strO);
                    jSONObject.put("isDefault", 0);
                }
                if (obj != null) {
                    jSONObject2.put("code", 0);
                    jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Success");
                    jSONObject2.put("data", jSONObject);
                } else {
                    jSONObject2.put("code", 1);
                    jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Get App Setting error, plz try again later.");
                }
            }
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void getComponentOptions(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o();
            n.om(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void getCurrentProgress(Object obj, String str) {
        try {
            IJSFactory iJSFactory = this.mo;
            if (iJSFactory != null) {
                String currentProgress = iJSFactory.getJSVideoModule().getCurrentProgress();
                if (!TextUtils.isEmpty(currentProgress)) {
                    currentProgress = Base64.encodeToString(currentProgress.getBytes(), 2);
                }
                m0.o().o(obj, currentProgress);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void getCutout(Object obj, String str) {
        try {
            String strNn = this.mo.getJSCommon().nn();
            if (obj != null && !TextUtils.isEmpty(strNn)) {
                m0.o().o(obj, Base64.encodeToString(strNn.getBytes(), 2));
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, "No notch data, plz try again later.");
            m0.o().m(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void getEncryptPrice(Object obj, String str) {
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void getFileInfo(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o();
            n.mmm(obj, new JSONObject(str));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void getRewardSetting(Object obj, String str) {
        try {
            JSONObject jSONObjectMm = com.thinkup.expressad.videocommon.oo.n.o().m().mm();
            JSONObject jSONObject = new JSONObject();
            if (obj != null) {
                jSONObject.put("code", 0);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Success");
                jSONObject.put("data", jSONObjectMm);
            } else {
                jSONObject.put("code", 1);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Get Reward Setting error, plz try again later.");
            }
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void getRewardUnitSetting(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("appid", "");
            String strOptString2 = jSONObject.optString("unitid", "");
            JSONObject jSONObject2 = new JSONObject();
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                jSONObject2.put("code", 1);
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Get reward unit Setting error, because must give appId and unitId.");
            } else {
                JSONObject jSONObjectMn0 = com.thinkup.expressad.videocommon.oo.n.o().o(strOptString, strOptString2).mn0();
                if (obj != null) {
                    jSONObject2.put("code", 0);
                    jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Success");
                    jSONObject2.put("data", jSONObjectMn0);
                } else {
                    jSONObject2.put("code", 1);
                    jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Get Reward Unit Setting error, plz try again later.");
                }
            }
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void getSDKInfo(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                m0.o().m(obj, "params is null");
                return;
            }
            JSONArray jSONArray = new JSONObject(str).getJSONArray("type");
            JSONObject jSONObject = new JSONObject();
            int i = 0;
            if (this.mo != null) {
                while (i < jSONArray.length()) {
                    int i2 = jSONArray.getInt(i);
                    jSONObject.put(o(i2), this.mo.getJSCommon().m0(i2));
                    i++;
                }
            } else if (obj != null) {
                while (i < jSONArray.length()) {
                    int i3 = jSONArray.getInt(i);
                    m mVar = (m) obj;
                    if (mVar.o.getObject() instanceof mm) {
                        jSONObject.put(o(i3), ((mm) mVar.o.getObject()).m0(i3));
                    }
                    i++;
                }
            }
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable unused) {
            m0.o().m(obj, on.mo);
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void getUnitSetting(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Get Unit Setting error, RV/IV can not support this method.");
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void gial(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", CommonJSBridgeImpUtils.m);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("packageNameList", "[]");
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

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void handleNativeObject(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            com.thinkup.expressad.video.bt.o.m.o().o(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void handlerH5Exception(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.mo.getJSCommon().handlerH5Exception(jSONObject.optInt("code", -999), jSONObject.optString(PglCryptUtils.KEY_MESSAGE, "h5 error"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void hideView(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().nm(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void increaseOfferFrequence(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o();
            new JSONObject(str);
            n.o(obj);
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void init(Object obj, String str) {
        try {
            IJSFactory iJSFactory = this.mo;
            int i = 1;
            if (iJSFactory != null) {
                String strMo = iJSFactory.getJSCommon().mo();
                if (!TextUtils.isEmpty(strMo)) {
                    strMo = Base64.encodeToString(strMo.getBytes(), 2);
                }
                m0.o().o(obj, strMo);
                this.mo.getJSCommon().m0();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt(n0);
                int iOptInt2 = jSONObject.optInt("mute");
                int iOptInt3 = jSONObject.optInt(nm);
                int iOptInt4 = jSONObject.optInt(nn);
                int iOptInt5 = jSONObject.optInt(o0o);
                int iOptInt6 = jSONObject.optInt(o0m);
                int iOptInt7 = jSONObject.optInt(o0n);
                this.mo.getJSCommon().o(iOptInt == 1);
                this.mo.getJSCommon().m(iOptInt2);
                this.mo.getJSCommon().n(iOptInt3);
                this.mo.getJSCommon().o0(iOptInt4);
                this.mo.getJSCommon().oo(iOptInt5);
                this.mo.getJSCommon().om(iOptInt6);
                com.thinkup.expressad.video.signal.n jSCommon = this.mo.getJSCommon();
                if (iOptInt7 != 0) {
                    i = iOptInt7;
                }
                jSCommon.mo(i);
                return;
            }
            if (obj != null) {
                m mVar = (m) obj;
                if (mVar.o.getObject() instanceof mm) {
                    mm mmVar = (mm) mVar.o.getObject();
                    String strMo2 = mmVar.mo();
                    if (!TextUtils.isEmpty(str)) {
                        JSONObject jSONObject2 = new JSONObject(str);
                        int iOptInt8 = jSONObject2.optInt(n0);
                        int iOptInt9 = jSONObject2.optInt("mute");
                        int iOptInt10 = jSONObject2.optInt(nm);
                        int iOptInt11 = jSONObject2.optInt(nn);
                        int iOptInt12 = jSONObject2.optInt(o0o);
                        int iOptInt13 = jSONObject2.optInt(o0m);
                        int iOptInt14 = jSONObject2.optInt(o0n);
                        mmVar.o(iOptInt8 == 1);
                        mmVar.m(iOptInt9);
                        mmVar.n(iOptInt10);
                        mmVar.o0(iOptInt11);
                        mmVar.oo(iOptInt12);
                        mmVar.om(iOptInt13);
                        if (iOptInt14 != 0) {
                            i = iOptInt14;
                        }
                        mmVar.mo(i);
                    }
                    m0.o().o(obj, Base64.encodeToString(strMo2.getBytes(), 2));
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.mm
    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        super.initialize(obj, windVaneWebView);
        if (obj instanceof IJSFactory) {
            this.mo = (IJSFactory) obj;
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void insertViewAbove(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().o0n(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void insertViewBelow(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().oo0(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void isSystemResume(Object obj, String str) {
        try {
            IJSFactory iJSFactory = this.mo;
            if (iJSFactory != null) {
                m0.o().o(obj, m(iJSFactory.getActivityProxy().m0()));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void ivRewardAdsWithoutVideo(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str) || this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.getJSContainerModule().ivRewardAdsWithoutVideo(str);
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void loadads(Object obj, String str) {
        String strOptString;
        int iOptInt;
        int iOptInt2;
        try {
            if (TextUtils.isEmpty(str)) {
                strOptString = "";
                iOptInt = 1;
                iOptInt2 = 1;
            } else {
                JSONObject jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString("unitId");
                iOptInt2 = jSONObject.optInt("type", 1);
                if (iOptInt2 > 2) {
                    iOptInt2 = 1;
                }
                iOptInt = jSONObject.optInt("adtype", 1);
            }
            if (TextUtils.isEmpty(strOptString)) {
                m0.o().o(obj, m(1));
                return;
            }
            if (obj != null) {
                m mVar = (m) obj;
                if (mVar.o != null) {
                    WindVaneWebView windVaneWebView = mVar.o;
                    if (windVaneWebView.getWebViewListener() != null) {
                        ((com.thinkup.expressad.atsignalcommon.m.o) windVaneWebView.getWebViewListener()).o(strOptString, iOptInt2, iOptInt);
                    }
                }
            }
            m0.o().o(obj, m(0));
        } catch (Throwable unused) {
            m0.o().o(obj, m(1));
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void loadingResourceStatus(Object obj, String str) throws JSONException {
        o(obj, str);
        if (obj != null) {
            try {
                int iOptInt = new JSONObject(str).optInt("isReady", 1);
                WindVaneWebView windVaneWebView = ((m) obj).o;
                if (windVaneWebView == null || windVaneWebView.getWebViewListener() == null) {
                    return;
                }
                windVaneWebView.getWebViewListener().loadingResourceStatus(windVaneWebView, iOptInt);
            } catch (Throwable th) {
                th.toString();
            }
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void notifyCloseBtn(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.getJSVideoModule().notifyCloseBtn(new JSONObject(str).optInt("state"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void onlyAppendSubView(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().mn(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void onlyAppendViewTo(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().n0(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void onlyInsertViewAbove(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().ooo(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void onlyInsertViewBelow(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().oom(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void openURL(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            int iOptInt = jSONObject.optInt("type");
            if (iOptInt == 1) {
                omo.o(strOptString);
            } else if (iOptInt == 2) {
                omo.o(this.om, strOptString);
            }
        } catch (JSONException e) {
            e.getMessage();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void playVideoFinishOperate(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str) || this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.getJSCommon().on(new JSONObject(str).optInt("type"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void playerGetMuteState(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().m0m(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void playerMute(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().m00(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void playerPause(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().on0(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void playerPlay(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().omn(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void playerResume(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().ono(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void playerSetRenderType(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o();
            n.mo0(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void playerSetSource(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o();
            n.m0n(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void playerStop(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().onm(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void playerUnmute(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().m0o(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void playerUpdateFrame(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o();
            n.onn(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void preloadSubPlayTemplateView(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            if (this.mo != null) {
                n.o().moo(obj, new JSONObject(str));
                return;
            }
            m mVar = (m) obj;
            if (mVar.o != null) {
                WindVaneWebView windVaneWebView = mVar.o;
                if (windVaneWebView.getWebViewListener() != null) {
                    ((com.thinkup.expressad.atsignalcommon.m.o) windVaneWebView.getWebViewListener()).o(obj, str);
                }
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void progressBarOperate(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.getJSVideoModule().progressBarOperate(new JSONObject(str).optInt("view_visible"));
            m0.o().o(obj, m(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void progressOperate(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.mo.getJSVideoModule().progressOperate(jSONObject.optInt("progress"), jSONObject.optInt("view_visible"));
            m0.o().o(obj, m(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void reactDeveloper(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                m0.o().m(obj, m(1));
            } else {
                this.mo.getJSBTModule().reactDeveloper(obj, str);
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void readyStatus(Object obj, String str) {
        if (obj != null) {
            try {
                m mVar = (m) obj;
                int iOptInt = new JSONObject(str).optInt("isReady", 1);
                if (mVar.o.getObject() instanceof mm) {
                    ((mm) mVar.o.getObject()).mm(iOptInt);
                }
                WindVaneWebView windVaneWebView = mVar.o;
                if (windVaneWebView == null || windVaneWebView.getWebViewListener() == null) {
                    return;
                }
                windVaneWebView.getWebViewListener().readyState(windVaneWebView, iOptInt);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void removeCacheItem(Object obj, String str) {
        String str2;
        int i = 0;
        try {
            SharedPreferences sharedPreferences = o0n.m().on().getSharedPreferences(o.oo0, 0);
            if (TextUtils.isEmpty(str)) {
                str2 = "";
            } else {
                String string = new JSONObject(str).getString("key");
                if (!TextUtils.isEmpty(string)) {
                    sharedPreferences.edit().remove(string).apply();
                }
                str2 = "Delete Success";
                i = 1;
            }
        } catch (Throwable th) {
            th.toString();
            str2 = "Delete Error, reason is : " + th.getMessage();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i ^ 1);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str2);
            if (obj == null || i == 0) {
                m0.o().m(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } else {
                m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void removeFromSuperView(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().m0(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void reportData(Object obj, String str) {
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void reportUrls(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                m0.o().m(obj, m(1));
                return;
            }
            IJSFactory iJSFactory = this.mo;
            if (iJSFactory != null && iJSFactory.getJSBTModule() != null) {
                this.mo.getJSBTModule().reportUrls(obj, str);
            } else {
                n.o();
                n.m(obj, str);
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void setCacheItem(Object obj, String str) {
        String str2;
        int i = 0;
        try {
            SharedPreferences sharedPreferences = o0n.m().on().getSharedPreferences(o.oo0, 0);
            if (TextUtils.isEmpty(str)) {
                str2 = "";
            } else {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("key");
                String string2 = jSONObject.getString("value");
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                    sharedPreferences.edit().putString(string, string2).apply();
                }
                str2 = "Save Success";
                i = 1;
            }
        } catch (Throwable th) {
            th.toString();
            str2 = "Save Error, reason is : " + th.getMessage();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", i ^ 1);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, str2);
            if (obj == null || i == 0) {
                m0.o().m(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } else {
                m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void setScaleFitXY(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.getJSVideoModule().setScaleFitXY(new JSONObject(str).optInt("fitxy"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void setSubPlayTemplateInfo(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().mm0(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void setViewAlpha(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().o0o(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void setViewBgColor(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().o00(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void setViewRect(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().on(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void setViewScale(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().o0m(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void showAlertView(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.getJSVideoModule().showIVRewardAlertView(str);
            m0.o().o(obj, "showAlertView", "");
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void showVideoClickView(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.getJSContainerModule().showVideoClickView(new JSONObject(str).optInt("type"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void showVideoLocation(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.mo.getJSVideoModule().showVideoLocation(jSONObject.optInt("margin_top", 0), jSONObject.optInt("margin_left", 0), jSONObject.optInt("view_width", 0), jSONObject.optInt("view_height", 0), jSONObject.optInt("radius", 0), jSONObject.optInt("border_top", 0), jSONObject.optInt("border_left", 0), jSONObject.optInt("border_width", 0), jSONObject.optInt("border_height", 0));
            this.mo.getJSCommon().n0();
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void showView(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().nn(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void soundOperate(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("mute");
            int iOptInt2 = jSONObject.optInt("view_visible");
            String strOptString = jSONObject.optString("pt", "");
            if (TextUtils.isEmpty(strOptString)) {
                this.mo.getJSVideoModule().soundOperate(iOptInt, iOptInt2);
            } else {
                this.mo.getJSVideoModule().soundOperate(iOptInt, iOptInt2, strOptString);
            }
            m0.o().o(obj, m(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void statistics(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.mo.getJSCommon().o(jSONObject.optInt("type"), jSONObject.optString("data"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("state");
            int i = 2;
            if (iOptInt != 1) {
                i = iOptInt == 2 ? 1 : 0;
            }
            this.mo.getJSVideoModule().closeVideoOperate(0, i);
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void triggerCloseBtn(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str) || !new JSONObject(str).optString("state").equals("click")) {
                return;
            }
            this.mo.getJSVideoModule().closeVideoOperate(1, -1);
            m0.o().o(obj, m(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void videoOperate(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.getJSVideoModule().videoOperate(new JSONObject(str).optInt("pause_or_resume"));
            m0.o().o(obj, m(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void webviewFireEvent(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().mmo(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void webviewGoBack(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().omo(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void webviewGoForward(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().omm(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void webviewLoad(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().oon(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IVideoBridge
    public void webviewReload(Object obj, String str) throws JSONException {
        o(obj, str);
        try {
            n.o().om0(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    private static void o(Object obj, String str) throws JSONException {
        try {
            if (TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "params is null");
                m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
