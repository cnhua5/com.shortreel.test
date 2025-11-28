package com.bytedance.sdk.shortplay.a;

import android.os.Build;
import androidx.annotation.Nullable;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.MonitorCrash;
import com.bytedance.sdk.shortplay.a.n;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.foundation.o0.on;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class b {
    static String a;
    static InterfaceC0232b b;
    static a c;
    static MonitorCrash d;
    static boolean e;

    /* renamed from: com.bytedance.sdk.shortplay.a.b$1 */
    public static class AnonymousClass1 implements AttachUserData {
        @Override // com.apm.insight.AttachUserData
        @Nullable
        public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
            HashMap map = new HashMap();
            map.put("vod_sdk_ver", s.a());
            return map;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.b$2 */
    public static class AnonymousClass2 implements InterfaceC0232b {
        @Override // com.bytedance.sdk.shortplay.a.b.InterfaceC0232b
        public final void a(String str, String str2, Throwable th) {
            b.d.reportCustomErr(str, str2, th);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.b$3 */
    public static class AnonymousClass3 extends n.a {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, String strA22) {
            super(str);
            str = strA22;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.a(str);
        }
    }

    public static class a {
        public final String a;
        public final String b;
        public final Throwable c;

        public a(String str, String str2, Throwable th) {
            this.a = str;
            this.b = str2;
            this.c = th;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.b$b */
    public interface InterfaceC0232b {
        void a(String str, String str2, Throwable th);
    }

    public static void a(String str) {
        e = true;
        f.a(b(str), "https://pangolin16.sgsnssdk.com/monitor/collect/c/session?version_code=1.7.0.0&device_platform=android&aid=10000003");
    }

    private static JSONObject b(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("sdk_version", "1.7.0.0");
            jSONObject3.put("host_app_id", a);
            jSONObject2.putOpt("custom", jSONObject3);
            jSONObject2.put("os", "Android");
            jSONObject2.put("os_version", Build.VERSION.RELEASE);
            jSONObject2.put("device_model", Build.MODEL);
            jSONObject2.put("device_brand", Build.BRAND);
            jSONObject2.put("sdk_version_name", "0.0.5");
            jSONObject2.put("channel", "release");
            jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, "10000003");
            jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, 1700);
            jSONObject2.put("bd_did", str);
            jSONObject.putOpt(on.mm, jSONObject2);
            jSONObject.putOpt("local_time", Long.valueOf(System.currentTimeMillis()));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject().put("local_time_ms", System.currentTimeMillis()));
            jSONObject.putOpt("launch", jSONArray);
            return jSONObject;
        } catch (JSONException e2) {
            e.a("apm body build exception", e2);
            return jSONObject;
        }
    }
}
