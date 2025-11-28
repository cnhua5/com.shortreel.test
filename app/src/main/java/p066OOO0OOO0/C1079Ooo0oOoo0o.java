package p066OOO0OOO0;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import java.util.List;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.AbstractC1331oOooooOooo;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOO0ȻOOO0ůȻ.Ooo0oƘOoo0oฑƘ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1079Ooo0oOoo0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f2052oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC1325OoO0OoO0[] f2053oOooooOooo;

    public C1079Ooo0oOoo0o(List list) {
        this.f2052oOooOoOooO = list;
        this.f2053oOooooOooo = new InterfaceC1325OoO0OoO0[list.size()];
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m1502oOooOoOooO(long j, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < 9) {
            return;
        }
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        if (iM17498O0oo0O0oo0 == 434 && iM17498O0oo0O0oo02 == 1195456820 && iM17514OoOooOoOoo == 3) {
            AbstractC1331oOooooOooo.m3502oOooooOooo(j, c6454Oo0oOOo0oO, this.f2053oOooooOooo);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m1503oOooooOooo(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, Ooo00Ooo00.oOOoooOOoo oooooooooo) {
        for (int i = 0; i < this.f2053oOooooOooo.length; i++) {
            oooooooooo.m1496oOooOoOooO();
            InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0Track = interfaceC1314O0o0oO0o0o.track(oooooooooo.m1495oOoOoOoO(), 3);
            C4857o0o0o0o0 c4857o0o0o0o0 = (C4857o0o0o0o0) this.f2052oOooOoOooO.get(i);
            String str = c4857o0o0o0o0.f10920O0oOOO0oOO;
            AbstractC6466oOooOoOooO.m17702oOooooOooo("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption mime type provided: " + str);
            interfaceC1325OoO0OoO0Track.mo3391oOoOoOoO(new C4857o0o0o0o0.C4858oOooooOooo().m9256o00O0o00O0(oooooooooo.m1497oOooooOooo()).m9266o0OOoo0OOo(str).m9271o0Ooo0Oo(c4857o0o0o0o0.f10912O0O0oO0O0o).m9258o00Ooo00Oo(c4857o0o0o0o0.f10911O00ooO00oo).m9243OoOooOoOoo(c4857o0o0o0o0.f10937OoOoOOoOoO).m9259o00Oo00O(c4857o0o0o0o0.f10922O0oo0O0oo0).m9242OoOoOOoOoO());
            this.f2053oOooooOooo[i] = interfaceC1325OoO0OoO0Track;
        }
    }
}
