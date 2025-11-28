package com.thinkup.basead.webtemplet;

import com.thinkup.basead.webtemplet.adformat.WTCommonJSBridgePlugin;
import com.thinkup.basead.webtemplet.adformat.intestitial.WTScreenJSBridgePlugin;
import com.thinkup.basead.webtemplet.adformat.splash.WTSplashJSBridgePlugin;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class om {
    private static HashMap<String, Class> o = new HashMap<>();
    private Object m;
    private WTWebView n;

    public om(WTWebView wTWebView) {
        this.n = wTWebView;
        try {
            o("common", WTCommonJSBridgePlugin.class);
            o(com.thinkup.expressad.foundation.on.o.om.om, WTSplashJSBridgePlugin.class);
            o("inter", WTScreenJSBridgePlugin.class);
            o("reward", WTScreenJSBridgePlugin.class);
        } catch (ClassNotFoundException unused) {
        }
    }

    private static void m(String str) {
        if (o == null) {
            o = new HashMap<>();
        }
        o.remove(str);
    }

    private void o(Object obj) {
        this.m = obj;
    }

    private static Object o(String str, WTWebView wTWebView) {
        Class cls = o.get(str);
        if (cls == null) {
            return null;
        }
        try {
            if (!o0.class.isAssignableFrom(cls)) {
                return null;
            }
            o0 o0Var = (o0) cls.newInstance();
            o0Var.initialize(wTWebView);
            return o0Var;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static void o(String str, Class cls) {
        if (o == null) {
            o = new HashMap<>();
        }
        o.put(str, cls);
    }

    public final Object o(String str) {
        if (o == null) {
            o = new HashMap<>();
        }
        return o(str, this.n);
    }

    private static void o() {
        try {
            o("common", WTCommonJSBridgePlugin.class);
            o(com.thinkup.expressad.foundation.on.o.om.om, WTSplashJSBridgePlugin.class);
            o("inter", WTScreenJSBridgePlugin.class);
            o("reward", WTScreenJSBridgePlugin.class);
        } catch (ClassNotFoundException unused) {
        }
    }
}
