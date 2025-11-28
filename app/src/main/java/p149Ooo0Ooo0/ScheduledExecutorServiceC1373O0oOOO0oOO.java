package p149Ooo0Ooo0;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p149Ooo0Ooo0.ScheduledFutureC1374O0oOoO0oOo;

/* renamed from: Ooo0ɬOoo0ଏɬ.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class ScheduledExecutorServiceC1373O0oOOO0oOO implements ScheduledExecutorService {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final ScheduledExecutorService f4382O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ExecutorService f4383oOOoooOOoo;

    public ScheduledExecutorServiceC1373O0oOOO0oOO(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f4383oOOoooOOoo = executorService;
        this.f4382O000oO000o = scheduledExecutorService;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static /* synthetic */ void m3683O000oO000o(Runnable runnable, ScheduledFutureC1374O0oOoO0oOo.InterfaceC1375oOooooOooo interfaceC1375oOooooOooo) throws Exception {
        try {
            runnable.run();
        } catch (Exception e) {
            interfaceC1375oOooooOooo.mo3698oOooOoOooO(e);
            throw e;
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static /* synthetic */ void m3686O0OOoO0OOo(Runnable runnable, ScheduledFutureC1374O0oOoO0oOo.InterfaceC1375oOooooOooo interfaceC1375oOooooOooo) {
        try {
            runnable.run();
        } catch (Exception e) {
            interfaceC1375oOooooOooo.mo3698oOooOoOooO(e);
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static /* synthetic */ void m3688O0OooO0Ooo(Runnable runnable, ScheduledFutureC1374O0oOoO0oOo.InterfaceC1375oOooooOooo interfaceC1375oOooooOooo) {
        try {
            runnable.run();
            interfaceC1375oOooooOooo.set(null);
        } catch (Exception e) {
            interfaceC1375oOooooOooo.mo3698oOooOoOooO(e);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ void m3691oOOoooOOoo(Callable callable, ScheduledFutureC1374O0oOoO0oOo.InterfaceC1375oOooooOooo interfaceC1375oOooooOooo) {
        try {
            interfaceC1375oOooooOooo.set(callable.call());
        } catch (Exception e) {
            interfaceC1375oOooooOooo.mo3698oOooOoOooO(e);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f4383oOOoooOOoo.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f4383oOOoooOOoo.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f4383oOOoooOOoo.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f4383oOOoooOOoo.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f4383oOOoooOOoo.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f4383oOOoooOOoo.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Runnable runnable, final long j, final TimeUnit timeUnit) {
        return new ScheduledFutureC1374O0oOoO0oOo(new ScheduledFutureC1374O0oOoO0oOo.oOoOoOoO() { // from class: Ooo0ɬOoo0ଏɬ.oOoOŞoOoO๓Ş
            @Override // p149Ooo0Ooo0.ScheduledFutureC1374O0oOoO0oOo.oOoOoOoO
            /* renamed from: oOooOęoOooOၑę */
            public final ScheduledFuture mo3682oOooOoOooO(ScheduledFutureC1374O0oOoO0oOo.InterfaceC1375oOooooOooo interfaceC1375oOooooOooo) {
                ScheduledExecutorServiceC1373O0oOOO0oOO scheduledExecutorServiceC1373O0oOOO0oOO = this.f4408oOooOoOooO;
                return scheduledExecutorServiceC1373O0oOOO0oOO.f4382O000oO000o.schedule(new Runnable() { // from class: Ooo0ɬOoo0ଏɬ.O0OooūO0Oooېū
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4371oOOoooOOoo.f4383oOOoooOOoo.execute(new Runnable() { // from class: Ooo0ɬOoo0ଏɬ.O0o0oůO0o0oͻů
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC1373O0oOOO0oOO.m3688O0OooO0Ooo(runnable, interfaceC1375oOooooOooo);
                            }
                        });
                    }
                }, j, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new ScheduledFutureC1374O0oOoO0oOo(new ScheduledFutureC1374O0oOoO0oOo.oOoOoOoO() { // from class: Ooo0ɬOoo0ଏɬ.O00ooťO00ooӂť
            @Override // p149Ooo0Ooo0.ScheduledFutureC1374O0oOoO0oOo.oOoOoOoO
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final ScheduledFuture mo3682oOooOoOooO(ScheduledFutureC1374O0oOoO0oOo.InterfaceC1375oOooooOooo interfaceC1375oOooooOooo) {
                ScheduledExecutorServiceC1373O0oOOO0oOO scheduledExecutorServiceC1373O0oOOO0oOO = this.f4355oOooOoOooO;
                return scheduledExecutorServiceC1373O0oOOO0oOO.f4382O000oO000o.scheduleAtFixedRate(new Runnable() { // from class: Ooo0ɬOoo0ଏɬ.O0Oo0ũO0Oo0ಒũ
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC1373O0oOOO0oOO.f4383oOOoooOOoo.execute(new Runnable() { // from class: Ooo0ɬOoo0ଏɬ.oOOooşoOOooವş
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                ScheduledExecutorServiceC1373O0oOOO0oOO.m3683O000oO000o(runnable, interfaceC1375oOooooOooo);
                            }
                        });
                    }
                }, j, j2, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new ScheduledFutureC1374O0oOoO0oOo(new ScheduledFutureC1374O0oOoO0oOo.oOoOoOoO() { // from class: Ooo0ɬOoo0ଏɬ.O0O0oŦO0O0oࢼŦ
            @Override // p149Ooo0Ooo0.ScheduledFutureC1374O0oOoO0oOo.oOoOoOoO
            /* renamed from: oOooOęoOooOၑę */
            public final ScheduledFuture mo3682oOooOoOooO(ScheduledFutureC1374O0oOoO0oOo.InterfaceC1375oOooooOooo interfaceC1375oOooooOooo) {
                ScheduledExecutorServiceC1373O0oOOO0oOO scheduledExecutorServiceC1373O0oOOO0oOO = this.f4360oOooOoOooO;
                return scheduledExecutorServiceC1373O0oOOO0oOO.f4382O000oO000o.scheduleWithFixedDelay(new Runnable() { // from class: Ooo0ɬOoo0ଏɬ.O0o0OŮO0o0OࢎŮ
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC1373O0oOOO0oOO.f4383oOOoooOOoo.execute(new Runnable() { // from class: Ooo0ɬOoo0ଏɬ.O000oŠO000o͗Š
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC1373O0oOOO0oOO.m3686O0OOoO0OOo(runnable, interfaceC1375oOooooOooo);
                            }
                        });
                    }
                }, j, j2, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f4383oOOoooOOoo.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.f4383oOOoooOOoo.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.f4383oOOoooOOoo.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Callable callable, final long j, final TimeUnit timeUnit) {
        return new ScheduledFutureC1374O0oOoO0oOo(new ScheduledFutureC1374O0oOoO0oOo.oOoOoOoO() { // from class: Ooo0ɬOoo0ଏɬ.O0OOoŨO0OOoચŨ
            @Override // p149Ooo0Ooo0.ScheduledFutureC1374O0oOoO0oOo.oOoOoOoO
            /* renamed from: oOooOęoOooOၑę */
            public final ScheduledFuture mo3682oOooOoOooO(ScheduledFutureC1374O0oOoO0oOo.InterfaceC1375oOooooOooo interfaceC1375oOooooOooo) {
                ScheduledExecutorServiceC1373O0oOOO0oOO scheduledExecutorServiceC1373O0oOOO0oOO = this.f4364oOooOoOooO;
                return scheduledExecutorServiceC1373O0oOOO0oOO.f4382O000oO000o.schedule(new Callable() { // from class: Ooo0ɬOoo0ଏɬ.O0o00ŬO0o00̹Ŭ
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return scheduledExecutorServiceC1373O0oOOO0oOO.f4383oOOoooOOoo.submit(new Runnable() { // from class: Ooo0ɬOoo0ଏɬ.O0oO0űO0oO0ƙű
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC1373O0oOOO0oOO.m3691oOOoooOOoo(callable, interfaceC1375oOooooOooo);
                            }
                        });
                    }
                }, j, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f4383oOOoooOOoo.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f4383oOOoooOOoo.submit(runnable);
    }
}
