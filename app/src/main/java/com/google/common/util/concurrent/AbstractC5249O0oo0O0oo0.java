package com.google.common.util.concurrent;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.base.O0Oo0O0Oo0;
import com.google.common.collect.Oo00oOo00o;
import com.google.common.util.concurrent.OOOoOOOo;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import p145OoOOoO.AbstractC1336oOooooOooo;

/* renamed from: com.google.common.util.concurrent.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5249O0oo0O0oo0 extends AbstractC5251O0oooO0ooo {

    /* renamed from: com.google.common.util.concurrent.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final InterfaceC5247O0oOOO0oOO f12607O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Future f12608oOOoooOOoo;

        public oOooOoOooO(Future future, InterfaceC5247O0oOOO0oOO interfaceC5247O0oOOO0oOO) {
            this.f12608oOOoooOOoo = future;
            this.f12607O000oO000o = interfaceC5247O0oOOO0oOO;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thM3529oOooOoOooO;
            Object obj = this.f12608oOOoooOOoo;
            if ((obj instanceof p145OoOOoO.oOooOoOooO) && (thM3529oOooOoOooO = AbstractC1336oOooooOooo.m3529oOooOoOooO((p145OoOOoO.oOooOoOooO) obj)) != null) {
                this.f12607O000oO000o.onFailure(thM3529oOooOoOooO);
                return;
            }
            try {
                this.f12607O000oO000o.onSuccess(AbstractC5249O0oo0O0oo0.m11241oOooooOooo(this.f12608oOOoooOOoo));
            } catch (ExecutionException e) {
                this.f12607O000oO000o.onFailure(e.getCause());
            } catch (Throwable th) {
                this.f12607O000oO000o.onFailure(th);
            }
        }

        public String toString() {
            return O0Oo0O0Oo0.m10668oOooooOooo(this).m10670oOoOoOoO(this.f12607O000oO000o).toString();
        }
    }

    /* renamed from: com.google.common.util.concurrent.O0oo0ŴO0oo0ဉŴ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5250oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final boolean f12609oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Oo00oOo00o f12610oOooooOooo;

        /* renamed from: com.google.common.util.concurrent.O0oo0ŴO0oo0ဉŴ$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements Callable {

            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
            public final /* synthetic */ C5250oOooooOooo f12611O000oO000o;

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final /* synthetic */ Runnable f12612oOOoooOOoo;

            public oOooOoOooO(C5250oOooooOooo c5250oOooooOooo, Runnable runnable) {
                this.f12612oOOoooOOoo = runnable;
                this.f12611O000oO000o = c5250oOooooOooo;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Void call() {
                this.f12612oOOoooOOoo.run();
                return null;
            }
        }

        public /* synthetic */ C5250oOooooOooo(boolean z, Oo00oOo00o oo00oOo00o, AbstractFutureC5248O0oOoO0oOo abstractFutureC5248O0oOoO0oOo) {
            this(z, oo00oOo00o);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Oo00oOo00o m11242oOooOoOooO(Callable callable, Executor executor) {
            return new C5242O0OooO0Ooo(this.f12610oOooooOooo, this.f12609oOooOoOooO, executor, callable);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Oo00oOo00o m11243oOooooOooo(Runnable runnable, Executor executor) {
            return m11242oOooOoOooO(new oOooOoOooO(this, runnable), executor);
        }

        public C5250oOooooOooo(boolean z, Oo00oOo00o oo00oOo00o) {
            this.f12609oOooOoOooO = z;
            this.f12610oOooooOooo = oo00oOo00o;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static C5250oOooooOooo m11237O000oO000o(Iterable iterable) {
        return new C5250oOooooOooo(false, Oo00oOo00o.m10878O0o0oO0o0o(iterable), null);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Oo00oOo00o m11238oOOoooOOoo() {
        return OOOoOOOo.f12613O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Oo00oOo00o m11239oOoOoOoO(Throwable th) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(th);
        return new OOOoOOOo.oOooOoOooO(th);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m11240oOooOoOooO(Oo00oOo00o oo00oOo00o, InterfaceC5247O0oOOO0oOO interfaceC5247O0oOOO0oOO, Executor executor) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5247O0oOOO0oOO);
        oo00oOo00o.addListener(new oOooOoOooO(oo00oOo00o, interfaceC5247O0oOOO0oOO), executor);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Object m11241oOooooOooo(Future future) {
        AbstractC5159O0oOOO0oOO.m10698O0oo0O0oo0(future.isDone(), "Future was expected to be done: %s", future);
        return AbstractC5259OoOoOoOo.m11271oOooOoOooO(future);
    }
}
