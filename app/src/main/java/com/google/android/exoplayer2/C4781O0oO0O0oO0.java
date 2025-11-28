package com.google.android.exoplayer2;

import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.InterfaceC6448O0oooO0ooo;
import p232o0ooo0oo.O000oO000o;
import p232o0ooo0oo.OoOO0OoOO0;

/* renamed from: com.google.android.exoplayer2.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4781O0oO0O0oO0 implements InterfaceC6448O0oooO0ooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOooOoOooO f10005O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public InterfaceC4918ooO0oooO0o f10006O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public InterfaceC6448O0oooO0ooo f10007O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f10008O0OOoO0OOo = true;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f10009O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final OoOO0OoOO0 f10010oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.O0oO0űO0oO0ƙű$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void onPlaybackParametersChanged(C4906oo0O0oo0O0 c4906oo0O0oo0O0);
    }

    public C4781O0oO0O0oO0(oOooOoOooO oooooooooo, O000oO000o o000oO000o) {
        this.f10005O000oO000o = oooooooooo;
        this.f10010oOOoooOOoo = new OoOO0OoOO0(o000oO000o);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean m8310O000oO000o(boolean z) {
        InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o = this.f10006O00ooO00oo;
        if (interfaceC4918ooO0oooO0o == null || interfaceC4918ooO0oooO0o.isEnded()) {
            return true;
        }
        if (this.f10006O00ooO00oo.isReady()) {
            return false;
        }
        return z || this.f10006O00ooO00oo.hasReadStreamToEnd();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m8311O00ooO00oo() {
        this.f10009O0Oo0O0Oo0 = true;
        this.f10010oOOoooOOoo.m17552oOoOoOoO();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m8312O0O0oO0O0o() {
        this.f10009O0Oo0O0Oo0 = false;
        this.f10010oOOoooOOoo.m17551oOOoooOOoo();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long m8313O0OOoO0OOo(boolean z) {
        m8314O0Oo0O0Oo0(z);
        return getPositionUs();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m8314O0Oo0O0Oo0(boolean z) {
        if (m8310O000oO000o(z)) {
            this.f10008O0OOoO0OOo = true;
            if (this.f10009O0Oo0O0Oo0) {
                this.f10010oOOoooOOoo.m17552oOoOoOoO();
                return;
            }
            return;
        }
        InterfaceC6448O0oooO0ooo interfaceC6448O0oooO0ooo = (InterfaceC6448O0oooO0ooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10007O0O0oO0O0o);
        long positionUs = interfaceC6448O0oooO0ooo.getPositionUs();
        if (this.f10008O0OOoO0OOo) {
            if (positionUs < this.f10010oOOoooOOoo.getPositionUs()) {
                this.f10010oOOoooOOoo.m17551oOOoooOOoo();
                return;
            } else {
                this.f10008O0OOoO0OOo = false;
                if (this.f10009O0Oo0O0Oo0) {
                    this.f10010oOOoooOOoo.m17552oOoOoOoO();
                }
            }
        }
        this.f10010oOOoooOOoo.m17553oOooOoOooO(positionUs);
        C4906oo0O0oo0O0 playbackParameters = interfaceC6448O0oooO0ooo.getPlaybackParameters();
        if (playbackParameters.equals(this.f10010oOOoooOOoo.getPlaybackParameters())) {
            return;
        }
        this.f10010oOOoooOOoo.mo8318oOooooOooo(playbackParameters);
        this.f10005O000oO000o.onPlaybackParametersChanged(playbackParameters);
    }

    @Override // p232o0ooo0oo.InterfaceC6448O0oooO0ooo
    public C4906oo0O0oo0O0 getPlaybackParameters() {
        InterfaceC6448O0oooO0ooo interfaceC6448O0oooO0ooo = this.f10007O0O0oO0O0o;
        return interfaceC6448O0oooO0ooo != null ? interfaceC6448O0oooO0ooo.getPlaybackParameters() : this.f10010oOOoooOOoo.getPlaybackParameters();
    }

    @Override // p232o0ooo0oo.InterfaceC6448O0oooO0ooo
    public long getPositionUs() {
        return this.f10008O0OOoO0OOo ? this.f10010oOOoooOOoo.getPositionUs() : ((InterfaceC6448O0oooO0ooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10007O0O0oO0O0o)).getPositionUs();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m8315oOOoooOOoo(long j) {
        this.f10010oOOoooOOoo.m17553oOooOoOooO(j);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m8316oOoOoOoO(InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o) throws ExoPlaybackException {
        InterfaceC6448O0oooO0ooo interfaceC6448O0oooO0ooo;
        InterfaceC6448O0oooO0ooo mediaClock = interfaceC4918ooO0oooO0o.getMediaClock();
        if (mediaClock == null || mediaClock == (interfaceC6448O0oooO0ooo = this.f10007O0O0oO0O0o)) {
            return;
        }
        if (interfaceC6448O0oooO0ooo != null) {
            throw ExoPlaybackException.m8247O0OOoO0OOo(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f10007O0O0oO0O0o = mediaClock;
        this.f10006O00ooO00oo = interfaceC4918ooO0oooO0o;
        mediaClock.mo8318oOooooOooo(this.f10010oOOoooOOoo.getPlaybackParameters());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m8317oOooOoOooO(InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o) {
        if (interfaceC4918ooO0oooO0o == this.f10006O00ooO00oo) {
            this.f10007O0O0oO0O0o = null;
            this.f10006O00ooO00oo = null;
            this.f10008O0OOoO0OOo = true;
        }
    }

    @Override // p232o0ooo0oo.InterfaceC6448O0oooO0ooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo8318oOooooOooo(C4906oo0O0oo0O0 c4906oo0O0oo0O0) {
        InterfaceC6448O0oooO0ooo interfaceC6448O0oooO0ooo = this.f10007O0O0oO0O0o;
        if (interfaceC6448O0oooO0ooo != null) {
            interfaceC6448O0oooO0ooo.mo8318oOooooOooo(c4906oo0O0oo0O0);
            c4906oo0O0oo0O0 = this.f10007O0O0oO0O0o.getPlaybackParameters();
        }
        this.f10010oOOoooOOoo.mo8318oOooooOooo(c4906oo0O0oo0O0);
    }
}
