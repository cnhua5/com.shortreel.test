package com.bytedance.sdk.shortplay.a.d;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.a.a.b;
import com.bytedance.sdk.a.a.c;
import com.bytedance.sdk.a.a.d;
import com.bytedance.sdk.shortplay.a.e;
import com.bytedance.sdk.shortplay.a.g;
import com.bytedance.sdk.shortplay.a.h;
import com.bytedance.sdk.shortplay.a.k;
import com.bytedance.sdk.shortplay.a.l;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.a.o;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.mbridge.msdk.foundation.download.Command;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a {
    private static final Random a = new Random();
    private static volatile c b;
    private static String c;
    private static JSONObject d;

    public static int a(String str, int i) {
        b bVar = a(l.a()).a;
        return bVar == null ? i : bVar.a(str, i);
    }

    public static c a(final Context context) {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        c cVar = new c(new d() { // from class: com.bytedance.sdk.shortplay.a.d.a.1
                            private final HashMap<String, String> b = new HashMap<>();
                            private JSONObject c;
                            private long d;

                            @Override // com.bytedance.sdk.a.a.d
                            public final ExecutorService a() {
                                return n.b();
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final Context b() {
                                Context context2 = context;
                                return context2 != null ? context2 : l.a();
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final String c() {
                                return "pssdk_strategy_center";
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final Handler d() {
                                return new Handler(Looper.getMainLooper());
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final String e() {
                                if (!TextUtils.isEmpty(a.c)) {
                                    return a.c;
                                }
                                String str = l.b().appId;
                                k.a();
                                String unused = a.c = Uri.parse(k.a("/ps/shortplay/config")).buildUpon().appendQueryParameter("app_id", str).build().toString();
                                return a.c;
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final JSONObject f() {
                                return this.c;
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final Map<String, String> g() throws JSONException {
                                if (this.d == 0 || SystemClock.elapsedRealtime() - this.d >= 60000) {
                                    this.b.clear();
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
                                        jSONObject.put("app_id", l.b().appId);
                                        jSONObject.put("app_version", g.g());
                                        jSONObject.put("conn_type", com.bytedance.sdk.shortplay.a.e.a.b());
                                        jSONObject.put("device_city", g.h());
                                        jSONObject.put("gaid", g.c());
                                        jSONObject.put("language", g.b());
                                        jSONObject.put("locale_language", g.i());
                                        jSONObject.put("model", Build.MODEL);
                                        jSONObject.put("os", 1);
                                        jSONObject.put("os_version", Build.VERSION.RELEASE);
                                        jSONObject.put("package_name", l.a().getPackageName());
                                        jSONObject.put("sdk_version", "1.7.0.0");
                                        jSONObject.put("time_zone", g.j());
                                        jSONObject.put("ts", System.currentTimeMillis() / 1000);
                                        jSONObject.put("uuid", g.a());
                                        jSONObject.put("vendor", Build.MANUFACTURER);
                                        JSONObject jSONObjectA = k.a(jSONObject);
                                        this.c = jSONObjectA;
                                        if (jSONObjectA != null) {
                                            this.b.put("x-pgli18n", "4");
                                        } else {
                                            String strA = h.a();
                                            this.c = new JSONObject(k.a(jSONObject, strA));
                                            this.b.put("Salt", strA);
                                        }
                                        this.d = SystemClock.elapsedRealtime();
                                        this.b.put("sdk-version", PSSDK.getVersion());
                                        this.b.put("os", "android");
                                        this.b.put(Command.HTTP_HEADER_USER_AGENT, g.d());
                                        String strB = o.b();
                                        if (!TextUtils.isEmpty(strB)) {
                                            this.b.put("accesstoken", strB);
                                        }
                                    } catch (Exception e) {
                                        e.a("", e);
                                    }
                                }
                                return this.b;
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final JSONObject a(JSONObject jSONObject) {
                                try {
                                    return new JSONObject(k.a(jSONObject.toString(), this.b.get("Salt"), l.b().appId)).getJSONObject("data");
                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        });
                        b = cVar;
                        cVar.c = new com.bytedance.sdk.a.a.a() { // from class: com.bytedance.sdk.shortplay.a.d.a.2
                            private long a;

                            @Override // com.bytedance.sdk.a.a.a
                            public final void a() {
                                this.a = SystemClock.elapsedRealtime();
                            }

                            @Override // com.bytedance.sdk.a.a.a
                            public final void b() throws JSONException {
                                JSONObject unused = a.d = null;
                                b(0, null);
                            }

                            private void b(int i, String str) throws JSONException {
                                if (this.a == 0) {
                                    return;
                                }
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("url", a.c);
                                    jSONObject.put("duration", SystemClock.elapsedRealtime() - this.a);
                                    this.a = 0L;
                                    if (TextUtils.isEmpty(str)) {
                                        i = 0;
                                    } else {
                                        jSONObject.put("error_msg", str);
                                    }
                                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                                } catch (JSONException unused) {
                                }
                                com.bytedance.sdk.shortplay.a.d.a("request_monitor", jSONObject);
                            }

                            @Override // com.bytedance.sdk.a.a.a
                            public final void a(int i, String str) throws JSONException {
                                b(i, str);
                            }
                        };
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (TextUtils.isEmpty(o.b())) {
                o.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.d.a.3
                    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                    public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    }

                    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                    public final void onSuccess() {
                        a.b.a();
                    }
                });
            } else {
                b.a();
            }
        }
        return b;
    }

    public static String a(String str, String str2) {
        b bVar = a(l.a()).a;
        return bVar == null ? str2 : bVar.a(str, str2);
    }

    public static boolean a(String str) {
        if (d == null) {
            String strA = a("event_report_rate", "{\"request_monitor\":10}");
            if (!TextUtils.isEmpty(strA)) {
                try {
                    d = new JSONObject(strA);
                } catch (Exception unused) {
                }
            }
        }
        if (d == null) {
            d = new JSONObject();
        }
        int iOptInt = d.optInt(str, 100);
        return iOptInt >= 100 || a.nextInt(100) + 1 <= iOptInt;
    }
}
