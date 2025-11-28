package p066OOO0OOO0;

import kotlin.UByte;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Ooo00Ooo00;

/* renamed from: OOO0ȻOOO0ůȻ.Oo0OoƃOo0Oo෦ƃ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1069Oo0OoOo0Oo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f1964O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean f1968oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f1969oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Ooo00Ooo00 f1970oOooOoOooO = new Ooo00Ooo00(0);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long f1965O00ooO00oo = -9223372036854775807L;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f1966O0O0oO0O0o = -9223372036854775807L;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f1967O0OOoO0OOo = -9223372036854775807L;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f1971oOooooOooo = new C6454Oo0oOOo0oO();

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static long m1441O0o0OO0o0O(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, 9);
        c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
        if (m1443oOooOoOooO(bArr)) {
            return m1442O0o0oO0o0o(bArr);
        }
        return -9223372036854775807L;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static long m1442O0o0oO0o0o(byte[] bArr) {
        byte b = bArr[0];
        long j = (((b & 56) >> 3) << 30) | ((b & 3) << 28) | ((bArr[1] & 255) << 20);
        byte b2 = bArr[2];
        return j | (((b2 & 248) >> 3) << 15) | ((b2 & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m1443oOooOoOooO(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m1444O000oO000o() {
        return this.f1969oOoOoOoO;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int m1445O00ooO00oo(byte[] bArr, int i) {
        return (bArr[i + 3] & UByte.MAX_VALUE) | ((bArr[i] & UByte.MAX_VALUE) << 24) | ((bArr[i + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i + 2] & UByte.MAX_VALUE) << 8);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int m1446O0O0oO0O0o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        if (!this.f1964O000oO000o) {
            return m1449O0OooO0Ooo(interfaceC1313O0o0OO0o0O, c1321Oo0OoOo0Oo);
        }
        if (this.f1966O0O0oO0O0o == -9223372036854775807L) {
            return m1453oOooooOooo(interfaceC1313O0o0OO0o0O);
        }
        if (!this.f1968oOOoooOOoo) {
            return m1447O0OOoO0OOo(interfaceC1313O0o0OO0o0O, c1321Oo0OoOo0Oo);
        }
        long j = this.f1965O00ooO00oo;
        if (j == -9223372036854775807L) {
            return m1453oOooooOooo(interfaceC1313O0o0OO0o0O);
        }
        long jM17579oOooooOooo = this.f1970oOooOoOooO.m17579oOooooOooo(this.f1966O0O0oO0O0o) - this.f1970oOooOoOooO.m17579oOooooOooo(j);
        this.f1967O0OOoO0OOo = jM17579oOooooOooo;
        if (jM17579oOooooOooo < 0) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("PsDurationReader", "Invalid duration: " + this.f1967O0OOoO0OOo + ". Using TIME_UNSET instead.");
            this.f1967O0OOoO0OOo = -9223372036854775807L;
        }
        return m1453oOooooOooo(interfaceC1313O0o0OO0o0O);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int m1447O0OOoO0OOo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        int iMin = (int) Math.min(20000L, interfaceC1313O0o0OO0o0O.getLength());
        long j = 0;
        if (interfaceC1313O0o0OO0o0O.getPosition() != j) {
            c1321Oo0OoOo0Oo.f4095oOooOoOooO = j;
            return 1;
        }
        this.f1971oOooooOooo.m17524o0000o0000(iMin);
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        interfaceC1313O0o0OO0o0O.peekFully(this.f1971oOooooOooo.m17486O000oO000o(), 0, iMin);
        this.f1965O00ooO00oo = m1448O0Oo0O0Oo0(this.f1971oOooooOooo);
        this.f1968oOOoooOOoo = true;
        return 0;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final long m1448O0Oo0O0Oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17488O0O0oO0O0o = c6454Oo0oOOo0oO.m17488O0O0oO0O0o();
        for (int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo(); iM17487O00ooO00oo < iM17488O0O0oO0O0o - 3; iM17487O00ooO00oo++) {
            if (m1445O00ooO00oo(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17487O00ooO00oo) == 442) {
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo + 4);
                long jM1441O0o0OO0o0O = m1441O0o0OO0o0O(c6454Oo0oOOo0oO);
                if (jM1441O0o0OO0o0O != -9223372036854775807L) {
                    return jM1441O0o0OO0o0O;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final int m1449O0OooO0Ooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        long length = interfaceC1313O0o0OO0o0O.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j = length - iMin;
        if (interfaceC1313O0o0OO0o0O.getPosition() != j) {
            c1321Oo0OoOo0Oo.f4095oOooOoOooO = j;
            return 1;
        }
        this.f1971oOooooOooo.m17524o0000o0000(iMin);
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        interfaceC1313O0o0OO0o0O.peekFully(this.f1971oOooooOooo.m17486O000oO000o(), 0, iMin);
        this.f1966O0O0oO0O0o = m1450O0o00O0o00(this.f1971oOooooOooo);
        this.f1964O000oO000o = true;
        return 0;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final long m1450O0o00O0o00(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        for (int iM17488O0O0oO0O0o = c6454Oo0oOOo0oO.m17488O0O0oO0O0o() - 4; iM17488O0O0oO0O0o >= iM17487O00ooO00oo; iM17488O0O0oO0O0o--) {
            if (m1445O00ooO00oo(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17488O0O0oO0O0o) == 442) {
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17488O0O0oO0O0o + 4);
                long jM1441O0o0OO0o0O = m1441O0o0OO0o0O(c6454Oo0oOOo0oO);
                if (jM1441O0o0OO0o0O != -9223372036854775807L) {
                    return jM1441O0o0OO0o0O;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Ooo00Ooo00 m1451oOOoooOOoo() {
        return this.f1970oOooOoOooO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long m1452oOoOoOoO() {
        return this.f1967O0OOoO0OOo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int m1453oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        this.f1971oOooooOooo.m17527o000o000(AbstractC6462OooOoOooOo.f17690O00ooO00oo);
        this.f1969oOoOoOoO = true;
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        return 0;
    }
}
