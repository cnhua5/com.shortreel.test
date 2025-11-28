package com.facebook.animated.webp;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import p215o0o0Oo0o0O.oOoOoOoO;

@oOoOoOoO
/* loaded from: classes4.dex */
public class WebPImage {

    @oOoOoOoO
    private long mNativeContext;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Bitmap.Config f8511oOooOoOooO = null;

    @oOoOoOoO
    public WebPImage() {
    }

    private static native WebPImage nativeCreateFromDirectByteBuffer(ByteBuffer byteBuffer);

    private static native WebPImage nativeCreateFromNativeMemory(long j, int i);

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDuration();

    private native WebPFrame nativeGetFrame(int i);

    private native int nativeGetFrameCount();

    private native int[] nativeGetFrameDurations();

    private native int nativeGetHeight();

    private native int nativeGetLoopCount();

    private native int nativeGetSizeInBytes();

    private native int nativeGetWidth();

    public void finalize() {
        nativeFinalize();
    }

    @oOoOoOoO
    public WebPImage(long j) {
        this.mNativeContext = j;
    }
}
