package com.kwai.network.a;

import android.text.TextUtils;
import com.kwai.network.a.e0;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J(\u0010\u0005\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u0002H\u0007\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/kwai/network/sdk/core/network/service/NetworkServiceDelegate;", "Lcom/kuaishou/overseas/ads/service/INetworkService;", "()V", "getCurrentHost", "", "post", "", "T", "request", "Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;", TextureRenderKeys.KEY_IS_CALLBACK, "Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback;", "adCore_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class jv implements e0 {

    public static final class a implements Runnable {
        public final /* synthetic */ e0.c a;
        public final /* synthetic */ kv b;

        public a(e0.c cVar, kv kvVar) {
            this.a = cVar;
            this.b = kvVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            e0.c cVar = this.a;
            if (cVar != null && !TextUtils.isEmpty("")) {
                ((p6) cVar).a.put("trace-context", "{\"laneId\":\"\"}");
            }
            e0 e0VarA = u6.b.a();
            if (e0VarA == null) {
                nd.c("NetworkService", "network service is null");
                return;
            }
            try {
                e0VarA.a(this.a, this.b);
            } catch (Throwable th) {
                nd.b("NetworkService", "network service post error", th);
                kv kvVar = this.b;
                e0.c cVar2 = this.a;
                RuntimeException runtimeException = new RuntimeException(th);
                kvVar.getClass();
                kv.d++;
                kv.c++;
                nd.c("NetworkService", "onNetWorkException " + runtimeException.getMessage());
                kvVar.a(cVar2, (Exception) runtimeException, new e0.b.a(-1));
                kvVar.a("onFailure", cVar2, runtimeException);
            }
        }
    }

    @Override // com.kwai.network.a.e0
    @NotNull
    public String a() {
        e0 e0VarA = u6.b.a();
        if (e0VarA == null) {
            nd.c("NetworkService", "network service is null");
            return "";
        }
        String strA = e0VarA.a();
        Intrinsics.checkNotNullExpressionValue(strA, "networkService.getCurrentHost()");
        return strA;
    }

    @Override // com.kwai.network.a.e0
    public <T> void a(@Nullable e0.c cVar, @Nullable e0.b<T> bVar) {
        k8.a.submit(new a(cVar, new kv(bVar)));
    }
}
