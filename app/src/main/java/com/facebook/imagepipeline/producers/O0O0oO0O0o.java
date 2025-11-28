package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import com.facebook.imagepipeline.instrumentation.FrescoInstrumenter;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p273oOo00oOo00.O0OOoO0OOo;

/* renamed from: com.facebook.imagepipeline.producers.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f9178O000oO000o;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Executor f9186oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOOoooOOoo f9187oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Runnable f9185oOoOoOoO = new RunnableC4660oOooOoOooO();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Runnable f9184oOOoooOOoo = new RunnableC4661oOooooOooo();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public O0OOoO0OOo f9179O00ooO00oo = null;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f9180O0O0oO0O0o = 0;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public O00ooO00oo f9181O0OOoO0OOo = O00ooO00oo.IDLE;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f9182O0Oo0O0Oo0 = 0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public long f9183O0OooO0Ooo = 0;

    /* renamed from: com.facebook.imagepipeline.producers.O0O0oŦO0O0oࢼŦ$O000oŠO000o͗Š, reason: invalid class name */
    public static class O000oO000o {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static ScheduledExecutorService f9188oOooOoOooO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static ScheduledExecutorService m7738oOooOoOooO() {
            if (f9188oOooOoOooO == null) {
                f9188oOooOoOooO = Executors.newSingleThreadScheduledExecutor();
            }
            return f9188oOooOoOooO;
        }
    }

    /* renamed from: com.facebook.imagepipeline.producers.O0O0oŦO0O0oࢼŦ$O00ooťO00ooӂť, reason: invalid class name */
    public enum O00ooO00oo {
        IDLE,
        QUEUED,
        RUNNING,
        RUNNING_AND_PENDING
    }

    /* renamed from: com.facebook.imagepipeline.producers.O0O0oŦO0O0oࢼŦ$oOOooşoOOooವş, reason: invalid class name */
    public interface oOOoooOOoo {
        /* renamed from: oOooOęoOooOၑę */
        void mo7726oOooOoOooO(O0OOoO0OOo o0OOoO0OOo, int i);
    }

    /* renamed from: com.facebook.imagepipeline.producers.O0O0oŦO0O0oࢼŦ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static /* synthetic */ class oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f9194oOooOoOooO;

        static {
            int[] iArr = new int[O00ooO00oo.values().length];
            f9194oOooOoOooO = iArr;
            try {
                iArr[O00ooO00oo.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9194oOooOoOooO[O00ooO00oo.QUEUED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9194oOooOoOooO[O00ooO00oo.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9194oOooOoOooO[O00ooO00oo.RUNNING_AND_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.facebook.imagepipeline.producers.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class RunnableC4660oOooOoOooO implements Runnable {
        public RunnableC4660oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            O0O0oO0O0o.this.m7736oOOoooOOoo();
        }
    }

    /* renamed from: com.facebook.imagepipeline.producers.O0O0oŦO0O0oࢼŦ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class RunnableC4661oOooooOooo implements Runnable {
        public RunnableC4661oOooooOooo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            O0O0oO0O0o.this.m7734O0OooO0Ooo();
        }
    }

    public O0O0oO0O0o(Executor executor, oOOoooOOoo oooooooooo, int i) {
        this.f9186oOooOoOooO = executor;
        this.f9187oOooooOooo = oooooooooo;
        this.f9178O000oO000o = i;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m7727O0Oo0O0Oo0(O0OOoO0OOo o0OOoO0OOo, int i) {
        return AbstractC4665oOooOoOooO.m7772oOOoooOOoo(i) || AbstractC4665oOooOoOooO.m7771O0o00O0o00(i, 4) || O0OOoO0OOo.m18123OoooOooo(o0OOoO0OOo);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m7730O000oO000o(long j) {
        Runnable runnableM7601oOooOoOooO = FrescoInstrumenter.m7601oOooOoOooO(this.f9184oOOoooOOoo, "JobScheduler_enqueueJob");
        if (j > 0) {
            O000oO000o.m7738oOooOoOooO().schedule(runnableM7601oOooOoOooO, j, TimeUnit.MILLISECONDS);
        } else {
            runnableM7601oOooOoOooO.run();
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public synchronized long m7731O00ooO00oo() {
        return this.f9183O0OooO0Ooo - this.f9182O0Oo0O0Oo0;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m7732O0O0oO0O0o() {
        long jMax;
        boolean z;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (this.f9181O0OOoO0OOo == O00ooO00oo.RUNNING_AND_PENDING) {
                    jMax = Math.max(this.f9183O0OooO0Ooo + this.f9178O000oO000o, jUptimeMillis);
                    this.f9182O0Oo0O0Oo0 = jUptimeMillis;
                    this.f9181O0OOoO0OOo = O00ooO00oo.QUEUED;
                    z = true;
                } else {
                    this.f9181O0OOoO0OOo = O00ooO00oo.IDLE;
                    jMax = 0;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m7730O000oO000o(jMax - jUptimeMillis);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean m7733O0OOoO0OOo() {
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                boolean z = false;
                if (!m7727O0Oo0O0Oo0(this.f9179O00ooO00oo, this.f9180O0O0oO0O0o)) {
                    return false;
                }
                int i = oOoOoOoO.f9194oOooOoOooO[this.f9181O0OOoO0OOo.ordinal()];
                if (i != 1) {
                    if (i == 3) {
                        this.f9181O0OOoO0OOo = O00ooO00oo.RUNNING_AND_PENDING;
                    }
                    jMax = 0;
                } else {
                    jMax = Math.max(this.f9183O0OooO0Ooo + this.f9178O000oO000o, jUptimeMillis);
                    this.f9182O0Oo0O0Oo0 = jUptimeMillis;
                    this.f9181O0OOoO0OOo = O00ooO00oo.QUEUED;
                    z = true;
                }
                if (z) {
                    m7730O000oO000o(jMax - jUptimeMillis);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m7734O0OooO0Ooo() {
        this.f9186oOooOoOooO.execute(FrescoInstrumenter.m7601oOooOoOooO(this.f9185oOoOoOoO, "JobScheduler_submitJob"));
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean m7735O0o00O0o00(O0OOoO0OOo o0OOoO0OOo, int i) {
        O0OOoO0OOo o0OOoO0OOo2;
        if (!m7727O0Oo0O0Oo0(o0OOoO0OOo, i)) {
            return false;
        }
        synchronized (this) {
            o0OOoO0OOo2 = this.f9179O00ooO00oo;
            this.f9179O00ooO00oo = O0OOoO0OOo.m18124oOOoooOOoo(o0OOoO0OOo);
            this.f9180O0O0oO0O0o = i;
        }
        O0OOoO0OOo.m18121O0Oo0O0Oo0(o0OOoO0OOo2);
        return true;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m7736oOOoooOOoo() {
        O0OOoO0OOo o0OOoO0OOo;
        int i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            o0OOoO0OOo = this.f9179O00ooO00oo;
            i = this.f9180O0O0oO0O0o;
            this.f9179O00ooO00oo = null;
            this.f9180O0O0oO0O0o = 0;
            this.f9181O0OOoO0OOo = O00ooO00oo.RUNNING;
            this.f9183O0OooO0Ooo = jUptimeMillis;
        }
        try {
            if (m7727O0Oo0O0Oo0(o0OOoO0OOo, i)) {
                this.f9187oOooooOooo.mo7726oOooOoOooO(o0OOoO0OOo, i);
            }
        } finally {
            O0OOoO0OOo.m18121O0Oo0O0Oo0(o0OOoO0OOo);
            m7732O0O0oO0O0o();
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m7737oOoOoOoO() {
        O0OOoO0OOo o0OOoO0OOo;
        synchronized (this) {
            o0OOoO0OOo = this.f9179O00ooO00oo;
            this.f9179O00ooO00oo = null;
            this.f9180O0O0oO0O0o = 0;
        }
        O0OOoO0OOo.m18121O0Oo0O0Oo0(o0OOoO0OOo);
    }
}
