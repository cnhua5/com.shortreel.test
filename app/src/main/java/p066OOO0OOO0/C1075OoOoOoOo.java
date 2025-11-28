package p066OOO0OOO0;

import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Ooo00Ooo00;

/* renamed from: OOO0ȻOOO0ůȻ.OoOoƒOoOoतƒ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1075OoOoOoOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f2031O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f2032O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean f2036oOOoooOOoo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f2038oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Ooo00Ooo00 f2039oOooooOooo = new Ooo00Ooo00(0);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f2033O0O0oO0O0o = -9223372036854775807L;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f2034O0OOoO0OOo = -9223372036854775807L;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f2035O0Oo0O0Oo0 = -9223372036854775807L;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f2037oOoOoOoO = new C6454Oo0oOOo0oO();

    public C1075OoOoOoOo(int i) {
        this.f2038oOooOoOooO = i;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m1485O000oO000o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo, int i) {
        if (i <= 0) {
            return m1492oOooOoOooO(interfaceC1313O0o0OO0o0O);
        }
        if (!this.f2032O00ooO00oo) {
            return m1488O0OOoO0OOo(interfaceC1313O0o0OO0o0O, c1321Oo0OoOo0Oo, i);
        }
        if (this.f2034O0OOoO0OOo == -9223372036854775807L) {
            return m1492oOooOoOooO(interfaceC1313O0o0OO0o0O);
        }
        if (!this.f2031O000oO000o) {
            return m1486O00ooO00oo(interfaceC1313O0o0OO0o0O, c1321Oo0OoOo0Oo, i);
        }
        long j = this.f2033O0O0oO0O0o;
        if (j == -9223372036854775807L) {
            return m1492oOooOoOooO(interfaceC1313O0o0OO0o0O);
        }
        long jM17579oOooooOooo = this.f2039oOooooOooo.m17579oOooooOooo(this.f2034O0OOoO0OOo) - this.f2039oOooooOooo.m17579oOooooOooo(j);
        this.f2035O0Oo0O0Oo0 = jM17579oOooooOooo;
        if (jM17579oOooooOooo < 0) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("TsDurationReader", "Invalid duration: " + this.f2035O0Oo0O0Oo0 + ". Using TIME_UNSET instead.");
            this.f2035O0Oo0O0Oo0 = -9223372036854775807L;
        }
        return m1492oOooOoOooO(interfaceC1313O0o0OO0o0O);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int m1486O00ooO00oo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo, int i) {
        int iMin = (int) Math.min(this.f2038oOooOoOooO, interfaceC1313O0o0OO0o0O.getLength());
        long j = 0;
        if (interfaceC1313O0o0OO0o0O.getPosition() != j) {
            c1321Oo0OoOo0Oo.f4095oOooOoOooO = j;
            return 1;
        }
        this.f2037oOoOoOoO.m17524o0000o0000(iMin);
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        interfaceC1313O0o0OO0o0O.peekFully(this.f2037oOoOoOoO.m17486O000oO000o(), 0, iMin);
        this.f2033O0O0oO0O0o = m1487O0O0oO0O0o(this.f2037oOoOoOoO, i);
        this.f2031O000oO000o = true;
        return 0;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final long m1487O0O0oO0O0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        int iM17488O0O0oO0O0o = c6454Oo0oOOo0oO.m17488O0O0oO0O0o();
        for (int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo(); iM17487O00ooO00oo < iM17488O0O0oO0O0o; iM17487O00ooO00oo++) {
            if (c6454Oo0oOOo0oO.m17486O000oO000o()[iM17487O00ooO00oo] == 71) {
                long jM1499oOoOoOoO = AbstractC1078Ooo0OOoo0O.m1499oOoOoOoO(c6454Oo0oOOo0oO, iM17487O00ooO00oo, i);
                if (jM1499oOoOoOoO != -9223372036854775807L) {
                    return jM1499oOoOoOoO;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int m1488O0OOoO0OOo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo, int i) {
        long length = interfaceC1313O0o0OO0o0O.getLength();
        int iMin = (int) Math.min(this.f2038oOooOoOooO, length);
        long j = length - iMin;
        if (interfaceC1313O0o0OO0o0O.getPosition() != j) {
            c1321Oo0OoOo0Oo.f4095oOooOoOooO = j;
            return 1;
        }
        this.f2037oOoOoOoO.m17524o0000o0000(iMin);
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        interfaceC1313O0o0OO0o0O.peekFully(this.f2037oOoOoOoO.m17486O000oO000o(), 0, iMin);
        this.f2034O0OOoO0OOo = m1489O0Oo0O0Oo0(this.f2037oOoOoOoO, i);
        this.f2032O00ooO00oo = true;
        return 0;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final long m1489O0Oo0O0Oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        int iM17488O0O0oO0O0o = c6454Oo0oOOo0oO.m17488O0O0oO0O0o();
        for (int i2 = iM17488O0O0oO0O0o - 188; i2 >= iM17487O00ooO00oo; i2--) {
            if (AbstractC1078Ooo0OOoo0O.m1501oOooooOooo(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17487O00ooO00oo, iM17488O0O0oO0O0o, i2)) {
                long jM1499oOoOoOoO = AbstractC1078Ooo0OOoo0O.m1499oOoOoOoO(c6454Oo0oOOo0oO, i2, i);
                if (jM1499oOoOoOoO != -9223372036854775807L) {
                    return jM1499oOoOoOoO;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m1490oOOoooOOoo() {
        return this.f2036oOOoooOOoo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Ooo00Ooo00 m1491oOoOoOoO() {
        return this.f2039oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int m1492oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        this.f2037oOoOoOoO.m17527o000o000(AbstractC6462OooOoOooOo.f17690O00ooO00oo);
        this.f2036oOOoooOOoo = true;
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        return 0;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long m1493oOooooOooo() {
        return this.f2035O0Oo0O0Oo0;
    }
}
