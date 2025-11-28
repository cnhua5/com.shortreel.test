package p066OOO0OOO0;

import p048O0oO0o.AbstractC1024oOoOoOoO;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1317O0oOoO0oOo;
import p140OoOoOoOo.O0o00O0o00;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOO0ȻOOO0ůȻ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O000oO000o implements O0o00O0o00 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final InterfaceC1317O0oOoO0oOo f1708oOOoooOOoo = new InterfaceC1317O0oOoO0oOo() { // from class: OOO0ȻOOO0ůȻ.oOOooşoOOooವş
        @Override // p140OoOoOoOo.InterfaceC1317O0oOoO0oOo
        public final O0o00O0o00[] createExtractors() {
            return O000oO000o.m1331oOOoooOOoo();
        }
    };

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f1709oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O00ooO00oo f1710oOooOoOooO = new O00ooO00oo();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f1711oOooooOooo = new C6454Oo0oOOo0oO(16384);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ O0o00O0o00[] m1331oOOoooOOoo() {
        return new O0o00O0o00[]{new O000oO000o()};
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo956oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        int i = interfaceC1313O0o0OO0o0O.read(this.f1711oOooooOooo.m17486O000oO000o(), 0, 16384);
        if (i == -1) {
            return -1;
        }
        this.f1711oOooooOooo.m17528o00O0o00O0(0);
        this.f1711oOooooOooo.m17526o000oo000o(i);
        if (!this.f1709oOoOoOoO) {
            this.f1710oOooOoOooO.packetStarted(0L, 4);
            this.f1709oOoOoOoO = true;
        }
        this.f1710oOooOoOooO.mo1336oOooooOooo(this.f1711oOooooOooo);
        return 0;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo957oOooOoOooO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o) {
        this.f1710oOooOoOooO.mo1335oOoOoOoO(interfaceC1314O0o0oO0o0o, new Ooo00Ooo00.oOOoooOOoo(0, 1));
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
            interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 7);
            c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
            int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
            if (iM17523OoooOooo == 44096 || iM17523OoooOooo == 44097) {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int iM1049O000oO000o = AbstractC1024oOoOoOoO.m1049O000oO000o(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17523OoooOooo);
                if (iM1049O000oO000o == -1) {
                    return false;
                }
                interfaceC1313O0o0OO0o0O.advancePeekPosition(iM1049O000oO000o - 7);
            } else {
                interfaceC1313O0o0OO0o0O.resetPeekPosition();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                interfaceC1313O0o0OO0o0O.advancePeekPosition(i3);
                i2 = 0;
            }
        }
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void seek(long j, long j2) {
        this.f1709oOoOoOoO = false;
        this.f1710oOooOoOooO.seek();
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void release() {
    }
}
