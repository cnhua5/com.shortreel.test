package com.kwai.network.a;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* loaded from: classes6.dex */
public class de<T> {
    public static Executor g = b8.c();

    @Nullable
    public Thread a;
    public final FutureTask<be<T>> e;
    public final Set<yd<T>> b = new LinkedHashSet(1);
    public final Set<yd<Throwable>> c = new LinkedHashSet(1);
    public final Handler d = new Handler(Looper.getMainLooper());

    @Nullable
    public volatile be<T> f = null;

    public class a extends Thread {
        public boolean a;

        public a(String str) {
            super(str);
            this.a = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!isInterrupted() && !this.a) {
                if (de.this.e.isDone()) {
                    try {
                        de deVar = de.this;
                        deVar.a(deVar.e.get());
                    } catch (InterruptedException | ExecutionException e) {
                        de.this.a(new be<>(e));
                    }
                    this.a = true;
                    de.this.b();
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public de(Callable<be<T>> callable, boolean z) {
        FutureTask<be<T>> futureTask = new FutureTask<>(callable);
        this.e = futureTask;
        if (!z) {
            g.execute(futureTask);
            a();
        } else {
            try {
                a(callable.call());
            } catch (Throwable th) {
                a(new be<>(th));
            }
        }
    }

    public synchronized de<T> a(yd<Throwable> ydVar) {
        try {
            if (this.f != null && this.f.b != null) {
                ydVar.a(this.f.b);
            }
            this.c.add(ydVar);
            a();
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized de<T> b(yd<T> ydVar) {
        try {
            if (this.f != null && this.f.a != null) {
                ydVar.a(this.f.a);
            }
            this.b.add(ydVar);
            a();
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized de<T> c(yd<Throwable> ydVar) {
        this.c.remove(ydVar);
        b();
        return this;
    }

    public synchronized de<T> d(yd<T> ydVar) {
        this.b.remove(ydVar);
        b();
        return this;
    }

    public final void a(@Nullable be<T> beVar) {
        if (this.f == null) {
            this.f = beVar;
            this.d.post(new ce(this));
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public final synchronized void b() {
        try {
            Thread thread = this.a;
            if (thread == null || !thread.isAlive()) {
                return;
            }
            if (this.b.isEmpty() || this.f != null) {
                this.a.interrupt();
                this.a = null;
                rd.b("Stopping TaskObserver thread");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a() {
        try {
            Thread thread = this.a;
            if ((thread == null || !thread.isAlive()) && this.f == null) {
                a aVar = new a("LottieTaskObserver");
                this.a = aVar;
                aVar.start();
                rd.b("Starting TaskObserver thread");
            }
        } finally {
        }
    }
}
