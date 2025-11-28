package p044O0ooO0oo;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import p140OoOoOoOo.C1323Oo0oOOo0oO;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.O0ooO0oo;

/* renamed from: O0ooȷO0ooऑȷ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1012oOooooOooo implements O0O0oO0O0o {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long f1169oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0ooO0oo f1170oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f1171oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0ooO0oo f1172oOooooOooo;

    public C1012oOooooOooo(long j, long j2, long j3) {
        this.f1169oOOoooOOoo = j;
        this.f1171oOooOoOooO = j3;
        O0ooO0oo o0ooO0oo = new O0ooO0oo();
        this.f1172oOooooOooo = o0ooO0oo;
        O0ooO0oo o0ooO0oo2 = new O0ooO0oo();
        this.f1170oOoOoOoO = o0ooO0oo2;
        o0ooO0oo.m17418oOooOoOooO(0L);
        o0ooO0oo2.m17418oOooOoOooO(j2);
    }

    @Override // p044O0ooO0oo.O0O0oO0O0o
    public long getDataEndPosition() {
        return this.f1171oOooOoOooO;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public long getDurationUs() {
        return this.f1169oOOoooOOoo;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
        int iM17586O0O0oO0O0o = AbstractC6462OooOoOooOo.m17586O0O0oO0O0o(this.f1172oOooooOooo, j, true, true);
        C1323Oo0oOOo0oO c1323Oo0oOOo0oO = new C1323Oo0oOOo0oO(this.f1172oOooooOooo.m17419oOooooOooo(iM17586O0O0oO0O0o), this.f1170oOoOoOoO.m17419oOooooOooo(iM17586O0O0oO0O0o));
        if (c1323Oo0oOOo0oO.f4101oOooOoOooO == j || iM17586O0O0oO0O0o == this.f1172oOooooOooo.m17417oOoOoOoO() - 1) {
            return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO);
        }
        int i = iM17586O0O0oO0O0o + 1;
        return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO, new C1323Oo0oOOo0oO(this.f1172oOooooOooo.m17419oOooooOooo(i), this.f1170oOoOoOoO.m17419oOooooOooo(i)));
    }

    @Override // p044O0ooO0oo.O0O0oO0O0o
    public long getTimeUs(long j) {
        return this.f1172oOooooOooo.m17419oOooooOooo(AbstractC6462OooOoOooOo.m17586O0O0oO0O0o(this.f1170oOoOoOoO, j, true, true));
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public boolean isSeekable() {
        return true;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m964oOoOoOoO(long j) {
        this.f1169oOOoooOOoo = j;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m965oOooOoOooO(long j) {
        O0ooO0oo o0ooO0oo = this.f1172oOooooOooo;
        return j - o0ooO0oo.m17419oOooooOooo(o0ooO0oo.m17417oOoOoOoO() - 1) < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m966oOooooOooo(long j, long j2) {
        if (m965oOooOoOooO(j)) {
            return;
        }
        this.f1172oOooooOooo.m17418oOooOoOooO(j);
        this.f1170oOoOoOoO.m17418oOooOoOooO(j2);
    }
}
