package com.kwai.network.a;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;

/* loaded from: classes6.dex */
public class t8 {
    @Nullable
    public static SharedPreferences a(String str) {
        try {
            return ServiceManager.getContext().getSharedPreferences(str, 0);
        } catch (Throwable th) {
            nd.d(th);
            return null;
        }
    }

    public static String b(String str, String str2, String str3) {
        String string;
        SharedPreferences sharedPreferencesA = a(str);
        return (sharedPreferencesA == null || (string = sharedPreferencesA.getString(str2, str3)) == null || TextUtils.isEmpty(string)) ? str3 : (TextUtils.equals(string, str3) || !x7.c(string)) ? string : x7.a(string);
    }

    public static void a(String str, String str2, String str3, boolean z) {
        SharedPreferences sharedPreferencesA = a(str);
        if (sharedPreferencesA == null) {
            return;
        }
        if (z && !x7.c(str3)) {
            str3 = x7.b(str3);
        }
        sharedPreferencesA.edit().putString(str2, str3).apply();
    }

    public static boolean a(String str, String str2, boolean z) {
        SharedPreferences sharedPreferencesA = a(str);
        return sharedPreferencesA == null ? z : sharedPreferencesA.getBoolean(str2, z);
    }

    public static void a(String str, String str2, String str3) {
        if (x7.c(str)) {
            return;
        }
        a(str2, str3, x7.b(str), false);
    }
}
