package com.thinkup.basead.exoplayer.mm;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.onm;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class oo0 implements ooo {
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 0;
    public static final int o0 = 3;
    private m<? extends n> om;
    private IOException on;
    private final ExecutorService oo;

    public interface n {
        void m();

        void o();
    }

    public interface o<T extends n> {
        int o(T t, long j, long j2, IOException iOException);

        void o(T t, long j, long j2);

        void o(T t, long j, long j2, boolean z);
    }

    public interface o0 {
        void on();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface om {
    }

    public static final class on extends IOException {
        public on(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    public static final class oo implements Runnable {
        private final o0 o;

        public oo(o0 o0Var) {
            this.o = o0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.o.on();
        }
    }

    public oo0(String str) {
        this.oo = m00.o(str);
    }

    private void o0() {
        o((o0) null);
    }

    @Override // com.thinkup.basead.exoplayer.mm.ooo
    public final void n() throws IOException {
        o(Integer.MIN_VALUE);
    }

    @SuppressLint({"HandlerLeak"})
    public final class m<T extends n> extends Handler implements Runnable {
        private static final int m0 = 4;
        private static final String n = "LoadTask";
        private static final int o0 = 0;
        private static final int om = 2;
        private static final int on = 3;
        private static final int oo = 1;
        private final long mm;

        @Nullable
        private o<T> mn;
        private final T mo;
        private IOException n0;
        private volatile Thread nm;
        private volatile boolean nn;
        private int no;
        public final int o;
        private volatile boolean o00;

        public m(Looper looper, T t, o<T> oVar, int i, long j) {
            super(looper);
            this.mo = t;
            this.mn = oVar;
            this.o = i;
            this.mm = j;
        }

        private void m() {
            oo0.this.om = null;
        }

        private long n() {
            return Math.min((this.no - 1) * 1000, 5000);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (this.o00) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                o();
                return;
            }
            if (i == 4) {
                throw ((Error) message.obj);
            }
            m();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.mm;
            if (this.nn) {
                this.mn.o((o<T>) this.mo, jElapsedRealtime, j, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 1) {
                this.mn.o((o<T>) this.mo, jElapsedRealtime, j, false);
                return;
            }
            if (i2 == 2) {
                try {
                    this.mn.o(this.mo, jElapsedRealtime, j);
                    return;
                } catch (RuntimeException e) {
                    Log.e(n, "Unexpected exception handling load completed", e);
                    oo0.this.on = new on(e);
                    return;
                }
            }
            if (i2 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.n0 = iOException;
            int iO = this.mn.o((o<T>) this.mo, jElapsedRealtime, j, iOException);
            if (iO == 3) {
                oo0.this.on = this.n0;
            } else if (iO != 2) {
                this.no = iO == 1 ? 1 : this.no + 1;
                o(Math.min((r12 - 1) * 1000, 5000));
            }
        }

        public final void o(int i) throws IOException {
            IOException iOException = this.n0;
            if (iOException != null && this.no > i) {
                throw iOException;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.nm = Thread.currentThread();
                if (!this.nn) {
                    onm.o("load:" + this.mo.getClass().getSimpleName());
                    try {
                        this.mo.m();
                        onm.o();
                    } catch (Throwable th) {
                        onm.o();
                        throw th;
                    }
                }
                if (this.o00) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e) {
                if (this.o00) {
                    return;
                }
                obtainMessage(3, e).sendToTarget();
            } catch (Error e2) {
                Log.e(n, "Unexpected error loading stream", e2);
                if (!this.o00) {
                    obtainMessage(4, e2).sendToTarget();
                }
                throw e2;
            } catch (InterruptedException unused) {
                com.thinkup.basead.exoplayer.mn.o.m(this.nn);
                if (this.o00) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (Exception e3) {
                Log.e(n, "Unexpected exception loading stream", e3);
                if (this.o00) {
                    return;
                }
                obtainMessage(3, new on(e3)).sendToTarget();
            } catch (OutOfMemoryError e4) {
                Log.e(n, "OutOfMemory error loading stream", e4);
                if (this.o00) {
                    return;
                }
                obtainMessage(3, new on(e4)).sendToTarget();
            }
        }

        public final void o(long j) {
            com.thinkup.basead.exoplayer.mn.o.m(oo0.this.om == null);
            oo0.this.om = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                o();
            }
        }

        public final void o(boolean z) {
            this.o00 = z;
            this.n0 = null;
            if (hasMessages(0)) {
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                this.nn = true;
                this.mo.o();
                if (this.nm != null) {
                    this.nm.interrupt();
                }
            }
            if (z) {
                m();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.mn.o((o<T>) this.mo, jElapsedRealtime, jElapsedRealtime - this.mm, true);
                this.mn = null;
            }
        }

        private void o() {
            this.n0 = null;
            oo0.this.oo.execute(oo0.this.om);
        }
    }

    public final void m() {
        this.om.o(false);
    }

    public final <T extends n> long o(T t, o<T> oVar, int i) {
        Looper looperMyLooper = Looper.myLooper();
        com.thinkup.basead.exoplayer.mn.o.m(looperMyLooper != null);
        this.on = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new m(looperMyLooper, t, oVar, i, jElapsedRealtime).o(0L);
        return jElapsedRealtime;
    }

    public final boolean o() {
        return this.om != null;
    }

    public final void o(@Nullable o0 o0Var) {
        m<? extends n> mVar = this.om;
        if (mVar != null) {
            mVar.o(true);
        }
        if (o0Var != null) {
            this.oo.execute(new oo(o0Var));
        }
        this.oo.shutdown();
    }

    @Override // com.thinkup.basead.exoplayer.mm.ooo
    public final void o(int i) throws IOException {
        IOException iOException = this.on;
        if (iOException == null) {
            m<? extends n> mVar = this.om;
            if (mVar != null) {
                if (i == Integer.MIN_VALUE) {
                    i = mVar.o;
                }
                mVar.o(i);
                return;
            }
            return;
        }
        throw iOException;
    }
}
