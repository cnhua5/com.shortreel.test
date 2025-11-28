package com.google.android.exoplayer2.util;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import com.google.android.exoplayer2.util.GlUtil;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.util.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final int[] f11999O0OooO0Ooo = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int[] f12000O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public EGLDisplay f12001O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public EGLContext f12002O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public EGLSurface f12003O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public SurfaceTexture f12004O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Handler f12005oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.util.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public interface InterfaceC0277oOooOoOooO {
    }

    public oOooOoOooO(Handler handler) {
        this(handler, null);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m10137O000oO000o(int[] iArr) throws GlUtil.GlException {
        GLES20.glGenTextures(1, iArr, 0);
        GlUtil.m10136oOooooOooo();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static EGLDisplay m10138O00ooO00oo() throws GlUtil.GlException {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        GlUtil.m10134oOoOoOoO(eGLDisplayEglGetDisplay != null, "eglGetDisplay failed");
        int[] iArr = new int[2];
        GlUtil.m10134oOoOoOoO(EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1), "eglInitialize failed");
        return eGLDisplayEglGetDisplay;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static EGLSurface m10139oOoOoOoO(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i) throws GlUtil.GlException {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            GlUtil.m10134oOoOoOoO(eGLSurfaceEglCreatePbufferSurface != null, "eglCreatePbufferSurface failed");
        }
        GlUtil.m10134oOoOoOoO(EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext), "eglMakeCurrent failed");
        return eGLSurfaceEglCreatePbufferSurface;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static EGLConfig m10140oOooOoOooO(EGLDisplay eGLDisplay) throws GlUtil.GlException {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f11999O0OooO0Ooo, 0, eGLConfigArr, 0, 1, iArr, 0);
        GlUtil.m10134oOoOoOoO(zEglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null, AbstractC6462OooOoOooOo.m17605Oo0o0Oo0o0("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        return eGLConfigArr[0];
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static EGLContext m10141oOooooOooo(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) throws GlUtil.GlException {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        GlUtil.m10134oOoOoOoO(eGLContextEglCreateContext != null, "eglCreateContext failed");
        return eGLContextEglCreateContext;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public SurfaceTexture m10142O0O0oO0O0o() {
        return (SurfaceTexture) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f12004O0Oo0O0Oo0);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m10143O0OOoO0OOo(int i) throws GlUtil.GlException {
        EGLDisplay eGLDisplayM10138O00ooO00oo = m10138O00ooO00oo();
        this.f12001O00ooO00oo = eGLDisplayM10138O00ooO00oo;
        EGLConfig eGLConfigM10140oOooOoOooO = m10140oOooOoOooO(eGLDisplayM10138O00ooO00oo);
        EGLContext eGLContextM10141oOooooOooo = m10141oOooooOooo(this.f12001O00ooO00oo, eGLConfigM10140oOooOoOooO, i);
        this.f12002O0O0oO0O0o = eGLContextM10141oOooooOooo;
        this.f12003O0OOoO0OOo = m10139oOoOoOoO(this.f12001O00ooO00oo, eGLConfigM10140oOooOoOooO, eGLContextM10141oOooooOooo, i);
        m10137O000oO000o(this.f12000O000oO000o);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f12000O000oO000o[0]);
        this.f12004O0Oo0O0Oo0 = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m10144O0Oo0O0Oo0() {
        this.f12005oOOoooOOoo.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f12004O0Oo0O0Oo0;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f12000O000oO000o, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f12001O00ooO00oo;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f12001O00ooO00oo;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f12003O0OOoO0OOo;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f12001O00ooO00oo, this.f12003O0OOoO0OOo);
            }
            EGLContext eGLContext = this.f12002O0O0oO0O0o;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f12001O00ooO00oo, eGLContext);
            }
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f12001O00ooO00oo;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f12001O00ooO00oo);
            }
            this.f12001O00ooO00oo = null;
            this.f12002O0O0oO0O0o = null;
            this.f12003O0OOoO0OOo = null;
            this.f12004O0Oo0O0Oo0 = null;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m10145oOOoooOOoo() {
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f12005oOOoooOOoo.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m10145oOOoooOOoo();
        SurfaceTexture surfaceTexture = this.f12004O0Oo0O0Oo0;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public oOooOoOooO(Handler handler, InterfaceC0277oOooOoOooO interfaceC0277oOooOoOooO) {
        this.f12005oOOoooOOoo = handler;
        this.f12000O000oO000o = new int[1];
    }
}
