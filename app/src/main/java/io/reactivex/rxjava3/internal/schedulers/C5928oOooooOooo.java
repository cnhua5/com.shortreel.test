package io.reactivex.rxjava3.internal.schedulers;

import androidx.camera.view.AbstractC1783O0oooO0ooo;
import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.C1086oOooooOooo;
import p091OOoOOOoO.oOOoooOOoo;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C5928oOooooOooo extends AbstractC5888OOoOOOoO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final C0671oOooooOooo f15643O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final O0Oo0O0Oo0 f15644O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final int f15645O0OOoO0OOo = m13921oOooOoOooO(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx3.computation-threads", 0).intValue());

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final oOoOoOoO f15646O0Oo0O0Oo0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AtomicReference f15647O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ThreadFactory f15648oOOoooOOoo;

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.oOoooĚoOoooюĚ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends O0OOoO0OOo {
        public oOoOoOoO(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
    public static final class C0671oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public long f15654oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f15655oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final oOoOoOoO[] f15656oOooooOooo;

        public C0671oOooooOooo(int i, ThreadFactory threadFactory) {
            this.f15655oOooOoOooO = i;
            this.f15656oOooooOooo = new oOoOoOoO[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f15656oOooooOooo[i2] = new oOoOoOoO(threadFactory);
            }
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOoOoOoO m13922oOooOoOooO() {
            int i = this.f15655oOooOoOooO;
            if (i == 0) {
                return C5928oOooooOooo.f15646O0Oo0O0Oo0;
            }
            oOoOoOoO[] ooooooooArr = this.f15656oOooooOooo;
            long j = this.f15654oOoOoOoO;
            this.f15654oOoOoOoO = 1 + j;
            return ooooooooArr[(int) (j % i)];
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m13923oOooooOooo() {
            for (oOoOoOoO oooooooo : this.f15656oOooooOooo) {
                oooooooo.dispose();
            }
        }
    }

    static {
        oOoOoOoO oooooooo = new oOoOoOoO(new O0Oo0O0Oo0("RxComputationShutdown"));
        f15646O0Oo0O0Oo0 = oooooooo;
        oooooooo.dispose();
        O0Oo0O0Oo0 o0Oo0O0Oo0 = new O0Oo0O0Oo0("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f15644O0O0oO0O0o = o0Oo0O0Oo0;
        C0671oOooooOooo c0671oOooooOooo = new C0671oOooooOooo(0, o0Oo0O0Oo0);
        f15643O00ooO00oo = c0671oOooooOooo;
        c0671oOooooOooo.m13923oOooooOooo();
    }

    public C5928oOooooOooo() {
        this(f15644O0O0oO0O0o);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m13921oOooOoOooO(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public AbstractC5888OOoOOOoO.oOoOoOoO createWorker() {
        return new oOooOoOooO(((C0671oOooooOooo) this.f15647O000oO000o.get()).m13922oOooOoOooO());
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public p070OOOOoOOOOo.oOoOoOoO scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        return ((C0671oOooooOooo) this.f15647O000oO000o.get()).m13922oOooOoOooO().m13903oOooooOooo(runnable, j, timeUnit);
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public p070OOOOoOOOOo.oOoOoOoO schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return ((C0671oOooooOooo) this.f15647O000oO000o.get()).m13922oOooOoOooO().m13901oOoOoOoO(runnable, j, j2, timeUnit);
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public void start() {
        C0671oOooooOooo c0671oOooooOooo = new C0671oOooooOooo(f15645O0OOoO0OOo, this.f15648oOOoooOOoo);
        if (AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.f15647O000oO000o, f15643O00ooO00oo, c0671oOooooOooo)) {
            return;
        }
        c0671oOooooOooo.m13923oOooooOooo();
    }

    public C5928oOooooOooo(ThreadFactory threadFactory) {
        this.f15648oOOoooOOoo = threadFactory;
        this.f15647O000oO000o = new AtomicReference(f15643O00ooO00oo);
        start();
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AbstractC5888OOoOOOoO.oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final C1086oOooooOooo f15649O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final oOOoooOOoo f15650O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final oOoOoOoO f15651O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public volatile boolean f15652O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final oOOoooOOoo f15653oOOoooOOoo;

        public oOooOoOooO(oOoOoOoO oooooooo) {
            this.f15651O0O0oO0O0o = oooooooo;
            oOOoooOOoo oooooooooo = new oOOoooOOoo();
            this.f15653oOOoooOOoo = oooooooooo;
            C1086oOooooOooo c1086oOooooOooo = new C1086oOooooOooo();
            this.f15649O000oO000o = c1086oOooooOooo;
            oOOoooOOoo oooooooooo2 = new oOOoooOOoo();
            this.f15650O00ooO00oo = oooooooooo2;
            oooooooooo2.mo1518oOoOoOoO(oooooooooo);
            oooooooooo2.mo1518oOoOoOoO(c1086oOooooOooo);
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            if (this.f15652O0OOoO0OOo) {
                return;
            }
            this.f15652O0OOoO0OOo = true;
            this.f15650O00ooO00oo.dispose();
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.f15652O0OOoO0OOo;
        }

        @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
        public p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable) {
            return this.f15652O0OOoO0OOo ? p091OOoOOOoO.oOoOoOoO.INSTANCE : this.f15651O0O0oO0O0o.m13902oOooOoOooO(runnable, 0L, TimeUnit.MILLISECONDS, this.f15653oOOoooOOoo);
        }

        @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
        public p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f15652O0OOoO0OOo) {
                return p091OOoOOOoO.oOoOoOoO.INSTANCE;
            }
            return this.f15651O0O0oO0O0o.m13902oOooOoOooO(runnable, j, timeUnit, this.f15649O000oO000o);
        }
    }
}
