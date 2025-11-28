package p232o0ooo0oo;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: o0ooɜo0ooșɜ.OoO0oƋOoO0oǯƋ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractRunnableFutureC6455OoO0oOoO0o implements RunnableFuture {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public Exception f17662O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public Object f17663O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Thread f17664O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f17665O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O0OOoO0OOo f17666oOOoooOOoo = new O0OOoO0OOo();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final O0OOoO0OOo f17660O000oO000o = new O0OOoO0OOo();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Object f17661O00ooO00oo = new Object();

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        synchronized (this.f17661O00ooO00oo) {
            try {
                if (!this.f17665O0OooO0Ooo && !this.f17660O000oO000o.m17371O000oO000o()) {
                    this.f17665O0OooO0Ooo = true;
                    mo9555oOooooOooo();
                    Thread thread = this.f17664O0Oo0O0Oo0;
                    if (thread == null) {
                        this.f17666oOOoooOOoo.m17372O00ooO00oo();
                        this.f17660O000oO000o.m17372O00ooO00oo();
                    } else if (z) {
                        thread.interrupt();
                    }
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        this.f17660O000oO000o.m17375oOooOoOooO();
        return m17537oOOoooOOoo();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f17665O0OooO0Ooo;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f17660O000oO000o.m17371O000oO000o();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Object m17537oOOoooOOoo() throws ExecutionException {
        if (this.f17665O0OooO0Ooo) {
            throw new CancellationException();
        }
        if (this.f17662O0O0oO0O0o == null) {
            return this.f17663O0OOoO0OOo;
        }
        throw new ExecutionException(this.f17662O0O0oO0O0o);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract Object mo9554oOoOoOoO();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m17538oOooOoOooO() {
        this.f17660O000oO000o.m17374oOoOoOoO();
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract void mo9555oOooooOooo();

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f17661O00ooO00oo) {
            try {
                if (this.f17665O0OooO0Ooo) {
                    return;
                }
                this.f17664O0Oo0O0Oo0 = Thread.currentThread();
                this.f17666oOOoooOOoo.m17372O00ooO00oo();
                try {
                    try {
                        this.f17663O0OOoO0OOo = mo9554oOoOoOoO();
                        synchronized (this.f17661O00ooO00oo) {
                            this.f17660O000oO000o.m17372O00ooO00oo();
                            this.f17664O0Oo0O0Oo0 = null;
                            Thread.interrupted();
                        }
                    } catch (Exception e) {
                        this.f17662O0O0oO0O0o = e;
                        synchronized (this.f17661O00ooO00oo) {
                            this.f17660O000oO000o.m17372O00ooO00oo();
                            this.f17664O0Oo0O0Oo0 = null;
                            Thread.interrupted();
                        }
                    }
                } catch (Throwable th) {
                    synchronized (this.f17661O00ooO00oo) {
                        this.f17660O000oO000o.m17372O00ooO00oo();
                        this.f17664O0Oo0O0Oo0 = null;
                        Thread.interrupted();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws TimeoutException {
        if (this.f17660O000oO000o.m17376oOooooOooo(TimeUnit.MILLISECONDS.convert(j, timeUnit))) {
            return m17537oOOoooOOoo();
        }
        throw new TimeoutException();
    }
}
