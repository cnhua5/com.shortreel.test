package com.bytedance.sdk.openadsdk.iwp;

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

/* loaded from: classes4.dex */
public class rb implements hm {
    Handler fxn = null;
    private hm kg;

    public rb(hm hmVar) {
        this.kg = hmVar;
    }

    private Context tw() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            return (Application) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.iwp.hm
    public JSONObject bh() {
        hm hmVar = this.kg;
        if (hmVar != null) {
            return hmVar.bh();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.iwp.hm
    public ExecutorService fxn() {
        hm hmVar = this.kg;
        return (hmVar == null || hmVar.fxn() == null) ? Executors.newCachedThreadPool() : this.kg.fxn();
    }

    @Override // com.bytedance.sdk.openadsdk.iwp.hm
    public String gff() {
        hm hmVar = this.kg;
        return (hmVar == null || TextUtils.isEmpty(hmVar.gff())) ? AbstractJsonLexerKt.NULL : this.kg.gff();
    }

    @Override // com.bytedance.sdk.openadsdk.iwp.hm
    public Handler hm() {
        hm hmVar = this.kg;
        if (hmVar != null && hmVar.sg() != null) {
            return this.kg.hm();
        }
        Handler handler = new Handler(fxn("pag_strategy", -1).getLooper());
        this.fxn = handler;
        return handler;
    }

    @Override // com.bytedance.sdk.openadsdk.iwp.hm
    public Context kg() {
        hm hmVar = this.kg;
        return (hmVar == null || hmVar.kg() == null) ? tw() : this.kg.kg();
    }

    @Override // com.bytedance.sdk.openadsdk.iwp.hm
    public String rb() {
        hm hmVar = this.kg;
        if (hmVar != null) {
            return hmVar.rb();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.iwp.hm
    public Map<String, String> sg() {
        hm hmVar = this.kg;
        return (hmVar == null || hmVar.sg() == null) ? new HashMap() : this.kg.sg();
    }

    @Override // com.bytedance.sdk.openadsdk.iwp.hm
    public JSONObject fxn(JSONObject jSONObject) {
        hm hmVar = this.kg;
        return hmVar != null ? hmVar.fxn(jSONObject) : jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.iwp.hm
    public HandlerThread fxn(String str, int i) {
        HandlerThread handlerThreadFxn;
        hm hmVar = this.kg;
        if (hmVar != null && (handlerThreadFxn = hmVar.fxn(str, i)) != null) {
            return handlerThreadFxn;
        }
        HandlerThread handlerThread = new HandlerThread("pag_strategy", -1);
        handlerThread.start();
        return handlerThread;
    }
}
