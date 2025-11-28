package p066OOO0OOO0;

import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1317O0oOoO0oOo;
import p140OoOoOoOo.O0o00O0o00;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p140OoOoOoOo.oOOoooOOoo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Oo0o0Oo0o0;

/* renamed from: OOO0ȻOOO0ůȻ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0OOoO0OOo implements O0o00O0o00 {

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final InterfaceC1317O0oOoO0oOo f1725O0o0oO0o0o = new InterfaceC1317O0oOoO0oOo() { // from class: OOO0ȻOOO0ůȻ.O0O0oŦO0O0oࢼŦ
        @Override // p140OoOoOoOo.InterfaceC1317O0oOoO0oOo
        public final O0o00O0o00[] createExtractors() {
            return O0OOoO0OOo.m1339oOOoooOOoo();
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Oo0o0Oo0o0 f1726O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public InterfaceC1314O0o0oO0o0o f1727O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f1728O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f1729O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f1730O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f1731O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f1732O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f1733O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f1734oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f1735oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f1736oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f1737oOooooOooo;

    public O0OOoO0OOo() {
        this(0);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    private static int m1337O00ooO00oo(int i, long j) {
        return (int) ((i * 8000000) / j);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    private p140OoOoOoOo.Oo0o0Oo0o0 m1338O0O0oO0O0o(long j, boolean z) {
        return new oOOoooOOoo(j, this.f1729O0OOoO0OOo, m1337O00ooO00oo(this.f1730O0Oo0O0Oo0, this.f1737oOooooOooo.m1347O0OOoO0OOo()), this.f1730O0Oo0O0Oo0, z);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ O0o00O0o00[] m1339oOOoooOOoo() {
        return new O0o00O0o00[]{new O0OOoO0OOo()};
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m1340O000oO000o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        int iM17470O0OOoO0OOo;
        if (this.f1731O0OooO0Ooo) {
            return;
        }
        this.f1730O0Oo0O0Oo0 = -1;
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        long j = 0;
        if (interfaceC1313O0o0OO0o0O.getPosition() == 0) {
            m1342O0Oo0O0Oo0(interfaceC1313O0o0OO0o0O);
        }
        int i = 0;
        int i2 = 0;
        do {
            try {
                if (!interfaceC1313O0o0OO0o0O.peekFully(this.f1734oOOoooOOoo.m17486O000oO000o(), 0, 2, true)) {
                    break;
                }
                this.f1734oOOoooOOoo.m17528o00O0o00O0(0);
                if (!O0Oo0O0Oo0.m1344O0OooO0Ooo(this.f1734oOOoooOOoo.m17523OoooOooo())) {
                    break;
                }
                if (!interfaceC1313O0o0OO0o0O.peekFully(this.f1734oOOoooOOoo.m17486O000oO000o(), 0, 4, true)) {
                    break;
                }
                this.f1726O000oO000o.m17478O0oOoO0oOo(14);
                iM17470O0OOoO0OOo = this.f1726O000oO000o.m17470O0OOoO0OOo(13);
                if (iM17470O0OOoO0OOo <= 6) {
                    this.f1731O0OooO0Ooo = true;
                    throw ParserException.m8356oOooOoOooO("Malformed ADTS stream", null);
                }
                j += iM17470O0OOoO0OOo;
                i2++;
                if (i2 == 1000) {
                    break;
                }
            } catch (EOFException unused) {
            }
        } while (interfaceC1313O0o0OO0o0O.advancePeekPosition(iM17470O0OOoO0OOo - 6, true));
        i = i2;
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        if (i > 0) {
            this.f1730O0Oo0O0Oo0 = (int) (j / i);
        } else {
            this.f1730O0Oo0O0Oo0 = -1;
        }
        this.f1731O0OooO0Ooo = true;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m1341O0OOoO0OOo(long j, boolean z) {
        if (this.f1733O0o0OO0o0O) {
            return;
        }
        boolean z2 = (this.f1736oOooOoOooO & 1) != 0 && this.f1730O0Oo0O0Oo0 > 0;
        if (z2 && this.f1737oOooooOooo.m1347O0OOoO0OOo() == -9223372036854775807L && !z) {
            return;
        }
        if (!z2 || this.f1737oOooooOooo.m1347O0OOoO0OOo() == -9223372036854775807L) {
            this.f1727O00ooO00oo.mo1193oOooooOooo(new Oo0o0Oo0o0.C1322oOooooOooo(-9223372036854775807L));
        } else {
            this.f1727O00ooO00oo.mo1193oOooooOooo(m1338O0O0oO0O0o(j, (this.f1736oOooOoOooO & 2) != 0));
        }
        this.f1733O0o0OO0o0O = true;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int m1342O0Oo0O0Oo0(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        int i = 0;
        while (true) {
            interfaceC1313O0o0OO0o0O.peekFully(this.f1734oOOoooOOoo.m17486O000oO000o(), 0, 10);
            this.f1734oOOoooOOoo.m17528o00O0o00O0(0);
            if (this.f1734oOOoooOOoo.m17518Ooo0oOoo0o() != 4801587) {
                break;
            }
            this.f1734oOOoooOOoo.m17530o00Oo00O(3);
            int iM17513OoOoOOoOoO = this.f1734oOOoooOOoo.m17513OoOoOOoOoO();
            i += iM17513OoOoOOoOoO + 10;
            interfaceC1313O0o0OO0o0O.advancePeekPosition(iM17513OoOoOOoOoO);
        }
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        interfaceC1313O0o0OO0o0O.advancePeekPosition(i);
        if (this.f1729O0OOoO0OOo == -1) {
            this.f1729O0OOoO0OOo = i;
        }
        return i;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo956oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) throws ParserException {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1727O00ooO00oo);
        long length = interfaceC1313O0o0OO0o0O.getLength();
        int i = this.f1736oOooOoOooO;
        if ((i & 2) != 0 || ((i & 1) != 0 && length != -1)) {
            m1340O000oO000o(interfaceC1313O0o0OO0o0O);
        }
        int i2 = interfaceC1313O0o0OO0o0O.read(this.f1735oOoOoOoO.m17486O000oO000o(), 0, 2048);
        boolean z = i2 == -1;
        m1341O0OOoO0OOo(length, z);
        if (z) {
            return -1;
        }
        this.f1735oOoOoOoO.m17528o00O0o00O0(0);
        this.f1735oOoOoOoO.m17526o000oo000o(i2);
        if (!this.f1732O0o00O0o00) {
            this.f1737oOooooOooo.packetStarted(this.f1728O0O0oO0O0o, 4);
            this.f1732O0o00O0o00 = true;
        }
        this.f1737oOooooOooo.mo1336oOooooOooo(this.f1735oOoOoOoO);
        return 0;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo957oOooOoOooO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o) {
        this.f1727O00ooO00oo = interfaceC1314O0o0oO0o0o;
        this.f1737oOooooOooo.mo1335oOoOoOoO(interfaceC1314O0o0oO0o0o, new Ooo00Ooo00.oOOoooOOoo(0, 1));
        interfaceC1314O0o0oO0o0o.endTracks();
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo958oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        int iM1342O0Oo0O0Oo0 = m1342O0Oo0O0Oo0(interfaceC1313O0o0OO0o0O);
        int i = iM1342O0Oo0O0Oo0;
        int i2 = 0;
        int i3 = 0;
        do {
            interfaceC1313O0o0OO0o0O.peekFully(this.f1734oOOoooOOoo.m17486O000oO000o(), 0, 2);
            this.f1734oOOoooOOoo.m17528o00O0o00O0(0);
            if (O0Oo0O0Oo0.m1344O0OooO0Ooo(this.f1734oOOoooOOoo.m17523OoooOooo())) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                interfaceC1313O0o0OO0o0O.peekFully(this.f1734oOOoooOOoo.m17486O000oO000o(), 0, 4);
                this.f1726O000oO000o.m17478O0oOoO0oOo(14);
                int iM17470O0OOoO0OOo = this.f1726O000oO000o.m17470O0OOoO0OOo(13);
                if (iM17470O0OOoO0OOo <= 6) {
                    i++;
                    interfaceC1313O0o0OO0o0O.resetPeekPosition();
                    interfaceC1313O0o0OO0o0O.advancePeekPosition(i);
                } else {
                    interfaceC1313O0o0OO0o0O.advancePeekPosition(iM17470O0OOoO0OOo - 6);
                    i3 += iM17470O0OOoO0OOo;
                }
            } else {
                i++;
                interfaceC1313O0o0OO0o0O.resetPeekPosition();
                interfaceC1313O0o0OO0o0O.advancePeekPosition(i);
            }
            i2 = 0;
            i3 = 0;
        } while (i - iM1342O0Oo0O0Oo0 < 8192);
        return false;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void seek(long j, long j2) {
        this.f1732O0o00O0o00 = false;
        this.f1737oOooooOooo.seek();
        this.f1728O0O0oO0O0o = j2;
    }

    public O0OOoO0OOo(int i) {
        this.f1736oOooOoOooO = (i & 2) != 0 ? i | 1 : i;
        this.f1737oOooooOooo = new O0Oo0O0Oo0(true);
        this.f1735oOoOoOoO = new C6454Oo0oOOo0oO(2048);
        this.f1730O0Oo0O0Oo0 = -1;
        this.f1729O0OOoO0OOo = -1L;
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(10);
        this.f1734oOOoooOOoo = c6454Oo0oOOo0oO;
        this.f1726O000oO000o = new p232o0ooo0oo.Oo0o0Oo0o0(c6454Oo0oOOo0oO.m17486O000oO000o());
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void release() {
    }
}
