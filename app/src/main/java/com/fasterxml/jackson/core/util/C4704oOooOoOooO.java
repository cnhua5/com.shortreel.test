package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.util.C4705oOooooOooo;

/* renamed from: com.fasterxml.jackson.core.util.oOooOęoOooOၑę */
/* loaded from: classes4.dex */
public class C4704oOooOoOooO extends C4705oOooooOooo.oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š */
    public static final String f9567O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public static final C4704oOooOoOooO f9568O00ooO00oo;
    private static final long serialVersionUID = 1;
    private final int charsPerLevel;
    private final String eol;
    private final char[] indents;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
        } catch (Throwable unused) {
            property = "\n";
        }
        f9567O000oO000o = property;
        f9568O00ooO00oo = new C4704oOooOoOooO("  ", property);
    }

    public C4704oOooOoOooO(String str, String str2) {
        this.charsPerLevel = str.length();
        this.indents = new char[str.length() * 16];
        int length = 0;
        for (int i = 0; i < 16; i++) {
            str.getChars(0, str.length(), this.indents, length);
            length += str.length();
        }
        this.eol = str2;
    }
}
