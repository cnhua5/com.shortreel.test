package p021O0OoO0Oo;

/* renamed from: O0OoʨO0Ooབʨ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C0874oOooOoOooO implements O000oO000o {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Object f278oOoOoOoO = new Object();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public volatile O000oO000o f279oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public volatile Object f280oOooooOooo = f278oOoOoOoO;

    public C0874oOooOoOooO(O000oO000o o000oO000o) {
        this.f279oOooOoOooO = o000oO000o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O000oO000o m186oOooOoOooO(O000oO000o o000oO000o) {
        oOOoooOOoo.m184oOooooOooo(o000oO000o);
        return o000oO000o instanceof C0874oOooOoOooO ? o000oO000o : new C0874oOooOoOooO(o000oO000o);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    private static Object m187oOooooOooo(Object obj, Object obj2) {
        if (obj == f278oOoOoOoO || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    public Object get() {
        Object obj;
        Object obj2 = this.f280oOooooOooo;
        Object obj3 = f278oOoOoOoO;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f280oOooooOooo;
                if (obj == obj3) {
                    obj = this.f279oOooOoOooO.get();
                    this.f280oOooooOooo = m187oOooooOooo(this.f280oOooooOooo, obj);
                    this.f279oOooOoOooO = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
