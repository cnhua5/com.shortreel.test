package com.kwai.network.library.adnet.service.net;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.browser.trusted.sharing.ShareTarget;
import com.kwai.network.a.e0;
import com.kwai.network.a.p6;
import com.kwai.network.a.w6;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: classes6.dex */
public class OkHttpNetWorkService implements e0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final OkHttpClient f13294oOooOoOooO = new OkHttpClient.Builder().build();

    @Override // com.kwai.network.a.e0
    public String a() {
        return w6.a();
    }

    @Override // com.kwai.network.a.e0
    public void a(final e0.c cVar, final e0.b bVar) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        RequestBody requestBodyCreate;
        String strA = w6.a(cVar);
        String strA2 = w6.a(strA, cVar);
        MediaType mediaType = MediaType.parse("application/json;charset=UTF-8");
        HttpUrl.Builder builderNewBuilder = HttpUrl.parse(strA).newBuilder();
        if (ShareTarget.METHOD_POST.equals(cVar.e())) {
            p6 p6Var = (p6) cVar;
            if (p6Var.f != null) {
                builderNewBuilder = HttpUrl.parse(strA2).newBuilder();
                requestBodyCreate = RequestBody.create(mediaType, p6Var.f);
            } else {
                requestBodyCreate = RequestBody.create(mediaType, TextUtils.isEmpty(cVar.c()) ? "" : cVar.c());
            }
        } else {
            requestBodyCreate = null;
        }
        Request.Builder builderMethod = new Request.Builder().url(builderNewBuilder.build()).method(cVar.e(), requestBodyCreate);
        for (Map.Entry<String, String> entry : ((p6) cVar).a.entrySet()) {
            builderMethod.header(entry.getKey(), entry.getValue());
        }
        this.f13294oOooOoOooO.newCall(builderMethod.build()).enqueue(new Callback(this) { // from class: com.kwai.network.library.adnet.service.net.OkHttpNetWorkService.1
            @Override // okhttp3.Callback
            @Keep
            public void onFailure(@NonNull Call call, @NonNull IOException iOException) {
                e0.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(cVar, (Exception) iOException, new e0.b.a(-1));
                }
            }

            @Override // okhttp3.Callback
            @Keep
            public void onResponse(@NonNull Call call, @NonNull Response response) {
                e0.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(cVar, (e0.c) response.body().string(), new e0.b.a(response.code()));
                }
            }
        });
    }
}
