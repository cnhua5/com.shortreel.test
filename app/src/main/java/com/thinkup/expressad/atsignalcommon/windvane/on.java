package com.thinkup.expressad.atsignalcommon.windvane;

import android.content.Context;
import com.thinkup.expressad.atsignalcommon.bridge.BannerJSPlugin;
import com.thinkup.expressad.atsignalcommon.mraid.MraidSignalCommunication;
import com.thinkup.expressad.atsignalcommon.webEnvCheck.WebGLCheckSignal;
import com.thinkup.expressad.splash.js.SplashJs;
import com.thinkup.expressad.video.signal.communication.RewardJs;
import com.thinkup.expressad.video.signal.communication.VideoBridge;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class on {
    private static HashMap<String, Class> o = new HashMap<>();
    private Context m;
    private Object n;
    private WindVaneWebView o0;

    public on(Context context, WindVaneWebView windVaneWebView) {
        this.m = context;
        this.o0 = windVaneWebView;
        try {
            int i = BannerJSPlugin.f15102oOooOoOooO;
            o(BannerJSPlugin.class);
        } catch (ClassNotFoundException unused) {
        }
        try {
            int i2 = RewardJs.f15106oOooOoOooO;
            o(RewardJs.class);
        } catch (ClassNotFoundException unused2) {
        }
        try {
            int i3 = VideoBridge.f15107oOooOoOooO;
            o(VideoBridge.class);
        } catch (ClassNotFoundException unused3) {
        }
        try {
            int i4 = MraidSignalCommunication.f15103oOooOoOooO;
            o(com.thinkup.expressad.atsignalcommon.o.m.oo, MraidSignalCommunication.class);
        } catch (ClassNotFoundException unused4) {
        }
        try {
            int i5 = SplashJs.f15105oOooOoOooO;
            o(SplashJs.class);
        } catch (ClassNotFoundException unused5) {
        }
        try {
            int i6 = WebGLCheckSignal.f15104oOooOoOooO;
            o(com.thinkup.expressad.atsignalcommon.o.m.m0, WebGLCheckSignal.class);
        } catch (ClassNotFoundException unused6) {
        }
    }

    private static void m(String str) {
        if (o == null) {
            o = new HashMap<>();
        }
        o.remove(str);
    }

    public final void o(Context context) {
        this.m = context;
    }

    public final void o(Object obj) {
        this.n = obj;
    }

    private Object o(String str, WindVaneWebView windVaneWebView, Context context) {
        Class cls = o.get(str);
        if (cls == null) {
            return null;
        }
        try {
            if (!mm.class.isAssignableFrom(cls)) {
                return null;
            }
            mm mmVar = (mm) cls.newInstance();
            mmVar.initialize(context, windVaneWebView);
            mmVar.initialize(this.n, windVaneWebView);
            return mmVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void o(Class cls) {
        if (o == null) {
            o = new HashMap<>();
        }
        o.put(cls.getSimpleName(), cls);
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
        return o(str, this.o0, this.m);
    }

    private static void o() {
        try {
            int i = BannerJSPlugin.f15102oOooOoOooO;
            o(BannerJSPlugin.class);
        } catch (ClassNotFoundException unused) {
        }
        try {
            int i2 = RewardJs.f15106oOooOoOooO;
            o(RewardJs.class);
        } catch (ClassNotFoundException unused2) {
        }
        try {
            int i3 = VideoBridge.f15107oOooOoOooO;
            o(VideoBridge.class);
        } catch (ClassNotFoundException unused3) {
        }
        try {
            int i4 = MraidSignalCommunication.f15103oOooOoOooO;
            o(com.thinkup.expressad.atsignalcommon.o.m.oo, MraidSignalCommunication.class);
        } catch (ClassNotFoundException unused4) {
        }
        try {
            int i5 = SplashJs.f15105oOooOoOooO;
            o(SplashJs.class);
        } catch (ClassNotFoundException unused5) {
        }
        try {
            int i6 = WebGLCheckSignal.f15104oOooOoOooO;
            o(com.thinkup.expressad.atsignalcommon.o.m.m0, WebGLCheckSignal.class);
        } catch (ClassNotFoundException unused6) {
        }
    }
}
