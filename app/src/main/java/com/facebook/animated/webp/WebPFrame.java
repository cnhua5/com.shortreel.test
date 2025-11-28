package com.facebook.animated.webp;

import android.graphics.Bitmap;
import p215o0o0Oo0o0O.oOoOoOoO;

/* loaded from: classes4.dex */
public class WebPFrame {

    @oOoOoOoO
    private long mNativeContext;

    @oOoOoOoO
    public WebPFrame(long j) {
        this.mNativeContext = j;
    }

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDurationMs();

    private native int nativeGetHeight();

    private native int nativeGetWidth();

    private native int nativeGetXOffset();

    private native int nativeGetYOffset();

    private native boolean nativeIsBlendWithPreviousFrame();

    private native void nativeRenderFrame(int i, int i2, Bitmap bitmap);

    private native boolean nativeShouldDisposeToBackgroundColor();

    public void finalize() {
        nativeFinalize();
    }
}
