package com.google.android.exoplayer2;

/* renamed from: com.google.android.exoplayer2.ooOo0ǾooOo0পǾ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC4922ooOo0ooOo0 {
    static int create(int i, int i2, int i3, int i4, int i5) {
        return i | i2 | i3 | i4 | i5;
    }

    static int getAdaptiveSupport(int i) {
        return i & 24;
    }

    static int getDecoderSupport(int i) {
        return i & 384;
    }

    static int getFormatSupport(int i) {
        return i & 7;
    }

    static int getHardwareAccelerationSupport(int i) {
        return i & 64;
    }

    static int getTunnelingSupport(int i) {
        return i & 32;
    }

    String getName();

    int getTrackType();

    /* renamed from: oOooOęoOooOၑę */
    int mo1781oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0);

    int supportsMixedMimeTypeAdaptation();

    static int create(int i) {
        return create(i, 0, 0);
    }

    static int create(int i, int i2, int i3) {
        return create(i, i2, i3, 0, 128);
    }
}
