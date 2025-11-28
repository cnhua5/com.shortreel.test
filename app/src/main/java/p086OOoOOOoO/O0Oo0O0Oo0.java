package p086OOoOOOoO;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOoOȺOOoO̺Ⱥ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0Oo0O0Oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public long f2390O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long f2391O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f2392O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f2393O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f2394O0Oo0O0Oo0;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f2396O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f2397O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f2398O0o0oO0o0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public O0O0oO0O0o f2399oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public InterfaceC1314O0o0oO0o0o f2400oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public InterfaceC1325OoO0OoO0 f2402oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O000oO000o f2401oOooOoOooO = new O000oO000o();

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public C1119oOooooOooo f2395O0OooO0Ooo = new C1119oOooooOooo();

    /* renamed from: OOoOȺOOoO̺Ⱥ.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1119oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public C4857o0o0o0o0 f2403oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public O0O0oO0O0o f2404oOooooOooo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void mo1845O000oO000o(long j) {
        this.f2392O0O0oO0O0o = j;
    }

    /* renamed from: O00ooťO00ooӂť */
    public abstract long mo1842O00ooO00oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int m1846O0O0oO0O0o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        m1853oOooOoOooO();
        int i = this.f2393O0OOoO0OOo;
        if (i == 0) {
            return m1848O0OooO0Ooo(interfaceC1313O0o0OO0o0O);
        }
        if (i == 1) {
            interfaceC1313O0o0OO0o0O.skipFully((int) this.f2391O00ooO00oo);
            this.f2393O0OOoO0OOo = 2;
            return 0;
        }
        if (i == 2) {
            AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f2399oOOoooOOoo);
            return m1849O0o00O0o00(interfaceC1313O0o0OO0o0O, c1321Oo0OoOo0Oo);
        }
        if (i == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final boolean m1847O0OOoO0OOo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        while (this.f2401oOooOoOooO.m1831oOOoooOOoo(interfaceC1313O0o0OO0o0O)) {
            this.f2396O0o00O0o00 = interfaceC1313O0o0OO0o0O.getPosition() - this.f2391O00ooO00oo;
            if (!mo1843O0Oo0O0Oo0(this.f2401oOooOoOooO.m1832oOoOoOoO(), this.f2391O00ooO00oo, this.f2395O0OooO0Ooo)) {
                return true;
            }
            this.f2391O00ooO00oo = interfaceC1313O0o0OO0o0O.getPosition();
        }
        this.f2393O0OOoO0OOo = 3;
        return false;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public abstract boolean mo1843O0Oo0O0Oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j, C1119oOooooOooo c1119oOooooOooo);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final int m1848O0OooO0Ooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        if (!m1847O0OOoO0OOo(interfaceC1313O0o0OO0o0O)) {
            return -1;
        }
        C4857o0o0o0o0 c4857o0o0o0o0 = this.f2395O0OooO0Ooo.f2403oOooOoOooO;
        this.f2394O0Oo0O0Oo0 = c4857o0o0o0o0.f10934OoO0oOoO0o;
        if (!this.f2398O0o0oO0o0o) {
            this.f2402oOooooOooo.mo3391oOoOoOoO(c4857o0o0o0o0);
            this.f2398O0o0oO0o0o = true;
        }
        O0O0oO0O0o o0O0oO0O0o = this.f2395O0OooO0Ooo.f2404oOooooOooo;
        if (o0O0oO0O0o != null) {
            this.f2399oOOoooOOoo = o0O0oO0O0o;
        } else if (interfaceC1313O0o0OO0o0O.getLength() == -1) {
            this.f2399oOOoooOOoo = new oOoOoOoO();
        } else {
            O00ooO00oo o00ooO00ooM1834oOooooOooo = this.f2401oOooOoOooO.m1834oOooooOooo();
            this.f2399oOOoooOOoo = new C1121oOooOoOooO(this, this.f2391O00ooO00oo, interfaceC1313O0o0OO0o0O.getLength(), o00ooO00ooM1834oOooooOooo.f2379O0OOoO0OOo + o00ooO00ooM1834oOooooOooo.f2380O0Oo0O0Oo0, o00ooO00ooM1834oOooooOooo.f2384oOoOoOoO, (o00ooO00ooM1834oOooooOooo.f2386oOooooOooo & 4) != 0);
        }
        this.f2393O0OOoO0OOo = 2;
        this.f2401oOooOoOooO.m1830O00ooO00oo();
        return 0;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final int m1849O0o00O0o00(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        long jMo1839oOooOoOooO = this.f2399oOOoooOOoo.mo1839oOooOoOooO(interfaceC1313O0o0OO0o0O);
        if (jMo1839oOooOoOooO >= 0) {
            c1321Oo0OoOo0Oo.f4095oOooOoOooO = jMo1839oOooOoOooO;
            return 1;
        }
        if (jMo1839oOooOoOooO < -1) {
            mo1845O000oO000o(-(jMo1839oOooOoOooO + 2));
        }
        if (!this.f2397O0o0OO0o0O) {
            this.f2400oOoOoOoO.mo1193oOooooOooo((Oo0o0Oo0o0) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f2399oOOoooOOoo.createSeekMap()));
            this.f2397O0o0OO0o0O = true;
        }
        if (this.f2396O0o00O0o00 <= 0 && !this.f2401oOooOoOooO.m1831oOOoooOOoo(interfaceC1313O0o0OO0o0O)) {
            this.f2393O0OOoO0OOo = 3;
            return -1;
        }
        this.f2396O0o00O0o00 = 0L;
        C6454Oo0oOOo0oO c6454Oo0oOOo0oOM1832oOoOoOoO = this.f2401oOooOoOooO.m1832oOoOoOoO();
        long jMo1842O00ooO00oo = mo1842O00ooO00oo(c6454Oo0oOOo0oOM1832oOoOoOoO);
        if (jMo1842O00ooO00oo >= 0) {
            long j = this.f2392O0O0oO0O0o;
            if (j + jMo1842O00ooO00oo >= this.f2390O000oO000o) {
                long jM1854oOooooOooo = m1854oOooooOooo(j);
                this.f2402oOooooOooo.m3445oOooOoOooO(c6454Oo0oOOo0oOM1832oOoOoOoO, c6454Oo0oOOo0oOM1832oOoOoOoO.m17488O0O0oO0O0o());
                this.f2402oOooooOooo.mo3390oOOoooOOoo(jM1854oOooooOooo, 1, c6454Oo0oOOo0oOM1832oOoOoOoO.m17488O0O0oO0O0o(), 0, null);
                this.f2390O000oO000o = -1L;
            }
        }
        this.f2392O0O0oO0O0o += jMo1842O00ooO00oo;
        return 0;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo1844O0o0OO0o0O(boolean z) {
        if (z) {
            this.f2395O0OooO0Ooo = new C1119oOooooOooo();
            this.f2391O00ooO00oo = 0L;
            this.f2393O0OOoO0OOo = 0;
        } else {
            this.f2393O0OOoO0OOo = 1;
        }
        this.f2390O000oO000o = -1L;
        this.f2392O0O0oO0O0o = 0L;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m1850O0o0oO0o0o(long j, long j2) {
        this.f2401oOooOoOooO.m1829O000oO000o();
        if (j == 0) {
            mo1844O0o0OO0o0O(!this.f2397O0o0OO0o0O);
        } else if (this.f2393O0OOoO0OOo != 0) {
            this.f2390O000oO000o = m1852oOoOoOoO(j2);
            ((O0O0oO0O0o) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f2399oOOoooOOoo)).startSeek(this.f2390O000oO000o);
            this.f2393O0OOoO0OOo = 2;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m1851oOOoooOOoo(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0) {
        this.f2400oOoOoOoO = interfaceC1314O0o0oO0o0o;
        this.f2402oOooooOooo = interfaceC1325OoO0OoO0;
        mo1844O0o0OO0o0O(true);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long m1852oOoOoOoO(long j) {
        return (this.f2394O0Oo0O0Oo0 * j) / 1000000;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m1853oOooOoOooO() {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f2402oOooooOooo);
        AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f2400oOoOoOoO);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long m1854oOooooOooo(long j) {
        return (j * 1000000) / this.f2394O0Oo0O0Oo0;
    }

    /* renamed from: OOoOȺOOoO̺Ⱥ.O0Oo0ũO0Oo0ಒũ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements O0O0oO0O0o {
        public oOoOoOoO() {
        }

        @Override // p086OOoOOOoO.O0O0oO0O0o
        public Oo0o0Oo0o0 createSeekMap() {
            return new Oo0o0Oo0o0.C1322oOooooOooo(-9223372036854775807L);
        }

        @Override // p086OOoOOOoO.O0O0oO0O0o
        /* renamed from: oOooOęoOooOၑę */
        public long mo1839oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
            return -1L;
        }

        @Override // p086OOoOOOoO.O0O0oO0O0o
        public void startSeek(long j) {
        }
    }
}
