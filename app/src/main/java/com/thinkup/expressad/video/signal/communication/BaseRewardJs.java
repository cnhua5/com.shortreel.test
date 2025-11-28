package com.thinkup.expressad.video.signal.communication;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.omo;
import com.thinkup.expressad.atsignalcommon.bridge.CommonJSBridgeImpUtils;
import com.thinkup.expressad.atsignalcommon.m.o;
import com.thinkup.expressad.atsignalcommon.windvane.AbsFeedBackForH5;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.atsignalcommon.windvane.m;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.video.signal.factory.IJSFactory;
import com.thinkup.expressad.video.signal.o.mm;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class BaseRewardJs extends AbsFeedBackForH5 implements IRewardBridge {
    protected static final String o = "JS-Reward-Brigde";
    protected IRewardBridge mo;

    private static String o() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", -1);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IRewardBridge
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

    @Override // com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void getEndScreenInfo(Object obj, String str) {
        try {
            IRewardBridge iRewardBridge = this.mo;
            if (iRewardBridge != null) {
                iRewardBridge.getEndScreenInfo(obj, str);
                return;
            }
            if (obj != null) {
                m mVar = (m) obj;
                if (mVar.o != null) {
                    WindVaneWebView windVaneWebView = mVar.o;
                    if (windVaneWebView.getWebViewListener() != null) {
                        ((o) windVaneWebView.getWebViewListener()).o(obj);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IRewardBridge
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

    @Override // com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void handlerPlayableException(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.handlerPlayableException(obj, str);
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.mm
    public void initialize(Context context, WindVaneWebView windVaneWebView) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean zIsInstance;
        super.initialize(context, windVaneWebView);
        try {
            zIsInstance = IJSFactory.class.isInstance(context);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            zIsInstance = false;
        }
        try {
            if (zIsInstance) {
                this.mo = (IRewardBridge) BaseRewardJsH5.class.newInstance();
                BaseRewardJsH5.class.getMethod(MobileAdsBridgeBase.initializeMethodName, Context.class, WindVaneWebView.class).invoke(this.mo, context, windVaneWebView);
            } else if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof IRewardBridge)) {
                this.mo = (IRewardBridge) windVaneWebView.getObject();
            }
        } catch (Exception e2) {
            if (com.thinkup.expressad.m.o) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void install(Object obj, String str) {
        try {
            IRewardBridge iRewardBridge = this.mo;
            if (iRewardBridge != null) {
                iRewardBridge.install(obj, str);
                return;
            }
            if (TextUtils.isEmpty(str) || obj == null) {
                return;
            }
            m mVar = (m) obj;
            if (mVar.o.getObject() instanceof mm) {
                mm mmVar = (mm) mVar.o.getObject();
                Context context = mVar.o.getContext();
                if (context != null && context != context.getApplicationContext()) {
                    mmVar.o(context);
                }
                mmVar.click(1, str);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void notifyCloseBtn(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.notifyCloseBtn(obj, str);
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void openURL(Object obj, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            CommonJSBridgeImpUtils.callbackExcep(obj, "params is null");
            return;
        }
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

    @Override // com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void setOrientation(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.setOrientation(obj, str);
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.toggleCloseBtn(obj, str);
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void triggerCloseBtn(Object obj, String str) {
        try {
            if (this.mo == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.mo.triggerCloseBtn(obj, str);
        } catch (Throwable unused) {
            m0.o().o(obj, o());
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.mm
    public void initialize(Object obj, WindVaneWebView windVaneWebView) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean zIsInstance;
        super.initialize(obj, windVaneWebView);
        try {
            zIsInstance = IJSFactory.class.isInstance(obj);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            zIsInstance = false;
        }
        try {
            if (zIsInstance) {
                this.mo = (IRewardBridge) BaseRewardJsH5.class.newInstance();
                BaseRewardJsH5.class.getMethod(MobileAdsBridgeBase.initializeMethodName, Object.class, WindVaneWebView.class).invoke(this.mo, obj, windVaneWebView);
            } else if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof IRewardBridge)) {
                this.mo = (IRewardBridge) windVaneWebView.getObject();
            }
        } catch (Exception e2) {
            if (com.thinkup.expressad.m.o) {
                e2.printStackTrace();
            }
        }
    }
}
