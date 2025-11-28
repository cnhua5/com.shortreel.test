package com.google.common.base;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.google.common.base.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class oOOoooOOoo implements InterfaceC5160O0oOoO0oOo {

    /* renamed from: com.google.common.base.oOOooşoOOooವş$oOOooşoOOooವş, reason: invalid class name and collision with other inner class name */
    public static final class C0287oOOoooOOoo extends oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final oOOoooOOoo f12382O000oO000o = new C0287oOOoooOOoo();

        public C0287oOOoooOOoo() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.oOOoooOOoo
        /* renamed from: O000oŠO000o͗Š */
        public boolean mo10732O000oO000o(char c) {
            return false;
        }

        @Override // com.google.common.base.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş */
        public int mo10733oOoOoOoO(CharSequence charSequence, int i) {
            AbstractC5159O0oOOO0oOO.m10693O0o0OO0o0O(i, charSequence.length());
            return -1;
        }
    }

    /* renamed from: com.google.common.base.oOOooşoOOooವş$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static abstract class oOoOoOoO extends oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final String f12383oOOoooOOoo;

        public oOoOoOoO(String str) {
            this.f12383oOOoooOOoo = (String) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(str);
        }

        public final String toString() {
            return this.f12383oOOoooOOoo;
        }
    }

    /* renamed from: com.google.common.base.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public static abstract class oOooOoOooO extends oOOoooOOoo {
        @Override // com.google.common.base.InterfaceC5160O0oOoO0oOo
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.m10734oOooooOooo((Character) obj);
        }
    }

    /* renamed from: com.google.common.base.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5167oOooooOooo extends oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final char f12384oOOoooOOoo;

        public C5167oOooooOooo(char c) {
            this.f12384oOOoooOOoo = c;
        }

        @Override // com.google.common.base.oOOoooOOoo
        /* renamed from: O000oŠO000o͗Š */
        public boolean mo10732O000oO000o(char c) {
            return c == this.f12384oOOoooOOoo;
        }

        public String toString() {
            return "CharMatcher.is('" + oOOoooOOoo.m10729O0O0oO0O0o(this.f12384oOOoooOOoo) + "')";
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static oOOoooOOoo m10728O00ooO00oo() {
        return C0287oOOoooOOoo.f12382O000oO000o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static String m10729O0O0oO0O0o(char c) {
        char[] cArr = new char[6];
        cArr[0] = AbstractJsonLexerKt.STRING_ESC;
        cArr[1] = AbstractJsonLexerKt.UNICODE_ESC;
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOOoooOOoo m10730oOOoooOOoo(char c) {
        return new C5167oOooooOooo(c);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public abstract boolean mo10732O000oO000o(char c);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int mo10733oOoOoOoO(CharSequence charSequence, int i) {
        int length = charSequence.length();
        AbstractC5159O0oOOO0oOO.m10693O0o0OO0o0O(i, length);
        while (i < length) {
            if (mo10732O000oO000o(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m10734oOooooOooo(Character ch) {
        return mo10732O000oO000o(ch.charValue());
    }
}
