package p066OOO0OOO0;

import androidx.core.view.InputDeviceCompat;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Ooo00Ooo00;

/* renamed from: OOO0ȻOOO0ůȻ.OoO0oƋOoO0oǯƋ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1071OoO0oOoO0o implements Ooo00Ooo00 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f1994O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f1995O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f1996oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f1997oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1072OoO0OoO0 f1998oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f1999oOooooOooo = new C6454Oo0oOOo0oO(32);

    public C1071OoO0oOoO0o(InterfaceC1072OoO0OoO0 interfaceC1072OoO0OoO0) {
        this.f1998oOooOoOooO = interfaceC1072OoO0OoO0;
    }

    @Override // p066OOO0OOO0.Ooo00Ooo00
    /* renamed from: oOooOęoOooOၑę */
    public void mo1435oOooOoOooO(Ooo00Ooo00 ooo00Ooo00, InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, Ooo00Ooo00.oOOoooOOoo oooooooooo) {
        this.f1998oOooOoOooO.mo1429oOooOoOooO(ooo00Ooo00, interfaceC1314O0o0oO0o0o, oooooooooo);
        this.f1995O00ooO00oo = true;
    }

    @Override // p066OOO0OOO0.Ooo00Ooo00
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo1436oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        boolean z = (i & 1) != 0;
        int iM17487O00ooO00oo = z ? c6454Oo0oOOo0oO.m17487O00ooO00oo() + c6454Oo0oOOo0oO.m17514OoOooOoOoo() : -1;
        if (this.f1995O00ooO00oo) {
            if (!z) {
                return;
            }
            this.f1995O00ooO00oo = false;
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
            this.f1996oOOoooOOoo = 0;
        }
        while (c6454Oo0oOOo0oO.m17533oOooOoOooO() > 0) {
            int i2 = this.f1996oOOoooOOoo;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                    c6454Oo0oOOo0oO.m17528o00O0o00O0(c6454Oo0oOOo0oO.m17487O00ooO00oo() - 1);
                    if (iM17514OoOooOoOoo == 255) {
                        this.f1995O00ooO00oo = true;
                        return;
                    }
                }
                int iMin = Math.min(c6454Oo0oOOo0oO.m17533oOooOoOooO(), 3 - this.f1996oOOoooOOoo);
                c6454Oo0oOOo0oO.m17493O0o0OO0o0O(this.f1999oOooooOooo.m17486O000oO000o(), this.f1996oOOoooOOoo, iMin);
                int i3 = this.f1996oOOoooOOoo + iMin;
                this.f1996oOOoooOOoo = i3;
                if (i3 == 3) {
                    this.f1999oOooooOooo.m17528o00O0o00O0(0);
                    this.f1999oOooooOooo.m17526o000oo000o(3);
                    this.f1999oOooooOooo.m17530o00Oo00O(1);
                    int iM17514OoOooOoOoo2 = this.f1999oOooooOooo.m17514OoOooOoOoo();
                    int iM17514OoOooOoOoo3 = this.f1999oOooooOooo.m17514OoOooOoOoo();
                    this.f1994O000oO000o = (iM17514OoOooOoOoo2 & 128) != 0;
                    this.f1997oOoOoOoO = (((iM17514OoOooOoOoo2 & 15) << 8) | iM17514OoOooOoOoo3) + 3;
                    int iM17534oOooooOooo = this.f1999oOooooOooo.m17534oOooooOooo();
                    int i4 = this.f1997oOoOoOoO;
                    if (iM17534oOooooOooo < i4) {
                        this.f1999oOooooOooo.m17532oOoOoOoO(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(i4, this.f1999oOooooOooo.m17534oOooooOooo() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(c6454Oo0oOOo0oO.m17533oOooOoOooO(), this.f1997oOoOoOoO - this.f1996oOOoooOOoo);
                c6454Oo0oOOo0oO.m17493O0o0OO0o0O(this.f1999oOooooOooo.m17486O000oO000o(), this.f1996oOOoooOOoo, iMin2);
                int i5 = this.f1996oOOoooOOoo + iMin2;
                this.f1996oOOoooOOoo = i5;
                int i6 = this.f1997oOoOoOoO;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.f1994O000oO000o) {
                        this.f1999oOooooOooo.m17526o000oo000o(i6);
                    } else {
                        if (AbstractC6462OooOoOooOo.m17598O0ooO0oo(this.f1999oOooooOooo.m17486O000oO000o(), 0, this.f1997oOoOoOoO, -1) != 0) {
                            this.f1995O00ooO00oo = true;
                            return;
                        }
                        this.f1999oOooooOooo.m17526o000oo000o(this.f1997oOoOoOoO - 4);
                    }
                    this.f1999oOooooOooo.m17528o00O0o00O0(0);
                    this.f1998oOooOoOooO.mo1430oOooooOooo(this.f1999oOooooOooo);
                    this.f1996oOOoooOOoo = 0;
                }
            }
        }
    }

    @Override // p066OOO0OOO0.Ooo00Ooo00
    public void seek() {
        this.f1995O00ooO00oo = true;
    }
}
