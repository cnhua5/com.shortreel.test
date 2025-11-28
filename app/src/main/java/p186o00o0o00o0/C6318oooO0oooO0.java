package p186o00o0o00o0;

import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.webkit.ProxyConfig;
import com.bytedance.applog.IExtraParams;
import com.bytedance.applog.Level;
import com.bytedance.applog.util.SensitiveUtils;
import com.bytedance.bdtracker.O00ooO00oo;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oooO0ȊoooO0ຼȊ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6318oooO0oooO0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final oOooOoOooO[] f16879oOoOoOoO = {new oOooOoOooO(TTVideoEngineInterface.PLAY_API_KEY_APPID, TTVideoEngineInterface.PLAY_API_KEY_APPID, String.class), new oOooOoOooO("google_aid", "google_aid", String.class), new oOooOoOooO("carrier", "carrier", String.class), new oOooOoOooO("sim_region", "sim_region", String.class), new oOooOoOooO("device_id", "device_id", String.class), new oOooOoOooO("bd_did", "bd_did", String.class), new oOooOoOooO("install_id", "iid", String.class), new oOooOoOooO("clientudid", "clientudid", String.class), new oOooOoOooO("app_name", "app_name", String.class), new oOooOoOooO("app_version", "version_name", String.class), new oOooOoOooO(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, Integer.class), new oOooOoOooO("manifest_version_code", "manifest_version_code", Integer.class), new oOooOoOooO(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, Integer.class), new oOooOoOooO("sdk_version_code", "sdk_version_code", Integer.class)};

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public volatile IExtraParams f16880oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6210OOo0OOo0 f16881oOooooOooo;

    /* renamed from: o00o0Ʃo00o0శƩ.oooO0ȊoooO0ຼȊ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final Class f16882oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f16883oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final String f16884oOooooOooo;

        public oOooOoOooO(String str, String str2, Class cls) {
            this.f16883oOooOoOooO = str;
            this.f16884oOooooOooo = str2;
            this.f16882oOoOoOoO = cls;
        }
    }

    public C6318oooO0oooO0(C6210OOo0OOo0 c6210OOo0OOo0) {
        this.f16881oOooooOooo = c6210OOo0OOo0;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String[] m16680oOOoooOOoo(com.bytedance.bdtracker.C2763oOooooOooo r7, org.json.JSONObject r8, int r9) {
        /*
            r6 = this;
            com.bytedance.applog.UriConfig r7 = r7.m6964O0oooO0ooo()
            r0 = 0
            r1 = 1
            if (r9 == 0) goto L21
            if (r9 == r1) goto Ld
            java.lang.String[] r7 = new java.lang.String[r0]
            goto L25
        Ld:
            java.lang.String r9 = r7.getBusinessUri()
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 != 0) goto L21
            java.lang.String[] r9 = new java.lang.String[r1]
            java.lang.String r7 = r7.getBusinessUri()
            r9[r0] = r7
            r7 = r9
            goto L25
        L21:
            java.lang.String[] r7 = r7.getSendUris()
        L25:
            int r9 = r7.length
            java.lang.String[] r2 = new java.lang.String[r9]
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r3 = r6.f16881oOooooOooo
            boolean r3 = r3.f16565OoOO0OoOO0
        L2c:
            if (r0 >= r9) goto L5e
            r4 = r7[r0]
            r2[r0] = r4
            if (r3 == 0) goto L49
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = r2[r0]
            r4.append(r5)
            java.lang.String r5 = "?tt_data=a"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r2[r0] = r4
        L49:
            r4 = r2[r0]
            com.bytedance.applog.Level r5 = com.bytedance.applog.Level.L1
            java.lang.String r4 = r6.m16683oOooooOooo(r8, r4, r1, r5)
            r2[r0] = r4
            java.lang.String[] r5 = p186o00o0o00o0.C6199O0oooO0ooo.f16446oOoOoOoO
            java.lang.String r4 = p186o00o0o00o0.C6302oo0o0oo0o0.m16627oOooooOooo(r4, r5)
            r2[r0] = r4
            int r0 = r0 + 1
            goto L2c
        L5e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6318oooO0oooO0.m16680oOOoooOOoo(com.bytedance.bdtracker.oOoooĚoOoooюĚ, org.json.JSONObject, int):java.lang.String[]");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m16681oOoOoOoO(JSONObject jSONObject, boolean z, Map map, Level level) {
        HashMap<String, String> extraParams;
        Application application = this.f16881oOooooOooo.f16548O0oO0O0oO0;
        if (application == null || map == null || level == null) {
            return;
        }
        map.put("_rticket", String.valueOf(System.currentTimeMillis()));
        map.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "android");
        if (z) {
            map.put("ssmix", "a");
        }
        if (TextUtils.isEmpty(o000o000.f16676oOooOoOooO)) {
            DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
            int i = displayMetrics == null ? 0 : displayMetrics.widthPixels;
            DisplayMetrics displayMetrics2 = application.getResources().getDisplayMetrics();
            int i2 = displayMetrics2 == null ? 0 : displayMetrics2.heightPixels;
            if (i > 0 && i2 > 0) {
                o000o000.f16676oOooOoOooO = i + ProxyConfig.MATCH_ALL_SCHEMES + i2;
            }
        }
        String str = o000o000.f16676oOooOoOooO;
        if (!TextUtils.isEmpty(str)) {
            map.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, str);
        }
        if (o000o000.f16677oOooooOooo == -1) {
            o000o000.f16677oOooooOooo = application.getApplicationContext().getResources().getDisplayMetrics().densityDpi;
        }
        int i3 = o000o000.f16677oOooooOooo;
        if (i3 > 0) {
            map.put("dpi", String.valueOf(i3));
        }
        map.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, Build.MODEL);
        map.put("device_brand", Build.BRAND);
        map.put("language", application.getResources().getConfiguration().locale.getLanguage());
        map.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        String strSubstring = Build.VERSION.RELEASE;
        if (strSubstring != null && strSubstring.length() > 10) {
            strSubstring = strSubstring.substring(0, 10);
        }
        map.put("os_version", strSubstring);
        String strM6920oOooooOooo = O00ooO00oo.m6920oOooooOooo(application, false);
        if (!TextUtils.isEmpty(strM6920oOooooOooo)) {
            map.put("ac", strM6920oOooooOooo);
        }
        int i4 = 0;
        while (true) {
            oOooOoOooO[] ooooooooooArr = f16879oOoOoOoO;
            extraParams = null;
            if (i4 >= ooooooooooArr.length) {
                break;
            }
            oOooOoOooO oooooooooo = ooooooooooArr[i4];
            Object objM16682oOooOoOooO = m16682oOooOoOooO(jSONObject, oooooooooo.f16883oOooOoOooO, null, oooooooooo.f16882oOoOoOoO);
            if (objM16682oOooOoOooO != null) {
                map.put(oooooooooo.f16884oOooooOooo, objM16682oOooOoOooO.toString());
            }
            i4++;
        }
        String str2 = (String) m16682oOooOoOooO(jSONObject, "tweaked_channel", "", String.class);
        if (TextUtils.isEmpty(str2)) {
            str2 = (String) m16682oOooOoOooO(jSONObject, "channel", "", String.class);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("channel", str2);
        }
        String str3 = (String) m16682oOooOoOooO(jSONObject, "cdid", null, String.class);
        if (!TextUtils.isEmpty(str3)) {
            map.put("cdid", str3);
        }
        AbstractC6191O0o0oO0o0o.m16372oOooooOooo();
        SensitiveUtils.appendSensitiveParams(this, jSONObject, map, true, level);
        if (level == Level.L0) {
            String str4 = (String) m16682oOooOoOooO(jSONObject, "openudid", null, String.class);
            if (!TextUtils.isEmpty(str4)) {
                map.put("openudid", str4);
            }
        }
        this.f16881oOooooOooo.getAppContext();
        try {
            if (this.f16880oOooOoOooO != null) {
                extraParams = this.f16880oOooOoOooO.getExtraParams(level);
            }
            if (extraParams == null || extraParams.isEmpty()) {
                return;
            }
            for (Map.Entry<String, String> entry : extraParams.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value) && !map.containsKey(key)) {
                        map.put(key, value);
                    }
                }
            }
        } catch (Throwable th) {
            this.f16881oOooooOooo.f16562OoO0OOoO0O.error(11, "Add extra params failed.", th, new Object[0]);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Object m16682oOooOoOooO(JSONObject jSONObject, String str, Object obj, Class cls) {
        Object objCast;
        if (jSONObject == null) {
            return this.f16881oOooooOooo.getHeaderValue(str, obj, cls);
        }
        Object objOpt = jSONObject.opt(str);
        if (objOpt == null || cls == null) {
            objCast = null;
        } else {
            try {
                objCast = cls.cast(objOpt);
            } catch (Throwable th) {
                this.f16881oOooooOooo.f16562OoO0OOoO0O.error(11, "Cast type failed.", th, new Object[0]);
            }
        }
        return objCast == null ? obj : objCast;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String m16683oOooooOooo(JSONObject jSONObject, String str, boolean z, Level level) {
        if (this.f16881oOooooOooo.f16548O0oO0O0oO0 == null || TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        HashMap map = new HashMap();
        m16681oOoOoOoO(jSONObject, z, map, level);
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (!queryParameterNames.contains(str2) && !TextUtils.isEmpty(str3)) {
                builderBuildUpon.appendQueryParameter(str2, (String) entry.getValue());
            }
        }
        return builderBuildUpon.build().toString();
    }
}
