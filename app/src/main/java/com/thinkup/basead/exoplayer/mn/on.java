package com.thinkup.basead.exoplayer.mn;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@TargetApi(17)
/* loaded from: classes7.dex */
public final class on implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 0;
    private static final int[] o0 = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    private static final int oo = 12992;

    @Nullable
    private EGLDisplay m0;

    @Nullable
    private EGLSurface mm;

    @Nullable
    private SurfaceTexture mn;

    @Nullable
    private EGLContext mo;
    private final Handler om;
    private final int[] on = new int[1];

    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    public static final class o extends RuntimeException {
        public /* synthetic */ o(String str, byte b) {
            this(str);
        }

        private o(String str) {
            super(str);
        }
    }

    public on(Handler handler) {
        this.om = handler;
    }

    private static EGLDisplay n() {
        byte b = 0;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            throw new o("eglGetDisplay failed", b);
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            return eGLDisplayEglGetDisplay;
        }
        throw new o("eglInitialize failed", b);
    }

    public final SurfaceTexture m() {
        return (SurfaceTexture) com.thinkup.basead.exoplayer.mn.o.o(this.mn);
    }

    public final void o() {
        this.om.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.mn;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.on, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.m0;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.m0;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.mm;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.m0, this.mm);
            }
            EGLContext eGLContext = this.mo;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.m0, eGLContext);
            }
            if (m00.o >= 19) {
                EGL14.eglReleaseThread();
            }
            this.m0 = null;
            this.mo = null;
            this.mm = null;
            this.mn = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.om.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.mn;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
    }

    private static EGLConfig o(EGLDisplay eGLDisplay) {
        EGLConfig eGLConfig;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, o0, 0, eGLConfigArr, 0, 1, iArr, 0);
        byte b = 0;
        if (!zEglChooseConfig || iArr[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            throw new o(m00.o("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]), b);
        }
        return eGLConfig;
    }

    private static EGLContext o(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        int[] iArr;
        byte b = 0;
        if (i == 0) {
            iArr = new int[]{12440, 2, 12344};
        } else {
            iArr = new int[]{12440, 2, oo, 1, 12344};
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
        if (eGLContextEglCreateContext != null) {
            return eGLContextEglCreateContext;
        }
        throw new o("eglCreateContext failed", b);
    }

    private static EGLSurface o(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i) {
        int[] iArr;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        byte b = 0;
        if (i == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            if (i == 2) {
                iArr = new int[]{12375, 1, 12374, 1, oo, 1, 12344};
            } else {
                iArr = new int[]{12375, 1, 12374, 1, 12344};
            }
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, iArr, 0);
            if (eGLSurfaceEglCreatePbufferSurface == null) {
                throw new o("eglCreatePbufferSurface failed", b);
            }
        }
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext)) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new o("eglMakeCurrent failed", b);
    }

    private static void o(int[] iArr) {
        byte b = 0;
        GLES20.glGenTextures(1, iArr, 0);
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        throw new o("glGenTextures failed. Error: " + Integer.toHexString(iGlGetError), b);
    }

    public final void o(int i) {
        EGLConfig eGLConfig;
        int[] iArr;
        int[] iArr2;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        byte b = 0;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay != null) {
            int[] iArr3 = new int[2];
            if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr3, 0, iArr3, 1)) {
                this.m0 = eGLDisplayEglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, o0, 0, eGLConfigArr, 0, 1, iArr4, 0);
                if (zEglChooseConfig && iArr4[0] > 0 && (eGLConfig = eGLConfigArr[0]) != null) {
                    EGLDisplay eGLDisplay = this.m0;
                    if (i == 0) {
                        iArr = new int[]{12440, 2, 12344};
                    } else {
                        iArr = new int[]{12440, 2, oo, 1, 12344};
                    }
                    EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
                    if (eGLContextEglCreateContext != null) {
                        this.mo = eGLContextEglCreateContext;
                        EGLDisplay eGLDisplay2 = this.m0;
                        if (i == 1) {
                            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
                        } else {
                            if (i == 2) {
                                iArr2 = new int[]{12375, 1, 12374, 1, oo, 1, 12344};
                            } else {
                                iArr2 = new int[]{12375, 1, 12374, 1, 12344};
                            }
                            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay2, eGLConfig, iArr2, 0);
                            if (eGLSurfaceEglCreatePbufferSurface == null) {
                                throw new o("eglCreatePbufferSurface failed", b);
                            }
                        }
                        if (EGL14.eglMakeCurrent(eGLDisplay2, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
                            this.mm = eGLSurfaceEglCreatePbufferSurface;
                            GLES20.glGenTextures(1, this.on, 0);
                            int iGlGetError = GLES20.glGetError();
                            if (iGlGetError == 0) {
                                SurfaceTexture surfaceTexture = new SurfaceTexture(this.on[0]);
                                this.mn = surfaceTexture;
                                surfaceTexture.setOnFrameAvailableListener(this);
                                return;
                            } else {
                                throw new o("glGenTextures failed. Error: " + Integer.toHexString(iGlGetError), b);
                            }
                        }
                        throw new o("eglMakeCurrent failed", b);
                    }
                    throw new o("eglCreateContext failed", b);
                }
                throw new o(m00.o("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr4[0]), eGLConfigArr[0]), b);
            }
            throw new o("eglInitialize failed", b);
        }
        throw new o("eglGetDisplay failed", b);
    }
}
