package p054OO00OO00;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: OO00͘OO00ٕ͘.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String f1385oOooOoOooO = "";

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m1148oOOoooOOoo() {
        return Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : "";
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m1149oOoOoOoO() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            return objInvoke instanceof String ? (String) objInvoke : "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m1150oOooOoOooO(Context context) {
        if (!TextUtils.isEmpty(f1385oOooOoOooO)) {
            return f1385oOooOoOooO;
        }
        String strM1148oOOoooOOoo = m1148oOOoooOOoo();
        f1385oOooOoOooO = strM1148oOOoooOOoo;
        if (!TextUtils.isEmpty(strM1148oOOoooOOoo)) {
            return f1385oOooOoOooO;
        }
        String strM1149oOoOoOoO = m1149oOoOoOoO();
        f1385oOooOoOooO = strM1149oOoOoOoO;
        if (!TextUtils.isEmpty(strM1149oOoOoOoO)) {
            return f1385oOooOoOooO;
        }
        String strM1151oOooooOooo = m1151oOooooOooo(context);
        f1385oOooOoOooO = strM1151oOooooOooo;
        return strM1151oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m1151oOooooOooo(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return "";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }
}
