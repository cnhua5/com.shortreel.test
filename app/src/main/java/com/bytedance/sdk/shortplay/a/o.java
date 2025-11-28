package com.bytedance.sdk.shortplay.a;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.shortplay.a.k;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.io.IOException;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class o {
    private static final AtomicBoolean a = new AtomicBoolean(false);
    private static final CopyOnWriteArrayList<PSSDK.ActionResultListener> b = new CopyOnWriteArrayList<>();

    /* renamed from: com.bytedance.sdk.shortplay.a.o$1 */
    public static class AnonymousClass1 implements k.a {
        @Override // com.bytedance.sdk.shortplay.a.k.b
        public final void a(IOException iOException) {
            o.a(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
        }

        @Override // com.bytedance.sdk.shortplay.a.k.b
        public final /* bridge */ /* synthetic */ boolean a(Response response, JSONObject jSONObject) {
            return a2(response, jSONObject);
        }

        /* renamed from: a */
        private static boolean a2(Response response, JSONObject jSONObject) throws JSONException {
            int i;
            String strOptString;
            try {
                i = jSONObject.getInt("code");
                strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
                e.a("req.reqId = ", jSONObject.optString("req_id"));
            } catch (Exception e) {
                o.a(new PSSDK.ErrorInfo(-1, e.getMessage()));
            }
            if (i != 0) {
                o.a(new PSSDK.ErrorInfo(i, strOptString));
                d.a(response, i, strOptString);
                return false;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            String string = jSONObject2.getString("access_token");
            long j = jSONObject2.getLong("expire");
            j.b("ac_token", string);
            long jCurrentTimeMillis = System.currentTimeMillis() + j;
            SharedPreferences sharedPreferencesA = j.a();
            if (sharedPreferencesA != null) {
                sharedPreferencesA.edit().putLong("ac_token_et", jCurrentTimeMillis).apply();
            }
            j.b("appid", l.b().appId);
            o.a((PSSDK.ErrorInfo) null);
            return false;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.o$2 */
    public static class AnonymousClass2 extends n.a {
        final /* synthetic */ PSSDK.ActionResultListener a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, PSSDK.ActionResultListener actionResultListener) {
            super(str);
            actionResultListener = actionResultListener;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            o.b(actionResultListener);
        }
    }

    public static void a() {
        String strA = j.a("ac_token", "");
        long jA = j.a("ac_token_et");
        if (TextUtils.isEmpty(strA) || jA - 86400000 < System.currentTimeMillis() || !l.b().appId.equals(j.a("appid", ""))) {
            j.b("ac_token", "");
            a(true, null);
        }
    }

    public static String b() {
        return j.a("ac_token", "");
    }

    private static boolean c() {
        return !TextUtils.isEmpty(j.a("ac_token", "")) && j.a("ac_token_et") > System.currentTimeMillis();
    }

    public static void a(@Nullable PSSDK.ActionResultListener actionResultListener) {
        a(false, actionResultListener);
    }

    public static /* synthetic */ void b(PSSDK.ActionResultListener actionResultListener) throws JSONException {
        if (!a.compareAndSet(false, true)) {
            if (actionResultListener != null) {
                b.add(actionResultListener);
                return;
            }
            return;
        }
        if (actionResultListener != null) {
            b.add(actionResultListener);
        }
        String strA = g.a();
        if (TextUtils.isEmpty(strA)) {
            strA = UUID.randomUUID().toString();
        }
        String strB = h.b();
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String strA2 = h.a(strB, l.b().securityKey, strValueOf, strA);
        JSONObject jSONObjectA = f.a();
        try {
            jSONObjectA.put("nonce", strB);
            jSONObjectA.put("timestamp", strValueOf);
            jSONObjectA.put("uuid", strA);
            jSONObjectA.put(InAppPurchaseMetaData.KEY_SIGNATURE, strA2);
        } catch (Exception unused) {
        }
        k.a().a("/ps/access_token/register", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.o.1
            @Override // com.bytedance.sdk.shortplay.a.k.b
            public final void a(IOException iOException) {
                o.a(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
            }

            @Override // com.bytedance.sdk.shortplay.a.k.b
            public final /* bridge */ /* synthetic */ boolean a(Response response, JSONObject jSONObject) {
                return a2(response, jSONObject);
            }

            /* renamed from: a */
            private static boolean a2(Response response, JSONObject jSONObject) throws JSONException {
                int i;
                String strOptString;
                try {
                    i = jSONObject.getInt("code");
                    strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
                    e.a("req.reqId = ", jSONObject.optString("req_id"));
                } catch (Exception e) {
                    o.a(new PSSDK.ErrorInfo(-1, e.getMessage()));
                }
                if (i != 0) {
                    o.a(new PSSDK.ErrorInfo(i, strOptString));
                    d.a(response, i, strOptString);
                    return false;
                }
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                String string = jSONObject2.getString("access_token");
                long j = jSONObject2.getLong("expire");
                j.b("ac_token", string);
                long jCurrentTimeMillis = System.currentTimeMillis() + j;
                SharedPreferences sharedPreferencesA = j.a();
                if (sharedPreferencesA != null) {
                    sharedPreferencesA.edit().putLong("ac_token_et", jCurrentTimeMillis).apply();
                }
                j.b("appid", l.b().appId);
                o.a((PSSDK.ErrorInfo) null);
                return false;
            }
        }, null);
    }

    public static /* synthetic */ void a(PSSDK.ErrorInfo errorInfo) {
        a.set(false);
        Iterator<PSSDK.ActionResultListener> it = b.iterator();
        while (it.hasNext()) {
            PSSDK.ActionResultListener next = it.next();
            if (errorInfo != null) {
                next.onFail(errorInfo);
            } else {
                next.onSuccess();
            }
        }
        b.clear();
    }

    private static void a(boolean z, @Nullable PSSDK.ActionResultListener actionResultListener) {
        if (z || !c()) {
            n.a(new n.a("register") { // from class: com.bytedance.sdk.shortplay.a.o.2
                final /* synthetic */ PSSDK.ActionResultListener a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(String str, PSSDK.ActionResultListener actionResultListener2) {
                    super(str);
                    actionResultListener = actionResultListener2;
                }

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    o.b(actionResultListener);
                }
            });
        } else if (actionResultListener2 != null) {
            actionResultListener2.onSuccess();
        }
    }
}
