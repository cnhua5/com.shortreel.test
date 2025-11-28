package com.thinkup.basead.exoplayer.n0;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mn.m00;

@TargetApi(16)
/* loaded from: classes7.dex */
public final class om {
    private static final long m = 20000000;
    private static final long n = 80;
    private static final long o = 500;
    private static final int o0 = 6;
    private long m0;
    private long mm;
    private long mn;
    private long mo;
    private long n0;
    private long nm;
    private long nn;
    private boolean no;
    private long o00;
    private final m om;
    private final o on;
    private final WindowManager oo;

    public static final class m implements Handler.Callback, Choreographer.FrameCallback {
        private static final int m = 0;
        private static final int n = 1;
        private static final int o0 = 2;
        private static final m oo = new m();
        private Choreographer m0;
        private int mo;
        public volatile long o = -9223372036854775807L;
        private final Handler om;
        private final HandlerThread on;

        private m() {
            HandlerThread handlerThread = new HandlerThread("ChoreographerOwner:Handler");
            this.on = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper(), this);
            this.om = handler;
            handler.sendEmptyMessage(0);
        }

        public static m o() {
            return oo;
        }

        private void o0() {
            this.m0 = Choreographer.getInstance();
        }

        private void om() {
            Choreographer choreographer = this.m0;
            if (choreographer != null) {
                int i = this.mo - 1;
                this.mo = i;
                if (i == 0) {
                    choreographer.removeFrameCallback(this);
                    this.o = -9223372036854775807L;
                }
            }
        }

        private void oo() {
            Choreographer choreographer = this.m0;
            if (choreographer != null) {
                int i = this.mo + 1;
                this.mo = i;
                if (i == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            if (this.m0 != null) {
                this.o = j;
                this.m0.postFrameCallbackDelayed(this, 500L);
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                try {
                    this.m0 = Choreographer.getInstance();
                } catch (Throwable unused) {
                }
                return true;
            }
            if (i == 1) {
                Choreographer choreographer = this.m0;
                if (choreographer != null) {
                    int i2 = this.mo + 1;
                    this.mo = i2;
                    if (i2 == 1) {
                        choreographer.postFrameCallback(this);
                    }
                }
                return true;
            }
            if (i != 2) {
                return false;
            }
            Choreographer choreographer2 = this.m0;
            if (choreographer2 != null) {
                int i3 = this.mo - 1;
                this.mo = i3;
                if (i3 == 0) {
                    choreographer2.removeFrameCallback(this);
                    this.o = -9223372036854775807L;
                }
            }
            return true;
        }

        public final void m() {
            this.om.sendEmptyMessage(1);
        }

        public final void n() {
            this.om.sendEmptyMessage(2);
        }
    }

    @TargetApi(17)
    public final class o implements DisplayManager.DisplayListener {
        private final DisplayManager m;

        public o(DisplayManager displayManager) {
            this.m = displayManager;
        }

        public final void m() {
            this.m.unregisterDisplayListener(this);
        }

        public final void o() {
            this.m.registerDisplayListener(this, null);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            if (i == 0) {
                om.this.n();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }

    public om() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        try {
            if (this.oo.getDefaultDisplay() != null) {
                long refreshRate = (long) (1.0E9d / r0.getRefreshRate());
                this.m0 = refreshRate;
                this.mo = (refreshRate * n) / 100;
            }
        } catch (Throwable unused) {
        }
    }

    public final void m() {
        if (this.oo != null) {
            o oVar = this.on;
            if (oVar != null) {
                oVar.m();
            }
            this.om.n();
        }
    }

    public om(@Nullable Context context) {
        DisplayManager displayManager;
        o oVar = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.oo = (WindowManager) context.getSystemService("window");
        } else {
            this.oo = null;
        }
        if (this.oo != null) {
            if (m00.o >= 17 && (displayManager = (DisplayManager) context.getSystemService("display")) != null) {
                oVar = new o(displayManager);
            }
            this.on = oVar;
            this.om = m.o();
        } else {
            this.on = null;
            this.om = null;
        }
        this.m0 = -9223372036854775807L;
        this.mo = -9223372036854775807L;
    }

    public final void o() {
        this.no = false;
        if (this.oo != null) {
            this.om.m();
            o oVar = this.on;
            if (oVar != null) {
                oVar.o();
            }
            n();
        }
    }

    private boolean m(long j, long j2) {
        return Math.abs((j2 - this.nm) - (j - this.nn)) > m;
    }

    public final long o(long j, long j2) {
        long j3;
        long j4;
        long j5;
        long j6 = 1000 * j;
        if (this.no) {
            if (j != this.mm) {
                this.o00++;
                this.mn = this.n0;
            }
            long j7 = this.o00;
            if (j7 >= 6) {
                j4 = this.mn + ((j6 - this.nn) / j7);
                if (m(j4, j2)) {
                    this.no = false;
                } else {
                    j3 = (this.nm + j4) - this.nn;
                }
            } else if (m(j6, j2)) {
                this.no = false;
            }
            j3 = j2;
            j4 = j6;
        } else {
            j3 = j2;
            j4 = j6;
        }
        if (!this.no) {
            this.nn = j6;
            this.nm = j2;
            this.o00 = 0L;
            this.no = true;
        }
        this.mm = j;
        this.n0 = j4;
        m mVar = this.om;
        if (mVar != null && this.m0 != -9223372036854775807L) {
            long j8 = mVar.o;
            if (j8 != -9223372036854775807L) {
                long j9 = this.m0;
                long j10 = j8 + (((j3 - j8) / j9) * j9);
                if (j3 <= j10) {
                    j5 = j10 - j9;
                } else {
                    long j11 = j9 + j10;
                    j5 = j10;
                    j10 = j11;
                }
                if (j10 - j3 >= j3 - j5) {
                    j10 = j5;
                }
                return j10 - this.mo;
            }
        }
        return j3;
    }

    @TargetApi(17)
    private o o(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new o(displayManager);
    }

    private static long o(long j, long j2, long j3) {
        long j4;
        long j5 = j2 + (((j - j2) / j3) * j3);
        if (j <= j5) {
            j4 = j5 - j3;
        } else {
            long j6 = j3 + j5;
            j4 = j5;
            j5 = j6;
        }
        return j5 - j < j - j4 ? j5 : j4;
    }
}
