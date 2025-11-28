package com.kwai.network.a;

import android.content.SharedPreferences;
import com.kuaishou.commercial.utility.ioc.ServiceManager;

/* loaded from: classes6.dex */
public class o8 {
    public static boolean a(String str, String str2, boolean z) {
        return ServiceManager.getContext() == null ? z : t8.a(str, str2, z);
    }

    public static void b(String str, String str2, String str3) {
        if (ServiceManager.getContext() == null) {
            return;
        }
        t8.a(str, str2, str3, false);
    }

    public static String a(String str, String str2, String str3) {
        if (ServiceManager.getContext() == null) {
            return str3;
        }
        String strB = t8.b(str, str2, str3);
        return x7.c(strB) ? x7.a(strB) : strB;
    }

    public static void a(String str, String str2, long j) {
        SharedPreferences sharedPreferencesA;
        if (ServiceManager.getContext() == null || (sharedPreferencesA = t8.a(str)) == null) {
            return;
        }
        sharedPreferencesA.edit().putLong(str2, j).apply();
    }
}
