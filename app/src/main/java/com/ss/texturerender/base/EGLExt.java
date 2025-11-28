package com.ss.texturerender.base;

import android.hardware.HardwareBuffer;
import android.opengl.EGLDisplay;
import androidx.annotation.RequiresApi;
import com.ss.texturerender.TextureRenderLog;

@RequiresApi(api = 21)
/* loaded from: classes3.dex */
public class EGLExt {
    private static boolean isLibLoaded;

    static {
        try {
            try {
                System.loadLibrary("texturerender_native");
            } catch (Exception e) {
                TextureRenderLog.e(-1, "EGLExt", "load texturerender_native fail,error:" + e.toString());
            }
        } finally {
            TextureRenderLog.d(-1, "EGLExt", "load texturerender_native success");
            isLibLoaded = true;
        }
    }

    public static int bindHardwareBufferToTexture(EGLDisplay eGLDisplay, HardwareBuffer hardwareBuffer, int i, int i2) {
        if (eGLDisplay == null || hardwareBuffer == null || i == 0 || !isLibLoaded) {
            return -1;
        }
        return nBindHardwareBufferToTexture(eGLDisplay.getNativeHandle(), hardwareBuffer, i, i2);
    }

    public static long createEGLImage(HardwareBuffer hardwareBuffer) {
        return nCreateEGLImage(hardwareBuffer);
    }

    public static HardwareBuffer createHardwareBuffer(int i, int i2, int i3, int i4, long j) {
        return nCreateHardwareBuffer(i, i2, i3, i4, j);
    }

    public static long createHardwareBufferEglPool(int i) {
        if (!isLibLoaded || i <= 0) {
            return -1L;
        }
        return nCreateHardwareBufferEglPool(i);
    }

    public static void destroyEGLImage(long j) {
        nDestroyEGLImage(j);
    }

    public static void destroyHardwareBuffer(HardwareBuffer hardwareBuffer) {
        nDestroyHardwareBuffer(hardwareBuffer);
    }

    public static void destroyHardwareBufferEglPool(long j) {
        if (j != 0) {
            nDestroyHardwareBufferEglPool(j);
        }
    }

    public static int getOrCreateTextureByHardwareBuffer(long j, HardwareBuffer hardwareBuffer, int i, int i2, int i3) {
        if (j == 0 || hardwareBuffer == null) {
            return -1;
        }
        return nGetOrCreateTextureByHardwareBuffer(j, hardwareBuffer, i, i2, i3);
    }

    public static int glEGLImageTargetTexture2DOES(int i, long j) {
        return nGlEGLImageTargetTexture2DOES(i, j);
    }

    private static native int nBindHardwareBufferToTexture(long j, HardwareBuffer hardwareBuffer, int i, int i2);

    private static native long nCreateEGLImage(HardwareBuffer hardwareBuffer);

    private static native HardwareBuffer nCreateHardwareBuffer(int i, int i2, int i3, int i4, long j);

    private static native long nCreateHardwareBufferEglPool(int i);

    private static native void nDestroyEGLImage(long j);

    private static native void nDestroyHardwareBuffer(HardwareBuffer hardwareBuffer);

    private static native void nDestroyHardwareBufferEglPool(long j);

    private static native int nGetOrCreateTextureByHardwareBuffer(long j, HardwareBuffer hardwareBuffer, int i, int i2, int i3);

    private static native int nGlEGLImageTargetTexture2DOES(int i, long j);
}
