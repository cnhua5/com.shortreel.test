package p059OO0o0OO0o0;

import p140OoOoOoOo.C1323Oo0oOOo0oO;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p140OoOoOoOo.Oo0o0Oo0o0;

/* renamed from: OO0o0ȵOO0o0ڰȵ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOOoooOOoo implements InterfaceC1314O0o0oO0o0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final InterfaceC1314O0o0oO0o0o f1462O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f1463oOOoooOOoo;

    /* renamed from: OO0o0ȵOO0o0ڰȵ.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Oo0o0Oo0o0 {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Oo0o0Oo0o0 f1464oOooOoOooO;

        public oOooOoOooO(Oo0o0Oo0o0 oo0o0Oo0o0) {
            this.f1464oOooOoOooO = oo0o0Oo0o0;
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public long getDurationUs() {
            return this.f1464oOooOoOooO.getDurationUs();
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
            Oo0o0Oo0o0.oOooOoOooO seekPoints = this.f1464oOooOoOooO.getSeekPoints(j);
            C1323Oo0oOOo0oO c1323Oo0oOOo0oO = seekPoints.f4096oOooOoOooO;
            C1323Oo0oOOo0oO c1323Oo0oOOo0oO2 = new C1323Oo0oOOo0oO(c1323Oo0oOOo0oO.f4101oOooOoOooO, c1323Oo0oOOo0oO.f4102oOooooOooo + oOOoooOOoo.this.f1463oOOoooOOoo);
            C1323Oo0oOOo0oO c1323Oo0oOOo0oO3 = seekPoints.f4097oOooooOooo;
            return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO2, new C1323Oo0oOOo0oO(c1323Oo0oOOo0oO3.f4101oOooOoOooO, c1323Oo0oOOo0oO3.f4102oOooooOooo + oOOoooOOoo.this.f1463oOOoooOOoo));
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public boolean isSeekable() {
            return this.f1464oOooOoOooO.isSeekable();
        }
    }

    public oOOoooOOoo(long j, InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o) {
        this.f1463oOOoooOOoo = j;
        this.f1462O000oO000o = interfaceC1314O0o0oO0o0o;
    }

    @Override // p140OoOoOoOo.InterfaceC1314O0o0oO0o0o
    public void endTracks() {
        this.f1462O000oO000o.endTracks();
    }

    @Override // p140OoOoOoOo.InterfaceC1314O0o0oO0o0o
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo1193oOooooOooo(Oo0o0Oo0o0 oo0o0Oo0o0) {
        this.f1462O000oO000o.mo1193oOooooOooo(new oOooOoOooO(oo0o0Oo0o0));
    }

    @Override // p140OoOoOoOo.InterfaceC1314O0o0oO0o0o
    public InterfaceC1325OoO0OoO0 track(int i, int i2) {
        return this.f1462O000oO000o.track(i, i2);
    }
}
