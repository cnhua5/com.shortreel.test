package com.fasterxml.jackson.core;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: com.fasterxml.jackson.core.oOooOęoOooOၑę */
/* loaded from: classes4.dex */
public final class C4702oOooOoOooO implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: O000oŠO000o͗Š */
    public final transient char[] f9549O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final transient byte[] f9550O00ooO00oo;
    private final int _maxLineLength;
    final String _name;
    private final char _paddingChar;
    private final EnumC0261oOooOoOooO _paddingReadBehaviour;
    private final boolean _writePadding;

    /* renamed from: oOOooşoOOooವş */
    public final transient int[] f9551oOOoooOOoo;

    /* renamed from: com.fasterxml.jackson.core.oOooOęoOooOၑę$oOooOęoOooOၑę */
    public enum EnumC0261oOooOoOooO {
        PADDING_FORBIDDEN,
        PADDING_REQUIRED,
        PADDING_ALLOWED
    }

    public C4702oOooOoOooO(String str, String str2, boolean z, char c, int i) {
        int[] iArr = new int[128];
        this.f9551oOOoooOOoo = iArr;
        char[] cArr = new char[64];
        this.f9549O000oO000o = cArr;
        this.f9550O00ooO00oo = new byte[64];
        this._name = str;
        this._writePadding = z;
        this._paddingChar = c;
        this._maxLineLength = i;
        int length = str2.length();
        if (length != 64) {
            throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + length + ")");
        }
        str2.getChars(0, length, cArr, 0);
        Arrays.fill(iArr, -1);
        for (int i2 = 0; i2 < length; i2++) {
            char c2 = this.f9549O000oO000o[i2];
            this.f9550O00ooO00oo[i2] = (byte) c2;
            this.f9551oOOoooOOoo[c2] = i2;
        }
        if (z) {
            this.f9551oOOoooOOoo[c] = -2;
        }
        this._paddingReadBehaviour = z ? EnumC0261oOooOoOooO.PADDING_REQUIRED : EnumC0261oOooOoOooO.PADDING_FORBIDDEN;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == C4702oOooOoOooO.class) {
            C4702oOooOoOooO c4702oOooOoOooO = (C4702oOooOoOooO) obj;
            if (c4702oOooOoOooO._paddingChar == this._paddingChar && c4702oOooOoOooO._maxLineLength == this._maxLineLength && c4702oOooOoOooO._writePadding == this._writePadding && c4702oOooOoOooO._paddingReadBehaviour == this._paddingReadBehaviour && this._name.equals(c4702oOooOoOooO._name)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this._name.hashCode();
    }

    public Object readResolve() {
        C4702oOooOoOooO c4702oOooOoOooOM8076oOooooOooo = AbstractC4703oOooooOooo.m8076oOooooOooo(this._name);
        boolean z = this._writePadding;
        return (z == c4702oOooOoOooOM8076oOooooOooo._writePadding && this._paddingChar == c4702oOooOoOooOM8076oOooooOooo._paddingChar && this._paddingReadBehaviour == c4702oOooOoOooOM8076oOooooOooo._paddingReadBehaviour && this._maxLineLength == c4702oOooOoOooOM8076oOooooOooo._maxLineLength) ? c4702oOooOoOooOM8076oOooooOooo : new C4702oOooOoOooO(c4702oOooOoOooOM8076oOooooOooo, this._name, z, this._paddingChar, this._paddingReadBehaviour, this._maxLineLength);
    }

    public String toString() {
        return this._name;
    }

    public C4702oOooOoOooO(C4702oOooOoOooO c4702oOooOoOooO, String str, int i) {
        this(c4702oOooOoOooO, str, c4702oOooOoOooO._writePadding, c4702oOooOoOooO._paddingChar, i);
    }

    public C4702oOooOoOooO(C4702oOooOoOooO c4702oOooOoOooO, String str, boolean z, char c, int i) {
        this(c4702oOooOoOooO, str, z, c, c4702oOooOoOooO._paddingReadBehaviour, i);
    }

    public C4702oOooOoOooO(C4702oOooOoOooO c4702oOooOoOooO, String str, boolean z, char c, EnumC0261oOooOoOooO enumC0261oOooOoOooO, int i) {
        int[] iArr = new int[128];
        this.f9551oOOoooOOoo = iArr;
        char[] cArr = new char[64];
        this.f9549O000oO000o = cArr;
        byte[] bArr = new byte[64];
        this.f9550O00ooO00oo = bArr;
        this._name = str;
        byte[] bArr2 = c4702oOooOoOooO.f9550O00ooO00oo;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = c4702oOooOoOooO.f9549O000oO000o;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = c4702oOooOoOooO.f9551oOOoooOOoo;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this._writePadding = z;
        this._paddingChar = c;
        this._maxLineLength = i;
        this._paddingReadBehaviour = enumC0261oOooOoOooO;
    }
}
