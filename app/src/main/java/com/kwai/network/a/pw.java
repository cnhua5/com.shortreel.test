package com.kwai.network.a;

import com.kwai.network.sdk.api.KwaiInitCallback;
import p272oOOoOO.oOoOoOoO;

/* loaded from: classes6.dex */
public class pw implements KwaiInitCallback {
    public final KwaiInitCallback a;

    public pw(KwaiInitCallback kwaiInitCallback) {
        this.a = kwaiInitCallback;
    }

    public /* synthetic */ void a(int i) {
        oOoOoOoO ooooooooA = f6.a(i, null);
        this.a.onFail(ooooooooA.m18116oOooOoOooO(), ooooooooA.m18117oOooooOooo());
    }

    @Override // com.kwai.network.sdk.api.KwaiInitCallback
    public void onFail(final int i, String str) {
        try {
            if (this.a != null) {
                k8.b.post(new Runnable() { // from class: com.kwai.network.a.o000oƣo000o০ƣ
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f13198oOOoooOOoo.a(i);
                    }
                });
            }
            nd.d("KsInitCallbackDelegate", "onFail:code " + i + " ,msg:" + str);
            ((ja) ia.d).b("alliance_sdk_init_error", "{\"errorCode\":\"" + i + "\"}");
        } catch (Exception e) {
            nd.b(e);
        }
    }

    @Override // com.kwai.network.sdk.api.KwaiInitCallback
    public void onSuccess() {
        try {
            final KwaiInitCallback kwaiInitCallback = this.a;
            if (kwaiInitCallback != null) {
                kwaiInitCallback.getClass();
                k8.b.post(new Runnable() { // from class: com.kwai.network.a.o000OƢo000OཱƢ
                    @Override // java.lang.Runnable
                    public final void run() {
                        kwaiInitCallback.onSuccess();
                    }
                });
            }
            nd.d("KsInitCallbackDelegate", "onSuccess");
            ((ja) ia.d).a("alliance_sdk_init_success", "");
        } catch (Exception e) {
            nd.b(e);
        }
    }
}
