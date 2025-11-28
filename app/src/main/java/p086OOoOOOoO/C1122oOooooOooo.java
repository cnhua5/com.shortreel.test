package p086OOoOOOoO;

import java.util.Arrays;
import kotlin.UByte;
import p086OOoOOOoO.O0Oo0O0Oo0;
import p140OoOoOoOo.AbstractC1318O0oo0O0oo0;
import p140OoOoOoOo.C1319O0oooO0ooo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.O0ooO0oo;
import p140OoOoOoOo.OOOoOOOo;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOoOȺOOoO̺Ⱥ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1122oOooooOooo extends O0Oo0O0Oo0 {

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public OOOoOOOo f2432O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public oOooOoOooO f2433O0oOOO0oOO;

    /* renamed from: OOoOȺOOoO̺Ⱥ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements O0O0oO0O0o {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public OOOoOOOo f2436oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public OOOoOOOo.oOooOoOooO f2437oOooooOooo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public long f2435oOoOoOoO = -1;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public long f2434oOOoooOOoo = -1;

        public oOooOoOooO(OOOoOOOo oOOoOOOo, OOOoOOOo.oOooOoOooO oooooooooo) {
            this.f2436oOooOoOooO = oOOoOOOo;
            this.f2437oOooooOooo = oooooooooo;
        }

        @Override // p086OOoOOOoO.O0O0oO0O0o
        public Oo0o0Oo0o0 createSeekMap() {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f2435oOoOoOoO != -1);
            return new C1319O0oooO0ooo(this.f2436oOooOoOooO, this.f2435oOoOoOoO);
        }

        @Override // p086OOoOOOoO.O0O0oO0O0o
        /* renamed from: oOooOęoOooOၑę */
        public long mo1839oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
            long j = this.f2434oOOoooOOoo;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.f2434oOOoooOOoo = -1L;
            return j2;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m1874oOooooOooo(long j) {
            this.f2435oOoOoOoO = j;
        }

        @Override // p086OOoOOOoO.O0O0oO0O0o
        public void startSeek(long j) {
            long[] jArr = this.f2437oOooooOooo.f4084oOooOoOooO;
            this.f2434oOOoooOOoo = jArr[AbstractC6462OooOoOooOo.m17588O0Oo0O0Oo0(jArr, j, true, true)];
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static boolean m1871O0oOOO0oOO(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static boolean m1872O0oOoO0oOo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        return c6454Oo0oOOo0oO.m17533oOooOoOooO() >= 5 && c6454Oo0oOOo0oO.m17514OoOooOoOoo() == 127 && c6454Oo0oOOo0oO.m17517Ooo0OOoo0O() == 1179402563;
    }

    @Override // p086OOoOOOoO.O0Oo0O0Oo0
    /* renamed from: O00ooťO00ooӂť */
    public long mo1842O00ooO00oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        if (m1871O0oOOO0oOO(c6454Oo0oOOo0oO.m17486O000oO000o())) {
            return m1873O0oO0O0oO0(c6454Oo0oOOo0oO);
        }
        return -1L;
    }

    @Override // p086OOoOOOoO.O0Oo0O0Oo0
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public boolean mo1843O0Oo0O0Oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j, O0Oo0O0Oo0.C1119oOooooOooo c1119oOooooOooo) {
        byte[] bArrM17486O000oO000o = c6454Oo0oOOo0oO.m17486O000oO000o();
        OOOoOOOo oOOoOOOo = this.f2432O0oO0O0oO0;
        if (oOOoOOOo == null) {
            OOOoOOOo oOOoOOOo2 = new OOOoOOOo(bArrM17486O000oO000o, 17);
            this.f2432O0oO0O0oO0 = oOOoOOOo2;
            c1119oOooooOooo.f2403oOooOoOooO = oOOoOOOo2.m3423O0O0oO0O0o(Arrays.copyOfRange(bArrM17486O000oO000o, 9, c6454Oo0oOOo0oO.m17488O0O0oO0O0o()), null);
            return true;
        }
        if ((bArrM17486O000oO000o[0] & 127) == 3) {
            OOOoOOOo.oOooOoOooO ooooooooooM3412O0O0oO0O0o = O0ooO0oo.m3412O0O0oO0O0o(c6454Oo0oOOo0oO);
            OOOoOOOo oOOoOOOoM3429oOooooOooo = oOOoOOOo.m3429oOooooOooo(ooooooooooM3412O0O0oO0O0o);
            this.f2432O0oO0O0oO0 = oOOoOOOoM3429oOooooOooo;
            this.f2433O0oOOO0oOO = new oOooOoOooO(oOOoOOOoM3429oOooooOooo, ooooooooooM3412O0O0oO0O0o);
            return true;
        }
        if (!m1871O0oOOO0oOO(bArrM17486O000oO000o)) {
            return true;
        }
        oOooOoOooO oooooooooo = this.f2433O0oOOO0oOO;
        if (oooooooooo != null) {
            oooooooooo.m1874oOooooOooo(j);
            c1119oOooooOooo.f2404oOooooOooo = this.f2433O0oOOO0oOO;
        }
        AbstractC6466oOooOoOooO.m17693O000oO000o(c1119oOooooOooo.f2403oOooOoOooO);
        return false;
    }

    @Override // p086OOoOOOoO.O0Oo0O0Oo0
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo1844O0o0OO0o0O(boolean z) {
        super.mo1844O0o0OO0o0O(z);
        if (z) {
            this.f2432O0oO0O0oO0 = null;
            this.f2433O0oOOO0oOO = null;
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final int m1873O0oO0O0oO0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int i = (c6454Oo0oOOo0oO.m17486O000oO000o()[2] & UByte.MAX_VALUE) >> 4;
        if (i == 6 || i == 7) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(4);
            c6454Oo0oOOo0oO.m17522OooooOoooo();
        }
        int iM3404O0OooO0Ooo = AbstractC1318O0oo0O0oo0.m3404O0OooO0Ooo(c6454Oo0oOOo0oO, i);
        c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
        return iM3404O0OooO0Ooo;
    }
}
