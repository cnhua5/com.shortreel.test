package com.google.common.util.concurrent;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.base.OOo0OOo0;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p145OoOOoO.AbstractC1336oOooooOooo;
import p145OoOOoO.oOooOoOooO;

/* renamed from: com.google.common.util.concurrent.oOooOęoOooOၑę */
/* loaded from: classes5.dex */
public abstract class AbstractC5261oOooOoOooO extends AbstractC5263oOooooOooo {

    /* renamed from: com.google.common.util.concurrent.oOooOęoOooOၑę$O000oŠO000o͗Š */
    public interface O000oO000o extends Oo00oOo00o {
    }

    /* renamed from: com.google.common.util.concurrent.oOooOęoOooOၑę$O00ooťO00ooӂť */
    public static abstract class O00ooO00oo extends AbstractC5261oOooOoOooO implements O000oO000o {
        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, com.google.common.util.concurrent.Oo00oOo00o
        public void addListener(Runnable runnable, Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            return super.cancel(z);
        }

        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, java.util.concurrent.Future
        public Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, java.util.concurrent.Future
        public boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, java.util.concurrent.Future
        public boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO, java.util.concurrent.Future
        public Object get(long j, TimeUnit timeUnit) {
            return super.get(j, timeUnit);
        }
    }

    /* renamed from: com.google.common.util.concurrent.oOooOęoOooOၑę$oOoOŞoOoO๓Ş */
    public static final class oOoOoOoO {

        /* renamed from: oOoooĚoOoooюĚ */
        public static final oOoOoOoO f12630oOooooOooo = new oOoOoOoO(new C0294oOooOoOooO("Failure occurred while trying to finish a future."));

        /* renamed from: oOooOęoOooOၑę */
        public final Throwable f12631oOooOoOooO;

        /* renamed from: com.google.common.util.concurrent.oOooOęoOooOၑę$oOoOŞoOoO๓Ş$oOooOęoOooOၑę */
        public class C0294oOooOoOooO extends Throwable {
            public C0294oOooOoOooO(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public Throwable fillInStackTrace() {
                return this;
            }
        }

        public oOoOoOoO(Throwable th) {
            this.f12631oOooOoOooO = (Throwable) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(th);
        }
    }

    /* renamed from: com.google.common.util.concurrent.oOooOęoOooOၑę$oOooOęoOooOၑę */
    public static final class C0295oOooOoOooO {

        /* renamed from: oOOooşoOOooವş */
        public static final C0295oOooOoOooO f12632oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public static final C0295oOooOoOooO f12633oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final boolean f12634oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final Throwable f12635oOooooOooo;

        static {
            if (AbstractC5263oOooooOooo.f12640O0Oo0O0Oo0) {
                f12632oOOoooOOoo = null;
                f12633oOoOoOoO = null;
            } else {
                f12632oOOoooOOoo = new C0295oOooOoOooO(false, null);
                f12633oOoOoOoO = new C0295oOooOoOooO(true, null);
            }
        }

        public C0295oOooOoOooO(boolean z, Throwable th) {
            this.f12634oOooOoOooO = z;
            this.f12635oOooooOooo = th;
        }
    }

    /* renamed from: com.google.common.util.concurrent.oOooOęoOooOၑę$oOoooĚoOoooюĚ */
    public static final class RunnableC5262oOooooOooo implements Runnable {

        /* renamed from: O000oŠO000o͗Š */
        public final Oo00oOo00o f12636O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final AbstractC5261oOooOoOooO f12637oOOoooOOoo;

        public RunnableC5262oOooooOooo(AbstractC5261oOooOoOooO abstractC5261oOooOoOooO, Oo00oOo00o oo00oOo00o) {
            this.f12637oOOoooOOoo = abstractC5261oOooOoOooO;
            this.f12636O000oO000o = oo00oOo00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12637oOOoooOOoo.m11303O0oo0O0oo0() != this) {
                return;
            }
            if (AbstractC5263oOooooOooo.m11289O0O0oO0O0o(this.f12637oOOoooOOoo, this, AbstractC5261oOooOoOooO.m11278OoO0OOoO0O(this.f12636O000oO000o))) {
                AbstractC5261oOooOoOooO.m11277Oo0oOOo0oO(this.f12637oOOoooOOoo, false);
            }
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static CancellationException m11276Oo0OoOo0Oo(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public static void m11277Oo0oOOo0oO(AbstractC5261oOooOoOooO abstractC5261oOooOoOooO, boolean z) {
        oOOoooOOoo oooooooooo = null;
        while (true) {
            abstractC5261oOooOoOooO.m11301O0oOOO0oOO();
            if (z) {
                abstractC5261oOooOoOooO.mo11226OoOoOoOo();
                z = false;
            }
            abstractC5261oOooOoOooO.mo11207OOoOOOoO();
            oOOoooOOoo ooooooooooM11287Oo0o0Oo0o0 = abstractC5261oOooOoOooO.m11287Oo0o0Oo0o0(oooooooooo);
            while (ooooooooooM11287Oo0o0Oo0o0 != null) {
                oooooooooo = ooooooooooM11287Oo0o0Oo0o0.f12627oOoOoOoO;
                Runnable runnable = ooooooooooM11287Oo0o0Oo0o0.f12628oOooOoOooO;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof RunnableC5262oOooooOooo) {
                    RunnableC5262oOooooOooo runnableC5262oOooooOooo = (RunnableC5262oOooooOooo) runnable2;
                    abstractC5261oOooOoOooO = runnableC5262oOooooOooo.f12637oOOoooOOoo;
                    if (abstractC5261oOooOoOooO.m11303O0oo0O0oo0() != runnableC5262oOooooOooo || !AbstractC5263oOooooOooo.m11289O0O0oO0O0o(abstractC5261oOooOoOooO, runnableC5262oOooooOooo, m11278OoO0OOoO0O(runnableC5262oOooooOooo.f12636O000oO000o))) {
                    }
                } else {
                    Executor executor = ooooooooooM11287Oo0o0Oo0o0.f12629oOooooOooo;
                    Objects.requireNonNull(executor);
                    m11280OoO0OoO0(runnable2, executor);
                }
                ooooooooooM11287Oo0o0Oo0o0 = oooooooooo;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public static Object m11278OoO0OOoO0O(Oo00oOo00o oo00oOo00o) {
        Throwable thM3529oOooOoOooO;
        if (oo00oOo00o instanceof O000oO000o) {
            Object objM11303O0oo0O0oo0 = ((AbstractC5261oOooOoOooO) oo00oOo00o).m11303O0oo0O0oo0();
            if (objM11303O0oo0O0oo0 instanceof C0295oOooOoOooO) {
                C0295oOooOoOooO c0295oOooOoOooO = (C0295oOooOoOooO) objM11303O0oo0O0oo0;
                if (c0295oOooOoOooO.f12634oOooOoOooO) {
                    objM11303O0oo0O0oo0 = c0295oOooOoOooO.f12635oOooooOooo != null ? new C0295oOooOoOooO(false, c0295oOooOoOooO.f12635oOooooOooo) : C0295oOooOoOooO.f12632oOOoooOOoo;
                }
            }
            Objects.requireNonNull(objM11303O0oo0O0oo0);
            return objM11303O0oo0O0oo0;
        }
        if ((oo00oOo00o instanceof oOooOoOooO) && (thM3529oOooOoOooO = AbstractC1336oOooooOooo.m3529oOooOoOooO((oOooOoOooO) oo00oOo00o)) != null) {
            return new oOoOoOoO(thM3529oOooOoOooO);
        }
        boolean zIsCancelled = oo00oOo00o.isCancelled();
        if ((!AbstractC5263oOooooOooo.f12640O0Oo0O0Oo0) && zIsCancelled) {
            C0295oOooOoOooO c0295oOooOoOooO2 = C0295oOooOoOooO.f12632oOOoooOOoo;
            Objects.requireNonNull(c0295oOooOoOooO2);
            return c0295oOooOoOooO2;
        }
        try {
            Object objM11281OoOO0OoOO0 = m11281OoOO0OoOO0(oo00oOo00o);
            if (!zIsCancelled) {
                return objM11281OoOO0OoOO0 == null ? AbstractC5263oOooooOooo.f12638O0O0oO0O0o : objM11281OoOO0OoOO0;
            }
            return new C0295oOooOoOooO(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + oo00oOo00o));
        } catch (Error | Exception e) {
            return new oOoOoOoO(e);
        } catch (CancellationException e2) {
            if (zIsCancelled) {
                return new C0295oOooOoOooO(false, e2);
            }
            return new oOoOoOoO(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + oo00oOo00o, e2));
        } catch (ExecutionException e3) {
            if (!zIsCancelled) {
                return new oOoOoOoO(e3.getCause());
            }
            return new C0295oOooOoOooO(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + oo00oOo00o, e3));
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public static Object m11279OoO0oOoO0o(Object obj) throws ExecutionException {
        if (obj instanceof C0295oOooOoOooO) {
            throw m11276Oo0OoOo0Oo("Task was cancelled.", ((C0295oOooOoOooO) obj).f12635oOooooOooo);
        }
        if (obj instanceof oOoOoOoO) {
            throw new ExecutionException(((oOoOoOoO) obj).f12631oOooOoOooO);
        }
        return obj == AbstractC5263oOooooOooo.f12638O0O0oO0O0o ? AbstractC5256Oo0oOOo0oO.m11258oOooooOooo() : obj;
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public static void m11280OoO0OoO0(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            AbstractC5263oOooooOooo.f12639O0OOoO0OOo.m11249oOooOoOooO().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    private static Object m11281OoOO0OoOO0(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    AbstractC5257OoO0oOoO0o.m11265oOoOoOoO();
                }
                throw th;
            }
        }
        if (z) {
            AbstractC5257OoO0oOoO0o.m11265oOoOoOoO();
        }
        return obj;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public static boolean m11282OoOoOOoOoO(Object obj) {
        return !(obj instanceof RunnableC5262oOooooOooo);
    }

    /* renamed from: OOOoźOOOoօź */
    public final void m11283OOOoOOOo(StringBuilder sb) {
        try {
            Object objM11281OoOO0OoOO0 = m11281OoOO0OoOO0(this);
            sb.append("SUCCESS, result=[");
            m11285Oo00oOo00o(sb, objM11281OoOO0OoOO0);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public final void m11284OOo0OOo0(StringBuilder sb) {
        String strM10723oOooOoOooO;
        int length = sb.length();
        sb.append("PENDING");
        Object objM11303O0oo0O0oo0 = m11303O0oo0O0oo0();
        if (objM11303O0oo0O0oo0 instanceof RunnableC5262oOooooOooo) {
            sb.append(", setFuture=[");
            m11286Oo0OOOo0OO(sb, ((RunnableC5262oOooooOooo) objM11303O0oo0O0oo0).f12636O000oO000o);
            sb.append("]");
        } else {
            try {
                strM10723oOooOoOooO = OOo0OOo0.m10723oOooOoOooO(mo11208OoOooOoOoo());
            } catch (Throwable th) {
                AbstractC5257OoO0oOoO0o.m11263O000oO000o(th);
                strM10723oOooOoOooO = "Exception thrown from implementation: " + th.getClass();
            }
            if (strM10723oOooOoOooO != null) {
                sb.append(", info=[");
                sb.append(strM10723oOooOoOooO);
                sb.append("]");
            }
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            m11283OOOoOOOo(sb);
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo11207OOoOOOoO() {
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public final void m11285Oo00oOo00o(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append(AbstractJsonLexerKt.NULL);
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public final void m11286Oo0OOOo0OO(StringBuilder sb, Object obj) {
        try {
            if (obj == this) {
                sb.append("this future");
            } else {
                sb.append(obj);
            }
        } catch (Throwable th) {
            AbstractC5257OoO0oOoO0o.m11263O000oO000o(th);
            sb.append("Exception thrown from implementation: ");
            sb.append(th.getClass());
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public final oOOoooOOoo m11287Oo0o0Oo0o0(oOOoooOOoo oooooooooo) {
        oOOoooOOoo oooooooooo2 = oooooooooo;
        oOOoooOOoo ooooooooooM11298O0Oo0O0Oo0 = m11298O0Oo0O0Oo0(oOOoooOOoo.f12626oOOoooOOoo);
        while (ooooooooooM11298O0Oo0O0Oo0 != null) {
            oOOoooOOoo oooooooooo3 = ooooooooooM11298O0Oo0O0Oo0.f12627oOoOoOoO;
            ooooooooooM11298O0Oo0O0Oo0.f12627oOoOoOoO = oooooooooo2;
            oooooooooo2 = ooooooooooM11298O0Oo0O0Oo0;
            ooooooooooM11298O0Oo0O0Oo0 = oooooooooo3;
        }
        return oooooooooo2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: OoOooƔOoOooғƔ */
    public String mo11208OoOooOoOoo() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* renamed from: OoOoƒOoOoतƒ */
    public void mo11226OoOoOoOo() {
    }

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public boolean mo11260Ooo00Ooo00(Object obj) {
        if (obj == null) {
            obj = AbstractC5263oOooooOooo.f12638O0O0oO0O0o;
        }
        if (!AbstractC5263oOooooOooo.m11289O0O0oO0O0o(this, null, obj)) {
            return false;
        }
        m11277Oo0oOOo0oO(this, false);
        return true;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public boolean mo11261Ooo0OOoo0O(Throwable th) {
        if (!AbstractC5263oOooooOooo.m11289O0O0oO0O0o(this, null, new oOoOoOoO((Throwable) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(th)))) {
            return false;
        }
        m11277Oo0oOOo0oO(this, false);
        return true;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public boolean mo11262Ooo0oOoo0o(Oo00oOo00o oo00oOo00o) {
        oOoOoOoO oooooooo;
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(oo00oOo00o);
        Object objM11303O0oo0O0oo0 = m11303O0oo0O0oo0();
        if (objM11303O0oo0O0oo0 == null) {
            if (oo00oOo00o.isDone()) {
                if (!AbstractC5263oOooooOooo.m11289O0O0oO0O0o(this, null, m11278OoO0OOoO0O(oo00oOo00o))) {
                    return false;
                }
                m11277Oo0oOOo0oO(this, false);
                return true;
            }
            RunnableC5262oOooooOooo runnableC5262oOooooOooo = new RunnableC5262oOooooOooo(this, oo00oOo00o);
            if (AbstractC5263oOooooOooo.m11289O0O0oO0O0o(this, null, runnableC5262oOooooOooo)) {
                try {
                    oo00oOo00o.addListener(runnableC5262oOooooOooo, O0o00O0o00.INSTANCE);
                } catch (Throwable th) {
                    try {
                        oooooooo = new oOoOoOoO(th);
                    } catch (Error | Exception unused) {
                        oooooooo = oOoOoOoO.f12630oOooooOooo;
                    }
                    AbstractC5263oOooooOooo.m11289O0O0oO0O0o(this, runnableC5262oOooooOooo, oooooooo);
                }
                return true;
            }
            objM11303O0oo0O0oo0 = m11303O0oo0O0oo0();
        }
        if (objM11303O0oo0O0oo0 instanceof C0295oOooOoOooO) {
            oo00oOo00o.cancel(((C0295oOooOoOooO) objM11303O0oo0O0oo0).f12634oOooOoOooO);
        }
        return false;
    }

    /* renamed from: OooOoƛOooOo߰ƛ */
    public final boolean m11288OooOoOooOo() {
        Object objM11303O0oo0O0oo0 = m11303O0oo0O0oo0();
        return (objM11303O0oo0O0oo0 instanceof C0295oOooOoOooO) && ((C0295oOooOoOooO) objM11303O0oo0O0oo0).f12634oOooOoOooO;
    }

    public void addListener(Runnable runnable, Executor executor) {
        oOOoooOOoo ooooooooooM11300O0o00O0o00;
        AbstractC5159O0oOOO0oOO.m10692O0o00O0o00(runnable, "Runnable was null.");
        AbstractC5159O0oOOO0oOO.m10692O0o00O0o00(executor, "Executor was null.");
        if (!isDone() && (ooooooooooM11300O0o00O0o00 = m11300O0o00O0o00()) != oOOoooOOoo.f12626oOOoooOOoo) {
            oOOoooOOoo oooooooooo = new oOOoooOOoo(runnable, executor);
            do {
                oooooooooo.f12627oOoOoOoO = ooooooooooM11300O0o00O0o00;
                if (m11296O00ooO00oo(ooooooooooM11300O0o00O0o00, oooooooooo)) {
                    return;
                } else {
                    ooooooooooM11300O0o00O0o00 = m11300O0o00O0o00();
                }
            } while (ooooooooooM11300O0o00O0o00 != oOOoooOOoo.f12626oOOoooOOoo);
        }
        m11280OoO0OoO0(runnable, executor);
    }

    public boolean cancel(boolean z) {
        C0295oOooOoOooO c0295oOooOoOooO;
        Object objM11303O0oo0O0oo0 = m11303O0oo0O0oo0();
        if (!(objM11303O0oo0O0oo0 == null) && !(objM11303O0oo0O0oo0 instanceof RunnableC5262oOooooOooo)) {
            return false;
        }
        if (AbstractC5263oOooooOooo.f12640O0Oo0O0Oo0) {
            c0295oOooOoOooO = new C0295oOooOoOooO(z, new CancellationException("Future.cancel() was called."));
        } else {
            c0295oOooOoOooO = z ? C0295oOooOoOooO.f12633oOoOoOoO : C0295oOooOoOooO.f12632oOOoooOOoo;
            Objects.requireNonNull(c0295oOooOoOooO);
        }
        AbstractC5261oOooOoOooO abstractC5261oOooOoOooO = this;
        boolean z2 = false;
        while (true) {
            if (AbstractC5263oOooooOooo.m11289O0O0oO0O0o(abstractC5261oOooOoOooO, objM11303O0oo0O0oo0, c0295oOooOoOooO)) {
                m11277Oo0oOOo0oO(abstractC5261oOooOoOooO, z);
                if (!(objM11303O0oo0O0oo0 instanceof RunnableC5262oOooooOooo)) {
                    break;
                }
                Oo00oOo00o oo00oOo00o = ((RunnableC5262oOooooOooo) objM11303O0oo0O0oo0).f12636O000oO000o;
                if (!(oo00oOo00o instanceof O000oO000o)) {
                    oo00oOo00o.cancel(z);
                    break;
                }
                abstractC5261oOooOoOooO = (AbstractC5261oOooOoOooO) oo00oOo00o;
                objM11303O0oo0O0oo0 = abstractC5261oOooOoOooO.m11303O0oo0O0oo0();
                if (!(objM11303O0oo0O0oo0 == null) && !(objM11303O0oo0O0oo0 instanceof RunnableC5262oOooooOooo)) {
                    break;
                }
                z2 = true;
            } else {
                objM11303O0oo0O0oo0 = abstractC5261oOooOoOooO.m11303O0oo0O0oo0();
                if (m11282OoOoOOoOoO(objM11303O0oo0O0oo0)) {
                    return z2;
                }
            }
        }
        return true;
    }

    public Object get(long j, TimeUnit timeUnit) {
        return AbstractC5257OoO0oOoO0o.m11267oOooooOooo(this, j, timeUnit);
    }

    public boolean isCancelled() {
        return m11303O0oo0O0oo0() instanceof C0295oOooOoOooO;
    }

    public boolean isDone() {
        Object objM11303O0oo0O0oo0 = m11303O0oo0O0oo0();
        return m11282OoOoOOoOoO(objM11303O0oo0O0oo0) & (objM11303O0oo0O0oo0 != null);
    }

    @Override // p145OoOOoO.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public final Throwable mo3528oOooOoOooO() {
        if (!(this instanceof O000oO000o)) {
            return null;
        }
        Object objM11303O0oo0O0oo0 = m11303O0oo0O0oo0();
        if (objM11303O0oo0O0oo0 instanceof oOoOoOoO) {
            return ((oOoOoOoO) objM11303O0oo0O0oo0).f12631oOooOoOooO;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m11283OOOoOOOo(sb);
        } else {
            m11284OOo0OOo0(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    public Object get() {
        return AbstractC5257OoO0oOoO0o.m11266oOooOoOooO(this);
    }

    /* renamed from: com.google.common.util.concurrent.oOooOęoOooOၑę$oOOooşoOOooವş */
    public static final class oOOoooOOoo {

        /* renamed from: oOOooşoOOooವş */
        public static final oOOoooOOoo f12626oOOoooOOoo = new oOOoooOOoo();

        /* renamed from: oOoOŞoOoO๓Ş */
        public oOOoooOOoo f12627oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final Runnable f12628oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final Executor f12629oOooooOooo;

        public oOOoooOOoo(Runnable runnable, Executor executor) {
            this.f12628oOooOoOooO = runnable;
            this.f12629oOooooOooo = executor;
        }

        public oOOoooOOoo() {
            this.f12628oOooOoOooO = null;
            this.f12629oOooooOooo = null;
        }
    }
}
