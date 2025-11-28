package p241oO0O0oO0O0;

import com.facebook.webpsupport.WebpBitmapFactoryImpl;
import java.io.UnsupportedEncodingException;

/* renamed from: oO0O0ǊoO0O0ѰǊ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final boolean f17886oOooOoOooO = true;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final boolean f17887oOooooOooo = m17870O000oO000o();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static InterfaceC6484oOooooOooo f17885oOoOoOoO = null;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean f17884oOOoooOOoo = false;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final byte[] f17879O000oO000o = m17878oOooOoOooO("RIFF");

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final byte[] f17880O00ooO00oo = m17878oOooOoOooO("WEBP");

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final byte[] f17881O0O0oO0O0o = m17878oOooOoOooO("VP8 ");

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final byte[] f17882O0OOoO0OOo = m17878oOooOoOooO("VP8L");

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final byte[] f17883O0Oo0O0Oo0 = m17878oOooOoOooO("VP8X");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m17870O000oO000o() {
        return true;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m17871O00ooO00oo(byte[] bArr, int i) {
        return m17875O0OooO0Ooo(bArr, i + 12, f17882O0OOoO0OOo);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m17872O0O0oO0O0o(byte[] bArr, int i) {
        return m17875O0OooO0Ooo(bArr, i + 12, f17881O0O0oO0O0o);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m17873O0OOoO0OOo(byte[] bArr, int i, int i2) {
        return i2 >= 20 && m17875O0OooO0Ooo(bArr, i, f17879O000oO000o) && m17875O0OooO0Ooo(bArr, i + 8, f17880O00ooO00oo);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static InterfaceC6484oOooooOooo m17874O0Oo0O0Oo0() {
        InterfaceC6484oOooooOooo interfaceC6484oOooooOooo;
        if (f17884oOOoooOOoo) {
            return f17885oOoOoOoO;
        }
        try {
            interfaceC6484oOooooOooo = (InterfaceC6484oOooooOooo) WebpBitmapFactoryImpl.class.newInstance();
        } catch (Throwable unused) {
            interfaceC6484oOooooOooo = null;
        }
        f17884oOOoooOOoo = true;
        return interfaceC6484oOooooOooo;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static boolean m17875O0OooO0Ooo(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m17876oOOoooOOoo(byte[] bArr, int i) {
        return m17875O0OooO0Ooo(bArr, i + 12, f17883O0Oo0O0Oo0) && ((bArr[i + 20] & 16) == 16);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m17877oOoOoOoO(byte[] bArr, int i, int i2) {
        return i2 >= 21 && m17875O0OooO0Ooo(bArr, i + 12, f17883O0Oo0O0Oo0);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static byte[] m17878oOooOoOooO(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("ASCII not found!", e);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m17879oOooooOooo(byte[] bArr, int i) {
        return m17875O0OooO0Ooo(bArr, i + 12, f17883O0Oo0O0Oo0) && ((bArr[i + 20] & 2) == 2);
    }
}
