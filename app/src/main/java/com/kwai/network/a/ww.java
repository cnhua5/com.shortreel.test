package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.sdk.api.KwaiInitCallback;
import com.kwai.network.sdk.api.SdkConfig;
import com.kwai.network.sdk.core.IKwaiAdSDK;
import p062OO0oOO0o.EnumC1054oOooooOooo;

/* loaded from: classes6.dex */
public class ww extends s<rw, Object, Object> {
    public sw b;

    @Override // com.kwai.network.a.t
    @NonNull
    public String a() {
        return "InitCoreProcess";
    }

    public static /* synthetic */ void a(sw swVar) {
        ((ja) ia.d).b("alliance_sdk_enter_safemode", "");
        swVar.a.c = EnumC1054oOooooOooo.SAFE;
    }

    @Override // com.kwai.network.a.s
    public void a(@Nullable Throwable th) {
        SdkConfig sdkConfig;
        sw swVar = this.b;
        if (swVar == null || (sdkConfig = swVar.a.b) == null) {
            return;
        }
        KwaiInitCallback kwaiInitCallback = sdkConfig.ksInitCallback;
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(th != null ? th.toString() : null);
        kwaiInitCallback.onFail(com.thinkup.expressad.reward.m.o.on, sb.toString());
    }

    @Override // com.kwai.network.a.s
    public void a(@NonNull final sw swVar, @NonNull r rVar) {
        this.b = swVar;
        q7.a(swVar.a.a, new s7() { // from class: com.kwai.network.a.oo000ưoo000ວư
            @Override // com.kwai.network.a.s7
            public final void a() {
                ww.a(swVar);
            }
        });
        ServiceManager.init(swVar.a.a);
        f.b = swVar.a.b;
        ServiceManager.register(IKwaiAdSDK.class, new nw());
        ServiceManager.register(h0.class, new ow());
        rVar.a();
        this.b = null;
    }
}
