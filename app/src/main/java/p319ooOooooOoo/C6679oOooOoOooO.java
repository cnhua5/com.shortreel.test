package p319ooOooooOoo;

import p144OoOoOoOo.oOooOoOooO;

/* renamed from: ooOooȅooOooǻȅ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6679oOooOoOooO implements oOooOoOooO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Object f19098oOoOoOoO = new Object();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public volatile oOooOoOooO f19099oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public volatile Object f19100oOooooOooo = f19098oOoOoOoO;

    public C6679oOooOoOooO(oOooOoOooO oooooooooo) {
        this.f19099oOooOoOooO = oooooooooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOooOoOooO m19015oOooOoOooO(oOooOoOooO oooooooooo) {
        oOOoooOOoo.m19013oOooooOooo(oooooooooo);
        return oooooooooo instanceof C6679oOooOoOooO ? oooooooooo : new C6679oOooOoOooO(oooooooooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Object m19016oOooooOooo(Object obj, Object obj2) {
        if (obj == f19098oOoOoOoO || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    public Object get() {
        Object obj;
        Object obj2 = this.f19100oOooooOooo;
        Object obj3 = f19098oOoOoOoO;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f19100oOooooOooo;
                if (obj == obj3) {
                    obj = this.f19099oOooOoOooO.get();
                    this.f19100oOooooOooo = m19016oOooooOooo(this.f19100oOooooOooo, obj);
                    this.f19099oOooOoOooO = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
