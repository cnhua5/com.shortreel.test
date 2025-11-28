package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.sdk.api.KwaiInitCallback;

/* loaded from: classes6.dex */
public class qw implements p<rw, u<Object>> {
    public final KwaiInitCallback a;

    public qw(@NonNull KwaiInitCallback kwaiInitCallback) {
        this.a = kwaiInitCallback;
    }

    @Override // com.kwai.network.a.p
    public void a() {
    }

    @Override // com.kwai.network.a.p
    public void a(@Nullable u<Object> uVar) {
    }

    @Override // com.kwai.network.a.p
    public void a(@Nullable rw rwVar, @Nullable u<Object> uVar) {
        rw rwVar2 = rwVar;
        KwaiInitCallback kwaiInitCallback = this.a;
        if (kwaiInitCallback != null && rwVar2 != null && rwVar2.d) {
            kwaiInitCallback.onSuccess();
        }
        a0 a0Var = (a0) ServiceManager.get(a0.class);
        if (a0Var == null) {
            nd.c("Alliance-SdkInitCallback", "exceptionGatherer is null.");
        } else {
            a0Var.b();
        }
    }
}
