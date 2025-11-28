package com.facebook.soloader;

import android.annotation.TargetApi;
import android.os.Trace;

@O00ooO00oo
@TargetApi(18)
/* loaded from: classes4.dex */
class Api18TraceUtils {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m7900oOooOoOooO(String str, String str2, String str3) {
        String str4 = str + str2 + str3;
        if (str4.length() > 127 && str2 != null) {
            str4 = str + str2.substring(0, (127 - str.length()) - str3.length()) + str3;
        }
        Trace.beginSection(str4);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m7901oOooooOooo() {
        Trace.endSection();
    }
}
