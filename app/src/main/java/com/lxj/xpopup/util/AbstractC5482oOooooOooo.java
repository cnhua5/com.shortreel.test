package com.lxj.xpopup.util;

/* renamed from: com.lxj.xpopup.util.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC5482oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final String[] f13648oOooOoOooO = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String[] m12129oOooOoOooO(String str) {
        return str == null ? new String[0] : !str.equals("STORAGE") ? new String[]{str} : f13648oOooOoOooO;
    }
}
