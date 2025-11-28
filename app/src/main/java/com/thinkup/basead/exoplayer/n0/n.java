package com.thinkup.basead.exoplayer.n0;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.adjust.sdk.Constants;
import com.thinkup.basead.exoplayer.mn.m00;

@TargetApi(17)
/* loaded from: classes7.dex */
public final class n extends Surface {
    private static final String m = "DummySurface";
    private static final String n = "EGL_EXT_protected_content";
    private static final String o0 = "EGL_KHR_surfaceless_context";
    private static boolean om;
    private static int oo;
    private boolean m0;
    public final boolean o;
    private final o on;

    public /* synthetic */ n(o oVar, SurfaceTexture surfaceTexture, boolean z, byte b) {
        this(oVar, surfaceTexture, z);
    }

    @TargetApi(24)
    private static int m(Context context) {
        String strEglQueryString;
        int i = m00.o;
        if (i < 26 && (Constants.REFERRER_API_SAMSUNG.equals(m00.n) || "XT1650".equals(m00.o0))) {
            return 0;
        }
        if ((i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains(n)) {
            return strEglQueryString.contains(o0) ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean o(Context context) {
        String strEglQueryString;
        try {
            if (!om) {
                int i = m00.o;
                oo = (i >= 24 && (i >= 26 || !(Constants.REFERRER_API_SAMSUNG.equals(m00.n) || "XT1650".equals(m00.o0))) && ((i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains(n))) ? strEglQueryString.contains(o0) ? 1 : 2 : 0;
                om = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return oo != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.on) {
            try {
                if (!this.m0) {
                    this.on.o();
                    this.m0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private n(o oVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.on = oVar;
        this.o = z;
    }

    public static class o extends HandlerThread implements Handler.Callback {
        private static final int m = 2;
        private static final int o = 1;

        @Nullable
        private com.thinkup.basead.exoplayer.mn.on n;

        @Nullable
        private Handler o0;

        @Nullable
        private RuntimeException om;

        @Nullable
        private n on;

        @Nullable
        private Error oo;

        public o() {
            super("dummySurface");
        }

        private void m(int i) {
            com.thinkup.basead.exoplayer.mn.o.o(this.n);
            this.n.o(i);
            this.on = new n(this, this.n.m(), i != 0, (byte) 0);
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i != 1) {
                    if (i != 2) {
                        return true;
                    }
                    try {
                        com.thinkup.basead.exoplayer.mn.o.o(this.n);
                        this.n.o();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    int i2 = message.arg1;
                    com.thinkup.basead.exoplayer.mn.o.o(this.n);
                    this.n.o(i2);
                    this.on = new n(this, this.n.m(), i2 != 0, (byte) 0);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e) {
                    Log.e(n.m, "Failed to initialize dummy surface", e);
                    this.oo = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    Log.e(n.m, "Failed to initialize dummy surface", e2);
                    this.om = e2;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }

        public final n o(int i) {
            boolean z;
            start();
            this.o0 = new Handler(getLooper(), this);
            this.n = new com.thinkup.basead.exoplayer.mn.on(this.o0);
            synchronized (this) {
                z = false;
                this.o0.obtainMessage(1, i, 0).sendToTarget();
                while (this.on == null && this.om == null && this.oo == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.om;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.oo;
            if (error == null) {
                return (n) com.thinkup.basead.exoplayer.mn.o.o(this.on);
            }
            throw error;
        }

        private void m() {
            com.thinkup.basead.exoplayer.mn.o.o(this.n);
            this.n.o();
        }

        public final void o() {
            com.thinkup.basead.exoplayer.mn.o.o(this.o0);
            this.o0.sendEmptyMessage(2);
        }
    }

    private static void o() {
        if (m00.o < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
    }

    public static n o(Context context, boolean z) {
        if (m00.o >= 17) {
            com.thinkup.basead.exoplayer.mn.o.m(!z || o(context));
            return new o().o(z ? oo : 0);
        }
        throw new UnsupportedOperationException("Unsupported prior to API level 17");
    }
}
