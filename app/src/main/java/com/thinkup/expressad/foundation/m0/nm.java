package com.thinkup.expressad.foundation.m0;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.kuaishou.weapon.p0.g;
import java.util.Arrays;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"NewApi"})
/* loaded from: classes7.dex */
public final class nm extends o0 {
    private static int m = -1;
    private static String m0 = "";
    private static String mm = "";
    private static String mn = "";
    private static int mo = 0;
    private static int n = -1;
    private static int n0 = -1;
    private static int nm = 0;
    private static String nn = "";
    private static String no = "";
    private static final String o = "SameDiTool";
    private static int o0 = -1;
    private static int o00 = 0;
    private static String om = "";
    private static String on = "";
    private static String oo = "";

    /* renamed from: com.thinkup.expressad.foundation.m0.nm$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context o;

        public AnonymousClass1(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o0.o(context);
        }
    }

    /* renamed from: com.thinkup.expressad.foundation.m0.nm$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Context o;

        public AnonymousClass2(Context context) {
            this.o = context;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"MissingPermission"})
        public final void run() {
            Context context;
            ConnectivityManager connectivityManager;
            try {
                if (com.thinkup.core.common.n.o0n.m().n("network_type")) {
                    return;
                }
                try {
                    if (com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m() && (context = this.o) != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null) {
                            int unused = nm.o0 = 0;
                            return;
                        }
                        if (activeNetworkInfo.getType() == 1) {
                            int unused2 = nm.o0 = 9;
                            return;
                        }
                        TelephonyManager telephonyManager = (TelephonyManager) this.o.getSystemService("phone");
                        if (telephonyManager == null) {
                            int unused3 = nm.o0 = 0;
                        } else {
                            int unused4 = nm.o0 = nm.o(telephonyManager.getNetworkType());
                        }
                    }
                } catch (Exception unused5) {
                }
            } catch (Throwable th) {
                th.getMessage();
                int unused6 = nm.o0 = 0;
            }
        }
    }

    private nm() {
    }

    public static HashMap m0(Context context) {
        HashMap map = new HashMap();
        if (context == null) {
            return map;
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            map.put("height", Integer.valueOf(displayMetrics.heightPixels));
            map.put("width", Integer.valueOf(displayMetrics.widthPixels));
            return map;
        } catch (Exception e) {
            e.getMessage();
            return map;
        }
    }

    public static int mm() {
        return 0;
    }

    private static void mn(Context context) {
        try {
            mo(context);
            oo(context);
            o0(context);
            n(context);
            com.thinkup.expressad.foundation.on.o.monm = oom.o("android.permission.WRITE_EXTERNAL_STORAGE", context);
            com.thinkup.expressad.foundation.on.o.mono = oom.o(g.b, context);
            n0(context);
        } catch (Throwable unused) {
        }
    }

    public static String mo(Context context) {
        if (context == null) {
            return on;
        }
        try {
            if (!TextUtils.isEmpty(on)) {
                return on;
            }
            String str = com.thinkup.core.common.ooo.no.on0(context).packageName;
            on = str;
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static int n(Context context) {
        Configuration configuration;
        return (context == null || context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null || configuration.orientation != 2) ? 1 : 2;
    }

    private static int n0(Context context) {
        if (context == null) {
            return nm;
        }
        if (nm == 0) {
            try {
                nm = context.getApplicationInfo().targetSdkVersion;
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return nm;
    }

    private static boolean nm(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null) {
            return false;
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
        } catch (Exception e) {
            e.getMessage();
        }
        return Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 6.0d;
    }

    private static String nn() {
        return "";
    }

    private static void no(Context context) {
        try {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(context);
            if (com.thinkup.expressad.foundation.on.mo.o.m().getActiveCount() <= 0) {
                com.thinkup.expressad.foundation.on.mo.o.m().execute(anonymousClass2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static int o(int i) {
        if (i == 20) {
            return 5;
        }
        switch (i) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 3;
            case 13:
                return 4;
            default:
                return 0;
        }
    }

    public static int o0(Context context) {
        if (context == null) {
            return mo;
        }
        int i = mo;
        if (i != 0) {
            return i;
        }
        try {
            int i2 = com.thinkup.core.common.ooo.no.on0(context).versionCode;
            mo = i2;
            return i2;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    private static long o00() {
        Context contextOn = com.thinkup.core.common.n.o0n.m().on();
        if (contextOn == null) {
            return 0L;
        }
        ActivityManager activityManager = (ActivityManager) contextOn.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    private static String o0m() {
        return !com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m() ? "" : Build.CPU_ABI;
    }

    private static String o0n() {
        return !com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m() ? "" : Build.CPU_ABI2;
    }

    private static String o0o() {
        return !com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m() ? "" : Arrays.asList(Build.SUPPORTED_ABIS).toString();
    }

    public static int om(Context context) {
        if (com.thinkup.core.common.n.o0n.m().n("screen")) {
            return 0;
        }
        try {
            if (!com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m() || context == null) {
                return 0;
            }
            try {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                HashMap mapM0 = m0(context);
                return mapM0.get("width") == null ? displayMetrics.widthPixels : ((Integer) mapM0.get("width")).intValue();
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        } catch (Exception unused) {
        }
    }

    public static int on(Context context) {
        if (com.thinkup.core.common.n.o0n.m().n("screen")) {
            return 0;
        }
        try {
            if (!com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m() || context == null) {
                return 0;
            }
            try {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                HashMap mapM0 = m0(context);
                return mapM0.get("height") == null ? displayMetrics.heightPixels : ((Integer) mapM0.get("height")).intValue();
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        } catch (Exception unused) {
        }
    }

    public static String oo(Context context) {
        if (context == null) {
            return m0;
        }
        try {
            if (!TextUtils.isEmpty(m0)) {
                return m0;
            }
            String str = com.thinkup.core.common.ooo.no.on0(context).versionName;
            m0 = str;
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    public static int m() {
        Context contextOn;
        try {
            contextOn = com.thinkup.core.common.n.o0n.m().on();
        } catch (Throwable th) {
            th.getMessage();
            o0 = 0;
            return 0;
        }
        if (com.thinkup.core.common.n.o0n.m().n("network_type")) {
            return o0;
        }
        try {
            if (!com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m()) {
                return o0;
            }
            if (contextOn == null) {
                return o0;
            }
            if (o0 == -1) {
                o0 = 0;
                return 0;
            }
            try {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(contextOn);
                if (com.thinkup.expressad.foundation.on.mo.o.m().getActiveCount() <= 0) {
                    com.thinkup.expressad.foundation.on.mo.o.m().execute(anonymousClass2);
                }
            } catch (Throwable th2) {
                th2.getMessage();
            }
            return o0;
        } catch (Exception unused) {
            return o0;
        }
        th.getMessage();
        o0 = 0;
        return 0;
    }

    public static void mm(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                o0.o(context);
            } else {
                com.thinkup.core.common.n.o0n.m().m(new Runnable() { // from class: com.thinkup.expressad.foundation.m0.nm.1
                    final /* synthetic */ Context o;

                    public AnonymousClass1(Context context2) {
                        context = context2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        o0.o(context);
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    public static String o(Context context, int i) {
        TelephonyManager telephonyManager;
        if (i != 0 && i != 9) {
            try {
                return (!com.thinkup.expressad.foundation.on.o.mono || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) ? "" : String.valueOf(telephonyManager.getNetworkType());
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return "";
    }

    public static String n() {
        if (com.thinkup.core.common.n.o0n.m().n("model")) {
            return "";
        }
        try {
            if (!com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m()) {
                return "";
            }
            return Build.MANUFACTURER + " " + Build.MODEL;
        } catch (Exception unused) {
            return "";
        }
    }

    private static int no() {
        return n0;
    }

    private static UUID n0() {
        try {
            return UUID.randomUUID();
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static String o0() {
        if (com.thinkup.core.common.n.o0n.m().n("os_vc")) {
            return "";
        }
        try {
            if (!com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m()) {
                return "";
            }
            if (TextUtils.isEmpty(om)) {
                om = String.valueOf(oo());
            }
            return om;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String om() throws JSONException {
        Context contextOn;
        long jO;
        long jNm;
        String str;
        String str2;
        String strO = "";
        try {
            contextOn = com.thinkup.core.common.n.o0n.m().on();
            jO = no.o();
            jNm = nm();
            str = "app_tki_" + jO + "_" + jNm + "_";
            str2 = (String) om0.m(contextOn, str, "");
        } catch (Exception e) {
            e = e;
        }
        try {
        } catch (Exception e2) {
            e = e2;
            strO = str2;
            e.printStackTrace();
            return strO;
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("1", "");
            jSONObject.put("2", String.valueOf(jNm));
            jSONObject.put("3", String.valueOf(jO));
            jSONObject.put("4", "");
            jSONObject.put("5", "");
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        strO = o.o(jSONObject.toString());
        om0.o(contextOn, str, strO);
        return strO;
    }

    public static int on() {
        if (!com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m()) {
            return 0;
        }
        if (m <= 0) {
            try {
                Context contextOn = com.thinkup.core.common.n.o0n.m().on();
                long jLongValue = ((Long) om0.m(contextOn, "TotalRamSize", 0L)).longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - jLongValue > 1800000 || m == -1) {
                    m = Long.valueOf((nm() / 1000) / 1000).intValue();
                    om0.o(contextOn, "TotalRamSize", Long.valueOf(jCurrentTimeMillis));
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return m;
    }

    public static int mn() {
        try {
            if (!TextUtils.equals("1", com.thinkup.core.common.ooo.no.oon(com.thinkup.core.common.n.o0n.m().on()))) {
                if (TextUtils.equals("1", com.thinkup.core.common.ooo.no.oom(com.thinkup.core.common.n.o0n.m().on()))) {
                    o00 = 2;
                } else {
                    o00 = 0;
                }
            } else {
                o00 = 1;
            }
        } catch (Exception e) {
            o00 = 0;
            e.getMessage();
        }
        return o00;
    }

    public static String mo() {
        String string;
        if (TextUtils.isEmpty(nn)) {
            if (!com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m()) {
                string = "";
            } else {
                string = Arrays.asList(Build.SUPPORTED_ABIS).toString();
            }
            nn = string;
        }
        return nn;
    }

    private static String o(String str, Context context) {
        try {
        } catch (Exception e) {
            e.getMessage();
        }
        if (!TextUtils.isEmpty(no)) {
            return no;
        }
        if (!TextUtils.isEmpty(str) && context != null) {
            no = context.getPackageManager().getInstallerPackageName(str);
        }
        return no;
    }

    public static int oo() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int m0() {
        try {
        } catch (Throwable th) {
            th.getMessage();
        }
        if (!com.thinkup.core.common.n.oom.o(com.thinkup.core.common.n.o0n.m().on()).m()) {
            return 0;
        }
        Context contextOn = com.thinkup.core.common.n.o0n.m().on();
        long j = 0;
        long jLongValue = ((Long) om0.m(contextOn, "FreeRamSize", 0L)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jLongValue > 1800000 || n == -1) {
            Context contextOn2 = com.thinkup.core.common.n.o0n.m().on();
            if (contextOn2 != null) {
                ActivityManager activityManager = (ActivityManager) contextOn2.getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                j = memoryInfo.availMem;
            }
            n = Long.valueOf((j / 1000) / 1000).intValue();
            om0.o(contextOn, "FreeRamSize", Long.valueOf(jCurrentTimeMillis));
        }
        return n;
    }

    private static long nm() {
        Context contextOn = com.thinkup.core.common.n.o0n.m().on();
        if (contextOn == null) {
            return 0L;
        }
        ActivityManager activityManager = (ActivityManager) contextOn.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }
}
