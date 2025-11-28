package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p070OOOOoOOOOo.oOOoooOOoo;
import p070OOOOoOOOOo.oOoOoOoO;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O0OOoŨO0OOoચŨ */
/* loaded from: classes8.dex */
public class O0OOoO0OOo extends AbstractC5888OOoOOOoO.oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š */
    public volatile boolean f15583O000oO000o;

    /* renamed from: oOOooşoOOooವş */
    public final ScheduledExecutorService f15584oOOoooOOoo;

    public O0OOoO0OOo(ThreadFactory threadFactory) {
        this.f15584oOOoooOOoo = AbstractC5918O0o0oO0o0o.m13906oOooOoOooO(threadFactory);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void m13900O0O0oO0O0o() {
        if (this.f15583O000oO000o) {
            return;
        }
        this.f15583O000oO000o = true;
        this.f15584oOOoooOOoo.shutdown();
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
        if (this.f15583O000oO000o) {
            return;
        }
        this.f15583O000oO000o = true;
        this.f15584oOOoooOOoo.shutdownNow();
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        return this.f15583O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public oOoOoOoO m13901oOoOoOoO(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Runnable runnableM2820O0ooO0oo = oOooOoOooO.m2820O0ooO0oo(runnable);
        if (j2 <= 0) {
            O000oO000o o000oO000o = new O000oO000o(runnableM2820O0ooO0oo, this.f15584oOOoooOOoo);
            try {
                o000oO000o.m13892oOooooOooo(j <= 0 ? this.f15584oOOoooOOoo.submit(o000oO000o) : this.f15584oOOoooOOoo.schedule(o000oO000o, j, timeUnit));
                return o000oO000o;
            } catch (RejectedExecutionException e) {
                oOooOoOooO.m2817O0oOoO0oOo(e);
                return p091OOoOOOoO.oOoOoOoO.INSTANCE;
            }
        }
        RunnableC5916O0OooO0Ooo runnableC5916O0OooO0Ooo = new RunnableC5916O0OooO0Ooo(runnableM2820O0ooO0oo, true);
        try {
            runnableC5916O0OooO0Ooo.m13920oOooooOooo(this.f15584oOOoooOOoo.scheduleAtFixedRate(runnableC5916O0OooO0Ooo, j, j2, timeUnit));
            return runnableC5916O0OooO0Ooo;
        } catch (RejectedExecutionException e2) {
            oOooOoOooO.m2817O0oOoO0oOo(e2);
            return p091OOoOOOoO.oOoOoOoO.INSTANCE;
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public RunnableC5917O0o0OO0o0O m13902oOooOoOooO(Runnable runnable, long j, TimeUnit timeUnit, oOOoooOOoo oooooooooo) {
        RunnableC5917O0o0OO0o0O runnableC5917O0o0OO0o0O = new RunnableC5917O0o0OO0o0O(oOooOoOooO.m2820O0ooO0oo(runnable), oooooooooo);
        if (oooooooooo != null && !oooooooooo.mo1518oOoOoOoO(runnableC5917O0o0OO0o0O)) {
            return runnableC5917O0o0OO0o0O;
        }
        try {
            runnableC5917O0o0OO0o0O.m13905oOooOoOooO(j <= 0 ? this.f15584oOOoooOOoo.submit((Callable) runnableC5917O0o0OO0o0O) : this.f15584oOOoooOOoo.schedule((Callable) runnableC5917O0o0OO0o0O, j, timeUnit));
            return runnableC5917O0o0OO0o0O;
        } catch (RejectedExecutionException e) {
            if (oooooooooo != null) {
                oooooooooo.mo1519oOooOoOooO(runnableC5917O0o0OO0o0O);
            }
            oOooOoOooO.m2817O0oOoO0oOo(e);
            return runnableC5917O0o0OO0o0O;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public oOoOoOoO m13903oOooooOooo(Runnable runnable, long j, TimeUnit timeUnit) {
        O0o00O0o00 o0o00O0o00 = new O0o00O0o00(oOooOoOooO.m2820O0ooO0oo(runnable), true);
        try {
            o0o00O0o00.m13920oOooooOooo(j <= 0 ? this.f15584oOOoooOOoo.submit(o0o00O0o00) : this.f15584oOOoooOOoo.schedule(o0o00O0o00, j, timeUnit));
            return o0o00O0o00;
        } catch (RejectedExecutionException e) {
            oOooOoOooO.m2817O0oOoO0oOo(e);
            return p091OOoOOOoO.oOoOoOoO.INSTANCE;
        }
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
    public oOoOoOoO schedule(Runnable runnable) {
        return schedule(runnable, 0L, null);
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
    public oOoOoOoO schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f15583O000oO000o ? p091OOoOOOoO.oOoOoOoO.INSTANCE : m13902oOooOoOooO(runnable, j, timeUnit, null);
    }
}
