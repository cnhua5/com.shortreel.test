package p081OOo0OOo0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: OOo0ŻOOo0૭Ż.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public class O00ooO00oo implements ThreadFactory {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final AtomicInteger f2156O0O0oO0O0o = new AtomicInteger(1);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AtomicInteger f2157O000oO000o = new AtomicInteger(1);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f2158O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ThreadGroup f2159oOOoooOOoo;

    public O00ooO00oo() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f2159oOOoooOOoo = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.f2158O00ooO00oo = "lottie-" + f2156O0O0oO0O0o.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f2159oOOoooOOoo, runnable, this.f2158O00ooO00oo + this.f2157O000oO000o.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
