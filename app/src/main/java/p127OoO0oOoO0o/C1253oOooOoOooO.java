package p127OoO0oOoO0o;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p118Oo0oOOo0oO.O000oO000o;
import p127OoO0oOoO0o.C1247O0oOoO0oOo;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OoO0oƋOoO0oǯƋ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1253oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public C1247O0oOoO0oOo.oOooOoOooO f3673O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public volatile boolean f3674O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ReferenceQueue f3675oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Map f3676oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean f3677oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Executor f3678oOooooOooo;

    /* renamed from: OoO0oƋOoO0oǯƋ.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends WeakReference {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public OOo0OOo0 f3679oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final O000oO000o f3680oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean f3681oOooooOooo;

        public oOoOoOoO(O000oO000o o000oO000o, C1247O0oOoO0oOo c1247O0oOoO0oOo, ReferenceQueue referenceQueue, boolean z) {
            super(c1247O0oOoO0oOo, referenceQueue);
            this.f3680oOooOoOooO = (O000oO000o) AbstractC6160O0OooO0Ooo.m16100O000oO000o(o000oO000o);
            this.f3679oOoOoOoO = (c1247O0oOoO0oOo.m3024oOOoooOOoo() && z) ? (OOo0OOo0) AbstractC6160O0OooO0Ooo.m16100O000oO000o(c1247O0oOoO0oOo.m3025oOoOoOoO()) : null;
            this.f3681oOooooOooo = c1247O0oOoO0oOo.m3024oOOoooOOoo();
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m3057oOooOoOooO() {
            this.f3679oOoOoOoO = null;
            clear();
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public class ThreadFactoryC0037oOooOoOooO implements ThreadFactory {

        /* renamed from: OoO0oƋOoO0oǯƋ.oOooOęoOooOၑę$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public class RunnableC0038oOooOoOooO implements Runnable {

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final /* synthetic */ Runnable f3683oOOoooOOoo;

            public RunnableC0038oOooOoOooO(Runnable runnable) {
                this.f3683oOOoooOOoo = runnable;
            }

            @Override // java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                this.f3683oOOoooOOoo.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0038oOooOoOooO(runnable), "glide-active-resources");
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public class oOooooOooo implements Runnable {
        public oOooooOooo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1253oOooOoOooO.this.m3056oOooooOooo();
        }
    }

    public C1253oOooOoOooO(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC0037oOooOoOooO()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized C1247O0oOoO0oOo m3051O000oO000o(O000oO000o o000oO000o) {
        oOoOoOoO oooooooo = (oOoOoOoO) this.f3676oOoOoOoO.get(o000oO000o);
        if (oooooooo == null) {
            return null;
        }
        C1247O0oOoO0oOo c1247O0oOoO0oOo = (C1247O0oOoO0oOo) oooooooo.get();
        if (c1247O0oOoO0oOo == null) {
            m3054oOoOoOoO(oooooooo);
        }
        return c1247O0oOoO0oOo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m3052O00ooO00oo(C1247O0oOoO0oOo.oOooOoOooO oooooooooo) {
        synchronized (oooooooooo) {
            synchronized (this) {
                this.f3673O000oO000o = oooooooooo;
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized void m3053oOOoooOOoo(O000oO000o o000oO000o) {
        oOoOoOoO oooooooo = (oOoOoOoO) this.f3676oOoOoOoO.remove(o000oO000o);
        if (oooooooo != null) {
            oooooooo.m3057oOooOoOooO();
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m3054oOoOoOoO(oOoOoOoO oooooooo) {
        OOo0OOo0 oOo0OOo0;
        synchronized (this) {
            this.f3676oOoOoOoO.remove(oooooooo.f3680oOooOoOooO);
            if (oooooooo.f3681oOooooOooo && (oOo0OOo0 = oooooooo.f3679oOoOoOoO) != null) {
                this.f3673O000oO000o.mo2994oOooooOooo(oooooooo.f3680oOooOoOooO, new C1247O0oOoO0oOo(oOo0OOo0, true, false, oooooooo.f3680oOooOoOooO, this.f3673O000oO000o));
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void m3055oOooOoOooO(O000oO000o o000oO000o, C1247O0oOoO0oOo c1247O0oOoO0oOo) {
        oOoOoOoO oooooooo = (oOoOoOoO) this.f3676oOoOoOoO.put(o000oO000o, new oOoOoOoO(o000oO000o, c1247O0oOoO0oOo, this.f3675oOOoooOOoo, this.f3677oOooOoOooO));
        if (oooooooo != null) {
            oooooooo.m3057oOooOoOooO();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m3056oOooooOooo() {
        while (!this.f3674O00ooO00oo) {
            try {
                m3054oOoOoOoO((oOoOoOoO) this.f3675oOOoooOOoo.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public C1253oOooOoOooO(boolean z, Executor executor) {
        this.f3676oOoOoOoO = new HashMap();
        this.f3675oOOoooOOoo = new ReferenceQueue();
        this.f3677oOooOoOooO = z;
        this.f3678oOooooOooo = executor;
        executor.execute(new oOooooOooo());
    }
}
