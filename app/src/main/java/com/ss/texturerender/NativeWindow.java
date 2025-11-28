package com.ss.texturerender;

import android.view.Surface;

/* loaded from: classes3.dex */
public class NativeWindow {
    private static boolean isLibLoaded;
    private final String TAG;
    private long mHandle;
    private Surface mSurface;
    private int mTexType;

    static {
        try {
            try {
                System.loadLibrary("texturerender_native");
            } catch (Exception e) {
                TextureRenderLog.e(-1, "TR_NativeWindow", "load texturerender_native fail,error:" + e.toString());
            }
        } finally {
            TextureRenderLog.d(-1, "TR_NativeWindow", "load texturerender_native success");
            isLibLoaded = true;
        }
    }

    public NativeWindow(int i, Surface surface) {
        this.mSurface = null;
        this.mHandle = 0L;
        String logTag = TextureRenderLog.getLogTag(this);
        this.TAG = logTag;
        if (!isLibLoaded) {
            TextureRenderLog.d(this.mTexType, logTag, "lib not loaded");
            return;
        }
        this.mSurface = surface;
        this.mHandle = nativeSetSurface(surface);
        this.mTexType = i;
    }

    public static int getFormat(Surface surface) {
        if (isLibLoaded) {
            return nativeGetFormat(surface);
        }
        TextureRenderLog.d(-1, "TR_NativeWindow", "lib not loaded");
        return -1;
    }

    private static native int nativeGetFormat(Surface surface);

    private static native int nativeGetHeight(long j);

    private static native int nativeGetSurfaceFormat(long j);

    private static native int nativeGetWidth(long j);

    private static native int nativeReleaseSurface(long j);

    private static native int nativeSetBuffersGeometry(long j, int i, int i2, int i3);

    private static native long nativeSetSurface(Surface surface);

    public int getHeight() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        return nativeGetHeight(j);
    }

    public int getSurfaceFormat() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        return nativeGetSurfaceFormat(j);
    }

    public int getWidth() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        return nativeGetWidth(j);
    }

    public int releaseWindow() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        int iNativeReleaseSurface = nativeReleaseSurface(j);
        this.mHandle = 0L;
        return iNativeReleaseSurface;
    }

    public int setBuffersGeometry(int i, int i2, int i3) {
        if (this.mHandle <= 0) {
            return -1;
        }
        TextureRenderLog.d(this.mTexType, this.TAG, "setBuffersGeometry,w:" + i + ",h:" + i2 + ",fmt:" + i3);
        return nativeSetBuffersGeometry(this.mHandle, i, i2, i3);
    }
}
