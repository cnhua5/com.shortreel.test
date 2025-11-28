package com.google.android.exoplayer2;

import java.util.HashSet;

/* renamed from: com.google.android.exoplayer2.o0Oooƻo0OooԹƻ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4853o0Oooo0Ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final HashSet f10870oOooOoOooO = new HashSet();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String f10871oOooooOooo = "goog.exo.core";

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static synchronized void m9197oOooOoOooO(String str) {
        if (f10870oOooOoOooO.add(str)) {
            f10871oOooooOooo += ", " + str;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static synchronized String m9198oOooooOooo() {
        return f10871oOooooOooo;
    }
}
