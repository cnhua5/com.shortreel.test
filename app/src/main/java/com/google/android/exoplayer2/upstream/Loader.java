package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6460Ooo0OOoo0O;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class Loader {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final oOoOoOoO f11861O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final oOoOoOoO f11862O0O0oO0O0o;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public IOException f11864oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ExecutorService f11865oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOOoooOOoo f11866oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final oOoOoOoO f11863oOOoooOOoo = m10032O0O0oO0O0o(false, -9223372036854775807L);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final oOoOoOoO f11860O000oO000o = m10032O0O0oO0O0o(true, -9223372036854775807L);

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$O000oŠO000o͗Š, reason: invalid class name */
    public interface O000oO000o {
        void cancelLoad();

        void load();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$O00ooťO00ooӂť, reason: invalid class name */
    public interface O00ooO00oo {
        void onLoaderReleased();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$O0O0oŦO0O0oࢼŦ, reason: invalid class name */
    public static final class O0O0oO0O0o implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final O00ooO00oo f11867oOOoooOOoo;

        public O0O0oO0O0o(O00ooO00oo o00ooO00oo) {
            this.f11867oOOoooOOoo = o00ooO00oo;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11867oOOoooOOoo.onLoaderReleased();
        }
    }

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$oOOooşoOOooವş, reason: invalid class name */
    public final class oOOoooOOoo extends Handler implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final O000oO000o f11868O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final long f11869O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public InterfaceC4960oOooooOooo f11870O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public IOException f11871O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public int f11872O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public Thread f11873O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public boolean f11874O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public volatile boolean f11875O0o0OO0o0O;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f11877oOOoooOOoo;

        public oOOoooOOoo(Looper looper, O000oO000o o000oO000o, InterfaceC4960oOooooOooo interfaceC4960oOooooOooo, int i, long j) {
            super(looper);
            this.f11868O000oO000o = o000oO000o;
            this.f11870O0O0oO0O0o = interfaceC4960oOooooOooo;
            this.f11877oOOoooOOoo = i;
            this.f11869O00ooO00oo = j;
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m10046O000oO000o(int i) throws IOException {
            IOException iOException = this.f11871O0OOoO0OOo;
            if (iOException != null && this.f11872O0Oo0O0Oo0 > i) {
                throw iOException;
            }
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public void m10047O00ooO00oo(long j) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(Loader.this.f11866oOooooOooo == null);
            Loader.this.f11866oOooooOooo = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                m10051oOooooOooo();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f11875O0o0OO0o0O) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                m10051oOooooOooo();
                return;
            }
            if (i == 3) {
                throw ((Error) message.obj);
            }
            m10049oOoOoOoO();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.f11869O00ooO00oo;
            InterfaceC4960oOooooOooo interfaceC4960oOooooOooo = (InterfaceC4960oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11870O0O0oO0O0o);
            if (this.f11874O0o00O0o00) {
                interfaceC4960oOooooOooo.mo9890oOOoooOOoo(this.f11868O000oO000o, jElapsedRealtime, j, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 1) {
                try {
                    interfaceC4960oOooooOooo.mo9864O000oO000o(this.f11868O000oO000o, jElapsedRealtime, j);
                    return;
                } catch (RuntimeException e) {
                    AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("LoadTask", "Unexpected exception handling load completed", e);
                    Loader.this.f11864oOoOoOoO = new UnexpectedLoaderException(e);
                    return;
                }
            }
            if (i2 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f11871O0OOoO0OOo = iOException;
            int i3 = this.f11872O0Oo0O0Oo0 + 1;
            this.f11872O0Oo0O0Oo0 = i3;
            oOoOoOoO ooooooooMo9865O0OOoO0OOo = interfaceC4960oOooooOooo.mo9865O0OOoO0OOo(this.f11868O000oO000o, jElapsedRealtime, j, iOException, i3);
            if (ooooooooMo9865O0OOoO0OOo.f11878oOooOoOooO == 3) {
                Loader.this.f11864oOoOoOoO = this.f11871O0OOoO0OOo;
            } else if (ooooooooMo9865O0OOoO0OOo.f11878oOooOoOooO != 2) {
                if (ooooooooMo9865O0OOoO0OOo.f11878oOooOoOooO == 1) {
                    this.f11872O0Oo0O0Oo0 = 1;
                }
                m10047O00ooO00oo(ooooooooMo9865O0OOoO0OOo.f11879oOooooOooo != -9223372036854775807L ? ooooooooMo9865O0OOoO0OOo.f11879oOooooOooo : m10048oOOoooOOoo());
            }
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final long m10048oOOoooOOoo() {
            return Math.min((this.f11872O0Oo0O0Oo0 - 1) * 1000, 5000);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final void m10049oOoOoOoO() {
            Loader.this.f11866oOooooOooo = null;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m10050oOooOoOooO(boolean z) {
            this.f11875O0o0OO0o0O = z;
            this.f11871O0OOoO0OOo = null;
            if (hasMessages(0)) {
                this.f11874O0o00O0o00 = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f11874O0o00O0o00 = true;
                        this.f11868O000oO000o.cancelLoad();
                        Thread thread = this.f11873O0OooO0Ooo;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z) {
                m10049oOoOoOoO();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((InterfaceC4960oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11870O0O0oO0O0o)).mo9890oOOoooOOoo(this.f11868O000oO000o, jElapsedRealtime, jElapsedRealtime - this.f11869O00ooO00oo, true);
                this.f11870O0O0oO0O0o = null;
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final void m10051oOooooOooo() {
            this.f11871O0OOoO0OOo = null;
            Loader.this.f11865oOooOoOooO.execute((Runnable) AbstractC6466oOooOoOooO.m17693O000oO000o(Loader.this.f11866oOooooOooo));
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = this.f11874O0o00O0o00;
                    this.f11873O0OooO0Ooo = Thread.currentThread();
                }
                if (!z) {
                    AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("load:" + this.f11868O000oO000o.getClass().getSimpleName());
                    try {
                        this.f11868O000oO000o.load();
                        AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
                    } catch (Throwable th) {
                        AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f11873O0OooO0Ooo = null;
                    Thread.interrupted();
                }
                if (this.f11875O0o0OO0o0O) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e) {
                if (this.f11875O0o0OO0o0O) {
                    return;
                }
                obtainMessage(2, e).sendToTarget();
            } catch (Exception e2) {
                if (this.f11875O0o0OO0o0O) {
                    return;
                }
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("LoadTask", "Unexpected exception loading stream", e2);
                obtainMessage(2, new UnexpectedLoaderException(e2)).sendToTarget();
            } catch (OutOfMemoryError e3) {
                if (this.f11875O0o0OO0o0O) {
                    return;
                }
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("LoadTask", "OutOfMemory error loading stream", e3);
                obtainMessage(2, new UnexpectedLoaderException(e3)).sendToTarget();
            } catch (Error e4) {
                if (!this.f11875O0o0OO0o0O) {
                    AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("LoadTask", "Unexpected error loading stream", e4);
                    obtainMessage(3, e4).sendToTarget();
                }
                throw e4;
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f11878oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f11879oOooooOooo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public boolean m10054oOoOoOoO() {
            int i = this.f11878oOooOoOooO;
            return i == 0 || i == 1;
        }

        public oOoOoOoO(int i, long j) {
            this.f11878oOooOoOooO = i;
            this.f11879oOooooOooo = j;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC4960oOooooOooo {
        /* renamed from: O000oŠO000o͗Š */
        void mo9864O000oO000o(O000oO000o o000oO000o, long j, long j2);

        /* renamed from: O0OOoŨO0OOoચŨ */
        oOoOoOoO mo9865O0OOoO0OOo(O000oO000o o000oO000o, long j, long j2, IOException iOException, int i);

        /* renamed from: oOOooşoOOooವş */
        void mo9890oOOoooOOoo(O000oO000o o000oO000o, long j, long j2, boolean z);
    }

    static {
        long j = -9223372036854775807L;
        f11861O00ooO00oo = new oOoOoOoO(2, j);
        f11862O0O0oO0O0o = new oOoOoOoO(3, j);
    }

    public Loader(String str) {
        this.f11865oOooOoOooO = AbstractC6462OooOoOooOo.m17654oO0O0oO0O0("ExoPlayer:Loader:" + str);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static oOoOoOoO m10032O0O0oO0O0o(boolean z, long j) {
        return new oOoOoOoO(z ? 1 : 0, j);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m10037O000oO000o() {
        ((oOOoooOOoo) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f11866oOooooOooo)).m10050oOooOoOooO(false);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m10038O00ooO00oo() {
        this.f11864oOoOoOoO = null;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean m10039O0OOoO0OOo() {
        return this.f11864oOoOoOoO != null;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean m10040O0Oo0O0Oo0() {
        return this.f11866oOooooOooo != null;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m10041O0OooO0Ooo() throws IOException {
        m10042O0o00O0o00(Integer.MIN_VALUE);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m10042O0o00O0o00(int i) throws IOException {
        IOException iOException = this.f11864oOoOoOoO;
        if (iOException != null) {
            throw iOException;
        }
        oOOoooOOoo oooooooooo = this.f11866oOooooOooo;
        if (oooooooooo != null) {
            if (i == Integer.MIN_VALUE) {
                i = oooooooooo.f11877oOOoooOOoo;
            }
            oooooooooo.m10046O000oO000o(i);
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m10043O0o0OO0o0O() {
        m10044O0o0oO0o0o(null);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m10044O0o0oO0o0o(O00ooO00oo o00ooO00oo) {
        oOOoooOOoo oooooooooo = this.f11866oOooooOooo;
        if (oooooooooo != null) {
            oooooooooo.m10050oOooOoOooO(true);
        }
        if (o00ooO00oo != null) {
            this.f11865oOooOoOooO.execute(new O0O0oO0O0o(o00ooO00oo));
        }
        this.f11865oOooOoOooO.shutdown();
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public long m10045O0oO0O0oO0(O000oO000o o000oO000o, InterfaceC4960oOooooOooo interfaceC4960oOooooOooo, int i) {
        Looper looper = (Looper) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(Looper.myLooper());
        this.f11864oOoOoOoO = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new oOOoooOOoo(looper, o000oO000o, interfaceC4960oOooooOooo, i, jElapsedRealtime).m10047O00ooO00oo(0L);
        return jElapsedRealtime;
    }
}
