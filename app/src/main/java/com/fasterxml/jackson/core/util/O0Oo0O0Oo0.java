package com.fasterxml.jackson.core.util;

import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.fasterxml.jackson.core.util.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0Oo0O0Oo0 implements Serializable {
    private static final long serialVersionUID = 1;
    private final String arrayEmptySeparator;
    private final char arrayValueSeparator;
    private final oOooOoOooO arrayValueSpacing;
    private final String objectEmptySeparator;
    private final char objectEntrySeparator;
    private final oOooOoOooO objectEntrySpacing;
    private final char objectFieldValueSeparator;
    private final oOooOoOooO objectFieldValueSpacing;
    private final String rootSeparator;

    /* renamed from: com.fasterxml.jackson.core.util.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        NONE("", ""),
        BEFORE(" ", ""),
        AFTER("", " "),
        BOTH(" ", " ");

        private final String spacesAfter;
        private final String spacesBefore;

        oOooOoOooO(String str, String str2) {
            this.spacesBefore = str;
            this.spacesAfter = str2;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String m8089oOooOoOooO(char c) {
            return this.spacesBefore + c + this.spacesAfter;
        }
    }

    public O0Oo0O0Oo0() {
        this(AbstractJsonLexerKt.COLON, AbstractJsonLexerKt.COMMA, AbstractJsonLexerKt.COMMA);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O0Oo0O0Oo0 m8079oOooOoOooO() {
        return new O0Oo0O0Oo0();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String m8080O000oO000o() {
        return this.objectEmptySeparator;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public char m8081O00ooO00oo() {
        return this.objectEntrySeparator;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public oOooOoOooO m8082O0O0oO0O0o() {
        return this.objectEntrySpacing;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public char m8083O0OOoO0OOo() {
        return this.objectFieldValueSeparator;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public oOooOoOooO m8084O0Oo0O0Oo0() {
        return this.objectFieldValueSpacing;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public String m8085O0OooO0Ooo() {
        return this.rootSeparator;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOooOoOooO m8086oOOoooOOoo() {
        return this.arrayValueSpacing;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public char m8087oOoOoOoO() {
        return this.arrayValueSeparator;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String m8088oOooooOooo() {
        return this.arrayEmptySeparator;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public O0Oo0O0Oo0(char c, char c2, char c3) {
        oOooOoOooO oooooooooo = oOooOoOooO.BOTH;
        oOooOoOooO oooooooooo2 = oOooOoOooO.NONE;
        this(" ", c, oooooooooo, c2, oooooooooo2, " ", c3, oooooooooo2, " ");
    }

    public O0Oo0O0Oo0(String str, char c, oOooOoOooO oooooooooo, char c2, oOooOoOooO oooooooooo2, String str2, char c3, oOooOoOooO oooooooooo3, String str3) {
        this.rootSeparator = str;
        this.objectFieldValueSeparator = c;
        this.objectFieldValueSpacing = oooooooooo;
        this.objectEntrySeparator = c2;
        this.objectEntrySpacing = oooooooooo2;
        this.objectEmptySeparator = str2;
        this.arrayValueSeparator = c3;
        this.arrayValueSpacing = oooooooooo3;
        this.arrayEmptySeparator = str3;
    }
}
