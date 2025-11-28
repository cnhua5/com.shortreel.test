package p140OoOoOoOo;

import com.google.android.exoplayer2.ParserException;
import kotlin.UByte;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OoOoȮOoOoՏȮ.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1318O0oo0O0oo0 {

    /* renamed from: OoOoȮOoOoՏȮ.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public long f4068oOooOoOooO;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m3399O000oO000o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, OOOoOOOo oOOoOOOo, int i) {
        int i2 = oOOoOOOo.f4072O000oO000o;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == oOOoOOOo.f4073O00ooO00oo;
        }
        if (i == 12) {
            return c6454Oo0oOOo0oO.m17514OoOooOoOoo() * 1000 == i2;
        }
        if (i <= 14) {
            int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
            if (i == 14) {
                iM17523OoooOooo *= 10;
            }
            if (iM17523OoooOooo == i2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m3400O00ooO00oo(int i, OOOoOOOo oOOoOOOo) {
        return i == 0 || i == oOOoOOOo.f4076O0Oo0O0Oo0;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m3401O0O0oO0O0o(int i, OOOoOOOo oOOoOOOo) {
        return i <= 7 ? i == oOOoOOOo.f4074O0O0oO0O0o - 1 : i <= 10 && oOOoOOOo.f4074O0O0oO0O0o == 2;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m3402O0OOoO0OOo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, OOOoOOOo oOOoOOOo, int i, oOooOoOooO oooooooooo) {
        long peekPosition = interfaceC1313O0o0OO0o0O.getPeekPosition();
        byte[] bArr = new byte[2];
        interfaceC1313O0o0OO0o0O.peekFully(bArr, 0, 2);
        if ((((bArr[0] & UByte.MAX_VALUE) << 8) | (bArr[1] & UByte.MAX_VALUE)) != i) {
            interfaceC1313O0o0OO0o0O.resetPeekPosition();
            interfaceC1313O0o0OO0o0O.advancePeekPosition((int) (peekPosition - interfaceC1313O0o0OO0o0O.getPosition()));
            return false;
        }
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(16);
        System.arraycopy(bArr, 0, c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 2);
        c6454Oo0oOOo0oO.m17526o000oo000o(AbstractC1315O0oO0O0oO0.m3395oOoOoOoO(interfaceC1313O0o0OO0o0O, c6454Oo0oOOo0oO.m17486O000oO000o(), 2, 14));
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        interfaceC1313O0o0OO0o0O.advancePeekPosition((int) (peekPosition - interfaceC1313O0o0OO0o0O.getPosition()));
        return m3405oOOoooOOoo(c6454Oo0oOOo0oO, oOOoOOOo, i, oooooooooo);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static long m3403O0Oo0O0Oo0(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, OOOoOOOo oOOoOOOo) throws ParserException {
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        interfaceC1313O0o0OO0o0O.advancePeekPosition(1);
        byte[] bArr = new byte[1];
        interfaceC1313O0o0OO0o0O.peekFully(bArr, 0, 1);
        boolean z = (bArr[0] & 1) == 1;
        interfaceC1313O0o0OO0o0O.advancePeekPosition(2);
        int i = z ? 7 : 6;
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(i);
        c6454Oo0oOOo0oO.m17526o000oo000o(AbstractC1315O0oO0O0oO0.m3395oOoOoOoO(interfaceC1313O0o0OO0o0O, c6454Oo0oOOo0oO.m17486O000oO000o(), 0, i));
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        oOooOoOooO oooooooooo = new oOooOoOooO();
        if (m3406oOoOoOoO(c6454Oo0oOOo0oO, oOOoOOOo, z, oooooooooo)) {
            return oooooooooo.f4068oOooOoOooO;
        }
        throw ParserException.m8356oOooOoOooO(null, null);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static int m3404O0OooO0Ooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return c6454Oo0oOOo0oO.m17514OoOooOoOoo() + 1;
            case 7:
                return c6454Oo0oOOo0oO.m17523OoooOooo() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m3405oOOoooOOoo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, OOOoOOOo oOOoOOOo, int i, oOooOoOooO oooooooooo) {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        long jM17517Ooo0OOoo0O = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
        long j = jM17517Ooo0OOoo0O >>> 16;
        if (j != i) {
            return false;
        }
        return m3401O0O0oO0O0o((int) ((jM17517Ooo0OOoo0O >> 4) & 15), oOOoOOOo) && m3400O00ooO00oo((int) ((jM17517Ooo0OOoo0O >> 1) & 7), oOOoOOOo) && !(((jM17517Ooo0OOoo0O & 1) > 1L ? 1 : ((jM17517Ooo0OOoo0O & 1) == 1L ? 0 : -1)) == 0) && m3406oOoOoOoO(c6454Oo0oOOo0oO, oOOoOOOo, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, oooooooooo) && m3407oOooOoOooO(c6454Oo0oOOo0oO, oOOoOOOo, (int) ((jM17517Ooo0OOoo0O >> 12) & 15)) && m3399O000oO000o(c6454Oo0oOOo0oO, oOOoOOOo, (int) ((jM17517Ooo0OOoo0O >> 8) & 15)) && m3408oOooooOooo(c6454Oo0oOOo0oO, iM17487O00ooO00oo);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m3406oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, OOOoOOOo oOOoOOOo, boolean z, oOooOoOooO oooooooooo) {
        try {
            long jM17522OooooOoooo = c6454Oo0oOOo0oO.m17522OooooOoooo();
            if (!z) {
                jM17522OooooOoooo *= oOOoOOOo.f4083oOooooOooo;
            }
            oooooooooo.f4068oOooOoOooO = jM17522OooooOoooo;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m3407oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, OOOoOOOo oOOoOOOo, int i) {
        int iM3404O0OooO0Ooo = m3404O0OooO0Ooo(c6454Oo0oOOo0oO, i);
        return iM3404O0OooO0Ooo != -1 && iM3404O0OooO0Ooo <= oOOoOOOo.f4083oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m3408oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        return c6454Oo0oOOo0oO.m17514OoOooOoOoo() == AbstractC6462OooOoOooOo.m17597O0oooO0ooo(c6454Oo0oOOo0oO.m17486O000oO000o(), i, c6454Oo0oOOo0oO.m17487O00ooO00oo() - 1, 0);
    }
}
