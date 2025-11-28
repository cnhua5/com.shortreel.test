package p066OOO0OOO0;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import java.util.List;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.AbstractC1331oOooooOooo;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOO0ȻOOO0ůȻ.OoO0OƌOoO0Oҏƌ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OoO0OOoO0O {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f1992oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC1325OoO0OoO0[] f1993oOooooOooo;

    public OoO0OOoO0O(List list) {
        this.f1992oOooOoOooO = list;
        this.f1993oOooooOooo = new InterfaceC1325OoO0OoO0[list.size()];
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m1460oOooOoOooO(long j, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        AbstractC1331oOooooOooo.m3501oOooOoOooO(j, c6454Oo0oOOo0oO, this.f1993oOooooOooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m1461oOooooOooo(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, Ooo00Ooo00.oOOoooOOoo oooooooooo) {
        for (int i = 0; i < this.f1993oOooooOooo.length; i++) {
            oooooooooo.m1496oOooOoOooO();
            InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0Track = interfaceC1314O0o0oO0o0o.track(oooooooooo.m1495oOoOoOoO(), 3);
            C4857o0o0o0o0 c4857o0o0o0o0 = (C4857o0o0o0o0) this.f1992oOooOoOooO.get(i);
            String str = c4857o0o0o0o0.f10920O0oOOO0oOO;
            AbstractC6466oOooOoOooO.m17702oOooooOooo("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption mime type provided: " + str);
            String strM1497oOooooOooo = c4857o0o0o0o0.f10943oOOoooOOoo;
            if (strM1497oOooooOooo == null) {
                strM1497oOooooOooo = oooooooooo.m1497oOooooOooo();
            }
            interfaceC1325OoO0OoO0Track.mo3391oOoOoOoO(new C4857o0o0o0o0.C4858oOooooOooo().m9256o00O0o00O0(strM1497oOooooOooo).m9266o0OOoo0OOo(str).m9271o0Ooo0Oo(c4857o0o0o0o0.f10912O0O0oO0O0o).m9258o00Ooo00Oo(c4857o0o0o0o0.f10911O00ooO00oo).m9243OoOooOoOoo(c4857o0o0o0o0.f10937OoOoOOoOoO).m9259o00Oo00O(c4857o0o0o0o0.f10922O0oo0O0oo0).m9242OoOoOOoOoO());
            this.f1993oOooooOooo[i] = interfaceC1325OoO0OoO0Track;
        }
    }
}
