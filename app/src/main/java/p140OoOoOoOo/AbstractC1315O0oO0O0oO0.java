package p140OoOoOoOo;

import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;

/* renamed from: OoOoȮOoOoՏȮ.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1315O0oO0O0oO0 {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m3393O000oO000o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, int i) {
        try {
            interfaceC1313O0o0OO0o0O.skipFully(i);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m3394oOOoooOOoo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, byte[] bArr, int i, int i2) {
        try {
            interfaceC1313O0o0OO0o0O.readFully(bArr, i, i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m3395oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int iPeek = interfaceC1313O0o0OO0o0O.peek(bArr, i + i3, i2 - i3);
            if (iPeek == -1) {
                break;
            }
            i3 += iPeek;
        }
        return i3;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m3396oOooOoOooO(boolean z, String str) throws ParserException {
        if (!z) {
            throw ParserException.m8356oOooOoOooO(str, null);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m3397oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, byte[] bArr, int i, int i2, boolean z) throws EOFException {
        try {
            return interfaceC1313O0o0OO0o0O.peekFully(bArr, i, i2, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }
}
