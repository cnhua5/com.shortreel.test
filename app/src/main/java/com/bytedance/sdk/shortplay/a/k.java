package com.bytedance.sdk.shortplay.a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.pglcrypt.MVCryptUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.shortplay.a.b;
import com.bytedance.sdk.shortplay.api.PSSDK;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.EventListener;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class k {
    public static final MediaType a = MediaType.parse("application/json;charset=utf-8");
    private static volatile k c;
    final OkHttpClient b;

    /* renamed from: com.bytedance.sdk.shortplay.a.k$1 */
    public class AnonymousClass1 implements EventListener.Factory {
        public AnonymousClass1() {
        }

        @Override // okhttp3.EventListener.Factory
        @NonNull
        public final EventListener create(@NonNull Call call) {
            return new com.bytedance.sdk.shortplay.a.b.c();
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.k$2 */
    public class AnonymousClass2 implements Callback {
        final /* synthetic */ a a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;
        final /* synthetic */ String e;
        final /* synthetic */ JSONObject f;
        final /* synthetic */ d g;

        public AnonymousClass2(a aVar, String str, String str2, boolean z, String str3, JSONObject jSONObject, d dVar) {
            aVar = aVar;
            str = str;
            str = str2;
            z = z;
            str = str3;
            jSONObject = jSONObject;
            dVar = dVar;
        }

        @Override // okhttp3.Callback
        public final void onFailure(@NonNull Call call, @NonNull IOException iOException) {
            aVar.a(iOException);
        }

        @Override // okhttp3.Callback
        public final void onResponse(@NonNull Call call, @NonNull Response response) {
            a aVar;
            IOException iOException;
            if (aVar != null) {
                int iCode = response.code();
                if (iCode != 200) {
                    aVar = aVar;
                    iOException = new IOException("response httpCode is ".concat(String.valueOf(iCode)));
                } else {
                    try {
                        String strString = response.body().string();
                        String strA = k.a(strString, str, str);
                        if (strA == null) {
                            aVar.a(new IOException("response body is null"));
                            return;
                        }
                        JSONObject jSONObject = new JSONObject(strA);
                        if (z) {
                            int iOptInt = jSONObject.optInt("code");
                            String strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
                            if (iOptInt == 10014 || iOptInt == 10015) {
                                com.bytedance.sdk.shortplay.a.d.a(response, iOptInt, strOptString);
                                k.this.a(str, jSONObject, aVar, false, dVar);
                                return;
                            }
                        }
                        if (aVar.a(response, jSONObject)) {
                            com.bytedance.sdk.shortplay.a.b.a.a().a(response, strString);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        b.InterfaceC0232b interfaceC0232b = com.bytedance.sdk.shortplay.a.b.b;
                        if (interfaceC0232b != null) {
                            interfaceC0232b.a("response parse fail", "NetClient", th);
                        } else {
                            com.bytedance.sdk.shortplay.a.b.c = new b.a("response parse fail", "NetClient", th);
                        }
                        aVar = aVar;
                        iOException = new IOException(th);
                    }
                }
                aVar.a(iOException);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.k$3 */
    public class AnonymousClass3 implements Callback {
        final /* synthetic */ c a;

        public AnonymousClass3(c cVar) {
            cVar = cVar;
        }

        @Override // okhttp3.Callback
        public final void onFailure(@NonNull Call call, @NonNull IOException iOException) {
            cVar.a(iOException);
        }

        @Override // okhttp3.Callback
        public final void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
            if (cVar != null) {
                int iCode = response.code();
                if (iCode != 200) {
                    cVar.a(new IOException("response code is ".concat(String.valueOf(iCode))));
                    return;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody == null) {
                    cVar.a(new IOException("response body is null"));
                } else {
                    cVar.a(response, responseBodyBody.string());
                }
            }
        }
    }

    public interface a extends b<JSONObject> {
    }

    public interface b<T> {
        void a(IOException iOException);

        boolean a(Response response, T t);
    }

    public interface c extends b<String> {
    }

    public enum d {
        LIST("list"),
        SEARCH(AppLovinEventTypes.USER_EXECUTED_SEARCH),
        DETAIL("detail"),
        CATEGORY("category");

        public final String e;

        d(String str) {
            this.e = str;
        }
    }

    private k() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.b = builder.callTimeout(10L, timeUnit).connectTimeout(10L, timeUnit).readTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).addInterceptor(new com.bytedance.sdk.shortplay.a.b.a()).eventListenerFactory(new EventListener.Factory() { // from class: com.bytedance.sdk.shortplay.a.k.1
            public AnonymousClass1() {
            }

            @Override // okhttp3.EventListener.Factory
            @NonNull
            public final EventListener create(@NonNull Call call) {
                return new com.bytedance.sdk.shortplay.a.b.c();
            }
        }).build();
    }

    public static k a() {
        if (c == null) {
            synchronized (k.class) {
                try {
                    if (c == null) {
                        c = new k();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static String a(String str) {
        return com.bytedance.sdk.shortplay.a.d.a.a("app_request_host", "https://api.dramaverses.com") + str;
    }

    public static String a(String str, String str2, String str3) throws JSONException {
        byte[] bArrB;
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
        int iOptInt = jSONObject.optInt("cypher", -1);
        if (iOptInt == 4) {
            MVCryptUtils.a();
            Object obj = MVCryptUtils.a(string).second;
            return obj != null ? (String) obj : "";
        }
        if (iOptInt == 0) {
            return string;
        }
        g.b(str + ", " + str2 + "/" + str3);
        return (TextUtils.isEmpty(str2) || (bArrB = com.bytedance.sdk.shortplay.a.a.b(Base64.decode(string, 0), h.a(str2))) == null) ? str : new String(bArrB);
    }

    @Nullable
    public static String a(JSONObject jSONObject, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strEncodeToString = Base64.encodeToString(com.bytedance.sdk.shortplay.a.a.a(jSONObject.toString().getBytes(), h.a(str)), 0);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, strEncodeToString);
            return jSONObject2.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    @Nullable
    public static JSONObject a(JSONObject jSONObject) {
        Object obj;
        try {
            MVCryptUtils.a();
            Pair<Integer, JSONObject> pairA = MVCryptUtils.a(jSONObject);
            if (((Integer) pairA.first).intValue() != 0 || (obj = pairA.second) == null) {
                return null;
            }
            return (JSONObject) obj;
        } catch (Throwable th) {
            e.a("", th);
            return null;
        }
    }

    public final void a(String str, JSONObject jSONObject, a aVar, d dVar) throws JSONException {
        a(str, jSONObject, aVar, true, dVar);
    }

    public void a(String str, JSONObject jSONObject, a aVar, boolean z, d dVar) throws JSONException {
        String string;
        String str2;
        JSONObject jSONObjectA;
        String str3 = l.b().appId;
        Request.Builder builderUrl = new Request.Builder().url(Uri.parse(a(str)).buildUpon().appendQueryParameter("app_id", str3).build().toString());
        if (!z || (jSONObjectA = a(jSONObject)) == null) {
            string = null;
        } else {
            builderUrl.header("x-pgli18n", "4");
            string = jSONObjectA.toString();
        }
        if (string == null) {
            String strA = h.a();
            String strA2 = a(jSONObject, strA);
            builderUrl.header("Salt", strA);
            g.b(strA2 + ", " + strA + "/" + str3);
            str2 = strA;
            string = strA2;
        } else {
            str2 = "";
        }
        if (string == null) {
            string = jSONObject.toString();
        }
        builderUrl.header("sdk-version", PSSDK.getVersion()).header("os", "android").post(RequestBody.create(string, a));
        if (dVar == d.LIST || dVar == d.DETAIL || dVar == d.SEARCH || dVar == d.CATEGORY) {
            builderUrl.tag((Class<? super Class>) com.bytedance.sdk.shortplay.a.b.b.class, (Class) new com.bytedance.sdk.shortplay.a.b.b(dVar.e, jSONObject));
        }
        String strB = o.b();
        if (!TextUtils.isEmpty(strB)) {
            builderUrl.header("accesstoken", strB);
        }
        this.b.newCall(builderUrl.build()).enqueue(new Callback() { // from class: com.bytedance.sdk.shortplay.a.k.2
            final /* synthetic */ a a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ boolean d;
            final /* synthetic */ String e;
            final /* synthetic */ JSONObject f;
            final /* synthetic */ d g;

            public AnonymousClass2(a aVar2, String str22, String str32, boolean z2, String str4, JSONObject jSONObject2, d dVar2) {
                aVar = aVar2;
                str = str22;
                str = str32;
                z = z2;
                str = str4;
                jSONObject = jSONObject2;
                dVar = dVar2;
            }

            @Override // okhttp3.Callback
            public final void onFailure(@NonNull Call call, @NonNull IOException iOException) {
                aVar.a(iOException);
            }

            @Override // okhttp3.Callback
            public final void onResponse(@NonNull Call call, @NonNull Response response) {
                a aVar2;
                IOException iOException;
                if (aVar != null) {
                    int iCode = response.code();
                    if (iCode != 200) {
                        aVar2 = aVar;
                        iOException = new IOException("response httpCode is ".concat(String.valueOf(iCode)));
                    } else {
                        try {
                            String strString = response.body().string();
                            String strA3 = k.a(strString, str, str);
                            if (strA3 == null) {
                                aVar.a(new IOException("response body is null"));
                                return;
                            }
                            JSONObject jSONObject2 = new JSONObject(strA3);
                            if (z) {
                                int iOptInt = jSONObject2.optInt("code");
                                String strOptString = jSONObject2.optString(PglCryptUtils.KEY_MESSAGE);
                                if (iOptInt == 10014 || iOptInt == 10015) {
                                    com.bytedance.sdk.shortplay.a.d.a(response, iOptInt, strOptString);
                                    k.this.a(str, jSONObject, aVar, false, dVar);
                                    return;
                                }
                            }
                            if (aVar.a(response, jSONObject2)) {
                                com.bytedance.sdk.shortplay.a.b.a.a().a(response, strString);
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            b.InterfaceC0232b interfaceC0232b = com.bytedance.sdk.shortplay.a.b.b;
                            if (interfaceC0232b != null) {
                                interfaceC0232b.a("response parse fail", "NetClient", th);
                            } else {
                                com.bytedance.sdk.shortplay.a.b.c = new b.a("response parse fail", "NetClient", th);
                            }
                            aVar2 = aVar;
                            iOException = new IOException(th);
                        }
                    }
                    aVar2.a(iOException);
                }
            }
        });
    }
}
