package p066OOO0OOO0;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOO0ȻOOO0ůȻ.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0ooO0oo implements InterfaceC1059O0o0oO0o0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f1924O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f1925O00ooO00oo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f1927oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public InterfaceC1325OoO0OoO0 f1929oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f1928oOooOoOooO = new C6454Oo0oOOo0oO(10);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long f1926oOOoooOOoo = -9223372036854775807L;

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo1335oOoOoOoO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, Ooo00Ooo00.oOOoooOOoo oooooooooo) {
        oooooooooo.m1496oOooOoOooO();
        InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0Track = interfaceC1314O0o0oO0o0o.track(oooooooooo.m1495oOoOoOoO(), 5);
        this.f1929oOooooOooo = interfaceC1325OoO0OoO0Track;
        interfaceC1325OoO0OoO0Track.mo3391oOoOoOoO(new C4857o0o0o0o0.C4858oOooooOooo().m9256o00O0o00O0(oooooooooo.m1497oOooooOooo()).m9266o0OOoo0OOo("application/id3").m9242OoOoOOoOoO());
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo1336oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1929oOooooOooo);
        if (this.f1927oOoOoOoO) {
            int iM17533oOooOoOooO = c6454Oo0oOOo0oO.m17533oOooOoOooO();
            int i = this.f1925O00ooO00oo;
            if (i < 10) {
                int iMin = Math.min(iM17533oOooOoOooO, 10 - i);
                System.arraycopy(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17487O00ooO00oo(), this.f1928oOooOoOooO.m17486O000oO000o(), this.f1925O00ooO00oo, iMin);
                if (this.f1925O00ooO00oo + iMin == 10) {
                    this.f1928oOooOoOooO.m17528o00O0o00O0(0);
                    if (73 != this.f1928oOooOoOooO.m17514OoOooOoOoo() || 68 != this.f1928oOooOoOooO.m17514OoOooOoOoo() || 51 != this.f1928oOooOoOooO.m17514OoOooOoOoo()) {
                        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("Id3Reader", "Discarding invalid ID3 tag");
                        this.f1927oOoOoOoO = false;
                        return;
                    } else {
                        this.f1928oOooOoOooO.m17530o00Oo00O(3);
                        this.f1924O000oO000o = this.f1928oOooOoOooO.m17513OoOoOOoOoO() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM17533oOooOoOooO, this.f1924O000oO000o - this.f1925O00ooO00oo);
            this.f1929oOooooOooo.m3445oOooOoOooO(c6454Oo0oOOo0oO, iMin2);
            this.f1925O00ooO00oo += iMin2;
        }
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void packetFinished() {
        int i;
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1929oOooooOooo);
        if (this.f1927oOoOoOoO && (i = this.f1924O000oO000o) != 0 && this.f1925O00ooO00oo == i) {
            long j = this.f1926oOOoooOOoo;
            if (j != -9223372036854775807L) {
                this.f1929oOooooOooo.mo3390oOOoooOOoo(j, 1, i, 0, null);
            }
            this.f1927oOoOoOoO = false;
        }
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void packetStarted(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f1927oOoOoOoO = true;
        if (j != -9223372036854775807L) {
            this.f1926oOOoooOOoo = j;
        }
        this.f1924O000oO000o = 0;
        this.f1925O00ooO00oo = 0;
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void seek() {
        this.f1927oOoOoOoO = false;
        this.f1926oOOoooOOoo = -9223372036854775807L;
    }
}
