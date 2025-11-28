package com.google.android.exoplayer2;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p120Oo0oOo0o.InterfaceC1210OoO0OoO0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.InterfaceC6448O0oooO0ooo;

/* renamed from: com.google.android.exoplayer2.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0OOoO0OOo implements InterfaceC4918ooO0oooO0o, InterfaceC4922ooOo0ooOo0 {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public C4921ooOOooOO f9939O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f9940O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public C0933o0oO0o0oO0 f9941O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f9942O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public InterfaceC1210OoO0OoO0 f9943O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public C4857o0o0o0o0[] f9944O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public long f9945O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public long f9946O0o0oO0o0o;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean f9948O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean f9949O0oOoO0oOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f9950oOOoooOOoo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final C4856o0o0Oo0o0O f9938O000oO000o = new C4856o0o0Oo0o0O();

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public long f9947O0oO0O0oO0 = Long.MIN_VALUE;

    public O0OOoO0OOo(int i) {
        this.f9950oOOoooOOoo = i;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void mo8277O000oO000o(C4921ooOOooOO c4921ooOOooOO, C4857o0o0o0o0[] c4857o0o0o0o0Arr, InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0, long j, boolean z, boolean z2, long j2, long j3) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f9942O0Oo0O0Oo0 == 0);
        this.f9939O00ooO00oo = c4921ooOOooOO;
        this.f9942O0Oo0O0Oo0 = 1;
        mo8286O0oOOO0oOO(z, z2);
        mo8294oOoOoOoO(c4857o0o0o0o0Arr, interfaceC1210OoO0OoO0, j2, j3);
        m8291OOoOOOoO(j, z);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ExoPlaybackException m8278O00ooO00oo(Throwable th, C4857o0o0o0o0 c4857o0o0o0o0, int i) {
        return m8279O0O0oO0O0o(th, c4857o0o0o0o0, false, i);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final ExoPlaybackException m8279O0O0oO0O0o(Throwable th, C4857o0o0o0o0 c4857o0o0o0o0, boolean z, int i) {
        int formatSupport;
        if (c4857o0o0o0o0 == null || this.f9949O0oOoO0oOo) {
            formatSupport = 4;
        } else {
            this.f9949O0oOoO0oOo = true;
            try {
                formatSupport = InterfaceC4922ooOo0ooOo0.getFormatSupport(mo1781oOooOoOooO(c4857o0o0o0o0));
            } catch (ExoPlaybackException unused) {
            } finally {
                this.f9949O0oOoO0oOo = false;
            }
        }
        return ExoPlaybackException.m8245O00ooO00oo(th, getName(), m8282O0OooO0Ooo(), c4857o0o0o0o0, formatSupport, z, i);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final C4921ooOOooOO m8280O0OOoO0OOo() {
        return (C4921ooOOooOO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f9939O00ooO00oo);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final C4856o0o0Oo0o0O m8281O0Oo0O0Oo0() {
        this.f9938O000oO000o.m9199oOooOoOooO();
        return this.f9938O000oO000o;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final int m8282O0OooO0Ooo() {
        return this.f9940O0O0oO0O0o;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final C0933o0oO0o0oO0 m8283O0o00O0o00() {
        return (C0933o0oO0o0oO0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f9941O0OOoO0OOo);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final C4857o0o0o0o0[] m8284O0o0OO0o0O() {
        return (C4857o0o0o0o0[]) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f9944O0o00O0o00);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final boolean m8285O0o0oO0o0o() {
        return hasReadStreamToEnd() ? this.f9948O0oOOO0oOO : ((InterfaceC1210OoO0OoO0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f9943O0OooO0Ooo)).isReady();
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public abstract void mo1767O0oO0O0oO0();

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void mo8286O0oOOO0oOO(boolean z, boolean z2) {
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public abstract void mo1768O0oOoO0oOo(long j, boolean z);

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public void mo8287O0oo0O0oo0() {
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void mo8288O0oooO0ooo() {
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void mo8289O0ooO0oo() {
    }

    /* renamed from: OOOoźOOOoօź */
    public abstract void mo1769OOOoOOOo(C4857o0o0o0o0[] c4857o0o0o0o0Arr, long j, long j2);

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final int m8290OOo0OOo0(C4856o0o0Oo0o0O c4856o0o0Oo0o0O, DecoderInputBuffer decoderInputBuffer, int i) {
        int iMo2641oOooOoOooO = ((InterfaceC1210OoO0OoO0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f9943O0OooO0Ooo)).mo2641oOooOoOooO(c4856o0o0Oo0o0O, decoderInputBuffer, i);
        if (iMo2641oOooOoOooO != -4) {
            if (iMo2641oOooOoOooO == -5) {
                C4857o0o0o0o0 c4857o0o0o0o0 = (C4857o0o0o0o0) AbstractC6466oOooOoOooO.m17693O000oO000o(c4856o0o0Oo0o0O.f10875oOooooOooo);
                if (c4857o0o0o0o0.f10923O0oooO0ooo != Long.MAX_VALUE) {
                    c4856o0o0Oo0o0O.f10875oOooooOooo = c4857o0o0o0o0.m9209oOooooOooo().m9270o0Oooo0Ooo(c4857o0o0o0o0.f10923O0oooO0ooo + this.f9945O0o0OO0o0O).m9242OoOoOOoOoO();
                }
            }
            return iMo2641oOooOoOooO;
        }
        if (decoderInputBuffer.m813O0O0oO0O0o()) {
            this.f9947O0oO0O0oO0 = Long.MIN_VALUE;
            return this.f9948O0oOOO0oOO ? -4 : -3;
        }
        long j = decoderInputBuffer.f10335O0OOoO0OOo + this.f9945O0o0OO0o0O;
        decoderInputBuffer.f10335O0OOoO0OOo = j;
        this.f9947O0oO0O0oO0 = Math.max(this.f9947O0oO0O0oO0, j);
        return iMo2641oOooOoOooO;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m8291OOoOOOoO(long j, boolean z) {
        this.f9948O0oOOO0oOO = false;
        this.f9946O0o0oO0o0o = j;
        this.f9947O0oO0O0oO0 = j;
        mo1768O0oOoO0oOo(j, z);
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public int m8292Oo00oOo00o(long j) {
        return ((InterfaceC1210OoO0OoO0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f9943O0OooO0Ooo)).skipData(j - this.f9945O0o0OO0o0O);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final void disable() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f9942O0Oo0O0Oo0 == 1);
        this.f9938O000oO000o.m9199oOooOoOooO();
        this.f9942O0Oo0O0Oo0 = 0;
        this.f9943O0OooO0Ooo = null;
        this.f9944O0o00O0o00 = null;
        this.f9948O0oOOO0oOO = false;
        mo1767O0oO0O0oO0();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final InterfaceC4922ooOo0ooOo0 getCapabilities() {
        return this;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public InterfaceC6448O0oooO0ooo getMediaClock() {
        return null;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final long getReadingPositionUs() {
        return this.f9947O0oO0O0oO0;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final int getState() {
        return this.f9942O0Oo0O0Oo0;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final InterfaceC1210OoO0OoO0 getStream() {
        return this.f9943O0OooO0Ooo;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o, com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    public final int getTrackType() {
        return this.f9950oOOoooOOoo;
    }

    @Override // com.google.android.exoplayer2.C4912oo0o0oo0o0.InterfaceC4913oOooooOooo
    public void handleMessage(int i, Object obj) {
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final boolean hasReadStreamToEnd() {
        return this.f9947O0oO0O0oO0 == Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final boolean isCurrentStreamFinal() {
        return this.f9948O0oOOO0oOO;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final void maybeThrowStreamError() {
        ((InterfaceC1210OoO0OoO0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f9943O0OooO0Ooo)).maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void mo8293oOOoooOOoo(int i, C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
        this.f9940O0O0oO0O0o = i;
        this.f9941O0OOoO0OOo = c0933o0oO0o0oO0;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void mo8294oOoOoOoO(C4857o0o0o0o0[] c4857o0o0o0o0Arr, InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0, long j, long j2) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f9948O0oOOO0oOO);
        this.f9943O0OooO0Ooo = interfaceC1210OoO0OoO0;
        if (this.f9947O0oO0O0oO0 == Long.MIN_VALUE) {
            this.f9947O0oO0O0oO0 = j;
        }
        this.f9944O0o00O0o00 = c4857o0o0o0o0Arr;
        this.f9945O0o0OO0o0O = j2;
        mo1769OOOoOOOo(c4857o0o0o0o0Arr, j, j2);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final void reset() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f9942O0Oo0O0Oo0 == 0);
        this.f9938O000oO000o.m9199oOooOoOooO();
        mo8287O0oo0O0oo0();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final void resetPosition(long j) {
        m8291OOoOOOoO(j, false);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final void setCurrentStreamFinal() {
        this.f9948O0oOOO0oOO = true;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final void start() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f9942O0Oo0O0Oo0 == 1);
        this.f9942O0Oo0O0Oo0 = 2;
        mo8289O0ooO0oo();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public final void stop() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f9942O0Oo0O0Oo0 == 2);
        this.f9942O0Oo0O0Oo0 = 1;
        mo8288O0oooO0ooo();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    public int supportsMixedMimeTypeAdaptation() {
        return 0;
    }
}
