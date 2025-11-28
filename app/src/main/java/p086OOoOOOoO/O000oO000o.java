package p086OOoOOOoO;

import java.util.Arrays;
import p140OoOoOoOo.AbstractC1315O0oO0O0oO0;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOoOȺOOoO̺Ⱥ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f2371O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f2372oOOoooOOoo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O00ooO00oo f2374oOooOoOooO = new O00ooO00oo();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f2375oOooooOooo = new C6454Oo0oOOo0oO(new byte[65025], 0);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f2373oOoOoOoO = -1;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m1829O000oO000o() {
        this.f2374oOooOoOooO.m1838oOooooOooo();
        this.f2375oOooooOooo.m17524o0000o0000(0);
        this.f2373oOoOoOoO = -1;
        this.f2371O000oO000o = false;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m1830O00ooO00oo() {
        if (this.f2375oOooooOooo.m17486O000oO000o().length == 65025) {
            return;
        }
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = this.f2375oOooooOooo;
        c6454Oo0oOOo0oO.m17525o000Oo000O(Arrays.copyOf(c6454Oo0oOOo0oO.m17486O000oO000o(), Math.max(65025, this.f2375oOooooOooo.m17488O0O0oO0O0o())), this.f2375oOooooOooo.m17488O0O0oO0O0o());
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m1831oOOoooOOoo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        int i;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(interfaceC1313O0o0OO0o0O != null);
        if (this.f2371O000oO000o) {
            this.f2371O000oO000o = false;
            this.f2375oOooooOooo.m17524o0000o0000(0);
        }
        while (!this.f2371O000oO000o) {
            if (this.f2373oOoOoOoO < 0) {
                if (!this.f2374oOooOoOooO.m1836oOoOoOoO(interfaceC1313O0o0OO0o0O) || !this.f2374oOooOoOooO.m1837oOooOoOooO(interfaceC1313O0o0OO0o0O, true)) {
                    return false;
                }
                O00ooO00oo o00ooO00oo = this.f2374oOooOoOooO;
                int iM1833oOooOoOooO = o00ooO00oo.f2379O0OOoO0OOo;
                if ((o00ooO00oo.f2386oOooooOooo & 1) == 1 && this.f2375oOooooOooo.m17488O0O0oO0O0o() == 0) {
                    iM1833oOooOoOooO += m1833oOooOoOooO(0);
                    i = this.f2372oOOoooOOoo;
                } else {
                    i = 0;
                }
                if (!AbstractC1315O0oO0O0oO0.m3393O000oO000o(interfaceC1313O0o0OO0o0O, iM1833oOooOoOooO)) {
                    return false;
                }
                this.f2373oOoOoOoO = i;
            }
            int iM1833oOooOoOooO2 = m1833oOooOoOooO(this.f2373oOoOoOoO);
            int i2 = this.f2373oOoOoOoO + this.f2372oOOoooOOoo;
            if (iM1833oOooOoOooO2 > 0) {
                C6454Oo0oOOo0oO c6454Oo0oOOo0oO = this.f2375oOooooOooo;
                c6454Oo0oOOo0oO.m17532oOoOoOoO(c6454Oo0oOOo0oO.m17488O0O0oO0O0o() + iM1833oOooOoOooO2);
                if (!AbstractC1315O0oO0O0oO0.m3394oOOoooOOoo(interfaceC1313O0o0OO0o0O, this.f2375oOooooOooo.m17486O000oO000o(), this.f2375oOooooOooo.m17488O0O0oO0O0o(), iM1833oOooOoOooO2)) {
                    return false;
                }
                C6454Oo0oOOo0oO c6454Oo0oOOo0oO2 = this.f2375oOooooOooo;
                c6454Oo0oOOo0oO2.m17526o000oo000o(c6454Oo0oOOo0oO2.m17488O0O0oO0O0o() + iM1833oOooOoOooO2);
                this.f2371O000oO000o = this.f2374oOooOoOooO.f2381O0OooO0Ooo[i2 + (-1)] != 255;
            }
            if (i2 == this.f2374oOooOoOooO.f2378O0O0oO0O0o) {
                i2 = -1;
            }
            this.f2373oOoOoOoO = i2;
        }
        return true;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public C6454Oo0oOOo0oO m1832oOoOoOoO() {
        return this.f2375oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int m1833oOooOoOooO(int i) {
        int i2;
        int i3 = 0;
        this.f2372oOOoooOOoo = 0;
        do {
            int i4 = this.f2372oOOoooOOoo;
            int i5 = i + i4;
            O00ooO00oo o00ooO00oo = this.f2374oOooOoOooO;
            if (i5 >= o00ooO00oo.f2378O0O0oO0O0o) {
                break;
            }
            int[] iArr = o00ooO00oo.f2381O0OooO0Ooo;
            this.f2372oOOoooOOoo = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O00ooO00oo m1834oOooooOooo() {
        return this.f2374oOooOoOooO;
    }
}
