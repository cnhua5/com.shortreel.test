package com.thinkup.expressad.atsignalcommon.windvane;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.om.o.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class BaseAbsFeedBackForH5 extends mm {
    public static final String m = "onFeedbackAlertStatusNotify";
    private static int mm = 1;
    private static int mo = 0;
    public static final String n = "status";
    public static final int o0 = 1;
    public static final int oo = 2;
    private String o = "AbsFeedBackForH5";

    public void callbackExcep(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", mm);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject.put("data", new JSONObject());
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void callbackSuccess(Object obj) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", mo);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, "");
            jSONObject.put("data", new JSONObject());
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            callbackExcep(obj, e.getMessage());
            e.getMessage();
        }
    }

    public void callbackSuccessWithData(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", mo);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "");
            jSONObject2.put("data", jSONObject);
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Exception e) {
            callbackExcep(obj, e.getMessage());
            e.getMessage();
        }
    }

    public void feedbackLayoutOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("width", -1);
                int iOptInt2 = jSONObject.optInt("height", -1);
                int iOptInt3 = jSONObject.optInt("radius", 20);
                int iOptInt4 = jSONObject.optInt("left", -1);
                int iOptInt5 = jSONObject.optInt("top", -1);
                double dOptDouble = jSONObject.optDouble("opacity", 1.0d);
                String strOptString = jSONObject.optString("fontColor", "");
                String strOptString2 = jSONObject.optString("bgColor", "");
                com.thinkup.expressad.foundation.om.o.o oVarO = com.thinkup.expressad.foundation.om.m.o().o(jSONObject.optString("key", ""));
                Context contextOn = o0n.m().on();
                oVarO.o(oom.m(contextOn, iOptInt4), oom.m(contextOn, iOptInt5), oom.m(contextOn, iOptInt), oom.m(contextOn, iOptInt2), oom.m(contextOn, iOptInt3), (float) dOptDouble, strOptString, strOptString2);
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void feedbackOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                m mVar = (m) obj;
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("view_visible", 1);
                String strOptString = jSONObject.optString("key", "");
                com.thinkup.expressad.foundation.om.m mVarO = com.thinkup.expressad.foundation.om.m.o();
                int i = iOptInt == 1 ? 8 : 0;
                WindVaneWebView windVaneWebView = mVar.o;
                com.thinkup.expressad.foundation.om.o.o oVarO = mVarO.o(strOptString);
                if (oVarO.n() != null) {
                    oVarO.o(i);
                    if (i == 0) {
                        mVarO.o(strOptString, o0n.m().on(), windVaneWebView, null, null);
                    }
                }
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void feedbackPopupOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("view_visible", 1);
                String strOptString = jSONObject.optString("key", "");
                final WindVaneWebView windVaneWebView = ((m) obj).o;
                com.thinkup.expressad.foundation.om.o oVar = new com.thinkup.expressad.foundation.om.o() { // from class: com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5.1
                    @Override // com.thinkup.expressad.foundation.om.o
                    public final void m() {
                        String string;
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            if (o0n.m().on() != null) {
                                jSONObject2.put("status", 2);
                            }
                            string = jSONObject2.toString();
                        } catch (Throwable th) {
                            String unused = BaseAbsFeedBackForH5.this.o;
                            th.getMessage();
                            string = "";
                        }
                        String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
                        m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) windVaneWebView, BaseAbsFeedBackForH5.m, strEncodeToString);
                    }

                    @Override // com.thinkup.expressad.foundation.om.o
                    public final void n() {
                        String string;
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            if (o0n.m().on() != null) {
                                jSONObject2.put("status", 2);
                            }
                            string = jSONObject2.toString();
                        } catch (Throwable th) {
                            String unused = BaseAbsFeedBackForH5.this.o;
                            th.getMessage();
                            string = "";
                        }
                        String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
                        m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) windVaneWebView, BaseAbsFeedBackForH5.m, strEncodeToString);
                    }

                    @Override // com.thinkup.expressad.foundation.om.o
                    public final void o() {
                        String string;
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            if (o0n.m().on() != null) {
                                jSONObject2.put("status", 1);
                            }
                            string = jSONObject2.toString();
                        } catch (Throwable th) {
                            String unused = BaseAbsFeedBackForH5.this.o;
                            th.getMessage();
                            string = "";
                        }
                        String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
                        m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) windVaneWebView, BaseAbsFeedBackForH5.m, strEncodeToString);
                    }
                };
                com.thinkup.expressad.foundation.om.o.o oVarO = com.thinkup.expressad.foundation.om.m.o().o(strOptString);
                oVarO.o(new o.C0570o(strOptString, oVar));
                if (iOptInt == 1) {
                    oVarO.m();
                } else {
                    oVarO.o();
                }
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void getCacheKey(Object obj, String str) {
        try {
            com.thinkup.expressad.atsignalcommon.o0.o.o().o(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void startShake(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.optInt("deviceMotionUpdateInterval", 1);
                com.thinkup.expressad.atsignalcommon.o0.o.o().o(obj, ((m) obj).o, jSONObject.optString("oldCache", ""), jSONObject.optString("cache", ""));
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void stopShake(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                com.thinkup.expressad.atsignalcommon.o0.o.o().o(obj, ((m) obj).o, new JSONObject(str).optString("cache", ""));
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }
}
