package sg.bigo.ads.common.aa;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.kuaishou.weapon.p0.g;
import com.ss.texturerender.TextureRenderKeys;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.d.e;
import sg.bigo.ads.common.utils.r;

/* loaded from: classes8.dex */
public final class b {
    private static int a;
    private static final List<a> b = new CopyOnWriteArrayList();
    private static boolean c = false;
    private static String d = PerfUtils.NATIVE_SECURITY_SESSION_ID;
    private static String e = PerfUtils.NATIVE_SECURITY_SESSION_ID;
    private static int f = 0;
    private static final AtomicBoolean g = new AtomicBoolean(false);
    private static long h = 0;
    private static sg.bigo.ads.common.b i = new sg.bigo.ads.common.b();
    private static boolean j = false;
    private static BroadcastReceiver k = new BroadcastReceiver() { // from class: sg.bigo.ads.common.aa.b.3
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (b.h <= 0 || System.currentTimeMillis() - b.h >= r.a.a(10)) {
                long unused = b.h = System.currentTimeMillis();
                if (intent != null) {
                    b.i.a = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
                    b.i.b = intent.getIntExtra(TextureRenderKeys.KEY_IS_SCALE, -1);
                    b.i.c = intent.getIntExtra("status", -1);
                }
            }
        }
    };

    /* renamed from: sg.bigo.ads.common.aa.b$1 */
    public static class AnonymousClass1 implements e {
        /* JADX WARN: Removed duplicated region for block: B:38:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x005d A[ORIG_RETURN, RETURN] */
        @Override // sg.bigo.ads.common.d.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a(android.content.Context r5, android.content.Intent r6) {
            /*
                r4 = this;
                java.lang.String r5 = r6.getAction()
                boolean r6 = sg.bigo.ads.common.utils.q.a(r5)
                if (r6 == 0) goto Lb
                goto L5d
            Lb:
                int r6 = sg.bigo.ads.common.aa.b.e()
                java.lang.String r0 = "action = "
                java.lang.String r1 = java.lang.String.valueOf(r5)
                java.lang.String r0 = r0.concat(r1)
                r1 = 0
                r2 = 3
                java.lang.String r3 = "DeviceUtil"
                sg.bigo.ads.common.t.a.a(r1, r2, r3, r0)
                r5.getClass()
                java.lang.String r0 = "android.intent.action.SCREEN_OFF"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L39
                java.lang.String r0 = "android.intent.action.USER_PRESENT"
                boolean r5 = r5.equals(r0)
                if (r5 != 0) goto L34
                goto L3b
            L34:
                r5 = 1
            L35:
                sg.bigo.ads.common.aa.b.a(r5)
                goto L3b
            L39:
                r5 = 2
                goto L35
            L3b:
                int r5 = sg.bigo.ads.common.aa.b.e()
                if (r6 == r5) goto L5d
                java.util.List r5 = sg.bigo.ads.common.aa.b.f()
                java.util.Iterator r5 = r5.iterator()
            L49:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L5d
                java.lang.Object r6 = r5.next()
                sg.bigo.ads.common.aa.b$a r6 = (sg.bigo.ads.common.aa.b.a) r6
                int r0 = sg.bigo.ads.common.aa.b.e()
                r6.a(r0)
                goto L49
            L5d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.aa.b.AnonymousClass1.a(android.content.Context, android.content.Intent):void");
        }
    }

    /* renamed from: sg.bigo.ads.common.aa.b$2 */
    public static class AnonymousClass2 implements DisplayManager.DisplayListener {
        final /* synthetic */ DisplayManager a;

        public AnonymousClass2(DisplayManager displayManager) {
            displayManager = displayManager;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            if (i == 0) {
                try {
                    int unused = b.f = displayManager.getDisplay(i).getState();
                } catch (Throwable unused2) {
                }
            }
            sg.bigo.ads.common.t.a.a(0, 3, "DeviceUtil", "onDisplayChanged: " + i + ", sDefaultDisplayState: " + b.f);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }

    /* renamed from: sg.bigo.ads.common.aa.b$3 */
    public static class AnonymousClass3 extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (b.h <= 0 || System.currentTimeMillis() - b.h >= r.a.a(10)) {
                long unused = b.h = System.currentTimeMillis();
                if (intent != null) {
                    b.i.a = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
                    b.i.b = intent.getIntExtra(TextureRenderKeys.KEY_IS_SCALE, -1);
                    b.i.c = intent.getIntExtra("status", -1);
                }
            }
        }
    }

    public interface a {
        void a(int i);
    }

    public static String c(Context context) {
        Resources resources;
        Locale locale;
        return (context == null || (resources = context.getResources()) == null || (locale = resources.getConfiguration().locale) == null) ? "zz" : locale.getCountry();
    }

    public static String d(Context context) {
        if (context == null) {
            return "";
        }
        if (PerfUtils.NATIVE_SECURITY_SESSION_ID.equals(d)) {
            d = "";
            if (!sg.bigo.ads.common.utils.c.a(context, g.c)) {
                return d;
            }
            try {
                d = ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
            } catch (Exception unused) {
            }
        }
        return d;
    }

    public static String f(Context context) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo("com.google.android.webview", 0).versionName;
        } catch (Exception unused) {
            str = "";
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
            return !TextUtils.isEmpty(defaultUserAgent) ? defaultUserAgent.substring(defaultUserAgent.indexOf("Chrome/") + 7, defaultUserAgent.indexOf("Mobile")).trim() : defaultUserAgent;
        } catch (Exception unused2) {
            return str;
        }
    }

    public static void j(Context context) {
        BroadcastReceiver broadcastReceiver;
        if (context == null || (broadcastReceiver = k) == null || !j) {
            return;
        }
        try {
            context.unregisterReceiver(broadcastReceiver);
        } catch (Throwable unused) {
        }
        k = null;
        j = false;
    }

    private static boolean k() {
        for (String str : System.getenv(AndroidStaticDeviceInfoDataSource.ENVIRONMENT_VARIABLE_PATH).split(":")) {
            File file = new File(str);
            if (file.isDirectory() && new File(file, "su").exists()) {
                return true;
            }
        }
        return false;
    }

    public static int l(Context context) {
        int i2 = 4;
        if (context == null) {
            return 4;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager.isActiveNetworkMetered()) {
            int restrictBackgroundStatus = connectivityManager.getRestrictBackgroundStatus();
            i2 = 3;
            if (restrictBackgroundStatus != 1) {
                if (restrictBackgroundStatus != 2) {
                    return restrictBackgroundStatus != 3 ? 0 : 1;
                }
                return 2;
            }
        }
        return i2;
    }

    public static float m(Context context) {
        if (context == null) {
            return 0.0f;
        }
        try {
            if (((AudioManager) context.getSystemService("audio")) != null) {
                return r3.getStreamVolume(3) / r3.getStreamMaxVolume(3);
            }
        } catch (Exception e2) {
            sg.bigo.ads.common.t.a.a(0, "DeviceUtil", "getVolume exception: " + e2.getMessage());
        }
        return 0.0f;
    }

    public static boolean n(Context context) {
        if (context == null) {
            return false;
        }
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            if (accessibilityManager != null) {
                if (accessibilityManager.isEnabled()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            sg.bigo.ads.common.t.a.a(0, "DeviceUtil", "isAccessibilityServiceEnabled exception: " + e2.getMessage());
            return false;
        }
    }

    public static int o(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                return audioManager.getRingerMode();
            }
        } catch (Exception e2) {
            sg.bigo.ads.common.t.a.a(0, "DeviceUtil", "getNotificationMode exception: " + e2.getMessage());
        }
        return 0;
    }

    public static float p(Context context) {
        if (context == null) {
            return 1.0f;
        }
        try {
            Configuration configuration = context.getResources().getConfiguration();
            if (configuration != null) {
                return configuration.fontScale;
            }
        } catch (Exception e2) {
            sg.bigo.ads.common.t.a.a(0, "DeviceUtil", "getFontScale exception: " + e2.getMessage());
        }
        return 1.0f;
    }

    public static int q(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            int i2 = context.getResources().getDisplayMetrics().densityDpi;
            int i3 = DisplayMetrics.DENSITY_DEVICE_STABLE;
            if (i2 > i3) {
                return 1;
            }
            return i2 == i3 ? 0 : 2;
        } catch (Exception e2) {
            sg.bigo.ads.common.t.a.a(0, "DeviceUtil", "getDisplayScale exception: " + e2.getMessage());
            return -1;
        }
    }

    public static int r(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            int i2 = context.getResources().getConfiguration().uiMode & 48;
            if (i2 != 16) {
                return i2 != 32 ? 0 : 2;
            }
            return 1;
        } catch (Exception e2) {
            sg.bigo.ads.common.t.a.a(0, "DeviceUtil", "getThemeMode exception: " + e2.getMessage());
            return 0;
        }
    }

    public static int s(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Throwable th) {
            sg.bigo.ads.common.t.a.a(0, "DeviceUtil", "getTargetSdkVersion exception: " + th.getMessage());
            return 0;
        }
    }

    public static int t(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getApplicationInfo().minSdkVersion;
        } catch (Throwable th) {
            sg.bigo.ads.common.t.a.a(0, "DeviceUtil", "getMinSdkVersion exception: " + th.getMessage());
            return 0;
        }
    }

    public static boolean u(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context) == 0;
        } catch (Throwable unused) {
            sg.bigo.ads.common.t.a.b("DeviceUtil", "Unexpected exception from Play services lib.");
            return false;
        }
    }

    public static long v(Context context) {
        if (context == null) {
            return 0L;
        }
        try {
            return new File(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.sourceDir).length();
        } catch (Throwable th) {
            sg.bigo.ads.common.t.a.a(0, "DeviceUtil", "getApkSize exception: " + th.getMessage());
            return 0L;
        }
    }

    public static boolean w(Context context) {
        if (context == null) {
            return false;
        }
        try {
            Class.forName(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);
            return true;
        } catch (Throwable th) {
            sg.bigo.ads.common.t.a.a(0, "DeviceUtil", "isUnityEnvironment exception: " + th.getMessage());
            return false;
        }
    }

    public static int a(@NonNull Activity activity) {
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        int i2 = activity.getResources().getConfiguration().orientation;
        if (1 == i2) {
            return (rotation == 1 || rotation == 2) ? 9 : 1;
        }
        if (2 == i2) {
            return (rotation == 2 || rotation == 3) ? 8 : 0;
        }
        sg.bigo.ads.common.t.a.a(0, "DeviceUtil", "Unknown orientation. return portrait by default");
        return 9;
    }

    public static String b(Context context) {
        Resources resources;
        Locale locale;
        if (context == null || (resources = context.getResources()) == null || (locale = resources.getConfiguration().locale) == null) {
            return Locale.US.getLanguage();
        }
        String language = locale.getLanguage();
        return language.equals("iw") ? "he" : language.equals(ScarConstants.IN_SIGNAL_KEY) ? "id" : language.equals("ji") ? "yi" : language;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0026, code lost:
    
        r1 = android.os.Build.TAGS;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0028, code lost:
    
        if (r1 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0030, code lost:
    
        if (r1.contains("test-keys") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0037, code lost:
    
        if (k() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0039, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c() {
        /*
            r0 = 0
            java.lang.String r1 = "/system/app/Superuser.apk"
            java.lang.String r2 = "/sbin/su"
            java.lang.String r3 = "/system/bin/su"
            java.lang.String r4 = "/system/xbin/su"
            java.lang.String r5 = "/data/local/xbin/su"
            java.lang.String r6 = "/data/local/bin/su"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2, r3, r4, r5, r6}     // Catch: java.lang.Throwable -> L3a
            r2 = r0
        L12:
            r3 = 6
            if (r2 >= r3) goto L26
            r3 = r1[r2]     // Catch: java.lang.Throwable -> L3a
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L3a
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L3a
            boolean r3 = r4.exists()     // Catch: java.lang.Throwable -> L3a
            if (r3 == 0) goto L23
            goto L39
        L23:
            int r2 = r2 + 1
            goto L12
        L26:
            java.lang.String r1 = android.os.Build.TAGS     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L33
            java.lang.String r2 = "test-keys"
            boolean r1 = r1.contains(r2)     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L33
            goto L39
        L33:
            boolean r1 = k()     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L3a
        L39:
            r0 = 1
        L3a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.aa.b.c():boolean");
    }

    public static boolean d() {
        return true;
    }

    public static String e(Context context) {
        if (context == null) {
            return "";
        }
        if (PerfUtils.NATIVE_SECURITY_SESSION_ID.equals(e)) {
            e = "";
            if (!sg.bigo.ads.common.utils.c.a(context, g.c)) {
                return e;
            }
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                String networkCountryIso = telephonyManager.getNetworkCountryIso();
                e = networkCountryIso;
                if (TextUtils.isEmpty(networkCountryIso)) {
                    e = telephonyManager.getSimCountryIso();
                }
            } catch (Exception unused) {
            }
        }
        return e;
    }

    @WorkerThread
    public static void g(Context context) {
        if (g.getAndSet(true) || context == null || !j()) {
            return;
        }
        sg.bigo.ads.common.t.a.a(0, 3, "DeviceUtil", "Register display listener");
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        displayManager.registerDisplayListener(new DisplayManager.DisplayListener() { // from class: sg.bigo.ads.common.aa.b.2
            final /* synthetic */ DisplayManager a;

            public AnonymousClass2(DisplayManager displayManager2) {
                displayManager = displayManager2;
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayAdded(int i2) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayChanged(int i2) {
                if (i2 == 0) {
                    try {
                        int unused = b.f = displayManager.getDisplay(i2).getState();
                    } catch (Throwable unused2) {
                    }
                }
                sg.bigo.ads.common.t.a.a(0, 3, "DeviceUtil", "onDisplayChanged: " + i2 + ", sDefaultDisplayState: " + b.f);
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayRemoved(int i2) {
            }
        }, null);
    }

    public static sg.bigo.ads.common.b h(Context context) {
        if (!j) {
            i(context);
        }
        return i;
    }

    public static void i(Context context) {
        if (context == null || j) {
            return;
        }
        context.registerReceiver(k, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        j = true;
    }

    private static boolean j() {
        return true;
    }

    public static boolean k(Context context) {
        PowerManager powerManager;
        return (context == null || (powerManager = (PowerManager) context.getSystemService("power")) == null || !powerManager.isPowerSaveMode()) ? false : true;
    }

    public static boolean b() {
        return j() && f == 1;
    }

    public static void a() {
        d = PerfUtils.NATIVE_SECURITY_SESSION_ID;
        e = PerfUtils.NATIVE_SECURITY_SESSION_ID;
    }

    public static synchronized void a(Context context, @NonNull a aVar) {
        if (context != null) {
            try {
                List<a> list = b;
                if (!list.contains(aVar)) {
                    list.add(aVar);
                }
                if (!c) {
                    c = true;
                    sg.bigo.ads.common.t.a.a(0, 3, "DeviceUtil", "registerScreenListener");
                    sg.bigo.ads.common.d.a.a().a(context, new e() { // from class: sg.bigo.ads.common.aa.b.1
                        @Override // sg.bigo.ads.common.d.b
                        public final void a(Context v, Intent v2) {
                            /*
                                this = this;
                                java.lang.String r5 = r6.getAction()
                                boolean r6 = sg.bigo.ads.common.utils.q.a(r5)
                                if (r6 == 0) goto Lb
                                goto L5d
                            Lb:
                                int r6 = sg.bigo.ads.common.aa.b.e()
                                java.lang.String r0 = "action = "
                                java.lang.String r1 = java.lang.String.valueOf(r5)
                                java.lang.String r0 = r0.concat(r1)
                                r1 = 0
                                r2 = 3
                                java.lang.String r3 = "DeviceUtil"
                                sg.bigo.ads.common.t.a.a(r1, r2, r3, r0)
                                r5.getClass()
                                java.lang.String r0 = "android.intent.action.SCREEN_OFF"
                                boolean r0 = r5.equals(r0)
                                if (r0 != 0) goto L39
                                java.lang.String r0 = "android.intent.action.USER_PRESENT"
                                boolean r5 = r5.equals(r0)
                                if (r5 != 0) goto L34
                                goto L3b
                            L34:
                                r5 = 1
                            L35:
                                sg.bigo.ads.common.aa.b.a(r5)
                                goto L3b
                            L39:
                                r5 = 2
                                goto L35
                            L3b:
                                int r5 = sg.bigo.ads.common.aa.b.e()
                                if (r6 == r5) goto L5d
                                java.util.List r5 = sg.bigo.ads.common.aa.b.f()
                                java.util.Iterator r5 = r5.iterator()
                            L49:
                                boolean r6 = r5.hasNext()
                                if (r6 == 0) goto L5d
                                java.lang.Object r6 = r5.next()
                                sg.bigo.ads.common.aa.b$a r6 = (sg.bigo.ads.common.aa.b.a) r6
                                int r0 = sg.bigo.ads.common.aa.b.e()
                                r6.a(r0)
                                goto L49
                            L5d:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.aa.b.AnonymousClass1.a(android.content.Context, android.content.Intent):void");
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        if (a == 0) {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            a = (powerManager == null || powerManager.isScreenOn()) ? 1 : 2;
        }
        return a == 1;
    }
}
