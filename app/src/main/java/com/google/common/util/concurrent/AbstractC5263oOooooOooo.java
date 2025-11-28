package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractC5261oOooOoOooO;
import com.google.common.util.concurrent.AbstractC5263oOooooOooo;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p145OoOOoO.oOooOoOooO;
import sun.misc.Unsafe;

/* renamed from: com.google.common.util.concurrent.oOoooĚoOoooюĚ */
/* loaded from: classes5.dex */
public abstract class AbstractC5263oOooooOooo extends oOooOoOooO implements Oo00oOo00o {

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final Object f12638O0O0oO0O0o = new Object();

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final C5253OOoOOOoO f12639O0OOoO0OOo = new C5253OOoOOOoO(AbstractC5261oOooOoOooO.class);

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final boolean f12640O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public static final AbstractC0296oOooooOooo f12641O0OooO0Ooo;

    /* renamed from: O000oŠO000o͗Š */
    public volatile AbstractC5261oOooOoOooO.oOOoooOOoo f12642O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public volatile O00ooO00oo f12643O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public volatile Object f12644oOOoooOOoo;

    /* renamed from: com.google.common.util.concurrent.oOoooĚoOoooюĚ$O000oŠO000o͗Š */
    public static final class O000oO000o extends AbstractC0296oOooooOooo {

        /* renamed from: O000oŠO000o͗Š */
        public static final long f12645O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public static final long f12646O00ooO00oo;

        /* renamed from: oOOooşoOOooವş */
        public static final long f12647oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public static final long f12648oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public static final Unsafe f12649oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public static final long f12650oOooooOooo;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.common.util.concurrent.oOoOŞoOoO๓Ş
                        @Override // java.security.PrivilegedExceptionAction
                        public final Object run() {
                            return AbstractC5263oOooooOooo.O000oO000o.m11306O0Oo0O0Oo0();
                        }
                    });
                }
                try {
                    f12648oOoOoOoO = unsafe.objectFieldOffset(AbstractC5263oOooooOooo.class.getDeclaredField("O00ooťO00ooӂť"));
                    f12650oOooooOooo = unsafe.objectFieldOffset(AbstractC5263oOooooOooo.class.getDeclaredField("O000oŠO000o͗Š"));
                    f12647oOOoooOOoo = unsafe.objectFieldOffset(AbstractC5263oOooooOooo.class.getDeclaredField("oOOooşoOOooವş"));
                    f12645O000oO000o = unsafe.objectFieldOffset(O00ooO00oo.class.getDeclaredField("oOooOęoOooOၑę"));
                    f12646O00ooO00oo = unsafe.objectFieldOffset(O00ooO00oo.class.getDeclaredField("oOoooĚoOoooюĚ"));
                    f12649oOooOoOooO = unsafe;
                } catch (NoSuchFieldException e) {
                    throw new RuntimeException(e);
                }
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        }

        public O000oO000o() {
            super();
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public static /* synthetic */ Unsafe m11306O0Oo0O0Oo0() throws IllegalAccessException, SecurityException, IllegalArgumentException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: O000oŠO000o͗Š */
        public O00ooO00oo mo11307O000oO000o(AbstractC5263oOooooOooo abstractC5263oOooooOooo, O00ooO00oo o00ooO00oo) {
            O00ooO00oo o00ooO00oo2;
            do {
                o00ooO00oo2 = abstractC5263oOooooOooo.f12643O00ooO00oo;
                if (o00ooO00oo == o00ooO00oo2) {
                    break;
                }
            } while (!mo11311oOoOoOoO(abstractC5263oOooooOooo, o00ooO00oo2, o00ooO00oo));
            return o00ooO00oo2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: O00ooťO00ooӂť */
        public void mo11308O00ooO00oo(O00ooO00oo o00ooO00oo, O00ooO00oo o00ooO00oo2) {
            f12649oOooOoOooO.putObject(o00ooO00oo, f12646O00ooO00oo, o00ooO00oo2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void mo11309O0O0oO0O0o(O00ooO00oo o00ooO00oo, Thread thread) {
            f12649oOooOoOooO.putObject(o00ooO00oo, f12645O000oO000o, thread);
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOOooşoOOooವş */
        public AbstractC5261oOooOoOooO.oOOoooOOoo mo11310oOOoooOOoo(AbstractC5263oOooooOooo abstractC5263oOooooOooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo) {
            AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo2;
            do {
                oooooooooo2 = abstractC5263oOooooOooo.f12642O000oO000o;
                if (oooooooooo == oooooooooo2) {
                    break;
                }
            } while (!mo11312oOooOoOooO(abstractC5263oOooooOooo, oooooooooo2, oooooooooo));
            return oooooooooo2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean mo11311oOoOoOoO(AbstractC5263oOooooOooo abstractC5263oOooooOooo, O00ooO00oo o00ooO00oo, O00ooO00oo o00ooO00oo2) {
            return com.google.android.gms.internal.ads.oOoOoOoO.m10405oOooOoOooO(f12649oOooOoOooO, abstractC5263oOooooOooo, f12648oOoOoOoO, o00ooO00oo, o00ooO00oo2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo11312oOooOoOooO(AbstractC5263oOooooOooo abstractC5263oOooooOooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo2) {
            return com.google.android.gms.internal.ads.oOoOoOoO.m10405oOooOoOooO(f12649oOooOoOooO, abstractC5263oOooooOooo, f12650oOooooOooo, oooooooooo, oooooooooo2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public boolean mo11313oOooooOooo(AbstractC5263oOooooOooo abstractC5263oOooooOooo, Object obj, Object obj2) {
            return com.google.android.gms.internal.ads.oOoOoOoO.m10405oOooOoOooO(f12649oOooOoOooO, abstractC5263oOooooOooo, f12647oOOoooOOoo, obj, obj2);
        }

        public /* synthetic */ O000oO000o(C5264oOooOoOooO c5264oOooOoOooO) {
            this();
        }
    }

    /* renamed from: com.google.common.util.concurrent.oOoooĚoOoooюĚ$O00ooťO00ooӂť */
    public static final class O00ooO00oo {

        /* renamed from: oOoOŞoOoO๓Ş */
        public static final O00ooO00oo f12651oOoOoOoO = new O00ooO00oo(false);

        /* renamed from: oOooOęoOooOၑę */
        public volatile Thread f12652oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public volatile O00ooO00oo f12653oOooooOooo;

        public O00ooO00oo(boolean z) {
        }

        /* renamed from: oOooOęoOooOၑę */
        public void m11314oOooOoOooO(O00ooO00oo o00ooO00oo) {
            AbstractC5263oOooooOooo.m11291O0o0oO0o0o(this, o00ooO00oo);
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public void m11315oOooooOooo() {
            Thread thread = this.f12652oOooOoOooO;
            if (thread != null) {
                this.f12652oOooOoOooO = null;
                LockSupport.unpark(thread);
            }
        }

        public O00ooO00oo() {
            AbstractC5263oOooooOooo.m11292O0oO0O0oO0(this, Thread.currentThread());
        }
    }

    /* renamed from: com.google.common.util.concurrent.oOoooĚoOoooюĚ$oOOooşoOOooವş */
    public static final class oOOoooOOoo extends AbstractC0296oOooooOooo {
        public oOOoooOOoo() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: O000oŠO000o͗Š */
        public O00ooO00oo mo11307O000oO000o(AbstractC5263oOooooOooo abstractC5263oOooooOooo, O00ooO00oo o00ooO00oo) {
            O00ooO00oo o00ooO00oo2;
            synchronized (abstractC5263oOooooOooo) {
                try {
                    o00ooO00oo2 = abstractC5263oOooooOooo.f12643O00ooO00oo;
                    if (o00ooO00oo2 != o00ooO00oo) {
                        abstractC5263oOooooOooo.f12643O00ooO00oo = o00ooO00oo;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return o00ooO00oo2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: O00ooťO00ooӂť */
        public void mo11308O00ooO00oo(O00ooO00oo o00ooO00oo, O00ooO00oo o00ooO00oo2) {
            o00ooO00oo.f12653oOooooOooo = o00ooO00oo2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void mo11309O0O0oO0O0o(O00ooO00oo o00ooO00oo, Thread thread) {
            o00ooO00oo.f12652oOooOoOooO = thread;
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOOooşoOOooವş */
        public AbstractC5261oOooOoOooO.oOOoooOOoo mo11310oOOoooOOoo(AbstractC5263oOooooOooo abstractC5263oOooooOooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo) {
            AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo2;
            synchronized (abstractC5263oOooooOooo) {
                try {
                    oooooooooo2 = abstractC5263oOooooOooo.f12642O000oO000o;
                    if (oooooooooo2 != oooooooooo) {
                        abstractC5263oOooooOooo.f12642O000oO000o = oooooooooo;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return oooooooooo2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean mo11311oOoOoOoO(AbstractC5263oOooooOooo abstractC5263oOooooOooo, O00ooO00oo o00ooO00oo, O00ooO00oo o00ooO00oo2) {
            synchronized (abstractC5263oOooooOooo) {
                try {
                    if (abstractC5263oOooooOooo.f12643O00ooO00oo != o00ooO00oo) {
                        return false;
                    }
                    abstractC5263oOooooOooo.f12643O00ooO00oo = o00ooO00oo2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo11312oOooOoOooO(AbstractC5263oOooooOooo abstractC5263oOooooOooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo2) {
            synchronized (abstractC5263oOooooOooo) {
                try {
                    if (abstractC5263oOooooOooo.f12642O000oO000o != oooooooooo) {
                        return false;
                    }
                    abstractC5263oOooooOooo.f12642O000oO000o = oooooooooo2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public boolean mo11313oOooooOooo(AbstractC5263oOooooOooo abstractC5263oOooooOooo, Object obj, Object obj2) {
            synchronized (abstractC5263oOooooOooo) {
                try {
                    if (abstractC5263oOooooOooo.f12644oOOoooOOoo != obj) {
                        return false;
                    }
                    abstractC5263oOooooOooo.f12644oOOoooOOoo = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ oOOoooOOoo(C5264oOooOoOooO c5264oOooOoOooO) {
            this();
        }
    }

    /* renamed from: com.google.common.util.concurrent.oOoooĚoOoooюĚ$oOoOŞoOoO๓Ş */
    public static final class oOoOoOoO extends AbstractC0296oOooooOooo {

        /* renamed from: oOooOęoOooOၑę */
        public static final AtomicReferenceFieldUpdater f12657oOooOoOooO = AtomicReferenceFieldUpdater.newUpdater(O00ooO00oo.class, Thread.class, "oOooOęoOooOၑę");

        /* renamed from: oOoooĚoOoooюĚ */
        public static final AtomicReferenceFieldUpdater f12658oOooooOooo = AtomicReferenceFieldUpdater.newUpdater(O00ooO00oo.class, O00ooO00oo.class, "oOoooĚoOoooюĚ");

        /* renamed from: oOoOŞoOoO๓Ş */
        public static final AtomicReferenceFieldUpdater f12656oOoOoOoO = AtomicReferenceFieldUpdater.newUpdater(AbstractC5263oOooooOooo.class, O00ooO00oo.class, "O00ooťO00ooӂť");

        /* renamed from: oOOooşoOOooವş */
        public static final AtomicReferenceFieldUpdater f12655oOOoooOOoo = AtomicReferenceFieldUpdater.newUpdater(AbstractC5263oOooooOooo.class, AbstractC5261oOooOoOooO.oOOoooOOoo.class, "O000oŠO000o͗Š");

        /* renamed from: O000oŠO000o͗Š */
        public static final AtomicReferenceFieldUpdater f12654O000oO000o = AtomicReferenceFieldUpdater.newUpdater(AbstractC5263oOooooOooo.class, Object.class, "oOOooşoOOooವş");

        public oOoOoOoO() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: O000oŠO000o͗Š */
        public O00ooO00oo mo11307O000oO000o(AbstractC5263oOooooOooo abstractC5263oOooooOooo, O00ooO00oo o00ooO00oo) {
            return (O00ooO00oo) f12656oOoOoOoO.getAndSet(abstractC5263oOooooOooo, o00ooO00oo);
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: O00ooťO00ooӂť */
        public void mo11308O00ooO00oo(O00ooO00oo o00ooO00oo, O00ooO00oo o00ooO00oo2) {
            f12658oOooooOooo.lazySet(o00ooO00oo, o00ooO00oo2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void mo11309O0O0oO0O0o(O00ooO00oo o00ooO00oo, Thread thread) {
            f12657oOooOoOooO.lazySet(o00ooO00oo, thread);
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOOooşoOOooವş */
        public AbstractC5261oOooOoOooO.oOOoooOOoo mo11310oOOoooOOoo(AbstractC5263oOooooOooo abstractC5263oOooooOooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo) {
            return (AbstractC5261oOooOoOooO.oOOoooOOoo) f12655oOOoooOOoo.getAndSet(abstractC5263oOooooOooo, oooooooooo);
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean mo11311oOoOoOoO(AbstractC5263oOooooOooo abstractC5263oOooooOooo, O00ooO00oo o00ooO00oo, O00ooO00oo o00ooO00oo2) {
            return androidx.concurrent.futures.oOooOoOooO.m4791oOooOoOooO(f12656oOoOoOoO, abstractC5263oOooooOooo, o00ooO00oo, o00ooO00oo2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo11312oOooOoOooO(AbstractC5263oOooooOooo abstractC5263oOooooOooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo2) {
            return androidx.concurrent.futures.oOooOoOooO.m4791oOooOoOooO(f12655oOOoooOOoo, abstractC5263oOooooOooo, oooooooooo, oooooooooo2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5263oOooooOooo.AbstractC0296oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public boolean mo11313oOooooOooo(AbstractC5263oOooooOooo abstractC5263oOooooOooo, Object obj, Object obj2) {
            return androidx.concurrent.futures.oOooOoOooO.m4791oOooOoOooO(f12654O000oO000o, abstractC5263oOooooOooo, obj, obj2);
        }

        public /* synthetic */ oOoOoOoO(C5264oOooOoOooO c5264oOooOoOooO) {
            this();
        }
    }

    /* renamed from: com.google.common.util.concurrent.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ */
    public static abstract class AbstractC0296oOooooOooo {
        public AbstractC0296oOooooOooo() {
        }

        /* renamed from: O000oŠO000o͗Š */
        public abstract O00ooO00oo mo11307O000oO000o(AbstractC5263oOooooOooo abstractC5263oOooooOooo, O00ooO00oo o00ooO00oo);

        /* renamed from: O00ooťO00ooӂť */
        public abstract void mo11308O00ooO00oo(O00ooO00oo o00ooO00oo, O00ooO00oo o00ooO00oo2);

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public abstract void mo11309O0O0oO0O0o(O00ooO00oo o00ooO00oo, Thread thread);

        /* renamed from: oOOooşoOOooವş */
        public abstract AbstractC5261oOooOoOooO.oOOoooOOoo mo11310oOOoooOOoo(AbstractC5263oOooooOooo abstractC5263oOooooOooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo);

        /* renamed from: oOoOŞoOoO๓Ş */
        public abstract boolean mo11311oOoOoOoO(AbstractC5263oOooooOooo abstractC5263oOooooOooo, O00ooO00oo o00ooO00oo, O00ooO00oo o00ooO00oo2);

        /* renamed from: oOooOęoOooOၑę */
        public abstract boolean mo11312oOooOoOooO(AbstractC5263oOooooOooo abstractC5263oOooooOooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo2);

        /* renamed from: oOoooĚoOoooюĚ */
        public abstract boolean mo11313oOooooOooo(AbstractC5263oOooooOooo abstractC5263oOooooOooo, Object obj, Object obj2);

        public /* synthetic */ AbstractC0296oOooooOooo(C5264oOooOoOooO c5264oOooOoOooO) {
            this();
        }
    }

    static {
        boolean z;
        AbstractC0296oOooooOooo oooooooooo;
        Throwable th;
        AbstractC0296oOooooOooo o000oO000o;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f12640O0Oo0O0Oo0 = z;
        Throwable th2 = null;
        if (m11290O0o0OO0o0O()) {
            try {
                o000oO000o = new O000oO000o();
            } catch (Error | Exception e) {
                try {
                    oooooooooo = new oOoOoOoO();
                } catch (Error | Exception e2) {
                    th2 = e2;
                    oooooooooo = new oOOoooOOoo();
                }
                AbstractC0296oOooooOooo abstractC0296oOooooOooo = oooooooooo;
                th = e;
                o000oO000o = abstractC0296oOooooOooo;
            }
        } else {
            try {
                o000oO000o = new oOoOoOoO();
            } catch (NoClassDefFoundError unused2) {
                o000oO000o = new oOOoooOOoo();
            }
        }
        th = null;
        f12641O0OooO0Ooo = o000oO000o;
        if (th2 != null) {
            C5253OOoOOOoO c5253OOoOOOoO = f12639O0OOoO0OOo;
            Logger loggerM11249oOooOoOooO = c5253OOoOOOoO.m11249oOooOoOooO();
            Level level = Level.SEVERE;
            loggerM11249oOooOoOooO.log(level, "UnsafeAtomicHelper is broken!", th);
            c5253OOoOOOoO.m11249oOooOoOooO().log(level, "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static boolean m11289O0O0oO0O0o(AbstractC5263oOooooOooo abstractC5263oOooooOooo, Object obj, Object obj2) {
        return f12641O0OooO0Ooo.mo11313oOooooOooo(abstractC5263oOooooOooo, obj, obj2);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static boolean m11290O0o0OO0o0O() {
        String property = System.getProperty("java.runtime.name", "");
        return property == null || property.contains("Android");
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static void m11291O0o0oO0o0o(O00ooO00oo o00ooO00oo, O00ooO00oo o00ooO00oo2) {
        f12641O0OooO0Ooo.mo11308O00ooO00oo(o00ooO00oo, o00ooO00oo2);
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static void m11292O0oO0O0oO0(O00ooO00oo o00ooO00oo, Thread thread) {
        f12641O0OooO0Ooo.mo11309O0O0oO0O0o(o00ooO00oo, thread);
    }

    /* renamed from: O000oŠO000o͗Š */
    public final Object m11295O000oO000o(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f12644oOOoooOOoo;
        if ((obj != null) && AbstractC5261oOooOoOooO.m11282OoOoOOoOoO(obj)) {
            return AbstractC5261oOooOoOooO.m11279OoO0oOoO0o(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            O00ooO00oo o00ooO00oo = this.f12643O00ooO00oo;
            if (o00ooO00oo != O00ooO00oo.f12651oOoOoOoO) {
                O00ooO00oo o00ooO00oo2 = new O00ooO00oo();
                do {
                    o00ooO00oo2.m11314oOooOoOooO(o00ooO00oo);
                    if (m11297O0OOoO0OOo(o00ooO00oo, o00ooO00oo2)) {
                        do {
                            AbstractC5258OoO0OoO0.m11268oOooOoOooO(this, nanos);
                            if (Thread.interrupted()) {
                                m11302O0oOoO0oOo(o00ooO00oo2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f12644oOOoooOOoo;
                            if ((obj2 != null) && AbstractC5261oOooOoOooO.m11282OoOoOOoOoO(obj2)) {
                                return AbstractC5261oOooOoOooO.m11279OoO0oOoO0o(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m11302O0oOoO0oOo(o00ooO00oo2);
                    } else {
                        o00ooO00oo = this.f12643O00ooO00oo;
                    }
                } while (o00ooO00oo != O00ooO00oo.f12651oOoOoOoO);
            }
            Object obj3 = this.f12644oOOoooOOoo;
            Objects.requireNonNull(obj3);
            return AbstractC5261oOooOoOooO.m11279OoO0oOoO0o(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f12644oOOoooOOoo;
            if ((obj4 != null) && AbstractC5261oOooOoOooO.m11282OoOoOOoOoO(obj4)) {
                return AbstractC5261oOooOoOooO.m11279OoO0oOoO0o(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    /* renamed from: O00ooťO00ooӂť */
    public final boolean m11296O00ooO00oo(AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo, AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo2) {
        return f12641O0OooO0Ooo.mo11312oOooOoOooO(this, oooooooooo, oooooooooo2);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final boolean m11297O0OOoO0OOo(O00ooO00oo o00ooO00oo, O00ooO00oo o00ooO00oo2) {
        return f12641O0OooO0Ooo.mo11311oOoOoOoO(this, o00ooO00oo, o00ooO00oo2);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final AbstractC5261oOooOoOooO.oOOoooOOoo m11298O0Oo0O0Oo0(AbstractC5261oOooOoOooO.oOOoooOOoo oooooooooo) {
        return f12641O0OooO0Ooo.mo11310oOOoooOOoo(this, oooooooooo);
    }

    /* renamed from: O0OooūO0Oooېū */
    public final O00ooO00oo m11299O0OooO0Ooo(O00ooO00oo o00ooO00oo) {
        return f12641O0OooO0Ooo.mo11307O000oO000o(this, o00ooO00oo);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final AbstractC5261oOooOoOooO.oOOoooOOoo m11300O0o00O0o00() {
        return this.f12642O000oO000o;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final void m11301O0oOOO0oOO() {
        for (O00ooO00oo o00ooO00ooM11299O0OooO0Ooo = m11299O0OooO0Ooo(O00ooO00oo.f12651oOoOoOoO); o00ooO00ooM11299O0OooO0Ooo != null; o00ooO00ooM11299O0OooO0Ooo = o00ooO00ooM11299O0OooO0Ooo.f12653oOooooOooo) {
            o00ooO00ooM11299O0OooO0Ooo.m11315oOooooOooo();
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public final void m11302O0oOoO0oOo(O00ooO00oo o00ooO00oo) {
        o00ooO00oo.f12652oOooOoOooO = null;
        while (true) {
            O00ooO00oo o00ooO00oo2 = this.f12643O00ooO00oo;
            if (o00ooO00oo2 == O00ooO00oo.f12651oOoOoOoO) {
                return;
            }
            O00ooO00oo o00ooO00oo3 = null;
            while (o00ooO00oo2 != null) {
                O00ooO00oo o00ooO00oo4 = o00ooO00oo2.f12653oOooooOooo;
                if (o00ooO00oo2.f12652oOooOoOooO != null) {
                    o00ooO00oo3 = o00ooO00oo2;
                } else if (o00ooO00oo3 != null) {
                    o00ooO00oo3.f12653oOooooOooo = o00ooO00oo4;
                    if (o00ooO00oo3.f12652oOooOoOooO == null) {
                        break;
                    }
                } else if (!m11297O0OOoO0OOo(o00ooO00oo2, o00ooO00oo4)) {
                    break;
                }
                o00ooO00oo2 = o00ooO00oo4;
            }
            return;
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final Object m11303O0oo0O0oo0() {
        return this.f12644oOOoooOOoo;
    }

    /* renamed from: oOOooşoOOooವş */
    public final Object m11304oOOoooOOoo() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f12644oOOoooOOoo;
        if ((obj2 != null) && AbstractC5261oOooOoOooO.m11282OoOoOOoOoO(obj2)) {
            return AbstractC5261oOooOoOooO.m11279OoO0oOoO0o(obj2);
        }
        O00ooO00oo o00ooO00oo = this.f12643O00ooO00oo;
        if (o00ooO00oo != O00ooO00oo.f12651oOoOoOoO) {
            O00ooO00oo o00ooO00oo2 = new O00ooO00oo();
            do {
                o00ooO00oo2.m11314oOooOoOooO(o00ooO00oo);
                if (m11297O0OOoO0OOo(o00ooO00oo, o00ooO00oo2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m11302O0oOoO0oOo(o00ooO00oo2);
                            throw new InterruptedException();
                        }
                        obj = this.f12644oOOoooOOoo;
                    } while (!((obj != null) & AbstractC5261oOooOoOooO.m11282OoOoOOoOoO(obj)));
                    return AbstractC5261oOooOoOooO.m11279OoO0oOoO0o(obj);
                }
                o00ooO00oo = this.f12643O00ooO00oo;
            } while (o00ooO00oo != O00ooO00oo.f12651oOoOoOoO);
        }
        Object obj3 = this.f12644oOOoooOOoo;
        Objects.requireNonNull(obj3);
        return AbstractC5261oOooOoOooO.m11279OoO0oOoO0o(obj3);
    }
}
