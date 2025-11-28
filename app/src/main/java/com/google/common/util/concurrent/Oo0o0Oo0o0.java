package com.google.common.util.concurrent;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.util.concurrent.AbstractC5246O0oO0O0oO0;
import com.google.common.util.concurrent.AbstractC5261oOooOoOooO;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.common.util.concurrent.Oo0o0ƄOo0o0కƄ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class Oo0o0Oo0o0 {

    /* renamed from: com.google.common.util.concurrent.Oo0o0ƄOo0o0కƄ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends oOOoooOOoo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final ExecutorService f12621oOOoooOOoo;

        public oOooOoOooO(ExecutorService executorService) {
            this.f12621oOOoooOOoo = (ExecutorService) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(executorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j, TimeUnit timeUnit) {
            return this.f12621oOOoooOOoo.awaitTermination(j, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f12621oOOoooOOoo.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f12621oOOoooOOoo.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f12621oOOoooOOoo.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f12621oOOoooOOoo.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List shutdownNow() {
            return this.f12621oOOoooOOoo.shutdownNow();
        }

        public final String toString() {
            return super.toString() + "[" + this.f12621oOOoooOOoo + "]";
        }
    }

    /* renamed from: com.google.common.util.concurrent.Oo0o0ƄOo0o0కƄ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class ScheduledExecutorServiceC5255oOooooOooo extends oOooOoOooO implements ScheduledExecutorService, InterfaceExecutorServiceC5254Oo0OoOo0Oo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final ScheduledExecutorService f12622O000oO000o;

        /* renamed from: com.google.common.util.concurrent.Oo0o0ƄOo0o0కƄ$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public static final class oOooOoOooO extends AbstractC5246O0oO0O0oO0.oOooOoOooO implements Oo0OOOo0OO {

            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
            public final ScheduledFuture f12623O000oO000o;

            public oOooOoOooO(Oo00oOo00o oo00oOo00o, ScheduledFuture scheduledFuture) {
                super(oo00oOo00o);
                this.f12623O000oO000o = scheduledFuture;
            }

            @Override // com.google.common.util.concurrent.AbstractFutureC5245O0o0oO0o0o, java.util.concurrent.Future
            public boolean cancel(boolean z) {
                boolean zCancel = super.cancel(z);
                if (zCancel) {
                    this.f12623O000oO000o.cancel(z);
                }
                return zCancel;
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f12623O000oO000o.getDelay(timeUnit);
            }

            @Override // java.lang.Comparable
            /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.f12623O000oO000o.compareTo(delayed);
            }
        }

        /* renamed from: com.google.common.util.concurrent.Oo0o0ƄOo0o0కƄ$oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
        public static final class RunnableC0293oOooooOooo extends AbstractC5261oOooOoOooO.O00ooO00oo implements Runnable {

            /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
            public final Runnable f12624O0o00O0o00;

            public RunnableC0293oOooooOooo(Runnable runnable) {
                this.f12624O0o00O0o00 = (Runnable) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(runnable);
            }

            @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO
            /* renamed from: OoOooƔOoOooғƔ */
            public String mo11208OoOooOoOoo() {
                return "task=[" + this.f12624O0o00O0o00 + "]";
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f12624O0o00O0o00.run();
                } catch (Throwable th) {
                    mo11261Ooo0OOoo0O(th);
                    throw th;
                }
            }
        }

        public ScheduledExecutorServiceC5255oOooooOooo(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.f12622O000oO000o = (ScheduledExecutorService) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Oo0OOOo0OO scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            RunnableC0293oOooooOooo runnableC0293oOooooOooo = new RunnableC0293oOooooOooo(runnable);
            return new oOooOoOooO(runnableC0293oOooooOooo, this.f12622O000oO000o.scheduleAtFixedRate(runnableC0293oOooooOooo, j, j2, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Oo0OOOo0OO scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            RunnableC0293oOooooOooo runnableC0293oOooooOooo = new RunnableC0293oOooooOooo(runnable);
            return new oOooOoOooO(runnableC0293oOooooOooo, this.f12622O000oO000o.scheduleWithFixedDelay(runnableC0293oOooooOooo, j, j2, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Oo0OOOo0OO schedule(Callable callable, long j, TimeUnit timeUnit) {
            OoOO0OoOO0 ooOO0OoOO0M11270OoooOooo = OoOO0OoOO0.m11270OoooOooo(callable);
            return new oOooOoOooO(ooOO0OoOO0M11270OoooOooo, this.f12622O000oO000o.schedule(ooOO0OoOO0M11270OoooOooo, j, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Oo0OOOo0OO schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            OoOO0OoOO0 ooOO0OoOO0M11269Oooo0Oooo0 = OoOO0OoOO0.m11269Oooo0Oooo0(runnable, null);
            return new oOooOoOooO(ooOO0OoOO0M11269Oooo0Oooo0, this.f12622O000oO000o.schedule(ooOO0OoOO0M11269Oooo0Oooo0, j, timeUnit));
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Executor m11250oOooOoOooO() {
        return O0o00O0o00.INSTANCE;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static InterfaceExecutorServiceC5254Oo0OoOo0Oo m11251oOooooOooo(ExecutorService executorService) {
        return executorService instanceof InterfaceExecutorServiceC5254Oo0OoOo0Oo ? (InterfaceExecutorServiceC5254Oo0OoOo0Oo) executorService : executorService instanceof ScheduledExecutorService ? new ScheduledExecutorServiceC5255oOooooOooo((ScheduledExecutorService) executorService) : new oOooOoOooO(executorService);
    }
}
