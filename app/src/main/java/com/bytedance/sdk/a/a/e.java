package com.bytedance.sdk.a.a;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e implements d {
    Handler a = null;
    private d b;

    public e(d dVar) {
        this.b = dVar;
    }

    private static Context h() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            return (Application) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.a.a.d
    public final ExecutorService a() {
        d dVar = this.b;
        return (dVar == null || dVar.a() == null) ? Executors.newCachedThreadPool() : this.b.a();
    }

    @Override // com.bytedance.sdk.a.a.d
    public final Context b() {
        d dVar = this.b;
        return (dVar == null || dVar.b() == null) ? h() : this.b.b();
    }

    @Override // com.bytedance.sdk.a.a.d
    public final String c() {
        d dVar = this.b;
        return (dVar == null || TextUtils.isEmpty(dVar.c())) ? AbstractJsonLexerKt.NULL : this.b.c();
    }

    @Override // com.bytedance.sdk.a.a.d
    public final Handler d() {
        d dVar = this.b;
        if (dVar != null && dVar.g() != null) {
            return this.b.d();
        }
        HandlerThread handlerThread = new HandlerThread("pag_strategy", -1);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.a = handler;
        return handler;
    }

    @Override // com.bytedance.sdk.a.a.d
    public final String e() {
        d dVar = this.b;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    @Override // com.bytedance.sdk.a.a.d
    public final JSONObject f() {
        d dVar = this.b;
        if (dVar != null) {
            return dVar.f();
        }
        return null;
    }

    @Override // com.bytedance.sdk.a.a.d
    public final Map<String, String> g() {
        d dVar = this.b;
        return (dVar == null || dVar.g() == null) ? new HashMap() : this.b.g();
    }

    @Override // com.bytedance.sdk.a.a.d
    public final JSONObject a(JSONObject jSONObject) {
        d dVar = this.b;
        return dVar != null ? dVar.a(jSONObject) : jSONObject;
    }
}
