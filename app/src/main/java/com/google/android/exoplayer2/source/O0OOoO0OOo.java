package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C4920ooOOoooOOo;
import com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0;
import p110Oo0OOo0O.O0ooO0oo;
import p120Oo0oOo0o.InterfaceC1210OoO0OoO0;
import p120Oo0oOo0o.Ooo00Ooo00;

/* renamed from: com.google.android.exoplayer2.source.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public interface O0OOoO0OOo extends InterfaceC4949O0oo0O0oo0 {

    /* renamed from: com.google.android.exoplayer2.source.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO extends InterfaceC4949O0oo0O0oo0.oOooOoOooO {
        /* renamed from: oOOooşoOOooವş */
        void mo9161oOOoooOOoo(O0OOoO0OOo o0OOoO0OOo);
    }

    /* renamed from: O00ooťO00ooӂť */
    long mo9790O00ooO00oo(long j, C4920ooOOoooOOo c4920ooOOoooOOo);

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    void mo9791O0O0oO0O0o(oOooOoOooO oooooooooo, long j);

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    boolean continueLoading(long j);

    void discardBuffer(long j, boolean z);

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    long getBufferedPositionUs();

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    long getNextLoadPositionUs();

    Ooo00Ooo00 getTrackGroups();

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    boolean isLoading();

    void maybeThrowPrepareError();

    /* renamed from: oOoOŞoOoO๓Ş */
    long mo9798oOoOoOoO(O0ooO0oo[] o0ooO0ooArr, boolean[] zArr, InterfaceC1210OoO0OoO0[] interfaceC1210OoO0OoO0Arr, boolean[] zArr2, long j);

    long readDiscontinuity();

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    void reevaluateBuffer(long j);

    long seekToUs(long j);
}
