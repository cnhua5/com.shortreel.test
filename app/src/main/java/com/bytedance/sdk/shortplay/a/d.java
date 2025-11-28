package com.bytedance.sdk.shortplay.a;

import android.os.Build;
import androidx.annotation.Nullable;
import com.alex.AlexMaxConst;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.applog.IDataObserver;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.thinkup.basead.webtemplet.o.m;
import com.thinkup.core.api.TUAdConst;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class d {
    public static IAppLogInstance a;
    static String b;

    /* renamed from: com.bytedance.sdk.shortplay.a.d$1 */
    public static class AnonymousClass1 implements IDataObserver {
        @Override // com.bytedance.applog.IDataObserver
        public final void onAbVidsChange(String str, String str2) {
        }

        @Override // com.bytedance.applog.IDataObserver
        public final void onIdLoaded(String str, String str2, String str3) {
            g.a(str);
        }

        @Override // com.bytedance.applog.IDataObserver
        public final void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
        }

        @Override // com.bytedance.applog.IDataObserver
        public final void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
        }

        @Override // com.bytedance.applog.IDataObserver
        public final void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
            g.a(str2);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.d$2 */
    public static class AnonymousClass2 implements a {
        final /* synthetic */ JSONObject a;

        public AnonymousClass2(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.shortplay.a.d.a
        public final JSONObject a() {
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.d$3 */
    public static class AnonymousClass3 implements a {
        final /* synthetic */ JSONObject a;
        final /* synthetic */ ShortPlay b;

        public AnonymousClass3(JSONObject jSONObject, ShortPlay shortPlay) {
            jSONObject = jSONObject;
            shortPlay = shortPlay;
        }

        @Override // com.bytedance.sdk.shortplay.a.d.a
        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = jSONObject;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("category_id", d.a(shortPlay.categories));
                jSONObject.put("shortplay_id", shortPlay.id);
                jSONObject.put("shortplay_language", shortPlay.language);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.d$4 */
    public static class AnonymousClass4 extends n.a {
        final /* synthetic */ a a;
        final /* synthetic */ ShortPlay b;
        final /* synthetic */ i c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str, a aVar, ShortPlay shortPlay, i iVar, String str2) {
            super(str);
            aVar = aVar;
            shortPlay = shortPlay;
            iVar = iVar;
            str = str2;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            a aVar = aVar;
            JSONObject jSONObjectA = aVar != null ? aVar.a() : null;
            if (jSONObjectA == null) {
                jSONObjectA = new JSONObject();
            }
            ShortPlay shortPlay = shortPlay;
            if (shortPlay != null) {
                try {
                    jSONObjectA.put("category_id", d.a(shortPlay.categories));
                    jSONObjectA.put("shortplay_id", shortPlay.id);
                    jSONObjectA.put("shortplay_language", shortPlay.language);
                    jSONObjectA.put("s_type", shortPlay.sType);
                    jSONObjectA.put("tags", d.b(shortPlay.tags));
                } catch (JSONException unused) {
                }
            }
            i iVar = iVar;
            if (iVar != null) {
                try {
                    jSONObjectA.put("shortplay_index", iVar.b.index);
                    jSONObjectA.put("vid", iVar.b.vid);
                    jSONObjectA.put("country", iVar.b.country);
                } catch (JSONException unused2) {
                }
            }
            try {
                jSONObjectA.put("android_os_version_int", Build.VERSION.SDK_INT);
                jSONObjectA.put("os_version", Build.VERSION.RELEASE);
                jSONObjectA.put("conn_type", com.bytedance.sdk.shortplay.a.e.a.b());
                jSONObjectA.put("language", g.b());
                jSONObjectA.put("device_model", Build.MODEL);
                jSONObjectA.put("vendor", Build.MANUFACTURER);
                jSONObjectA.put("os", "android");
                jSONObjectA.put("site_id", l.b().appId);
                jSONObjectA.put("vod_app_id", l.b().vodAppId);
                jSONObjectA.put("user_id", l.b().userId);
                jSONObjectA.put("sdk_version", "1.7.0.0");
                jSONObjectA.put("session_id", d.b);
                jSONObjectA.put("ua", g.d());
                jSONObjectA.put("vod_sdk_version", s.a());
                jSONObjectA.put("vod_device_id", TTVideoEngine.getDeviceID());
                jSONObjectA.put("applog_did", g.a());
                jSONObjectA.put("gaid", g.c());
                if (!jSONObjectA.has("country")) {
                    jSONObjectA.put("country", g.f());
                }
                jSONObjectA.put("app_version", g.g());
                jSONObjectA.put("event_id", UUID.randomUUID());
            } catch (Exception unused3) {
            }
            d.a.onEventV3(str, jSONObjectA);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.d$5 */
    public static class AnonymousClass5 implements a {
        final /* synthetic */ int a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;

        public AnonymousClass5(int i, long j, String str) {
            i = i;
            j = j;
            str = str;
        }

        @Override // com.bytedance.sdk.shortplay.a.d.a
        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("reason", i);
                jSONObject.put("duration", j);
                jSONObject.put("action_id", str);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.d$6 */
    public static class AnonymousClass6 implements a {
        final /* synthetic */ int a;
        final /* synthetic */ String b;

        public AnonymousClass6(int i, String str) {
            i = i;
            str = str;
        }

        @Override // com.bytedance.sdk.shortplay.a.d.a
        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("slide", i);
                jSONObject.put("action_id", str);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.d$7 */
    public static class AnonymousClass7 implements a {
        public AnonymousClass7() {
        }

        @Override // com.bytedance.sdk.shortplay.a.d.a
        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", error.code);
                jSONObject.put("internal_code", error.internalCode);
                jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, error.description);
                jSONObject.put("domain", error.domain);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.d$8 */
    public static class AnonymousClass8 implements a {
        final /* synthetic */ String b;

        public AnonymousClass8(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.shortplay.a.d.a
        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("activity", revenueInfo.revenueType.type);
                jSONObject.put(AlexMaxConst.KEY_REVENUE, revenueInfo.dollars);
                jSONObject.put("currency", revenueInfo.currency);
                jSONObject.put("adn_name", revenueInfo.adnName);
                jSONObject.put("action_id", str);
                jSONObject.put("reason", revenueInfo.aboutUnlock ? 1 : 2);
                PSSDK.RevenueInfo.AdFormat adFormat = revenueInfo.adFormat;
                if (adFormat != null) {
                    jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, adFormat.type);
                }
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.d$9 */
    public static class AnonymousClass9 implements a {
        final /* synthetic */ int b;
        final /* synthetic */ String c;

        public AnonymousClass9(int i, String str) {
            i = i;
            str = str;
        }

        @Override // com.bytedance.sdk.shortplay.a.d.a
        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", response.request().url().getUrl());
                jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                jSONObject.put("error_msg", str);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    public interface a {
        JSONObject a();
    }

    public static /* synthetic */ String a(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortPlay.ShortPlayCategory shortPlayCategory = (ShortPlay.ShortPlayCategory) it.next();
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(shortPlayCategory.id);
        }
        return sb.toString();
    }

    public static /* synthetic */ String b(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortPlay.Tag tag = (ShortPlay.Tag) it.next();
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(tag.id);
        }
        return sb.toString();
    }

    public static void a(int i, long j, String str, i iVar) {
        a(m.o.no, iVar, (ShortPlay) null, new a() { // from class: com.bytedance.sdk.shortplay.a.d.5
            final /* synthetic */ int a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;

            public AnonymousClass5(int i2, long j2, String str2) {
                i = i2;
                j = j2;
                str = str2;
            }

            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("reason", i);
                    jSONObject.put("duration", j);
                    jSONObject.put("action_id", str);
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void a(int i, String str, i iVar) {
        a("player_slide", iVar, (ShortPlay) null, new a() { // from class: com.bytedance.sdk.shortplay.a.d.6
            final /* synthetic */ int a;
            final /* synthetic */ String b;

            public AnonymousClass6(int i2, String str2) {
                i = i2;
                str = str2;
            }

            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("slide", i);
                    jSONObject.put("action_id", str);
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void a(String str, @Nullable i iVar, @Nullable ShortPlay shortPlay, @Nullable a aVar) {
        if (com.bytedance.sdk.shortplay.a.d.a.a(str)) {
            if (shortPlay == null) {
                shortPlay = iVar != null ? iVar.a : null;
            }
            n.a(new n.a("log") { // from class: com.bytedance.sdk.shortplay.a.d.4
                final /* synthetic */ a a;
                final /* synthetic */ ShortPlay b;
                final /* synthetic */ i c;
                final /* synthetic */ String d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(String str2, a aVar2, ShortPlay shortPlay2, i iVar2, String str3) {
                    super(str2);
                    aVar = aVar2;
                    shortPlay = shortPlay2;
                    iVar = iVar2;
                    str = str3;
                }

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    a aVar2 = aVar;
                    JSONObject jSONObjectA = aVar2 != null ? aVar2.a() : null;
                    if (jSONObjectA == null) {
                        jSONObjectA = new JSONObject();
                    }
                    ShortPlay shortPlay2 = shortPlay;
                    if (shortPlay2 != null) {
                        try {
                            jSONObjectA.put("category_id", d.a(shortPlay2.categories));
                            jSONObjectA.put("shortplay_id", shortPlay.id);
                            jSONObjectA.put("shortplay_language", shortPlay.language);
                            jSONObjectA.put("s_type", shortPlay.sType);
                            jSONObjectA.put("tags", d.b(shortPlay.tags));
                        } catch (JSONException unused) {
                        }
                    }
                    i iVar2 = iVar;
                    if (iVar2 != null) {
                        try {
                            jSONObjectA.put("shortplay_index", iVar2.b.index);
                            jSONObjectA.put("vid", iVar.b.vid);
                            jSONObjectA.put("country", iVar.b.country);
                        } catch (JSONException unused2) {
                        }
                    }
                    try {
                        jSONObjectA.put("android_os_version_int", Build.VERSION.SDK_INT);
                        jSONObjectA.put("os_version", Build.VERSION.RELEASE);
                        jSONObjectA.put("conn_type", com.bytedance.sdk.shortplay.a.e.a.b());
                        jSONObjectA.put("language", g.b());
                        jSONObjectA.put("device_model", Build.MODEL);
                        jSONObjectA.put("vendor", Build.MANUFACTURER);
                        jSONObjectA.put("os", "android");
                        jSONObjectA.put("site_id", l.b().appId);
                        jSONObjectA.put("vod_app_id", l.b().vodAppId);
                        jSONObjectA.put("user_id", l.b().userId);
                        jSONObjectA.put("sdk_version", "1.7.0.0");
                        jSONObjectA.put("session_id", d.b);
                        jSONObjectA.put("ua", g.d());
                        jSONObjectA.put("vod_sdk_version", s.a());
                        jSONObjectA.put("vod_device_id", TTVideoEngine.getDeviceID());
                        jSONObjectA.put("applog_did", g.a());
                        jSONObjectA.put("gaid", g.c());
                        if (!jSONObjectA.has("country")) {
                            jSONObjectA.put("country", g.f());
                        }
                        jSONObjectA.put("app_version", g.g());
                        jSONObjectA.put("event_id", UUID.randomUUID());
                    } catch (Exception unused3) {
                    }
                    d.a.onEventV3(str, jSONObjectA);
                }
            });
        }
    }

    public static void a(String str, JSONObject jSONObject) {
        a(str, (i) null, (ShortPlay) null, new a() { // from class: com.bytedance.sdk.shortplay.a.d.2
            final /* synthetic */ JSONObject a;

            public AnonymousClass2(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() {
                return jSONObject;
            }
        });
    }

    public static void a(Response response, int i, String str) {
        a("request_server_error", (i) null, (ShortPlay) null, new a() { // from class: com.bytedance.sdk.shortplay.a.d.9
            final /* synthetic */ int b;
            final /* synthetic */ String c;

            public AnonymousClass9(int i2, String str2) {
                i = i2;
                str = str2;
            }

            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", response.request().url().getUrl());
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                    jSONObject.put("error_msg", str);
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }
}
