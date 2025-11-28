package p149Ooo0Ooo0;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: Ooo0ɬOoo0ଏɬ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class ThreadFactoryC1384oOooooOooo implements ThreadFactory {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final ThreadFactory f4412O0OOoO0OOo = Executors.defaultThreadFactory();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f4413O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f4414O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final StrictMode.ThreadPolicy f4415O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AtomicLong f4416oOOoooOOoo = new AtomicLong();

    public ThreadFactoryC1384oOooooOooo(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        this.f4413O000oO000o = str;
        this.f4414O00ooO00oo = i;
        this.f4415O0O0oO0O0o = threadPolicy;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m3708oOooOoOooO(ThreadFactoryC1384oOooooOooo threadFactoryC1384oOooooOooo, Runnable runnable) throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(threadFactoryC1384oOooooOooo.f4414O00ooO00oo);
        StrictMode.ThreadPolicy threadPolicy = threadFactoryC1384oOooooOooo.f4415O0O0oO0O0o;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = f4412O0OOoO0OOo.newThread(new Runnable() { // from class: Ooo0ɬOoo0ଏɬ.oOooOęoOooOၑę
            @Override // java.lang.Runnable
            public final void run() throws SecurityException, IllegalArgumentException {
                ThreadFactoryC1384oOooooOooo.m3708oOooOoOooO(this.f4411oOOoooOOoo, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f4413O000oO000o, Long.valueOf(this.f4416oOOoooOOoo.getAndIncrement())));
        return threadNewThread;
    }
}
