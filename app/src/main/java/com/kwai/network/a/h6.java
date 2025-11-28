package com.kwai.network.a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.provider.Settings;
import android.system.ErrnoException;
import android.system.Os;
import android.system.StructStat;
import android.system.StructTimespec;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.sdk.api.SdkConfig;
import com.kwai.network.sdk.core.KwaiCustomController;
import java.io.File;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public class h6 {
    public static String A = null;
    public static long B = 0;
    public static TelephonyManager C = null;
    public static WifiManager D = null;
    public static JSONArray E = null;
    public static SdkConfig F = f.b;
    public static final List<String> G = Arrays.asList("a5f5faddde9e9f02", "8e17f7422b35fbea", "b88c3c236923d9d9", "cb36bf76cca443d0", "5d4e49ed381836c5", "cffa38e9136f93e9", "62bd2daa59ea0173", "b7aad49a2d5bc5d9", "f2138912c5e5dd5c", "330a1e81a2bf9f31", "59c0f432ccbef844", "521376155e535f39", "aa5ec6ce14abd680", "5522a09bb500d82f", "6dfe4a96800edfb4", "ecc9a2dded8cdf72", "399f868043955b11", "34dc327c00dbff94", "d1b4e3862c309f8b", "68bdbf71f863ccac", "01558dd995085a35", "351174200a06da52", "fa0988506c76ff4b", "8eb8ef823312c61a", "a72e81be65c4638b", "416d15a015c8f324", "474086ea2d737519", "befdddf908c8d749", "780ee58a6f57aab6", "cfe86fa07cae3601", "704ff4d1534f0ff4", "9298b9e9bbd7cdea", "7b634c42f236c6e8", "11eacf22b9ceab7d", "2941a4f39eec5864", "87d134dc5ba45550", "fdd2313bb1750eb9", "6560ef232d8424bb", "5d876286e1064482", "f66fefb916f4962d", "7baf82d0ac49f596", "57748921d8d88ed4", "120cd57f1a50b8f5", "e164f9610ddd9fc8", "6256f0e8da6389de", "bcb22df712476416", "714fa9aff63f7adb", "cb8252e4da7cf610", "e18f649aa80e140c", "966790a9db5ea8d8", "e1769e681af901dd", "d23f2574a60964a4", "d717e6298d3c9cb2", "f5ea5e8ba730864e", "a8a0a223d1a42232", "6675a4f231f5c8db", "3edb7c2103e5c75a", "8ce6a9a216b326c4", "af606153eb3be0a7", "7ae255c3d760c920", "e50e94c40048c5fd", "55009bca30f9dc4c", "c37566487909214a", "891b74f7e534d14a", "726e190aae663525", "df473127d30fb669", "bfbcc646d92dfd48", "a4a1954c44751936", "da4a44a3d7c4d8be", "5ff5bca4a775dd30", "14917461e1917c53", "14ce20d0a80955fa", "a56a63de4d3f3d39", "f780246adc7bd556", "3495a541aea0da72", "f7f205ce47fed2a5", "f52db3f434279c3a", "dca17088c97dee5e", "dd53a8b3a2a4ccc0", "52e07629290d45e4", "cda522b0f8f50d9a", "b85a1c8bcd51d82c", "e344a00cd3f5e93a", "fa59d8a66d7bdd88", "68fb1f1393a216e8", "4c30ab1fb10af181", "b1376e0578099143", "88752f72d8d305fd", "fddf20078d27bf3c", "dab2120bffa2be8c", "c7c8dde481793471", "e4b1bdbcabfc284d");
    public static String a = "unknown";
    public static String b = "";
    public static boolean c = false;
    public static int d = 0;
    public static boolean e = false;
    public static String f = "";
    public static String g = null;
    public static String h = null;
    public static boolean i = false;
    public static long j = 0;
    public static String k = null;
    public static String l = null;
    public static String m = null;
    public static String n = null;
    public static String o = null;
    public static long p = -1;
    public static String q = "";
    public static String r = "";
    public static String s = "";
    public static int t;
    public static float u;
    public static float v;
    public static float w;
    public static float x;
    public static String y;
    public static String z;

    public static Boolean a(Context context) {
        try {
            if (((AccessibilityManager) context.getSystemService("accessibility")).isEnabled()) {
                return Boolean.TRUE;
            }
        } catch (Exception e2) {
            nd.b("SystemUtils", "getAccessibility_enabled error", e2);
        }
        return Boolean.FALSE;
    }

    public static List<String> b(Context context) {
        try {
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = ((AccessibilityManager) context.getSystemService("accessibility")).getEnabledAccessibilityServiceList(16);
            ArrayList arrayList = new ArrayList();
            Iterator<AccessibilityServiceInfo> it = enabledAccessibilityServiceList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
            return arrayList;
        } catch (Exception e2) {
            nd.b("SystemUtils", "getAccessibility_enabled error", e2);
            return null;
        }
    }

    public static boolean c(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            try {
                if (str.charAt(i2) != '0') {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static int d(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        nd.a("SystemUtils", "getAudioVolume: null");
        return 0;
    }

    public static long e(Context context) {
        SdkConfig sdkConfig = F;
        if ((sdkConfig != null && sdkConfig.enableCoppaMode) || !d6.c()) {
            return 0L;
        }
        try {
            return ((BatteryManager) context.getApplicationContext().getSystemService("batterymanager")).getLongProperty(4);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static Boolean f() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        int i2 = 0;
        while (i2 < 5) {
            try {
            } catch (Exception unused) {
            }
            if (new File(strArr[i2] + "su").exists()) {
                return Boolean.TRUE;
            }
            i2++;
        }
        return Boolean.FALSE;
    }

    public static float g(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            nd.a("SystemUtils", "getCurrentVolume null");
            return 0.0f;
        }
        try {
            int streamVolume = audioManager.getStreamVolume(3);
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamMaxVolume == 0) {
                return 0.0f;
            }
            return streamVolume / streamMaxVolume;
        } catch (Exception e2) {
            nd.a("SystemUtils", "getCurrentVolume error", e2);
            return 0.0f;
        }
    }

    public static String h() {
        if (TextUtils.isEmpty(s)) {
            try {
                s = "" + System.getProperty("http.agent");
            } catch (Throwable th) {
                nd.b("SystemUtils", "getUserAgent error", th);
            }
        }
        if (TextUtils.isEmpty(s)) {
            s = "";
        }
        return s;
    }

    public static int i(Context context) {
        SdkConfig sdkConfig = F;
        if (sdkConfig != null && sdkConfig.enableCoppaMode) {
            return -1;
        }
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness");
        } catch (Exception e2) {
            nd.d(e2);
            return -1;
        }
    }

    public static boolean j(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e2) {
            nd.b("SystemUtils", "isAppDebuggable", e2);
            return false;
        }
    }

    public static Boolean k(Context context) {
        Network activeNetwork;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                return Boolean.valueOf(networkCapabilities != null && networkCapabilities.hasTransport(4));
            }
            return Boolean.FALSE;
        } catch (Exception e2) {
            nd.b("SystemUtils", "getVpnStatus error", e2);
            return Boolean.FALSE;
        }
    }

    public static String a() {
        SdkConfig sdkConfig = F;
        return (sdkConfig == null || !sdkConfig.enableCoppaMode) ? h8.a() : "";
    }

    public static boolean b(String str) {
        return TextUtils.isEmpty(str) || str.equals("02:00:00:00:00:00");
    }

    @SuppressLint({"HardwareIds"})
    public static String c(Context context) {
        KwaiCustomController kwaiCustomController;
        SdkConfig sdkConfig = F;
        if (sdkConfig != null && sdkConfig.enableCoppaMode) {
            return "";
        }
        if (!TextUtils.isEmpty(f) || context == null || i) {
            return f;
        }
        if (f.g()) {
            try {
                SdkConfig sdkConfig2 = f.b;
                if (sdkConfig2 != null && (kwaiCustomController = sdkConfig2.mKwaiCustomController) != null) {
                    return kwaiCustomController.getAndroidId();
                }
            } catch (Throwable unused) {
            }
            return "";
        }
        if (!d6.a()) {
            return f;
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            f = string;
            if (!c(string)) {
                f = "";
            }
        } catch (Exception unused2) {
        }
        if (TextUtils.isEmpty(f)) {
            i = true;
        }
        return f;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:60|62|116|63|(1:78)(13:114|68|(1:70)|73|80|(2:82|83)|112|85|(1:87)(4:118|91|(2:94|(1:96))(1:93)|97)|101|(2:103|104)|106|(2:108|109)(2:110|111))|79|80|(0)|112|85|(0)(0)|101|(0)|106|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00b2, code lost:
    
        com.kwai.network.a.nd.a("SystemUtils", "getNetworkCountryIso Exception", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x006e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0099 A[Catch: Exception -> 0x006e, TRY_LEAVE, TryCatch #0 {Exception -> 0x006e, blocks: (B:85:0x0062, B:87:0x0068, B:101:0x0093, B:103:0x0099, B:100:0x008e, B:91:0x0070, B:97:0x0088, B:94:0x0075, B:96:0x007b), top: B:112:0x0062, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0044 A[Catch: Exception -> 0x0036, TRY_LEAVE, TryCatch #2 {Exception -> 0x0036, blocks: (B:63:0x0005, B:65:0x000b, B:80:0x003e, B:82:0x0044, B:75:0x0030, B:78:0x0038, B:68:0x0012, B:70:0x0016, B:73:0x0029), top: B:116:0x0005, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0068 A[Catch: Exception -> 0x006e, TRY_LEAVE, TryCatch #0 {Exception -> 0x006e, blocks: (B:85:0x0062, B:87:0x0068, B:101:0x0093, B:103:0x0099, B:100:0x008e, B:91:0x0070, B:97:0x0088, B:94:0x0075, B:96:0x007b), top: B:112:0x0062, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String d() {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.h6.d():java.lang.String");
    }

    public static String e() {
        String strA;
        SdkConfig sdkConfig = F;
        if (sdkConfig != null && sdkConfig.enableCoppaMode) {
            return "";
        }
        try {
        } catch (Exception e2) {
            nd.d(e2);
        }
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        String string = null;
        if (ServiceManager.getContext() == null) {
            strA = null;
        } else {
            strA = o8.a("kwaiadsdk_pref", "and_id", (String) null);
            t8.a(strA, "kwaiadsdk_pref", "and_id");
        }
        if (!TextUtils.isEmpty(strA)) {
            String str = "ID_" + strA;
            g = str;
            return str;
        }
        String strC = c(ServiceManager.getContext());
        if (!TextUtils.isEmpty(strC) && !G.contains(strC.toLowerCase(Locale.US)) && c(strC)) {
            String str2 = "ID_" + strC;
            g = str2;
            return str2;
        }
        try {
            String hexString = Long.toHexString(new Random(System.currentTimeMillis()).nextLong());
            StringBuilder sb = new StringBuilder();
            while (sb.length() + hexString.length() < 16) {
                sb.append('0');
            }
            sb.append(hexString);
            string = sb.toString();
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(string)) {
            g = "ID_" + string;
            if (ServiceManager.getContext() != null && ServiceManager.getContext() != null) {
                t8.a("kwaiadsdk_pref", "and_id", string, true);
            }
            return g;
        }
        return "ID_";
    }

    public static String f(Context context) {
        try {
            int intExtra = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("plugged", -1);
            return intExtra != 1 ? intExtra != 2 ? intExtra != 4 ? "未充电或未知类型" : "无线充电" : "USB充电" : "交流充电";
        } catch (Exception e2) {
            nd.b("SystemUtils", "getChargingType error", e2);
            return "";
        }
    }

    public static synchronized String g() {
        try {
            if (f.f == null) {
                f.b("");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f.f;
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    public static synchronized String h(@Nullable Context context) {
        SdkConfig sdkConfig;
        KwaiCustomController kwaiCustomController;
        SdkConfig sdkConfig2;
        KwaiCustomController kwaiCustomController2;
        SdkConfig sdkConfig3 = F;
        if (sdkConfig3 != null && sdkConfig3.enableCoppaMode) {
            return "";
        }
        if (!TextUtils.isEmpty(b) || context == null || c) {
            return b;
        }
        try {
            sdkConfig2 = f.b;
        } catch (Throwable unused) {
        }
        boolean z2 = (sdkConfig2 == null || (kwaiCustomController2 = sdkConfig2.mKwaiCustomController) == null) ? false : !kwaiCustomController2.canUseMacAddress();
        if (z2) {
            try {
                sdkConfig = f.b;
            } catch (Throwable unused2) {
            }
            String macAddress = (sdkConfig == null || (kwaiCustomController = sdkConfig.mKwaiCustomController) == null) ? "" : kwaiCustomController.getMacAddress();
            b = macAddress;
            return macAddress;
        }
        if (!d6.f()) {
            return b;
        }
        if (!(context.checkCallingOrSelfPermission(com.kuaishou.weapon.p0.g.d) == 0)) {
            return b;
        }
        try {
            if (D == null) {
                D = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            }
            WifiInfo connectionInfo = D.getConnectionInfo();
            if (connectionInfo != null) {
                b = connectionInfo.getMacAddress();
            }
            if (b(b)) {
                Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    NetworkInterface networkInterface = (NetworkInterface) it.next();
                    if (networkInterface != null && "wlan0".equals(networkInterface.getName())) {
                        byte[] hardwareAddress = networkInterface.getHardwareAddress();
                        if (hardwareAddress != null && hardwareAddress.length != 0) {
                            StringBuilder sb = new StringBuilder();
                            for (byte b2 : hardwareAddress) {
                                sb.append(String.format("%02X:", Byte.valueOf(b2)));
                            }
                            if (sb.length() > 0) {
                                sb.deleteCharAt(sb.length() - 1);
                            }
                            b = sb.toString();
                        }
                    }
                }
            }
            if (b(b)) {
                b = m8.a(Runtime.getRuntime().exec("cat /sys/class/net/wlan0/address ").getInputStream());
            }
            if (!b(b)) {
                b = b.toUpperCase(Locale.US);
            }
        } catch (Exception unused3) {
            c = true;
        }
        c = b(b);
        return b;
    }

    public static String i() {
        try {
            return new String(f.d(new String(f.d("Wkdsa2JXUTE="))));
        } catch (Exception unused) {
            return "";
        }
    }

    public static JSONArray j() {
        PackageManager packageManager;
        SdkConfig sdkConfig;
        KwaiCustomController kwaiCustomController;
        try {
            sdkConfig = f.b;
        } catch (Throwable unused) {
        }
        if (((sdkConfig == null || (kwaiCustomController = sdkConfig.mKwaiCustomController) == null) ? false : !kwaiCustomController.canReadInstalledPackages()) || !d6.b() || (packageManager = ServiceManager.getContext().getApplicationContext().getPackageManager()) == null) {
            return null;
        }
        List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(0);
        ArrayList arrayList = new ArrayList();
        Iterator<ApplicationInfo> it = installedApplications.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().packageName);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new JSONArray((Collection) arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void k() {
        /*
            android.content.Context r0 = com.kuaishou.commercial.utility.ioc.ServiceManager.getContext()     // Catch: java.lang.Exception -> L62
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Exception -> L62
            if (r0 == 0) goto L5f
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Exception -> L62
            boolean r1 = com.kwai.network.a.w8.a(r0, r1)     // Catch: java.lang.Exception -> L62
            if (r1 == 0) goto L5f
            java.lang.String r1 = "android.permission.READ_PHONE_STATE"
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Exception -> L62
            boolean r1 = com.kwai.network.a.w8.a(r0, r1)     // Catch: java.lang.Exception -> L62
            if (r1 != 0) goto L23
            goto L5f
        L23:
            android.net.NetworkInfo r1 = com.kwai.network.a.r8.a(r0)     // Catch: java.lang.Exception -> L5f
            if (r1 == 0) goto L5f
            boolean r2 = r1.isConnected()     // Catch: java.lang.Exception -> L5f
            if (r2 == 0) goto L5f
            int r1 = r1.getType()     // Catch: java.lang.Exception -> L5f
            r2 = 1
            if (r2 != r1) goto L39
            r0 = 100
            goto L60
        L39:
            android.content.Context r1 = r0.getApplicationContext()     // Catch: java.lang.Exception -> L5f
            java.lang.String r2 = "phone"
            java.lang.Object r1 = r1.getSystemService(r2)     // Catch: java.lang.Exception -> L5f
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch: java.lang.Exception -> L5f
            if (r1 == 0) goto L5f
            int r1 = r1.getNetworkType()     // Catch: java.lang.Exception -> L5f
            int r0 = com.kwai.network.a.r8.a(r0, r1)     // Catch: java.lang.Exception -> L5f
            r1 = 20
            if (r0 == r1) goto L5d
            switch(r0) {
                case 1: goto L5b;
                case 2: goto L5b;
                case 3: goto L59;
                case 4: goto L5b;
                case 5: goto L59;
                case 6: goto L59;
                case 7: goto L5b;
                case 8: goto L59;
                case 9: goto L59;
                case 10: goto L59;
                case 11: goto L5b;
                case 12: goto L59;
                case 13: goto L57;
                case 14: goto L59;
                case 15: goto L59;
                case 16: goto L5b;
                default: goto L56;
            }
        L56:
            goto L5f
        L57:
            r0 = 4
            goto L60
        L59:
            r0 = 3
            goto L60
        L5b:
            r0 = 2
            goto L60
        L5d:
            r0 = 5
            goto L60
        L5f:
            r0 = 0
        L60:
            com.kwai.network.a.h6.t = r0     // Catch: java.lang.Exception -> L62
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.h6.k():void");
    }

    public static String a(String str) throws ErrnoException {
        String strValueOf;
        String strValueOf2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int i2 = Build.VERSION.SDK_INT;
        try {
            StructStat structStatStat = Os.stat(str);
            if (structStatStat == null) {
                return "";
            }
            if (i2 < 27) {
                long j2 = structStatStat.st_atime;
                return j2 == 0 ? "" : String.valueOf(j2);
            }
            StructTimespec structTimespec = structStatStat.st_atim;
            if (structTimespec == null) {
                strValueOf2 = "";
                strValueOf = strValueOf2;
            } else {
                strValueOf = String.valueOf(structTimespec.tv_sec);
                strValueOf2 = String.valueOf(structStatStat.st_atim.tv_nsec);
            }
            return strValueOf + com.thinkup.core.common.n.mo.on0 + strValueOf2;
        } catch (Exception e2) {
            nd.b(e2);
            return "";
        }
    }

    public static long b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = w5.b;
        return (j2 <= 0 || w5.a >= j2) ? w5.f : w5.f + (jCurrentTimeMillis - j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.view.MotionEvent r8) {
        /*
            if (r8 != 0) goto L3
            return
        L3:
            int r0 = r8.getAction()
            java.lang.String r1 = ","
            if (r0 == 0) goto L4d
            r2 = 1
            if (r0 == r2) goto L1e
            r2 = 2
            if (r0 == r2) goto L12
            goto L53
        L12:
            float r0 = r8.getRawX()
            com.kwai.network.a.h6.w = r0
            float r0 = r8.getRawY()
            com.kwai.network.a.h6.x = r0
        L1e:
            float r8 = r8.getRawY()
            com.kwai.network.a.h6.v = r8
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = com.kwai.network.a.h6.B
            long r4 = r2 - r4
            r6 = 300(0x12c, double:1.48E-321)
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto L4a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            float r0 = com.kwai.network.a.h6.u
            r8.append(r0)
            r8.append(r1)
            float r0 = com.kwai.network.a.h6.v
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            com.kwai.network.a.h6.A = r8
        L4a:
            com.kwai.network.a.h6.B = r2
            goto L53
        L4d:
            float r8 = r8.getRawX()
            com.kwai.network.a.h6.u = r8
        L53:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            float r0 = com.kwai.network.a.h6.u
            r8.append(r0)
            r8.append(r1)
            float r0 = com.kwai.network.a.h6.v
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            com.kwai.network.a.h6.y = r8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            float r0 = com.kwai.network.a.h6.w
            r8.append(r0)
            r8.append(r1)
            float r0 = com.kwai.network.a.h6.x
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            com.kwai.network.a.h6.z = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.h6.a(android.view.MotionEvent):void");
    }

    public static long c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = w5.a;
        return (j2 <= 0 || w5.b >= j2) ? w5.e : w5.e + (jCurrentTimeMillis - j2);
    }
}
