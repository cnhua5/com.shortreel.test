package p232o0ooo0oo;

import com.google.android.exoplayer2.C4906oo0O0oo0O0;

/* renamed from: o0ooɜo0ooșɜ.OoOO0ƏOoOO0ҞƏ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OoOO0OoOO0 implements InterfaceC6448O0oooO0ooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f17671O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long f17672O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f17673O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public C4906oo0O0oo0O0 f17674O0OOoO0OOo = C4906oo0O0oo0O0.f11395O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O000oO000o f17675oOOoooOOoo;

    public OoOO0OoOO0(O000oO000o o000oO000o) {
        this.f17675oOOoooOOoo = o000oO000o;
    }

    @Override // p232o0ooo0oo.InterfaceC6448O0oooO0ooo
    public C4906oo0O0oo0O0 getPlaybackParameters() {
        return this.f17674O0OOoO0OOo;
    }

    @Override // p232o0ooo0oo.InterfaceC6448O0oooO0ooo
    public long getPositionUs() {
        long j = this.f17672O00ooO00oo;
        if (!this.f17671O000oO000o) {
            return j;
        }
        long jElapsedRealtime = this.f17675oOOoooOOoo.elapsedRealtime() - this.f17673O0O0oO0O0o;
        C4906oo0O0oo0O0 c4906oo0O0oo0O0 = this.f17674O0OOoO0OOo;
        return j + (c4906oo0O0oo0O0.f11401oOOoooOOoo == 1.0f ? AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(jElapsedRealtime) : c4906oo0O0oo0O0.m9643oOooooOooo(jElapsedRealtime));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m17551oOOoooOOoo() {
        if (this.f17671O000oO000o) {
            m17553oOooOoOooO(getPositionUs());
            this.f17671O000oO000o = false;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m17552oOoOoOoO() {
        if (this.f17671O000oO000o) {
            return;
        }
        this.f17673O0O0oO0O0o = this.f17675oOOoooOOoo.elapsedRealtime();
        this.f17671O000oO000o = true;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m17553oOooOoOooO(long j) {
        this.f17672O00ooO00oo = j;
        if (this.f17671O000oO000o) {
            this.f17673O0O0oO0O0o = this.f17675oOOoooOOoo.elapsedRealtime();
        }
    }

    @Override // p232o0ooo0oo.InterfaceC6448O0oooO0ooo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo8318oOooooOooo(C4906oo0O0oo0O0 c4906oo0O0oo0O0) {
        if (this.f17671O000oO000o) {
            m17553oOooOoOooO(getPositionUs());
        }
        this.f17674O0OOoO0OOo = c4906oo0O0oo0O0;
    }
}
