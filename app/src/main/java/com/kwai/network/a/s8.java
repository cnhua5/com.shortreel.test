package com.kwai.network.a;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class s8 {
    public static String a = "";
    public static volatile Boolean b;

    public static String a(@NonNull Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object objA;
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String str = "";
        String processName = Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : "";
        a = processName;
        if (!TextUtils.isEmpty(processName)) {
            return a;
        }
        try {
            objA = n8.a(Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()), "currentProcessName", new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String str2 = objA instanceof String ? (String) objA : "";
        a = str2;
        if (!TextUtils.isEmpty(str2)) {
            return a;
        }
        if (context != null) {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == iMyPid) {
                        str = next.processName;
                        break;
                    }
                }
            }
        }
        a = str;
        return str;
    }
}
