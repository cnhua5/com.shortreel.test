package com.google.common.util.concurrent;

import androidx.concurrent.futures.oOooOoOooO;
import com.google.common.collect.AbstractC5219o00Ooo00Oo;
import com.google.common.util.concurrent.AbstractC5261oOooOoOooO;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* renamed from: com.google.common.util.concurrent.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class O0OOoO0OOo extends AbstractC5261oOooOoOooO.O00ooO00oo {

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final AbstractC5241oOooooOooo f12597O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final C5253OOoOOOoO f12598O0oO0O0oO0 = new C5253OOoOOOoO(O0OOoO0OOo.class);

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public volatile Set f12599O0o00O0o00 = null;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public volatile int f12600O0o0OO0o0O;

    /* renamed from: com.google.common.util.concurrent.O0OOoŨO0OOoચŨ$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo extends AbstractC5241oOooooOooo {
        public oOOoooOOoo() {
            super();
        }

        @Override // com.google.common.util.concurrent.O0OOoO0OOo.AbstractC5241oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo11223oOooOoOooO(O0OOoO0OOo o0OOoO0OOo, Set set, Set set2) {
            synchronized (o0OOoO0OOo) {
                try {
                    if (o0OOoO0OOo.f12599O0o00O0o00 == set) {
                        o0OOoO0OOo.f12599O0o00O0o00 = set2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.O0OOoO0OOo.AbstractC5241oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int mo11224oOooooOooo(O0OOoO0OOo o0OOoO0OOo) {
            int i;
            synchronized (o0OOoO0OOo) {
                i = o0OOoO0OOo.f12600O0o0OO0o0O - 1;
                o0OOoO0OOo.f12600O0o0OO0o0O = i;
            }
            return i;
        }
    }

    /* renamed from: com.google.common.util.concurrent.O0OOoŨO0OOoચŨ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends AbstractC5241oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final AtomicReferenceFieldUpdater f12601oOooOoOooO = AtomicReferenceFieldUpdater.newUpdater(O0OOoO0OOo.class, Set.class, "O0o00ŬO0o00̹Ŭ");

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final AtomicIntegerFieldUpdater f12602oOooooOooo = AtomicIntegerFieldUpdater.newUpdater(O0OOoO0OOo.class, "O0o0OŮO0o0OࢎŮ");

        public oOoOoOoO() {
            super();
        }

        @Override // com.google.common.util.concurrent.O0OOoO0OOo.AbstractC5241oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public void mo11223oOooOoOooO(O0OOoO0OOo o0OOoO0OOo, Set set, Set set2) {
            oOooOoOooO.m4791oOooOoOooO(f12601oOooOoOooO, o0OOoO0OOo, set, set2);
        }

        @Override // com.google.common.util.concurrent.O0OOoO0OOo.AbstractC5241oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public int mo11224oOooooOooo(O0OOoO0OOo o0OOoO0OOo) {
            return f12602oOooooOooo.decrementAndGet(o0OOoO0OOo);
        }
    }

    /* renamed from: com.google.common.util.concurrent.O0OOoŨO0OOoચŨ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC5241oOooooOooo {
        public AbstractC5241oOooooOooo() {
        }

        /* renamed from: oOooOęoOooOၑę */
        public abstract void mo11223oOooOoOooO(O0OOoO0OOo o0OOoO0OOo, Set set, Set set2);

        /* renamed from: oOoooĚoOoooюĚ */
        public abstract int mo11224oOooooOooo(O0OOoO0OOo o0OOoO0OOo);
    }

    static {
        AbstractC5241oOooooOooo oooooooo;
        Throwable th = null;
        byte b = 0;
        try {
            oooooooo = new oOoOoOoO();
        } catch (Throwable th2) {
            oOOoooOOoo oooooooooo = new oOOoooOOoo();
            th = th2;
            oooooooo = oooooooooo;
        }
        f12597O0o0oO0o0o = oooooooo;
        if (th != null) {
            f12598O0oO0O0oO0.m11249oOooOoOooO().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    public O0OOoO0OOo(int i) {
        this.f12600O0o0OO0o0O = i;
    }

    /* renamed from: Oooo0ƜOooo0भƜ */
    public abstract void mo11209Oooo0Oooo0(Set set);

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final Set m11220OoooOOoooO() {
        Set set = this.f12599O0o00O0o00;
        if (set != null) {
            return set;
        }
        Set setM11083O00ooO00oo = AbstractC5219o00Ooo00Oo.m11083O00ooO00oo();
        mo11209Oooo0Oooo0(setM11083O00ooO00oo);
        f12597O0o0oO0o0o.mo11223oOooOoOooO(this, null, setM11083O00ooO00oo);
        Set set2 = this.f12599O0o00O0o00;
        Objects.requireNonNull(set2);
        return set2;
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public final int m11221OooooOoooo() {
        return f12597O0o0oO0o0o.mo11224oOooooOooo(this);
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public final void m11222OoooOooo() {
        this.f12599O0o00O0o00 = null;
    }
}
