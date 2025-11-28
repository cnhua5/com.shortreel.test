package com.thinkup.expressad.splash.js;

import com.thinkup.expressad.atsignalcommon.mraid.IMraidJSBridge;

/* loaded from: classes7.dex */
public interface ISplashBridge extends IMraidJSBridge {
    void cai(Object obj, String str);

    void gial(Object obj, String str);

    void handlerH5Exception(Object obj, String str);

    void init(Object obj, String str);

    void install(Object obj, String str);

    void onJSBridgeConnect(Object obj, String str);

    void openURL(Object obj, String str);

    void pauseCountDown(Object obj, String str);

    void readyStatus(Object obj, String str);

    void reportData(Object obj, String str);

    void reportUrls(Object obj, String str);

    void resetCountdown(Object obj, String str);

    void resumeCountDown(Object obj, String str);

    void sendImpressions(Object obj, String str);

    void toggleCloseBtn(Object obj, String str);

    void triggerCloseBtn(Object obj, String str);
}
