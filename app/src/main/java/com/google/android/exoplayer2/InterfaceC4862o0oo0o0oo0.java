package com.google.android.exoplayer2;

import p110Oo0OOo0O.O0ooO0oo;
import p120Oo0oOo0o.Ooo00Ooo00;
import p211o0Ooo0Oo.InterfaceC6376oOooooOooo;

/* renamed from: com.google.android.exoplayer2.o0oo0ǅo0oo0࣪ǅ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC4862o0oo0o0oo0 {
    InterfaceC6376oOooooOooo getAllocator();

    long getBackBufferDurationUs();

    /* renamed from: oOooOęoOooOၑę */
    void mo8307oOooOoOooO(InterfaceC4918ooO0oooO0o[] interfaceC4918ooO0oooO0oArr, Ooo00Ooo00 ooo00Ooo00, O0ooO0oo[] o0ooO0ooArr);

    void onPrepared();

    void onReleased();

    void onStopped();

    boolean retainBackBufferFromKeyframe();

    boolean shouldContinueLoading(long j, long j2, float f);

    boolean shouldStartPlayback(long j, float f, boolean z, long j2);
}
