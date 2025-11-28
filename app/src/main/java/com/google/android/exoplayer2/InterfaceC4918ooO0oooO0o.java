package com.google.android.exoplayer2;

import com.google.android.exoplayer2.C4912oo0o0oo0o0;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p120Oo0oOo0o.InterfaceC1210OoO0OoO0;
import p232o0ooo0oo.InterfaceC6448O0oooO0ooo;

/* renamed from: com.google.android.exoplayer2.ooO0oǼooO0oοǼ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC4918ooO0oooO0o extends C4912oo0o0oo0o0.InterfaceC4913oOooooOooo {

    /* renamed from: com.google.android.exoplayer2.ooO0oǼooO0oοǼ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void onSleep();

        void onWakeup();
    }

    /* renamed from: O000oŠO000o͗Š */
    void mo8277O000oO000o(C4921ooOOooOO c4921ooOOooOO, C4857o0o0o0o0[] c4857o0o0o0o0Arr, InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0, long j, boolean z, boolean z2, long j2, long j3);

    void disable();

    InterfaceC4922ooOo0ooOo0 getCapabilities();

    InterfaceC6448O0oooO0ooo getMediaClock();

    String getName();

    long getReadingPositionUs();

    int getState();

    InterfaceC1210OoO0OoO0 getStream();

    int getTrackType();

    boolean hasReadStreamToEnd();

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    void maybeThrowStreamError();

    /* renamed from: oOOooşoOOooವş */
    void mo8293oOOoooOOoo(int i, C0933o0oO0o0oO0 c0933o0oO0o0oO0);

    /* renamed from: oOoOŞoOoO๓Ş */
    void mo8294oOoOoOoO(C4857o0o0o0o0[] c4857o0o0o0o0Arr, InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0, long j, long j2);

    void render(long j, long j2);

    void reset();

    void resetPosition(long j);

    void setCurrentStreamFinal();

    default void setPlaybackSpeed(float f, float f2) {
    }

    void start();

    void stop();
}
