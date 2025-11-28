package com.fasterxml.jackson.core;

/* renamed from: com.fasterxml.jackson.core.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4703oOooooOooo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final C4702oOooOoOooO f9556oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final C4702oOooOoOooO f9557oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final C4702oOooOoOooO f9558oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final C4702oOooOoOooO f9559oOooooOooo;

    static {
        C4702oOooOoOooO c4702oOooOoOooO = new C4702oOooOoOooO("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, '=', 76);
        f9558oOooOoOooO = c4702oOooOoOooO;
        f9559oOooooOooo = new C4702oOooOoOooO(c4702oOooOoOooO, "MIME-NO-LINEFEEDS", Integer.MAX_VALUE);
        f9557oOoOoOoO = new C4702oOooOoOooO(c4702oOooOoOooO, "PEM", true, '=', 64);
        StringBuilder sb = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        sb.setCharAt(sb.indexOf("+"), '-');
        sb.setCharAt(sb.indexOf("/"), '_');
        f9556oOOoooOOoo = new C4702oOooOoOooO("MODIFIED-FOR-URL", sb.toString(), false, (char) 0, Integer.MAX_VALUE);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C4702oOooOoOooO m8075oOooOoOooO() {
        return f9559oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C4702oOooOoOooO m8076oOooooOooo(String str) {
        String str2;
        C4702oOooOoOooO c4702oOooOoOooO = f9558oOooOoOooO;
        if (c4702oOooOoOooO._name.equals(str)) {
            return c4702oOooOoOooO;
        }
        C4702oOooOoOooO c4702oOooOoOooO2 = f9559oOooooOooo;
        if (c4702oOooOoOooO2._name.equals(str)) {
            return c4702oOooOoOooO2;
        }
        C4702oOooOoOooO c4702oOooOoOooO3 = f9557oOoOoOoO;
        if (c4702oOooOoOooO3._name.equals(str)) {
            return c4702oOooOoOooO3;
        }
        C4702oOooOoOooO c4702oOooOoOooO4 = f9556oOOoooOOoo;
        if (c4702oOooOoOooO4._name.equals(str)) {
            return c4702oOooOoOooO4;
        }
        if (str == null) {
            str2 = "<null>";
        } else {
            str2 = "'" + str + "'";
        }
        throw new IllegalArgumentException("No Base64Variant with name " + str2);
    }
}
