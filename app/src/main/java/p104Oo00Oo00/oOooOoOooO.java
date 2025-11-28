package p104Oo00Oo00;

import io.reactivex.rxjava3.operators.O000oO000o;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Oo00ΑOo00ϥΑ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOooOoOooO implements O000oO000o {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AtomicReference f2788oOOoooOOoo = new AtomicReference();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AtomicReference f2787O000oO000o = new AtomicReference();

    /* renamed from: Oo00ΑOo00ϥΑ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static final class C0028oOooOoOooO extends AtomicReference {
        private static final long serialVersionUID = 2404266111789071508L;
        private Object value;

        public C0028oOooOoOooO() {
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m2204O000oO000o(Object obj) {
            this.value = obj;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public void m2205oOOoooOOoo(C0028oOooOoOooO c0028oOooOoOooO) {
            lazySet(c0028oOooOoOooO);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public C0028oOooOoOooO m2206oOoOoOoO() {
            return (C0028oOooOoOooO) get();
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Object m2207oOooOoOooO() {
            Object objM2208oOooooOooo = m2208oOooooOooo();
            m2204O000oO000o(null);
            return objM2208oOooooOooo;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Object m2208oOooooOooo() {
            return this.value;
        }

        public C0028oOooOoOooO(Object obj) {
            m2204O000oO000o(obj);
        }
    }

    public oOooOoOooO() {
        C0028oOooOoOooO c0028oOooOoOooO = new C0028oOooOoOooO();
        m2199O000oO000o(c0028oOooOoOooO);
        m2200O00ooO00oo(c0028oOooOoOooO);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m2199O000oO000o(C0028oOooOoOooO c0028oOooOoOooO) {
        this.f2787O000oO000o.lazySet(c0028oOooOoOooO);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public C0028oOooOoOooO m2200O00ooO00oo(C0028oOooOoOooO c0028oOooOoOooO) {
        return (C0028oOooOoOooO) this.f2788oOOoooOOoo.getAndSet(c0028oOooOoOooO);
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public boolean isEmpty() {
        return m2202oOoOoOoO() == m2201oOOoooOOoo();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public C0028oOooOoOooO m2201oOOoooOOoo() {
        return (C0028oOooOoOooO) this.f2788oOOoooOOoo.get();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public C0028oOooOoOooO m2202oOoOoOoO() {
        return (C0028oOooOoOooO) this.f2787O000oO000o.get();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public C0028oOooOoOooO m2203oOooooOooo() {
        return (C0028oOooOoOooO) this.f2787O000oO000o.get();
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        C0028oOooOoOooO c0028oOooOoOooO = new C0028oOooOoOooO(obj);
        m2200O00ooO00oo(c0028oOooOoOooO).m2205oOOoooOOoo(c0028oOooOoOooO);
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.O000oO000o, io.reactivex.rxjava3.operators.O00ooO00oo
    public Object poll() {
        C0028oOooOoOooO c0028oOooOoOooOM2206oOoOoOoO;
        C0028oOooOoOooO c0028oOooOoOooOM2203oOooooOooo = m2203oOooooOooo();
        C0028oOooOoOooO c0028oOooOoOooOM2206oOoOoOoO2 = c0028oOooOoOooOM2203oOooooOooo.m2206oOoOoOoO();
        if (c0028oOooOoOooOM2206oOoOoOoO2 != null) {
            Object objM2207oOooOoOooO = c0028oOooOoOooOM2206oOoOoOoO2.m2207oOooOoOooO();
            m2199O000oO000o(c0028oOooOoOooOM2206oOoOoOoO2);
            c0028oOooOoOooOM2203oOooooOooo.m2205oOOoooOOoo(null);
            return objM2207oOooOoOooO;
        }
        if (c0028oOooOoOooOM2203oOooooOooo == m2201oOOoooOOoo()) {
            return null;
        }
        do {
            c0028oOooOoOooOM2206oOoOoOoO = c0028oOooOoOooOM2203oOooooOooo.m2206oOoOoOoO();
        } while (c0028oOooOoOooOM2206oOoOoOoO == null);
        Object objM2207oOooOoOooO2 = c0028oOooOoOooOM2206oOoOoOoO.m2207oOooOoOooO();
        m2199O000oO000o(c0028oOooOoOooOM2206oOoOoOoO);
        c0028oOooOoOooOM2203oOooooOooo.m2205oOOoooOOoo(null);
        return objM2207oOooOoOooO2;
    }
}
