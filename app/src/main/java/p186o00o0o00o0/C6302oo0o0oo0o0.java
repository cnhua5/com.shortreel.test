package p186o00o0o00o0;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.network.RangersHttpException;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.foundation.o0.on;
import com.thinkup.expressad.videocommon.oo.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oo0o0Ƕoo0o0ƙǶ */
/* loaded from: classes3.dex */
public class C6302oo0o0oo0o0 {

    /* renamed from: oOOooşoOOooವş */
    public static JSONObject f16841oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final C6199O0oooO0ooo f16842oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public String f16843oOooOoOooO = "https://databyterangers.com.cn";

    /* renamed from: oOoooĚoOoooюĚ */
    public final C6210OOo0OOo0 f16844oOooooOooo;

    /* renamed from: o00o0Ʃo00o0శƩ.oo0o0Ƕoo0o0ƙǶ$oOooOęoOooOၑę */
    public class oOooOoOooO implements EventBus.DataFetcher {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ JSONObject f16845oOooOoOooO;

        public oOooOoOooO(JSONObject jSONObject) {
            this.f16845oOooOoOooO = jSONObject;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(this.f16845oOooOoOooO, jSONObject);
            try {
                jSONObject.put(m.ooo, C6302oo0o0oo0o0.this.f16844oOooooOooo.f16547O0o0oO0o0o);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.oo0o0Ƕoo0o0ƙǶ$oOoooĚoOoooюĚ */
    public class C6303oOooooOooo implements EventBus.DataFetcher {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ long f16847O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final /* synthetic */ HttpURLConnection f16848O00ooO00oo;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ String f16850oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final /* synthetic */ byte[] f16851oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ String f16852oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final /* synthetic */ int f16853oOooooOooo;

        public C6303oOooooOooo(String str, int i, byte[] bArr, String str2, long j, HttpURLConnection httpURLConnection) {
            this.f16852oOooOoOooO = str;
            this.f16853oOooooOooo = i;
            this.f16851oOoOoOoO = bArr;
            this.f16850oOOoooOOoo = str2;
            this.f16847O000oO000o = j;
            this.f16848O00ooO00oo = httpURLConnection;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(m.ooo, C6302oo0o0oo0o0.this.f16844oOooooOooo.f16547O0o0oO0o0o);
                jSONObject.put("nid", this.f16852oOooOoOooO);
                jSONObject.put("statusCode", this.f16853oOooooOooo);
                jSONObject.put("responseByte", this.f16851oOoOoOoO);
                jSONObject.put("responseString", this.f16850oOOoooOOoo);
                jSONObject.put("time", this.f16847O000oO000o);
                jSONObject.put(on.mm, C6302oo0o0oo0o0.this.m16630O0OOoO0OOo(this.f16848O00ooO00oo));
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public C6302oo0o0oo0o0(C6210OOo0OOo0 c6210OOo0OOo0) {
        this.f16844oOooooOooo = c6210OOo0OOo0;
        this.f16842oOoOoOoO = new C6199O0oooO0ooo(c6210OOo0OOo0);
    }

    /* renamed from: O00ooťO00ooӂť */
    public static JSONObject m16624O00ooO00oo(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, str);
        jSONObject.put("os", "Android");
        jSONObject.put("os_version", String.valueOf(Build.VERSION.SDK_INT));
        jSONObject.put("sdk_version", "6.17.4");
        jSONObject.put("app_version", str2);
        return jSONObject;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static void m16625O0OooO0Ooo(StringBuilder sb, String str, String str2) {
        if (sb == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        sb.append(sb.toString().indexOf(63) < 0 ? "?" : "&");
        sb.append(str);
        sb.append("=");
        sb.append(Uri.encode(str2));
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static JSONObject m16626O0oO0O0oO0(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("magic_tag", "ss_app_log");
        jSONObject2.put(on.mm, jSONObject);
        jSONObject2.put("_gen_time", System.currentTimeMillis());
        return jSONObject2;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static String m16627oOooooOooo(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        HashMap map = new HashMap(strArr.length);
        for (String str2 : strArr) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                map.put(str2, queryParameter);
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str3 : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str3, (String) map.get(str3));
        }
        return builderBuildUpon.build().toString();
    }

    /* renamed from: O000oŠO000o͗Š */
    public final JSONObject m16628O000oO000o(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            m16632O0o00O0o00(jSONObject);
            return jSONObject;
        } catch (Throwable th) {
            this.f16844oOooooOooo.f16562OoO0OOoO0O.error(11, "JSON handle failed", th, new Object[0]);
            return null;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public JSONObject m16629O0O0oO0O0o(String str, JSONObject jSONObject) {
        Throwable th;
        String str2;
        this.f16844oOooooOooo.f16562OoO0OOoO0O.debug(11, "Start to register to uri:{} with request:{}...", str, jSONObject);
        try {
            str2 = new String(this.f16844oOooooOooo.getNetClient().execute((byte) 1, this.f16842oOoOoOoO.m16408oOooOoOooO(str), jSONObject, m16635oOOoooOOoo(), (byte) 0, true, 60000));
            try {
                this.f16844oOooooOooo.f16562OoO0OOoO0O.debug(11, "request register success: {}", str2);
            } catch (Throwable th2) {
                th = th2;
                this.f16844oOooooOooo.f16562OoO0OOoO0O.error(11, "request register error", th, new Object[0]);
                return m16628O000oO000o(str2);
            }
        } catch (Throwable th3) {
            th = th3;
            str2 = null;
        }
        return m16628O000oO000o(str2);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final JSONObject m16630O0OOoO0OOo(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return null;
        }
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        if (headerFields.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : headerFields.keySet()) {
            if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(str)) {
                try {
                    jSONObject.put(str, headerFields.get(str));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final void m16631O0Oo0O0Oo0(String str, int i, byte[] bArr, String str2, long j, HttpURLConnection httpURLConnection) {
        if (LogUtils.isDisabled()) {
            return;
        }
        LogUtils.sendJsonFetcher("do_request_end", new C6303oOooooOooo(str, i, bArr, str2, j, httpURLConnection));
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final void m16632O0o00O0o00(JSONObject jSONObject) throws JSONException {
        try {
            long jOptLong = jSONObject.optLong("server_time");
            if (jOptLong > 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("server_time", jOptLong);
                jSONObject2.put("local_time", System.currentTimeMillis() / 1000);
                f16841oOOoooOOoo = jSONObject2;
                if (LogUtils.isDisabled()) {
                    return;
                }
                LogUtils.sendJsonFetcher("server_time_sync", new oOooOoOooO(jSONObject2));
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public boolean m16633O0o0OO0o0O(JSONObject jSONObject, String str) {
        this.f16844oOooooOooo.f16562OoO0OOoO0O.debug(11, "Start to send event:{} with cookie:{} to et...", jSONObject, str);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(on.mm, this.f16844oOooooOooo.getHeader());
            if (jSONObject != null) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                jSONObject2.put("event_v3", jSONArray);
            }
        } catch (Throwable th) {
            this.f16844oOooooOooo.f16562OoO0OOoO0O.error(11, "JSON handle failed", th, new Object[0]);
        }
        HashMap mapM16635oOOoooOOoo = m16635oOOoooOOoo();
        mapM16635oOOoooOOoo.put("Cookie", str);
        try {
            String str2 = new String(this.f16844oOooooOooo.getNetClient().execute((byte) 1, this.f16843oOooOoOooO + "/simulator/mobile/log", jSONObject2, mapM16635oOOoooOOoo, (byte) 0, true, 10000));
            if (!new JSONObject(str2).getJSONObject("data").optBoolean("keep", false)) {
                this.f16844oOooooOooo.setRangersEventVerifyEnable(false, str);
            }
            this.f16844oOooooOooo.f16562OoO0OOoO0O.debug(11, "Send event to et with response:{}", str2);
            return true;
        } catch (Throwable th2) {
            this.f16844oOooooOooo.f16562OoO0OOoO0O.error(11, "Post to event verify failed", th2, new Object[0]);
            return false;
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public JSONObject m16634O0o0oO0o0o(String str, JSONObject jSONObject) {
        Exception exc;
        String str2;
        this.f16844oOooooOooo.f16562OoO0OOoO0O.debug(11, "Start to report oaid to uri:{} with request:{}...", str, jSONObject);
        try {
            str2 = new String(this.f16844oOooooOooo.getNetClient().execute((byte) 1, this.f16842oOoOoOoO.m16408oOooOoOooO(str), jSONObject, m16635oOOoooOOoo(), (byte) 0, true, 60000));
            try {
                this.f16844oOooooOooo.f16562OoO0OOoO0O.debug(11, "reportOaid success: {}", str2);
            } catch (Exception e) {
                exc = e;
                this.f16844oOooooOooo.f16562OoO0OOoO0O.error(11, "reportOaid error", exc, new Object[0]);
                return m16628O000oO000o(str2);
            }
        } catch (Exception e2) {
            exc = e2;
            str2 = null;
        }
        return m16628O000oO000o(str2);
    }

    /* renamed from: oOOooşoOOooವş */
    public final HashMap m16635oOOoooOOoo() {
        HashMap map = new HashMap(2);
        InitConfig initConfig = this.f16844oOooooOooo.getInitConfig();
        if (initConfig != null) {
            Map<String, String> httpHeaders = initConfig.getHttpHeaderCallback() != null ? initConfig.getHttpHeaderCallback().get() : initConfig.getHttpHeaders();
            if (httpHeaders != null && !httpHeaders.isEmpty()) {
                map.putAll(httpHeaders);
            }
        }
        return C6199O0oooO0ooo.m16405oOoOoOoO(map, this.f16844oOooooOooo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* renamed from: oOoOŞoOoO๓Ş */
    public final String m16636oOoOoOoO(JSONObject jSONObject, String str, Map map, int i) throws Throwable {
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream;
        byte[] byteArray;
        String strOptString = jSONObject.optString("key");
        String strOptString2 = jSONObject.optString("iv");
        boolean z = true;
        ?? r6 = (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) ? 0 : 1;
        this.f16844oOooooOooo.f16562OoO0OOoO0O.debug("requestWithKeyIv, {}", Boolean.valueOf((boolean) r6));
        byte[] bArrExecute = this.f16844oOooooOooo.getNetClient().execute((byte) 1, str, jSONObject, map, r6, true, i);
        if (r6 == 0) {
            return new String(bArrExecute);
        }
        String str2 = null;
        str2 = null;
        ByteArrayInputStream byteArrayInputStream2 = null;
        if (bArrExecute != null) {
            byte[] bArrM16402O000oO000o = C6199O0oooO0ooo.m16402O000oO000o(bArrExecute, strOptString, strOptString2);
            if (bArrM16402O000oO000o != null) {
                if (bArrM16402O000oO000o.length <= 0) {
                    byteArray = null;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byteArrayInputStream = new ByteArrayInputStream(bArrM16402O000oO000o);
                        try {
                            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i2 = gZIPInputStream.read(bArr);
                                    if (i2 < 0) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i2);
                                }
                            } catch (IOException unused) {
                            } catch (Throwable th) {
                                th = th;
                                byteArrayInputStream2 = byteArrayInputStream;
                                AbstractC6307ooO0OooO0O.m16647O0o00O0o00(gZIPInputStream);
                                AbstractC6307ooO0OooO0O.m16647O0o00O0o00(byteArrayInputStream2);
                                throw th;
                            }
                        } catch (IOException unused2) {
                            gZIPInputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            gZIPInputStream = null;
                        }
                    } catch (IOException unused3) {
                        byteArrayInputStream = null;
                        gZIPInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        gZIPInputStream = null;
                    }
                    AbstractC6307ooO0OooO0O.m16647O0o00O0o00(gZIPInputStream);
                    AbstractC6307ooO0OooO0O.m16647O0o00O0o00(byteArrayInputStream);
                    byteArray = byteArrayOutputStream.toByteArray();
                }
                if (byteArray != null) {
                    str2 = new String(byteArray);
                }
            } else {
                str2 = new String(bArrExecute);
            }
            z = false;
        }
        return z ? new String(this.f16844oOooooOooo.getNetClient().execute((byte) 1, str, jSONObject, map, (byte) 0, true, 60000)) : str2;
    }

    /* renamed from: oOooOęoOooOၑę */
    public int m16637oOooOoOooO(String[] strArr, JSONObject jSONObject, C6322oooooooo c6322oooooooo) {
        int i;
        int responseCode;
        int i2;
        HashMap mapM16635oOOoooOOoo = m16635oOOoooOOoo();
        int length = strArr.length;
        JSONObject jSONObject2 = null;
        int i3 = 0;
        int i4 = 102;
        while (true) {
            if (i3 >= length) {
                i = 200;
                responseCode = i4;
                break;
            }
            try {
                i = 200;
                i2 = i3;
                try {
                    String str = new String(this.f16844oOooooOooo.getNetClient().execute((byte) 1, strArr[i3], jSONObject, mapM16635oOOoooOOoo, (byte) 0, true, 60000));
                    if (TextUtils.isEmpty(str)) {
                        continue;
                    } else {
                        JSONObject jSONObject3 = new JSONObject(str);
                        try {
                            m16632O0o00O0o00(jSONObject3);
                            if (!"ss_app_log".equals(jSONObject3.optString("magic_tag"))) {
                                jSONObject2 = jSONObject3;
                                i4 = 102;
                            } else {
                                if ("success".equals(jSONObject3.optString(PglCryptUtils.KEY_MESSAGE))) {
                                    jSONObject2 = jSONObject3;
                                    responseCode = 200;
                                    break;
                                }
                                i4 = 101;
                                jSONObject2 = jSONObject3;
                            }
                        } catch (Exception e) {
                            e = e;
                            jSONObject2 = jSONObject3;
                            if (e instanceof RangersHttpException) {
                                responseCode = ((RangersHttpException) e).getResponseCode();
                                if (c6322oooooooo.f16918oOoOoOoO.isCongestionControlEnable() && responseCode >= 500 && responseCode < 600) {
                                    if (responseCode == i) {
                                        c6322oooooooo.m16706oOoOoOoO(jSONObject2);
                                        C6277oOO00oOO00 c6277oOO00oOO00 = c6322oooooooo.f16915O0oooO0ooo;
                                        c6277oOO00oOO00.m16579oOoOoOoO(jSONObject2, "blocklist");
                                        c6277oOO00oOO00.m16579oOoOoOoO(jSONObject2, "whitelist");
                                    }
                                    return responseCode;
                                }
                                i4 = responseCode;
                            } else {
                                this.f16844oOooooOooo.f16562OoO0OOoO0O.error(11, "Send to server failed", e, new Object[0]);
                            }
                            i3 = i2 + 1;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                i2 = i3;
                i = 200;
            }
            i3 = i2 + 1;
        }
        if (responseCode == i && jSONObject2 != null) {
            c6322oooooooo.m16706oOoOoOoO(jSONObject2);
            C6277oOO00oOO00 c6277oOO00oOO002 = c6322oooooooo.f16915O0oooO0ooo;
            c6277oOO00oOO002.m16579oOoOoOoO(jSONObject2, "blocklist");
            c6277oOO00oOO002.m16579oOoOoOoO(jSONObject2, "whitelist");
        }
        return responseCode;
    }
}
