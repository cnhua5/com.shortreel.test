package p066OOO0OOO0;

import p048O0oO0o.AbstractC1027oOooooOooo;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1317O0oOoO0oOo;
import p140OoOoOoOo.O0o00O0o00;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOO0ȻOOO0ůȻ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1083oOooooOooo implements O0o00O0o00 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final InterfaceC1317O0oOoO0oOo f2066oOOoooOOoo = new InterfaceC1317O0oOoO0oOo() { // from class: OOO0ȻOOO0ůȻ.oOooOęoOooOၑę
        @Override // p140OoOoOoOo.InterfaceC1317O0oOoO0oOo
        public final O0o00O0o00[] createExtractors() {
            return C1083oOooooOooo.m1507oOOoooOOoo();
        }
    };

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f2067oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C1081oOoOoOoO f2068oOooOoOooO = new C1081oOoOoOoO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f2069oOooooOooo = new C6454Oo0oOOo0oO(2786);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ O0o00O0o00[] m1507oOOoooOOoo() {
        return new O0o00O0o00[]{new C1083oOooooOooo()};
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo956oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        int i = interfaceC1313O0o0OO0o0O.read(this.f2069oOooooOooo.m17486O000oO000o(), 0, 2786);
        if (i == -1) {
            return -1;
        }
        this.f2069oOooooOooo.m17528o00O0o00O0(0);
        this.f2069oOooooOooo.m17526o000oo000o(i);
        if (!this.f2067oOoOoOoO) {
            this.f2068oOooOoOooO.packetStarted(0L, 4);
            this.f2067oOoOoOoO = true;
        }
        this.f2068oOooOoOooO.mo1336oOooooOooo(this.f2069oOooooOooo);
        return 0;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo957oOooOoOooO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o) {
        this.f2068oOooOoOooO.mo1335oOoOoOoO(interfaceC1314O0o0oO0o0o, new Ooo00Ooo00.oOOoooOOoo(0, 1));
        interfaceC1314O0o0oO0o0o.endTracks();
        interfaceC1314O0o0oO0o0o.mo1193oOooooOooo(new Oo0o0Oo0o0.C1322oOooooOooo(-9223372036854775807L));
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo958oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(10);
        int i = 0;
        while (true) {
            interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 10);
            c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
            if (c6454Oo0oOOo0oO.m17518Ooo0oOoo0o() != 4801587) {
                break;
            }
            c6454Oo0oOOo0oO.m17530o00Oo00O(3);
            int iM17513OoOoOOoOoO = c6454Oo0oOOo0oO.m17513OoOoOOoOoO();
            i += iM17513OoOoOOoOoO + 10;
            interfaceC1313O0o0OO0o0O.advancePeekPosition(iM17513OoOoOOoOoO);
        }
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        interfaceC1313O0o0OO0o0O.advancePeekPosition(i);
        int i2 = 0;
        int i3 = i;
        while (true) {
            interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 6);
            c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
            if (c6454Oo0oOOo0oO.m17523OoooOooo() != 2935) {
                interfaceC1313O0o0OO0o0O.resetPeekPosition();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                interfaceC1313O0o0OO0o0O.advancePeekPosition(i3);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int iM1063O0O0oO0O0o = AbstractC1027oOooooOooo.m1063O0O0oO0O0o(c6454Oo0oOOo0oO.m17486O000oO000o());
                if (iM1063O0O0oO0O0o == -1) {
                    return false;
                }
                interfaceC1313O0o0OO0o0O.advancePeekPosition(iM1063O0O0oO0O0o - 6);
            }
        }
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void seek(long j, long j2) {
        this.f2067oOoOoOoO = false;
        this.f2068oOooOoOooO.seek();
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void release() {
    }
}
