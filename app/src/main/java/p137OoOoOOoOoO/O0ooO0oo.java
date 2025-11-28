package p137OoOoOOoOoO;

import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OoOoOƓOoOoOಢƓ.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0ooO0oo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final oOoOoOoO f3953O000oO000o = new oOoOoOoO();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final InterfaceC1288O0oO0O0oO0 f3954O00ooO00oo = new oOooOoOooO();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Pools.Pool f3955oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Set f3956oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f3957oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOoOoOoO f3958oOooooOooo;

    /* renamed from: OoOoOƓOoOoOಢƓ.O0ooŵO0ooॷŵ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public C1291O0oo0O0oo0 m3313oOooOoOooO(List list, Pools.Pool pool) {
            return new C1291O0oo0O0oo0(list, pool);
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O0ooŵO0ooॷŵ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements InterfaceC1288O0oO0O0oO0 {
        @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
        /* renamed from: oOooOęoOooOၑę */
        public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Object obj, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
            return null;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
        /* renamed from: oOoooĚoOoooюĚ */
        public boolean mo3244oOooooOooo(Object obj) {
            return false;
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O0ooŵO0ooॷŵ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1294oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final InterfaceC1289O0oOOO0oOO f3959oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Class f3960oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Class f3961oOooooOooo;

        public C1294oOooooOooo(Class cls, Class cls2, InterfaceC1289O0oOOO0oOO interfaceC1289O0oOOO0oOO) {
            this.f3960oOooOoOooO = cls;
            this.f3961oOooooOooo = cls2;
            this.f3959oOoOoOoO = interfaceC1289O0oOOO0oOO;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean m3314oOooOoOooO(Class cls) {
            return this.f3960oOooOoOooO.isAssignableFrom(cls);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean m3315oOooooOooo(Class cls, Class cls2) {
            return m3314oOooOoOooO(cls) && this.f3961oOooooOooo.isAssignableFrom(cls2);
        }
    }

    public O0ooO0oo(Pools.Pool pool) {
        this(pool, f3953O000oO000o);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static InterfaceC1288O0oO0O0oO0 m3306O00ooO00oo() {
        return f3954O00ooO00oo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized List m3307O000oO000o(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (C1294oOooooOooo c1294oOooooOooo : this.f3957oOooOoOooO) {
                if (!this.f3956oOoOoOoO.contains(c1294oOooooOooo) && c1294oOooooOooo.m3314oOooOoOooO(cls)) {
                    this.f3956oOoOoOoO.add(c1294oOooooOooo);
                    arrayList.add(m3310oOoOoOoO(c1294oOooooOooo));
                    this.f3956oOoOoOoO.remove(c1294oOooooOooo);
                }
            }
        } finally {
        }
        return arrayList;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public synchronized List m3308O0O0oO0O0o(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C1294oOooooOooo c1294oOooooOooo : this.f3957oOooOoOooO) {
            if (!arrayList.contains(c1294oOooooOooo.f3961oOooooOooo) && c1294oOooooOooo.m3314oOooOoOooO(cls)) {
                arrayList.add(c1294oOooooOooo.f3961oOooooOooo);
            }
        }
        return arrayList;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized InterfaceC1288O0oO0O0oO0 m3309oOOoooOOoo(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C1294oOooooOooo c1294oOooooOooo : this.f3957oOooOoOooO) {
                if (this.f3956oOoOoOoO.contains(c1294oOooooOooo)) {
                    z = true;
                } else if (c1294oOooooOooo.m3315oOooooOooo(cls, cls2)) {
                    this.f3956oOoOoOoO.add(c1294oOooooOooo);
                    arrayList.add(m3310oOoOoOoO(c1294oOooooOooo));
                    this.f3956oOoOoOoO.remove(c1294oOooooOooo);
                }
            }
            if (arrayList.size() > 1) {
                return this.f3958oOooooOooo.m3313oOooOoOooO(arrayList, this.f3955oOOoooOOoo);
            }
            if (arrayList.size() == 1) {
                return (InterfaceC1288O0oO0O0oO0) arrayList.get(0);
            }
            if (!z) {
                throw new Registry.NoModelLoaderAvailableException(cls, cls2);
            }
            return m3306O00ooO00oo();
        } catch (Throwable th) {
            this.f3956oOoOoOoO.clear();
            throw th;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC1288O0oO0O0oO0 m3310oOoOoOoO(C1294oOooooOooo c1294oOooooOooo) {
        return (InterfaceC1288O0oO0O0oO0) AbstractC6160O0OooO0Ooo.m16100O000oO000o(c1294oOooooOooo.f3959oOoOoOoO.mo3245oOoOoOoO(this));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m3311oOooOoOooO(Class cls, Class cls2, InterfaceC1289O0oOOO0oOO interfaceC1289O0oOOO0oOO, boolean z) {
        C1294oOooooOooo c1294oOooooOooo = new C1294oOooooOooo(cls, cls2, interfaceC1289O0oOOO0oOO);
        List list = this.f3957oOooOoOooO;
        list.add(z ? list.size() : 0, c1294oOooooOooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized void m3312oOooooOooo(Class cls, Class cls2, InterfaceC1289O0oOOO0oOO interfaceC1289O0oOOO0oOO) {
        m3311oOooOoOooO(cls, cls2, interfaceC1289O0oOOO0oOO, true);
    }

    public O0ooO0oo(Pools.Pool pool, oOoOoOoO oooooooo) {
        this.f3957oOooOoOooO = new ArrayList();
        this.f3956oOoOoOoO = new HashSet();
        this.f3955oOOoooOOoo = pool;
        this.f3958oOooooOooo = oooooooo;
    }
}
