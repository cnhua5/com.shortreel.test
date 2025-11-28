package com.fasterxml.jackson.core.io;

import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.fasterxml.jackson.core.io.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOoOoOoO implements Serializable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final oOoOoOoO f9520O000oO000o = new oOoOoOoO(false, null);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final oOoOoOoO f9521O00ooO00oo = new oOoOoOoO(false, null);
    private static final long serialVersionUID = 1;
    protected final boolean _isContentTextual;
    protected final int _length;
    protected final int _maxRawContentLength;
    protected final int _offset;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final transient Object f9522oOOoooOOoo;

    public oOoOoOoO(boolean z, Object obj) {
        this(z, obj, -1, -1, com.fasterxml.jackson.core.oOoOoOoO.m8073oOooOoOooO());
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static oOoOoOoO m8050O0oO0O0oO0() {
        return f9520O000oO000o;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String m8051O000oO000o(char[] cArr, int[] iArr, int i) {
        m8052O00ooO00oo(iArr, cArr.length);
        return new String(cArr, iArr[0], Math.min(iArr[1], i));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m8052O00ooO00oo(int[] iArr, int i) {
        int i2 = iArr[0];
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 >= i) {
            i2 = i;
        }
        iArr[0] = i2;
        int i3 = iArr[1];
        int i4 = i - i2;
        if (i3 < 0 || i3 > i4) {
            iArr[1] = i4;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public StringBuilder m8053O0O0oO0O0o(StringBuilder sb) {
        String strM8060oOOoooOOoo;
        Object objM8057O0o00O0o00 = m8057O0o00O0o00();
        if (objM8057O0o00O0o00 == null) {
            if (this == f9521O00ooO00oo) {
                sb.append("REDACTED (`StreamReadFeature.INCLUDE_SOURCE_IN_LOCATION` disabled)");
                return sb;
            }
            sb.append("UNKNOWN");
            return sb;
        }
        Class<?> cls = objM8057O0o00O0o00 instanceof Class ? (Class) objM8057O0o00O0o00 : objM8057O0o00O0o00.getClass();
        String name = cls.getName();
        if (name.startsWith("java.")) {
            name = cls.getSimpleName();
        } else if (objM8057O0o00O0o00 instanceof byte[]) {
            name = "byte[]";
        } else if (objM8057O0o00O0o00 instanceof char[]) {
            name = "char[]";
        }
        sb.append('(');
        sb.append(name);
        sb.append(')');
        if (m8058O0o0OO0o0O()) {
            int iM8059O0o0oO0o0o = m8059O0o0oO0o0o();
            int[] iArr = {m8056O0OooO0Ooo(), m8055O0Oo0O0Oo0()};
            String str = " chars";
            if (objM8057O0o00O0o00 instanceof CharSequence) {
                strM8060oOOoooOOoo = m8061oOoOoOoO((CharSequence) objM8057O0o00O0o00, iArr, iM8059O0o0oO0o0o);
            } else if (objM8057O0o00O0o00 instanceof char[]) {
                strM8060oOOoooOOoo = m8051O000oO000o((char[]) objM8057O0o00O0o00, iArr, iM8059O0o0oO0o0o);
            } else if (objM8057O0o00O0o00 instanceof byte[]) {
                strM8060oOOoooOOoo = m8060oOOoooOOoo((byte[]) objM8057O0o00O0o00, iArr, iM8059O0o0oO0o0o);
                str = " bytes";
            } else {
                strM8060oOOoooOOoo = null;
            }
            if (strM8060oOOoooOOoo != null) {
                m8062oOooOoOooO(sb, strM8060oOOoooOOoo);
                if (iArr[1] > iM8059O0o0oO0o0o) {
                    sb.append("[truncated ");
                    sb.append(iArr[1] - iM8059O0o0oO0o0o);
                    sb.append(str);
                    sb.append(AbstractJsonLexerKt.END_LIST);
                    return sb;
                }
            }
        } else if (objM8057O0o00O0o00 instanceof byte[]) {
            int iM8055O0Oo0O0Oo0 = m8055O0Oo0O0Oo0();
            if (iM8055O0Oo0O0Oo0 < 0) {
                iM8055O0Oo0O0Oo0 = ((byte[]) objM8057O0o00O0o00).length;
            }
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            sb.append(iM8055O0Oo0O0Oo0);
            sb.append(" bytes]");
        }
        return sb;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public String m8054O0OOoO0OOo() {
        return m8053O0O0oO0O0o(new StringBuilder(200)).toString();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int m8055O0Oo0O0Oo0() {
        return this._length;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int m8056O0OooO0Ooo() {
        return this._offset;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public Object m8057O0o00O0o00() {
        return this.f9522oOOoooOOoo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean m8058O0o0OO0o0O() {
        return this._isContentTextual;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int m8059O0o0oO0o0o() {
        return this._maxRawContentLength;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof oOoOoOoO)) {
            return false;
        }
        oOoOoOoO oooooooo = (oOoOoOoO) obj;
        if (this._offset != oooooooo._offset || this._length != oooooooo._length) {
            return false;
        }
        Object obj2 = oooooooo.f9522oOOoooOOoo;
        Object obj3 = this.f9522oOOoooOOoo;
        if (obj3 == null) {
            return obj2 == null;
        }
        if (obj2 == null) {
            return false;
        }
        return ((obj3 instanceof File) || (obj3 instanceof URL) || (obj3 instanceof URI)) ? obj3.equals(obj2) : obj3 == obj2;
    }

    public int hashCode() {
        return Objects.hashCode(this.f9522oOOoooOOoo);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String m8060oOOoooOOoo(byte[] bArr, int[] iArr, int i) {
        m8052O00ooO00oo(iArr, bArr.length);
        return new String(bArr, iArr[0], Math.min(iArr[1], i), StandardCharsets.UTF_8);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String m8061oOoOoOoO(CharSequence charSequence, int[] iArr, int i) {
        m8052O00ooO00oo(iArr, charSequence.length());
        int i2 = iArr[0];
        return charSequence.subSequence(i2, Math.min(iArr[1], i) + i2).toString();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m8062oOooOoOooO(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (!Character.isISOControl(cCharAt) || !m8063oOooooOooo(sb, cCharAt)) {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
        return str.length();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m8063oOooooOooo(StringBuilder sb, int i) {
        if (i == 13 || i == 10) {
            return false;
        }
        sb.append(AbstractJsonLexerKt.STRING_ESC);
        sb.append(AbstractJsonLexerKt.UNICODE_ESC);
        sb.append(AbstractC4700oOooOoOooO.m8064oOoOoOoO((i >> 12) & 15));
        sb.append(AbstractC4700oOooOoOooO.m8064oOoOoOoO((i >> 8) & 15));
        sb.append(AbstractC4700oOooOoOooO.m8064oOoOoOoO((i >> 4) & 15));
        sb.append(AbstractC4700oOooOoOooO.m8064oOoOoOoO(i & 15));
        return true;
    }

    public Object readResolve() {
        return f9520O000oO000o;
    }

    public oOoOoOoO(boolean z, Object obj, int i, int i2, com.fasterxml.jackson.core.oOoOoOoO oooooooo) {
        this._isContentTextual = z;
        this.f9522oOOoooOOoo = obj;
        this._offset = i;
        this._length = i2;
        this._maxRawContentLength = oooooooo.m8074oOooooOooo();
    }
}
