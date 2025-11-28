package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C4856o0o0Oo0o0O;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.C4920ooOOoooOOo;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.ClippingMediaSource;
import com.google.android.exoplayer2.source.O0OOoO0OOo;
import p110Oo0OOo0O.O0ooO0oo;
import p120Oo0oOo0o.InterfaceC1210OoO0OoO0;
import p120Oo0oOo0o.Ooo00Ooo00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.OOo0OOo0;

/* renamed from: com.google.android.exoplayer2.source.oOoooĚoOoooюĚ */
/* loaded from: classes4.dex */
public final class C4957oOooooOooo implements O0OOoO0OOo, O0OOoO0OOo.oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š */
    public O0OOoO0OOo.oOooOoOooO f11834O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public oOooOoOooO[] f11835O00ooO00oo = new oOooOoOooO[0];

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public long f11836O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public long f11837O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public long f11838O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public ClippingMediaSource.IllegalClippingException f11839O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş */
    public final O0OOoO0OOo f11840oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.source.oOoooĚoOoooюĚ$oOooOęoOooOၑę */
    public final class oOooOoOooO implements InterfaceC1210OoO0OoO0 {

        /* renamed from: oOooOęoOooOၑę */
        public final InterfaceC1210OoO0OoO0 f11842oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public boolean f11843oOooooOooo;

        public oOooOoOooO(InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0) {
            this.f11842oOooOoOooO = interfaceC1210OoO0OoO0;
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public boolean isReady() {
            return !C4957oOooooOooo.this.m10019O000oO000o() && this.f11842oOooOoOooO.isReady();
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public void maybeThrowError() {
            this.f11842oOooOoOooO.maybeThrowError();
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        /* renamed from: oOooOęoOooOၑę */
        public int mo2641oOooOoOooO(C4856o0o0Oo0o0O c4856o0o0Oo0o0O, DecoderInputBuffer decoderInputBuffer, int i) {
            if (C4957oOooooOooo.this.m10019O000oO000o()) {
                return -3;
            }
            if (this.f11843oOooooOooo) {
                decoderInputBuffer.m817O0o00O0o00(4);
                return -4;
            }
            int iMo2641oOooOoOooO = this.f11842oOooOoOooO.mo2641oOooOoOooO(c4856o0o0Oo0o0O, decoderInputBuffer, i);
            if (iMo2641oOooOoOooO == -5) {
                C4857o0o0o0o0 c4857o0o0o0o0 = (C4857o0o0o0o0) AbstractC6466oOooOoOooO.m17693O000oO000o(c4856o0o0Oo0o0O.f10875oOooooOooo);
                int i2 = c4857o0o0o0o0.f10936OoOO0OoOO0;
                if (i2 != 0 || c4857o0o0o0o0.f10939OoOoOoOo != 0) {
                    C4957oOooooOooo c4957oOooooOooo = C4957oOooooOooo.this;
                    if (c4957oOooooOooo.f11837O0OOoO0OOo != 0) {
                        i2 = 0;
                    }
                    c4856o0o0Oo0o0O.f10875oOooooOooo = c4857o0o0o0o0.m9209oOooooOooo().m9249OoooOOoooO(i2).m9252o0000o0000(c4957oOooooOooo.f11838O0Oo0O0Oo0 == Long.MIN_VALUE ? c4857o0o0o0o0.f10939OoOoOoOo : 0).m9242OoOoOOoOoO();
                }
                return -5;
            }
            C4957oOooooOooo c4957oOooooOooo2 = C4957oOooooOooo.this;
            long j = c4957oOooooOooo2.f11838O0Oo0O0Oo0;
            if (j == Long.MIN_VALUE || ((iMo2641oOooOoOooO != -4 || decoderInputBuffer.f10335O0OOoO0OOo < j) && !(iMo2641oOooOoOooO == -3 && c4957oOooooOooo2.getBufferedPositionUs() == Long.MIN_VALUE && !decoderInputBuffer.f10334O0O0oO0O0o))) {
                return iMo2641oOooOoOooO;
            }
            decoderInputBuffer.mo821oOooooOooo();
            decoderInputBuffer.m817O0o00O0o00(4);
            this.f11843oOooooOooo = true;
            return -4;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public void m10024oOooooOooo() {
            this.f11843oOooooOooo = false;
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public int skipData(long j) {
            if (C4957oOooooOooo.this.m10019O000oO000o()) {
                return -3;
            }
            return this.f11842oOooOoOooO.skipData(j);
        }
    }

    public C4957oOooooOooo(O0OOoO0OOo o0OOoO0OOo, boolean z, long j, long j2) {
        this.f11840oOOoooOOoo = o0OOoO0OOo;
        this.f11836O0O0oO0O0o = z ? j : -9223372036854775807L;
        this.f11837O0OOoO0OOo = j;
        this.f11838O0Oo0O0Oo0 = j2;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static boolean m10018O0OooO0Ooo(long j, O0ooO0oo[] o0ooO0ooArr) {
        if (j != 0) {
            for (O0ooO0oo o0ooO0oo : o0ooO0ooArr) {
                if (o0ooO0oo != null) {
                    C4857o0o0o0o0 selectedFormat = o0ooO0oo.getSelectedFormat();
                    if (!OOo0OOo0.m17435oOooOoOooO(selectedFormat.f10920O0oOOO0oOO, selectedFormat.f10917O0o0OO0o0O)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: O000oŠO000o͗Š */
    public boolean m10019O000oO000o() {
        return this.f11836O0O0oO0O0o != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: O00ooťO00ooӂť */
    public long mo9790O00ooO00oo(long j, C4920ooOOoooOOo c4920ooOOoooOOo) {
        long j2 = this.f11837O0OOoO0OOo;
        if (j == j2) {
            return j2;
        }
        return this.f11840oOOoooOOoo.mo9790O00ooO00oo(j, m10023oOooooOooo(j, c4920ooOOoooOOo));
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo9791O0O0oO0O0o(O0OOoO0OOo.oOooOoOooO oooooooooo, long j) {
        this.f11834O000oO000o = oooooooooo;
        this.f11840oOOoooOOoo.mo9791O0O0oO0O0o(this, j);
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0.oOooOoOooO
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo9167oOooOoOooO(O0OOoO0OOo o0OOoO0OOo) {
        ((O0OOoO0OOo.oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11834O000oO000o)).mo9167oOooOoOooO(this);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void m10021O0Oo0O0Oo0(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.f11839O0OooO0Ooo = illegalClippingException;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void m10022O0o00O0o00(long j, long j2) {
        this.f11837O0OOoO0OOo = j;
        this.f11838O0Oo0O0Oo0 = j2;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public boolean continueLoading(long j) {
        return this.f11840oOOoooOOoo.continueLoading(j);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public void discardBuffer(long j, boolean z) {
        this.f11840oOOoooOOoo.discardBuffer(j, z);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.f11840oOOoooOOoo.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j = this.f11838O0Oo0O0Oo0;
            if (j == Long.MIN_VALUE || bufferedPositionUs < j) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f11840oOOoooOOoo.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j = this.f11838O0Oo0O0Oo0;
            if (j == Long.MIN_VALUE || nextLoadPositionUs < j) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public Ooo00Ooo00 getTrackGroups() {
        return this.f11840oOOoooOOoo.getTrackGroups();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public boolean isLoading() {
        return this.f11840oOOoooOOoo.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public void maybeThrowPrepareError() throws ClippingMediaSource.IllegalClippingException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f11839O0OooO0Ooo;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f11840oOOoooOOoo.maybeThrowPrepareError();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public void mo9161oOOoooOOoo(O0OOoO0OOo o0OOoO0OOo) {
        if (this.f11839O0OooO0Ooo != null) {
            return;
        }
        ((O0OOoO0OOo.oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11834O000oO000o)).mo9161oOOoooOOoo(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x005d  */
    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: oOoOŞoOoO๓Ş */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo9798oOoOoOoO(p110Oo0OOo0O.O0ooO0oo[] r10, boolean[] r11, p120Oo0oOo0o.InterfaceC1210OoO0OoO0[] r12, boolean[] r13, long r14) {
        /*
            r9 = this;
            int r0 = r12.length
            com.google.android.exoplayer2.source.oOoooĚoOoooюĚ$oOooOęoOooOၑę[] r0 = new com.google.android.exoplayer2.source.C4957oOooooOooo.oOooOoOooO[r0]
            r9.f11835O00ooO00oo = r0
            int r0 = r12.length
            Oo0oɈOo0oٰɈ.OoO0ƊOoO0јƊ[] r4 = new p120Oo0oOo0o.InterfaceC1210OoO0OoO0[r0]
            r0 = 0
            r1 = r0
        La:
            int r2 = r12.length
            r8 = 0
            if (r1 >= r2) goto L1f
            com.google.android.exoplayer2.source.oOoooĚoOoooюĚ$oOooOęoOooOၑę[] r2 = r9.f11835O00ooO00oo
            r3 = r12[r1]
            com.google.android.exoplayer2.source.oOoooĚoOoooюĚ$oOooOęoOooOၑę r3 = (com.google.android.exoplayer2.source.C4957oOooooOooo.oOooOoOooO) r3
            r2[r1] = r3
            if (r3 == 0) goto L1a
            Oo0oɈOo0oٰɈ.OoO0ƊOoO0јƊ r8 = r3.f11842oOooOoOooO
        L1a:
            r4[r1] = r8
            int r1 = r1 + 1
            goto La
        L1f:
            com.google.android.exoplayer2.source.O0OOoŨO0OOoચŨ r1 = r9.f11840oOOoooOOoo
            r2 = r10
            r3 = r11
            r5 = r13
            r6 = r14
            long r10 = r1.mo9798oOoOoOoO(r2, r3, r4, r5, r6)
            boolean r13 = r9.m10019O000oO000o()
            if (r13 == 0) goto L3d
            long r13 = r9.f11837O0OOoO0OOo
            int r15 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r15 != 0) goto L3d
            boolean r13 = m10018O0OooO0Ooo(r13, r2)
            if (r13 == 0) goto L3d
            r13 = r10
            goto L42
        L3d:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L42:
            r9.f11836O0O0oO0O0o = r13
            int r13 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r13 == 0) goto L5d
            long r13 = r9.f11837O0OOoO0OOo
            int r13 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r13 < 0) goto L5b
            long r13 = r9.f11838O0Oo0O0Oo0
            r1 = -9223372036854775808
            int r15 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r15 == 0) goto L5d
            int r13 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r13 > 0) goto L5b
            goto L5d
        L5b:
            r13 = r0
            goto L5e
        L5d:
            r13 = 1
        L5e:
            p232o0ooo0oo.AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(r13)
        L61:
            int r13 = r12.length
            if (r0 >= r13) goto L87
            r13 = r4[r0]
            if (r13 != 0) goto L6d
            com.google.android.exoplayer2.source.oOoooĚoOoooюĚ$oOooOęoOooOၑę[] r13 = r9.f11835O00ooO00oo
            r13[r0] = r8
            goto L7e
        L6d:
            com.google.android.exoplayer2.source.oOoooĚoOoooюĚ$oOooOęoOooOၑę[] r14 = r9.f11835O00ooO00oo
            r15 = r14[r0]
            if (r15 == 0) goto L77
            Oo0oɈOo0oٰɈ.OoO0ƊOoO0јƊ r15 = r15.f11842oOooOoOooO
            if (r15 == r13) goto L7e
        L77:
            com.google.android.exoplayer2.source.oOoooĚoOoooюĚ$oOooOęoOooOၑę r15 = new com.google.android.exoplayer2.source.oOoooĚoOoooюĚ$oOooOęoOooOၑę
            r15.<init>(r13)
            r14[r0] = r15
        L7e:
            com.google.android.exoplayer2.source.oOoooĚoOoooюĚ$oOooOęoOooOၑę[] r13 = r9.f11835O00ooO00oo
            r13 = r13[r0]
            r12[r0] = r13
            int r0 = r0 + 1
            goto L61
        L87:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.C4957oOooooOooo.mo9798oOoOoOoO(Oo0OɗOo0Oકɗ.O0ooŵO0ooॷŵ[], boolean[], Oo0oɈOo0oٰɈ.OoO0ƊOoO0јƊ[], boolean[], long):long");
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final C4920ooOOoooOOo m10023oOooooOooo(long j, C4920ooOOoooOOo c4920ooOOoooOOo) {
        long jM17596O0oo0O0oo0 = AbstractC6462OooOoOooOo.m17596O0oo0O0oo0(c4920ooOOoooOOo.f11470oOooOoOooO, 0L, j - this.f11837O0OOoO0OOo);
        long j2 = c4920ooOOoooOOo.f11471oOooooOooo;
        long j3 = this.f11838O0Oo0O0Oo0;
        long jM17596O0oo0O0oo02 = AbstractC6462OooOoOooOo.m17596O0oo0O0oo0(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (jM17596O0oo0O0oo0 == c4920ooOOoooOOo.f11470oOooOoOooO && jM17596O0oo0O0oo02 == c4920ooOOoooOOo.f11471oOooooOooo) ? c4920ooOOoooOOo : new C4920ooOOoooOOo(jM17596O0oo0O0oo0, jM17596O0oo0O0oo02);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public long readDiscontinuity() {
        if (m10019O000oO000o()) {
            long j = this.f11836O0O0oO0O0o;
            this.f11836O0O0oO0O0o = -9223372036854775807L;
            long discontinuity = readDiscontinuity();
            return discontinuity != -9223372036854775807L ? discontinuity : j;
        }
        long discontinuity2 = this.f11840oOOoooOOoo.readDiscontinuity();
        if (discontinuity2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(discontinuity2 >= this.f11837O0OOoO0OOo);
        long j2 = this.f11838O0Oo0O0Oo0;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(j2 == Long.MIN_VALUE || discontinuity2 <= j2);
        return discontinuity2;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public void reevaluateBuffer(long j) {
        this.f11840oOOoooOOoo.reevaluateBuffer(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0034  */
    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long seekToUs(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f11836O0O0oO0O0o = r0
            com.google.android.exoplayer2.source.oOoooĚoOoooюĚ$oOooOęoOooOၑę[] r0 = r5.f11835O00ooO00oo
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.m10024oOooooOooo()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.google.android.exoplayer2.source.O0OOoŨO0OOoચŨ r0 = r5.f11840oOOoooOOoo
            long r0 = r0.seekToUs(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L34
            long r6 = r5.f11837O0OOoO0OOo
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L35
            long r6 = r5.f11838O0Oo0O0Oo0
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L34
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L35
        L34:
            r2 = 1
        L35:
            p232o0ooo0oo.AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.C4957oOooooOooo.seekToUs(long):long");
    }
}
