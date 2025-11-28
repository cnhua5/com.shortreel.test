package p086OOoOOOoO;

import com.google.android.exoplayer2.ParserException;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1317O0oOoO0oOo;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p140OoOoOoOo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOoOȺOOoO̺Ⱥ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOOoooOOoo implements O0o00O0o00 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final InterfaceC1317O0oOoO0oOo f2415oOOoooOOoo = new InterfaceC1317O0oOoO0oOo() { // from class: OOoOȺOOoO̺Ⱥ.oOoOŞoOoO๓Ş
        @Override // p140OoOoOoOo.InterfaceC1317O0oOoO0oOo
        public final O0o00O0o00[] createExtractors() {
            return oOOoooOOoo.m1861oOOoooOOoo();
        }
    };

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f2416oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public InterfaceC1314O0o0oO0o0o f2417oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O0Oo0O0Oo0 f2418oOooooOooo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static C6454Oo0oOOo0oO m1860O000oO000o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
        return c6454Oo0oOOo0oO;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ O0o00O0o00[] m1861oOOoooOOoo() {
        return new O0o00O0o00[]{new oOOoooOOoo()};
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final boolean m1862O00ooO00oo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        O00ooO00oo o00ooO00oo = new O00ooO00oo();
        if (o00ooO00oo.m1837oOooOoOooO(interfaceC1313O0o0OO0o0O, true) && (o00ooO00oo.f2386oOooooOooo & 2) == 2) {
            int iMin = Math.min(o00ooO00oo.f2380O0Oo0O0Oo0, 8);
            C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(iMin);
            interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, iMin);
            if (C1122oOooooOooo.m1872O0oOoO0oOo(m1860O000oO000o(c6454Oo0oOOo0oO))) {
                this.f2418oOooooOooo = new C1122oOooooOooo();
            } else if (C1120O0OooO0Ooo.m1858O0ooO0oo(m1860O000oO000o(c6454Oo0oOOo0oO))) {
                this.f2418oOooooOooo = new C1120O0OooO0Ooo();
            } else if (O0OOoO0OOo.m1841O0oOOO0oOO(m1860O000oO000o(c6454Oo0oOOo0oO))) {
                this.f2418oOooooOooo = new O0OOoO0OOo();
            }
            return true;
        }
        return false;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo956oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) throws ParserException {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f2417oOooOoOooO);
        if (this.f2418oOooooOooo == null) {
            if (!m1862O00ooO00oo(interfaceC1313O0o0OO0o0O)) {
                throw ParserException.m8356oOooOoOooO("Failed to determine bitstream type", null);
            }
            interfaceC1313O0o0OO0o0O.resetPeekPosition();
        }
        if (!this.f2416oOoOoOoO) {
            InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0Track = this.f2417oOooOoOooO.track(0, 1);
            this.f2417oOooOoOooO.endTracks();
            this.f2418oOooooOooo.m1851oOOoooOOoo(this.f2417oOooOoOooO, interfaceC1325OoO0OoO0Track);
            this.f2416oOoOoOoO = true;
        }
        return this.f2418oOooooOooo.m1846O0O0oO0O0o(interfaceC1313O0o0OO0o0O, c1321Oo0OoOo0Oo);
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo957oOooOoOooO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o) {
        this.f2417oOooOoOooO = interfaceC1314O0o0oO0o0o;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo958oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        try {
            return m1862O00ooO00oo(interfaceC1313O0o0OO0o0O);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void seek(long j, long j2) {
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.f2418oOooooOooo;
        if (o0Oo0O0Oo0 != null) {
            o0Oo0O0Oo0.m1850O0o0oO0o0o(j, j2);
        }
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void release() {
    }
}
