package com.facebook.soloader;

import android.os.Build;
import android.util.Log;

/* renamed from: com.facebook.soloader.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4672O0o0oO0o0o {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m7916O000oO000o(String str, int i) {
        return (Build.VERSION.SDK_INT > 25 || str.length() <= 23) ? Log.isLoggable(str, i) : Log.isLoggable(str.substring(0, 23), i);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m7917O00ooO00oo(String str, String str2) {
        if (m7916O000oO000o(str, 2)) {
            Log.v(str, str2);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m7918O0O0oO0O0o(String str, String str2) {
        Log.w(str, str2);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static void m7919O0OOoO0OOo(String str, String str2, Throwable th) {
        Log.w(str, str2, th);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m7920oOOoooOOoo(String str, String str2) {
        if (m7916O000oO000o(str, 4)) {
            Log.i(str, str2);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m7921oOoOoOoO(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m7922oOooOoOooO(String str, String str2) {
        if (m7916O000oO000o(str, 3)) {
            Log.d(str, str2);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m7923oOooooOooo(String str, String str2) {
        Log.e(str, str2);
    }
}
