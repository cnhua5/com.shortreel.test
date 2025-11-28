package com.google.common.util.concurrent;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.collect.AbstractC5184OOoOOOoO;
import com.google.common.collect.AbstractC5226o0O0oo0O0o;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* renamed from: com.google.common.util.concurrent.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class O0O0oO0O0o extends O0OOoO0OOo {

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static final C5253OOoOOOoO f12590O0ooO0oo = new C5253OOoOOOoO(O0O0oO0O0o.class);

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public AbstractC5184OOoOOOoO f12591O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final boolean f12592O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean f12593O0oo0O0oo0;

    /* renamed from: com.google.common.util.concurrent.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    public O0O0oO0O0o(AbstractC5184OOoOOOoO abstractC5184OOoOOOoO, boolean z, boolean z2) {
        super(abstractC5184OOoOOOoO.size());
        this.f12591O0oOOO0oOO = (AbstractC5184OOoOOOoO) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(abstractC5184OOoOOOoO);
        this.f12592O0oOoO0oOo = z;
        this.f12593O0oo0O0oo0 = z2;
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public static boolean m11204o000Oo000O(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public static void m11206o00ooo00oo(Throwable th) {
        f12590O0ooO0oo.m11249oOooOoOooO().log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
    }

    @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO
    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void mo11207OOoOOOoO() {
        super.mo11207OOoOOOoO();
        AbstractC5184OOoOOOoO abstractC5184OOoOOOoO = this.f12591O0oOOO0oOO;
        mo11217o0O0oo0O0o(oOooOoOooO.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (abstractC5184OOoOOOoO != null)) {
            boolean zM11288OooOoOooOo = m11288OooOoOooOo();
            AbstractC5226o0O0oo0O0o it = abstractC5184OOoOOOoO.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zM11288OooOoOooOo);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO
    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final String mo11208OoOooOoOoo() {
        AbstractC5184OOoOOOoO abstractC5184OOoOOOoO = this.f12591O0oOOO0oOO;
        if (abstractC5184OOoOOOoO == null) {
            return super.mo11208OoOooOoOoo();
        }
        return "futures=" + abstractC5184OOoOOOoO;
    }

    @Override // com.google.common.util.concurrent.O0OOoO0OOo
    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public final void mo11209Oooo0Oooo0(Set set) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(set);
        if (isCancelled()) {
            return;
        }
        Throwable thMo3528oOooOoOooO = mo3528oOooOoOooO();
        Objects.requireNonNull(thMo3528oOooOoOooO);
        m11204o000Oo000O(set, thMo3528oOooOoOooO);
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public abstract void mo11210o000oo000o(int i, Object obj);

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public final void m11211o00O0o00O0(int i, Future future) {
        try {
            mo11210o000oo000o(i, AbstractC5259OoOoOoOo.m11271oOooOoOooO(future));
        } catch (ExecutionException e) {
            m11213o00Ooo00Oo(e.getCause());
        } catch (Throwable th) {
            m11213o00Ooo00Oo(th);
        }
    }

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public abstract void mo11212o00OOo00OO();

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public final void m11213o00Ooo00Oo(Throwable th) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(th);
        if (this.f12592O0oOoO0oOo && !mo11261Ooo0OOoo0O(th) && m11204o000Oo000O(m11220OoooOOoooO(), th)) {
            m11206o00ooo00oo(th);
        } else if (th instanceof Error) {
            m11206o00ooo00oo(th);
        }
    }

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public final void m11214o00Oo00O(AbstractC5184OOoOOOoO abstractC5184OOoOOOoO) {
        int iM11221OooooOoooo = m11221OooooOoooo();
        AbstractC5159O0oOOO0oOO.m10697O0oOoO0oOo(iM11221OooooOoooo >= 0, "Less than 0 remaining futures");
        if (iM11221OooooOoooo == 0) {
            m11216o0O0Oo0O0O(abstractC5184OOoOOOoO);
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public final void m11215o00o0o00o0() {
        Objects.requireNonNull(this.f12591O0oOOO0oOO);
        if (this.f12591O0oOOO0oOO.isEmpty()) {
            mo11212o00OOo00OO();
            return;
        }
        if (this.f12592O0oOoO0oOo) {
            AbstractC5226o0O0oo0O0o it = this.f12591O0oOOO0oOO.iterator();
            final int i = 0;
            while (it.hasNext()) {
                final Oo00oOo00o oo00oOo00o = (Oo00oOo00o) it.next();
                int i2 = i + 1;
                if (oo00oOo00o.isDone()) {
                    m11218oo000oo000(i, oo00oOo00o);
                } else {
                    oo00oOo00o.addListener(new Runnable() { // from class: com.google.common.util.concurrent.O000oŠO000o͗Š
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f12587oOOoooOOoo.m11218oo000oo000(i, oo00oOo00o);
                        }
                    }, Oo0o0Oo0o0.m11250oOooOoOooO());
                }
                i = i2;
            }
            return;
        }
        AbstractC5184OOoOOOoO abstractC5184OOoOOOoO = this.f12591O0oOOO0oOO;
        final AbstractC5184OOoOOOoO abstractC5184OOoOOOoO2 = this.f12593O0oo0O0oo0 ? abstractC5184OOoOOOoO : null;
        Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.O00ooťO00ooӂť
            @Override // java.lang.Runnable
            public final void run() {
                this.f12589oOOoooOOoo.m11214o00Oo00O(abstractC5184OOoOOOoO2);
            }
        };
        AbstractC5226o0O0oo0O0o it2 = abstractC5184OOoOOOoO.iterator();
        while (it2.hasNext()) {
            Oo00oOo00o oo00oOo00o2 = (Oo00oOo00o) it2.next();
            if (oo00oOo00o2.isDone()) {
                m11214o00Oo00O(abstractC5184OOoOOOoO2);
            } else {
                oo00oOo00o2.addListener(runnable, Oo0o0Oo0o0.m11250oOooOoOooO());
            }
        }
    }

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public final void m11216o0O0Oo0O0O(AbstractC5184OOoOOOoO abstractC5184OOoOOOoO) {
        if (abstractC5184OOoOOOoO != null) {
            AbstractC5226o0O0oo0O0o it = abstractC5184OOoOOOoO.iterator();
            int i = 0;
            while (it.hasNext()) {
                Future future = (Future) it.next();
                if (!future.isCancelled()) {
                    m11211o00O0o00O0(i, future);
                }
                i++;
            }
        }
        m11222OoooOooo();
        mo11212o00OOo00OO();
        mo11217o0O0oo0O0o(oOooOoOooO.ALL_INPUT_FUTURES_PROCESSED);
    }

    /* renamed from: o0O0oƲo0O0oၜƲ, reason: contains not printable characters */
    public void mo11217o0O0oo0O0o(oOooOoOooO oooooooooo) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(oooooooooo);
        this.f12591O0oOOO0oOO = null;
    }

    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public final void m11218oo000oo000(int i, Oo00oOo00o oo00oOo00o) {
        try {
            if (oo00oOo00o.isCancelled()) {
                this.f12591O0oOOO0oOO = null;
                cancel(false);
            } else {
                m11211o00O0o00O0(i, oo00oOo00o);
            }
            m11214o00Oo00O(null);
        } catch (Throwable th) {
            m11214o00Oo00O(null);
            throw th;
        }
    }
}
