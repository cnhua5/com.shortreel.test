package p066OOO0OOO0;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Ooo00Ooo00;

/* renamed from: OOO0ȻOOO0ůȻ.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1067OOoOOOoO implements InterfaceC1072OoO0OoO0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public InterfaceC1325OoO0OoO0 f1947oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public C4857o0o0o0o0 f1948oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Ooo00Ooo00 f1949oOooooOooo;

    public C1067OOoOOOoO(String str) {
        this.f1948oOooOoOooO = new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo(str).m9242OoOoOOoOoO();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m1428oOoOoOoO() {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1949oOooooOooo);
        AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1947oOoOoOoO);
    }

    @Override // p066OOO0OOO0.InterfaceC1072OoO0OoO0
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo1429oOooOoOooO(Ooo00Ooo00 ooo00Ooo00, InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, Ooo00Ooo00.oOOoooOOoo oooooooooo) {
        this.f1949oOooooOooo = ooo00Ooo00;
        oooooooooo.m1496oOooOoOooO();
        InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0Track = interfaceC1314O0o0oO0o0o.track(oooooooooo.m1495oOoOoOoO(), 5);
        this.f1947oOoOoOoO = interfaceC1325OoO0OoO0Track;
        interfaceC1325OoO0OoO0Track.mo3391oOoOoOoO(this.f1948oOooOoOooO);
    }

    @Override // p066OOO0OOO0.InterfaceC1072OoO0OoO0
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo1430oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        m1428oOoOoOoO();
        long jM17576oOOoooOOoo = this.f1949oOooooOooo.m17576oOOoooOOoo();
        long jM17574O000oO000o = this.f1949oOooooOooo.m17574O000oO000o();
        if (jM17576oOOoooOOoo == -9223372036854775807L || jM17574O000oO000o == -9223372036854775807L) {
            return;
        }
        C4857o0o0o0o0 c4857o0o0o0o0 = this.f1948oOooOoOooO;
        if (jM17574O000oO000o != c4857o0o0o0o0.f10923O0oooO0ooo) {
            C4857o0o0o0o0 c4857o0o0o0o0M9242OoOoOOoOoO = c4857o0o0o0o0.m9209oOooooOooo().m9270o0Oooo0Ooo(jM17574O000oO000o).m9242OoOoOOoOoO();
            this.f1948oOooOoOooO = c4857o0o0o0o0M9242OoOoOOoOoO;
            this.f1947oOoOoOoO.mo3391oOoOoOoO(c4857o0o0o0o0M9242OoOoOOoOoO);
        }
        int iM17533oOooOoOooO = c6454Oo0oOOo0oO.m17533oOooOoOooO();
        this.f1947oOoOoOoO.m3445oOooOoOooO(c6454Oo0oOOo0oO, iM17533oOooOoOooO);
        this.f1947oOoOoOoO.mo3390oOOoooOOoo(jM17576oOOoooOOoo, 1, iM17533oOooOoOooO, 0, null);
    }
}
