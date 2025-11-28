package p189o00oo00o;

import android.os.SystemClock;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p153OooOOOooOO.AbstractC1400OoO0OoO0;
import p153OooOOOooOO.C1410OoooOooo;
import p153OooOOOooOO.o00O0o00O0;
import p196o0O0o0O0.oOOoooOOoo;
import p303oo0ooo0o.O00ooO00oo;
import p313ooOOoooOOo.AbstractC6646O0o0OO0o0O;
import p317ooOo0ooOo0.InterfaceC6671O0OooO0Ooo;
import p317ooOo0ooOo0.O0OOoO0OOo;
import p317ooOo0ooOo0.oOoOoOoO;

/* renamed from: o00oʁo00oıʁ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f16996O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final BlockingQueue f16997O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final ThreadPoolExecutor f16998O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final O0OOoO0OOo f16999O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final C1410OoooOooo f17000O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f17001O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f17002O0o00O0o00;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f17003oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f17004oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final double f17005oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final double f17006oOooooOooo;

    /* renamed from: o00oʁo00oıʁ.O000oŠO000o͗Š$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC6327oOooooOooo implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final TaskCompletionSource f17007O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final AbstractC1400OoO0OoO0 f17009oOOoooOOoo;

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            O000oO000o.this.m16802O0oO0O0oO0(this.f17009oOOoooOOoo, this.f17007O000oO000o);
            O000oO000o.this.f17000O0Oo0O0Oo0.m3932oOoOoOoO();
            double dM16795O0O0oO0O0o = O000oO000o.this.m16795O0O0oO0O0o();
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dM16795O0O0oO0O0o / 1000.0d)) + " s for report: " + this.f17009oOOoooOOoo.mo3887oOOoooOOoo());
            O000oO000o.m16790O0oOOO0oOO(dM16795O0O0oO0O0o);
        }

        public RunnableC6327oOooooOooo(AbstractC1400OoO0OoO0 abstractC1400OoO0OoO0, TaskCompletionSource taskCompletionSource) {
            this.f17009oOOoooOOoo = abstractC1400OoO0OoO0;
            this.f17007O000oO000o = taskCompletionSource;
        }
    }

    public O000oO000o(O0OOoO0OOo o0OOoO0OOo, oOOoooOOoo oooooooooo, C1410OoooOooo c1410OoooOooo) {
        this(oooooooooo.f17065O00ooO00oo, oooooooooo.f17066O0O0oO0O0o, oooooooooo.f17067O0OOoO0OOo * 1000, o0OOoO0OOo, c1410OoooOooo);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static void m16790O0oOOO0oOO(double d) throws InterruptedException {
        try {
            Thread.sleep((long) d);
        } catch (InterruptedException unused) {
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m16793oOooOoOooO(O000oO000o o000oO000o, TaskCompletionSource taskCompletionSource, boolean z, AbstractC1400OoO0OoO0 abstractC1400OoO0OoO0, Exception exc) {
        o000oO000o.getClass();
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (z) {
            o000oO000o.m16798O0OooO0Ooo();
        }
        taskCompletionSource.trySetResult(abstractC1400OoO0OoO0);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m16794oOooooOooo(O000oO000o o000oO000o, CountDownLatch countDownLatch) {
        o000oO000o.getClass();
        try {
            AbstractC6646O0o0OO0o0O.m18823oOooOoOooO(o000oO000o.f16999O0OOoO0OOo, p317ooOo0ooOo0.O000oO000o.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final double m16795O0O0oO0O0o() {
        return Math.min(3600000.0d, (60000.0d / this.f17005oOooOoOooO) * Math.pow(this.f17006oOooooOooo, m16796O0OOoO0OOo()));
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int m16796O0OOoO0OOo() {
        if (this.f17002O0o00O0o00 == 0) {
            this.f17002O0o00O0o00 = m16801O0o0oO0o0o();
        }
        int iM16801O0o0oO0o0o = (int) ((m16801O0o0oO0o0o() - this.f17002O0o00O0o00) / this.f17004oOoOoOoO);
        int iMin = m16800O0o0OO0o0O() ? Math.min(100, this.f17001O0OooO0Ooo + iM16801O0o0oO0o0o) : Math.max(0, this.f17001O0OooO0Ooo - iM16801O0o0oO0o0o);
        if (this.f17001O0OooO0Ooo != iMin) {
            this.f17001O0OooO0Ooo = iMin;
            this.f17002O0o00O0o00 = m16801O0o0oO0o0o();
        }
        return iMin;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public TaskCompletionSource m16797O0Oo0O0Oo0(AbstractC1400OoO0OoO0 abstractC1400OoO0OoO0, boolean z) {
        synchronized (this.f16997O00ooO00oo) {
            try {
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                if (!z) {
                    m16802O0oO0O0oO0(abstractC1400OoO0OoO0, taskCompletionSource);
                    return taskCompletionSource;
                }
                this.f17000O0Oo0O0Oo0.m3934oOooooOooo();
                if (!m16799O0o00O0o00()) {
                    m16796O0OOoO0OOo();
                    O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Dropping report due to queue being full: " + abstractC1400OoO0OoO0.mo3887oOOoooOOoo());
                    this.f17000O0Oo0O0Oo0.m3933oOooOoOooO();
                    taskCompletionSource.trySetResult(abstractC1400OoO0OoO0);
                    return taskCompletionSource;
                }
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Enqueueing report: " + abstractC1400OoO0OoO0.mo3887oOOoooOOoo());
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Queue size: " + this.f16997O00ooO00oo.size());
                this.f16998O0O0oO0O0o.execute(new RunnableC6327oOooooOooo(abstractC1400OoO0OoO0, taskCompletionSource));
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Closing task for report: " + abstractC1400OoO0OoO0.mo3887oOOoooOOoo());
                taskCompletionSource.trySetResult(abstractC1400OoO0OoO0);
                return taskCompletionSource;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m16798O0OooO0Ooo() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: o00oʁo00oıʁ.oOOooşoOOooವş
            @Override // java.lang.Runnable
            public final void run() {
                O000oO000o.m16794oOooooOooo(this.f17011oOOoooOOoo, countDownLatch);
            }
        }).start();
        o00O0o00O0.m3961oOoOoOoO(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final boolean m16799O0o00O0o00() {
        return this.f16997O00ooO00oo.size() < this.f16996O000oO000o;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final boolean m16800O0o0OO0o0O() {
        return this.f16997O00ooO00oo.size() == this.f16996O000oO000o;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final long m16801O0o0oO0o0o() {
        return System.currentTimeMillis();
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m16802O0oO0O0oO0(final AbstractC1400OoO0OoO0 abstractC1400OoO0OoO0, final TaskCompletionSource taskCompletionSource) {
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Sending report through Google DataTransport: " + abstractC1400OoO0OoO0.mo3887oOOoooOOoo());
        final boolean z = SystemClock.elapsedRealtime() - this.f17003oOOoooOOoo < 2000;
        this.f16999O0OOoO0OOo.mo18852oOooooOooo(oOoOoOoO.m18974O0O0oO0O0o(abstractC1400OoO0OoO0.mo3889oOooooOooo()), new InterfaceC6671O0OooO0Ooo() { // from class: o00oʁo00oıʁ.oOoOŞoOoO๓Ş
            @Override // p317ooOo0ooOo0.InterfaceC6671O0OooO0Ooo
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final void mo16803oOooOoOooO(Exception exc) {
                O000oO000o.m16793oOooOoOooO(this.f17014oOooOoOooO, taskCompletionSource, z, abstractC1400OoO0OoO0, exc);
            }
        });
    }

    public O000oO000o(double d, double d2, long j, O0OOoO0OOo o0OOoO0OOo, C1410OoooOooo c1410OoooOooo) {
        this.f17005oOooOoOooO = d;
        this.f17006oOooooOooo = d2;
        this.f17004oOoOoOoO = j;
        this.f16999O0OOoO0OOo = o0OOoO0OOo;
        this.f17000O0Oo0O0Oo0 = c1410OoooOooo;
        this.f17003oOOoooOOoo = SystemClock.elapsedRealtime();
        int i = (int) d;
        this.f16996O000oO000o = i;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
        this.f16997O00ooO00oo = arrayBlockingQueue;
        this.f16998O0O0oO0O0o = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f17001O0OooO0Ooo = 0;
        this.f17002O0o00O0o00 = 0L;
    }
}
