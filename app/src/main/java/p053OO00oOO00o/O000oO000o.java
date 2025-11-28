package p053OO00oOO00o;

import java.util.Arrays;
import p140OoOoOoOo.C1323Oo0oOOo0oO;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OO00oȱOO00oԀȱ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f1337O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f1338O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f1339O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f1340O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f1341O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f1342O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long[] f1343O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int[] f1344O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f1345oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f1346oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1325OoO0OoO0 f1347oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f1348oOooooOooo;

    public O000oO000o(int i, int i2, long j, int i3, InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0) {
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(z);
        this.f1345oOOoooOOoo = j;
        this.f1337O000oO000o = i3;
        this.f1347oOooOoOooO = interfaceC1325OoO0OoO0;
        this.f1348oOooooOooo = m1108oOOoooOOoo(i, i2 == 2 ? 1667497984 : 1651965952);
        this.f1346oOoOoOoO = i2 == 2 ? m1108oOOoooOOoo(i, 1650720768) : -1;
        this.f1343O0o00O0o00 = new long[512];
        this.f1344O0o0OO0o0O = new int[512];
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static int m1108oOOoooOOoo(int i, int i2) {
        return (((i % 10) + 48) << 8) | ((i / 10) + 48) | i2;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long m1109O000oO000o(int i) {
        return (this.f1345oOOoooOOoo * i) / this.f1337O000oO000o;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long m1110O00ooO00oo() {
        return m1109O000oO000o(this.f1340O0OOoO0OOo);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long m1111O0O0oO0O0o() {
        return m1109O000oO000o(1);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final C1323Oo0oOOo0oO m1112O0OOoO0OOo(int i) {
        return new C1323Oo0oOOo0oO(this.f1344O0o0OO0o0O[i] * m1111O0O0oO0O0o(), this.f1343O0o00O0o00[i]);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Oo0o0Oo0o0.oOooOoOooO m1113O0Oo0O0Oo0(long j) {
        int iM1111O0O0oO0O0o = (int) (j / m1111O0O0oO0O0o());
        int iM17587O0OOoO0OOo = AbstractC6462OooOoOooOo.m17587O0OOoO0OOo(this.f1344O0o0OO0o0O, iM1111O0O0oO0O0o, true, true);
        if (this.f1344O0o0OO0o0O[iM17587O0OOoO0OOo] == iM1111O0O0oO0O0o) {
            return new Oo0o0Oo0o0.oOooOoOooO(m1112O0OOoO0OOo(iM17587O0OOoO0OOo));
        }
        C1323Oo0oOOo0oO c1323Oo0oOOo0oOM1112O0OOoO0OOo = m1112O0OOoO0OOo(iM17587O0OOoO0OOo);
        int i = iM17587O0OOoO0OOo + 1;
        return i < this.f1343O0o00O0o00.length ? new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oOM1112O0OOoO0OOo, m1112O0OOoO0OOo(i)) : new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oOM1112O0OOoO0OOo);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean m1114O0OooO0Ooo(int i) {
        return this.f1348oOooooOooo == i || this.f1346oOoOoOoO == i;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m1115O0o00O0o00() {
        this.f1341O0Oo0O0Oo0++;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean m1116O0o0OO0o0O() {
        return Arrays.binarySearch(this.f1344O0o0OO0o0O, this.f1340O0OOoO0OOo) >= 0;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean m1117O0o0oO0o0o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        int i = this.f1339O0O0oO0O0o;
        int iM3444O00ooO00oo = i - this.f1347oOooOoOooO.m3444O00ooO00oo(interfaceC1313O0o0OO0o0O, i, false);
        this.f1339O0O0oO0O0o = iM3444O00ooO00oo;
        boolean z = iM3444O00ooO00oo == 0;
        if (z) {
            if (this.f1338O00ooO00oo > 0) {
                this.f1347oOooOoOooO.mo3390oOOoooOOoo(m1110O00ooO00oo(), m1116O0o0OO0o0O() ? 1 : 0, this.f1338O00ooO00oo, 0, null);
            }
            m1121oOooOoOooO();
        }
        return z;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void m1118O0oO0O0oO0(int i) {
        this.f1338O00ooO00oo = i;
        this.f1339O0O0oO0O0o = i;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m1119O0oOOO0oOO(long j) {
        if (this.f1342O0OooO0Ooo == 0) {
            this.f1340O0OOoO0OOo = 0;
        } else {
            this.f1340O0OOoO0OOo = this.f1344O0o0OO0o0O[AbstractC6462OooOoOooOo.m17588O0Oo0O0Oo0(this.f1343O0o00O0o00, j, true, true)];
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m1120oOoOoOoO() {
        this.f1343O0o00O0o00 = Arrays.copyOf(this.f1343O0o00O0o00, this.f1342O0OooO0Ooo);
        this.f1344O0o0OO0o0O = Arrays.copyOf(this.f1344O0o0OO0o0O, this.f1342O0OooO0Ooo);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m1121oOooOoOooO() {
        this.f1340O0OOoO0OOo++;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m1122oOooooOooo(long j) {
        if (this.f1342O0OooO0Ooo == this.f1344O0o0OO0o0O.length) {
            long[] jArr = this.f1343O0o00O0o00;
            this.f1343O0o00O0o00 = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f1344O0o0OO0o0O;
            this.f1344O0o0OO0o0O = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f1343O0o00O0o00;
        int i = this.f1342O0OooO0Ooo;
        jArr2[i] = j;
        this.f1344O0o0OO0o0O[i] = this.f1341O0Oo0O0Oo0;
        this.f1342O0OooO0Ooo = i + 1;
    }
}
