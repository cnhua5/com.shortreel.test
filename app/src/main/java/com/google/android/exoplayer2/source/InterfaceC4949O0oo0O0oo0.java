package com.google.android.exoplayer2.source;

/* renamed from: com.google.android.exoplayer2.source.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC4949O0oo0O0oo0 {

    /* renamed from: com.google.android.exoplayer2.source.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        void mo9167oOooOoOooO(InterfaceC4949O0oo0O0oo0 interfaceC4949O0oo0O0oo0);
    }

    boolean continueLoading(long j);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j);
}
