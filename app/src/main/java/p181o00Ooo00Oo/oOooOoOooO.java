package p181o00Ooo00Oo;

import android.util.Log;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.List;

/* renamed from: o00Ooƨo00Oo٨ƨ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final O0O0oO0O0o f16218oOooOoOooO = new C0683oOooOoOooO();

    /* renamed from: o00Ooƨo00Oo٨ƨ.oOooOęoOooOၑę$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o implements Pools.Pool {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final Pools.Pool f16219oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final oOOoooOOoo f16220oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final O0O0oO0O0o f16221oOooooOooo;

        public O000oO000o(Pools.Pool pool, oOOoooOOoo oooooooooo, O0O0oO0O0o o0O0oO0O0o) {
            this.f16219oOoOoOoO = pool;
            this.f16220oOooOoOooO = oooooooooo;
            this.f16221oOooooOooo = o0O0oO0O0o;
        }

        @Override // androidx.core.util.Pools.Pool
        public Object acquire() {
            Object objAcquire = this.f16219oOoOoOoO.acquire();
            if (objAcquire == null) {
                objAcquire = this.f16220oOooOoOooO.mo2997oOooOoOooO();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + objAcquire.getClass());
                }
            }
            if (objAcquire instanceof O00ooO00oo) {
                ((O00ooO00oo) objAcquire).mo2932O000oO000o().mo16147oOooooOooo(false);
            }
            return objAcquire;
        }

        @Override // androidx.core.util.Pools.Pool
        public boolean release(Object obj) {
            if (obj instanceof O00ooO00oo) {
                ((O00ooO00oo) obj).mo2932O000oO000o().mo16147oOooooOooo(true);
            }
            this.f16221oOooooOooo.mo16154oOooOoOooO(obj);
            return this.f16219oOoOoOoO.release(obj);
        }
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ.oOooOęoOooOၑę$O00ooťO00ooӂť, reason: invalid class name */
    public interface O00ooO00oo {
        /* renamed from: O000oŠO000o͗Š */
        p181o00Ooo00Oo.oOoOoOoO mo2932O000oO000o();
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ.oOooOęoOooOၑę$O0O0oŦO0O0oࢼŦ, reason: invalid class name */
    public interface O0O0oO0O0o {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo16154oOooOoOooO(Object obj);
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ.oOooOęoOooOၑę$oOOooşoOOooವş, reason: invalid class name */
    public interface oOOoooOOoo {
        /* renamed from: oOooOęoOooOၑę */
        Object mo2997oOooOoOooO();
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements O0O0oO0O0o {
        @Override // p181o00Ooo00Oo.oOooOoOooO.O0O0oO0O0o
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo16154oOooOoOooO(List list) {
            list.clear();
        }
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C6165oOooooOooo implements oOOoooOOoo {
        @Override // p181o00Ooo00Oo.oOooOoOooO.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List mo2997oOooOoOooO() {
            return new ArrayList();
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Pools.Pool m16148O000oO000o() {
        return m16149O00ooO00oo(20);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static Pools.Pool m16149O00ooO00oo(int i) {
        return m16153oOooooOooo(new Pools.SynchronizedPool(i), new C6165oOooooOooo(), new oOoOoOoO());
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Pools.Pool m16150oOOoooOOoo(int i, oOOoooOOoo oooooooooo) {
        return m16152oOooOoOooO(new Pools.SynchronizedPool(i), oooooooooo);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static O0O0oO0O0o m16151oOoOoOoO() {
        return f16218oOooOoOooO;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Pools.Pool m16152oOooOoOooO(Pools.Pool pool, oOOoooOOoo oooooooooo) {
        return m16153oOooooOooo(pool, oooooooooo, m16151oOoOoOoO());
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Pools.Pool m16153oOooooOooo(Pools.Pool pool, oOOoooOOoo oooooooooo, O0O0oO0O0o o0O0oO0O0o) {
        return new O000oO000o(pool, oooooooooo, o0O0oO0O0o);
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public class C0683oOooOoOooO implements O0O0oO0O0o {
        @Override // p181o00Ooo00Oo.oOooOoOooO.O0O0oO0O0o
        /* renamed from: oOooOęoOooOၑę */
        public void mo16154oOooOoOooO(Object obj) {
        }
    }
}
