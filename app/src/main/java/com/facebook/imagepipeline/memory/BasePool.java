package com.facebook.imagepipeline.memory;

import android.util.SparseArray;
import com.airbnb.lottie.O0ooO0oo;
import java.util.Set;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p215o0o0Oo0o0O.AbstractC6391O0o0oO0o0o;
import p224o0oOOo0oOO.oOOoooOOoo;
import p224o0oOOo0oOO.oOoOoOoO;
import p278oOoOOoOoOO.O0Oo0O0Oo0;

/* loaded from: classes4.dex */
public abstract class BasePool implements oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOooOoOooO f9081O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final oOooOoOooO f9082O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final PoolStatsTracker f9083O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f9084O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean f9085oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Set f9086oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Class f9087oOooOoOooO = getClass();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final SparseArray f9088oOooooOooo;

    public static class InvalidSizeException extends RuntimeException {
        public InvalidSizeException(Object obj) {
            super("Invalid size: " + obj.toString());
        }
    }

    public static class InvalidValueException extends RuntimeException {
    }

    public static class PoolSizeViolationException extends RuntimeException {
    }

    public static class SizeTooLargeException extends InvalidSizeException {
    }

    /* renamed from: com.facebook.imagepipeline.memory.BasePool$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int f9089oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f9090oOooooOooo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public abstract void m7642oOooOoOooO(int i);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public abstract void m7643oOooooOooo(int i);
    }

    public BasePool(oOoOoOoO oooooooo, O0Oo0O0Oo0 o0Oo0O0Oo0, PoolStatsTracker poolStatsTracker) {
        O0ooO0oo.m6003oOooOoOooO(AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(oooooooo));
        O0ooO0oo.m6003oOooOoOooO(AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(o0Oo0O0Oo0));
        this.f9083O0O0oO0O0o = (PoolStatsTracker) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(poolStatsTracker);
        this.f9088oOooooOooo = new SparseArray();
        throw null;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized p278oOoOOoOoOO.oOoOoOoO m7628O000oO000o(int i) {
        try {
            p278oOoOOoOoOO.oOoOoOoO oooooooo = (p278oOoOOoOoOO.oOoOoOoO) this.f9088oOooooOooo.get(i);
            if (!this.f9085oOOoooOOoo) {
                return oooooooo;
            }
            if (p222o0oO0o0oO0.oOooOoOooO.m17233O0OooO0Ooo(2)) {
                p222o0oO0o0oO0.oOooOoOooO.m17234O0o00O0o00(this.f9087oOooOoOooO, "creating new bucket %s", Integer.valueOf(i));
            }
            p278oOoOOoOoOO.oOoOoOoO ooooooooM7637O0oO0O0oO0 = m7637O0oO0O0oO0(i);
            this.f9088oOooooOooo.put(i, ooooooooM7637O0oO0O0oO0);
            return ooooooooM7637O0oO0O0oO0;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final synchronized p278oOoOOoOoOO.oOoOoOoO m7629O00ooO00oo(int i) {
        return (p278oOoOOoOoOO.oOoOoOoO) this.f9088oOooooOooo.get(i);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public abstract int mo7630O0O0oO0O0o(int i);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public abstract int mo7631O0OOoO0OOo(Object obj);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public abstract int mo7632O0Oo0O0Oo0(int i);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public synchronized Object m7633O0OooO0Ooo(p278oOoOOoOoOO.oOoOoOoO oooooooo) {
        return oooooooo.m18212oOooooOooo();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public synchronized boolean m7634O0o00O0o00() {
        int i = this.f9081O000oO000o.f9090oOooooOooo;
        int i2 = this.f9082O00ooO00oo.f9090oOooooOooo;
        throw null;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean mo7635O0o0OO0o0O(Object obj) {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(obj);
        return true;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m7636O0o0oO0o0o() {
        if (p222o0oO0o0oO0.oOooOoOooO.m17233O0OooO0Ooo(2)) {
            p222o0oO0o0oO0.oOooOoOooO.m17236O0o0oO0o0o(this.f9087oOooOoOooO, "Used = (%d, %d); Free = (%d, %d)", Integer.valueOf(this.f9081O000oO000o.f9089oOooOoOooO), Integer.valueOf(this.f9081O000oO000o.f9090oOooooOooo), Integer.valueOf(this.f9082O00ooO00oo.f9089oOooOoOooO), Integer.valueOf(this.f9082O00ooO00oo.f9090oOooooOooo));
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public p278oOoOOoOoOO.oOoOoOoO m7637O0oO0O0oO0(int i) {
        mo7632O0Oo0O0Oo0(i);
        throw null;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public synchronized void m7638O0oOOO0oOO() {
        if (m7634O0o00O0o00()) {
            throw null;
        }
    }

    @Override // p224o0oOOo0oOO.oOOoooOOoo
    public Object get(int i) throws Throwable {
        int iMo7632O0Oo0O0Oo0;
        Object objMo7627oOooOoOooO;
        m7640oOoOoOoO();
        int iMo7630O0O0oO0O0o = mo7630O0O0oO0O0o(i);
        synchronized (this) {
            m7628O000oO000o(iMo7630O0O0oO0O0o);
            iMo7632O0Oo0O0Oo0 = mo7632O0Oo0O0Oo0(iMo7630O0O0oO0O0o);
            objMo7627oOooOoOooO = null;
            if (!m7641oOooooOooo(iMo7632O0Oo0O0Oo0)) {
                throw null;
            }
            this.f9081O000oO000o.m7643oOooooOooo(iMo7632O0Oo0O0Oo0);
        }
        try {
            objMo7627oOooOoOooO = mo7627oOooOoOooO(iMo7630O0O0oO0O0o);
        } catch (Throwable th) {
            synchronized (this) {
                this.f9081O000oO000o.m7642oOooOoOooO(iMo7632O0Oo0O0Oo0);
                m7628O000oO000o(iMo7630O0O0oO0O0o);
                AbstractC6391O0o0oO0o0o.m17035oOoOoOoO(th);
            }
        }
        synchronized (this) {
            try {
                AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(this.f9086oOoOoOoO.add(objMo7627oOooOoOooO));
                m7638O0oOOO0oOO();
                this.f9083O0O0oO0O0o.m7671oOooOoOooO(iMo7632O0Oo0O0Oo0);
                m7636O0o0oO0o0o();
                if (p222o0oO0o0oO0.oOooOoOooO.m17233O0OooO0Ooo(2)) {
                    p222o0oO0o0oO0.oOooOoOooO.m17235O0o0OO0o0O(this.f9087oOooOoOooO, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objMo7627oOooOoOooO)), Integer.valueOf(iMo7630O0O0oO0O0o));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objMo7627oOooOoOooO;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public abstract void mo7639oOOoooOOoo(Object obj);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final synchronized void m7640oOoOoOoO() {
        try {
            AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(!m7634O0o00O0o00() || this.f9082O00ooO00oo.f9090oOooooOooo == 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public abstract Object mo7627oOooOoOooO(int i);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized boolean m7641oOooooOooo(int i) {
        if (!this.f9084O0OOoO0OOo) {
            throw null;
        }
        return true;
    }

    @Override // p229o0oo0o0oo0.O0O0oO0O0o
    public void release(Object obj) {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(obj);
        int iMo7631O0OOoO0OOo = mo7631O0OOoO0OOo(obj);
        int iMo7632O0Oo0O0Oo0 = mo7632O0Oo0O0Oo0(iMo7631O0OOoO0OOo);
        synchronized (this) {
            try {
                m7629O00ooO00oo(iMo7631O0OOoO0OOo);
                if (this.f9086oOoOoOoO.remove(obj)) {
                    if (p222o0oO0o0oO0.oOooOoOooO.m17233O0OooO0Ooo(2)) {
                        p222o0oO0o0oO0.oOooOoOooO.m17235O0o0OO0o0O(this.f9087oOooOoOooO, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iMo7631O0OOoO0OOo));
                    }
                    mo7639oOOoooOOoo(obj);
                    this.f9081O000oO000o.m7642oOooOoOooO(iMo7632O0Oo0O0Oo0);
                    this.f9083O0O0oO0O0o.m7670oOoOoOoO(iMo7632O0Oo0O0Oo0);
                } else {
                    p222o0oO0o0oO0.oOooOoOooO.m17228O000oO000o(this.f9087oOooOoOooO, "release (free, value unrecognized) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iMo7631O0OOoO0OOo));
                    mo7639oOOoooOOoo(obj);
                    this.f9083O0O0oO0O0o.m7670oOoOoOoO(iMo7632O0Oo0O0Oo0);
                }
                m7636O0o0oO0o0o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
