package p066OOO0OOO0;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import java.util.Collections;
import java.util.List;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOO0ȻOOO0ůȻ.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1058O0o0OO0o0O implements InterfaceC1059O0o0oO0o0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f1773O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long f1774O00ooO00oo = -9223372036854775807L;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f1775oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f1776oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f1777oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC1325OoO0OoO0[] f1778oOooooOooo;

    public C1058O0o0OO0o0O(List list) {
        this.f1777oOooOoOooO = list;
        this.f1778oOooooOooo = new InterfaceC1325OoO0OoO0[list.size()];
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo1335oOoOoOoO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, Ooo00Ooo00.oOOoooOOoo oooooooooo) {
        for (int i = 0; i < this.f1778oOooooOooo.length; i++) {
            Ooo00Ooo00.C1076oOooOoOooO c1076oOooOoOooO = (Ooo00Ooo00.C1076oOooOoOooO) this.f1777oOooOoOooO.get(i);
            oooooooooo.m1496oOooOoOooO();
            InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0Track = interfaceC1314O0o0oO0o0o.track(oooooooooo.m1495oOoOoOoO(), 3);
            interfaceC1325OoO0OoO0Track.mo3391oOoOoOoO(new C4857o0o0o0o0.C4858oOooooOooo().m9256o00O0o00O0(oooooooooo.m1497oOooooOooo()).m9266o0OOoo0OOo("application/dvbsubs").m9259o00Oo00O(Collections.singletonList(c1076oOooOoOooO.f2045oOoOoOoO)).m9258o00Ooo00Oo(c1076oOooOoOooO.f2046oOooOoOooO).m9242OoOoOOoOoO());
            this.f1778oOooooOooo[i] = interfaceC1325OoO0OoO0Track;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean m1369oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        if (c6454Oo0oOOo0oO.m17533oOooOoOooO() == 0) {
            return false;
        }
        if (c6454Oo0oOOo0oO.m17514OoOooOoOoo() != i) {
            this.f1776oOoOoOoO = false;
        }
        this.f1775oOOoooOOoo--;
        return this.f1776oOoOoOoO;
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo1336oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        if (this.f1776oOoOoOoO) {
            if (this.f1775oOOoooOOoo != 2 || m1369oOooOoOooO(c6454Oo0oOOo0oO, 32)) {
                if (this.f1775oOOoooOOoo != 1 || m1369oOooOoOooO(c6454Oo0oOOo0oO, 0)) {
                    int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
                    int iM17533oOooOoOooO = c6454Oo0oOOo0oO.m17533oOooOoOooO();
                    for (InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0 : this.f1778oOooooOooo) {
                        c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
                        interfaceC1325OoO0OoO0.m3445oOooOoOooO(c6454Oo0oOOo0oO, iM17533oOooOoOooO);
                    }
                    this.f1773O000oO000o += iM17533oOooOoOooO;
                }
            }
        }
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void packetFinished() {
        if (this.f1776oOoOoOoO) {
            if (this.f1774O00ooO00oo != -9223372036854775807L) {
                for (InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0 : this.f1778oOooooOooo) {
                    interfaceC1325OoO0OoO0.mo3390oOOoooOOoo(this.f1774O00ooO00oo, 1, this.f1773O000oO000o, 0, null);
                }
            }
            this.f1776oOoOoOoO = false;
        }
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void packetStarted(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f1776oOoOoOoO = true;
        if (j != -9223372036854775807L) {
            this.f1774O00ooO00oo = j;
        }
        this.f1773O000oO000o = 0;
        this.f1775oOOoooOOoo = 2;
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void seek() {
        this.f1776oOoOoOoO = false;
        this.f1774O00ooO00oo = -9223372036854775807L;
    }
}
