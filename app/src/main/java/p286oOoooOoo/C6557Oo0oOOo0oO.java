package p286oOoooOoo;

/* renamed from: oOooɪoOooӒɪ.Oo0oOƆOo0oOࡂƆ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6557Oo0oOOo0oO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Class f18357oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Class f18358oOooooOooo;

    /* renamed from: oOooɪoOooӒɪ.Oo0oOƆOo0oOࡂƆ$oOooOęoOooOၑę, reason: invalid class name */
    public @interface oOooOoOooO {
    }

    public C6557Oo0oOOo0oO(Class cls, Class cls2) {
        this.f18357oOooOoOooO = cls;
        this.f18358oOooooOooo = cls2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C6557Oo0oOOo0oO m18289oOooOoOooO(Class cls, Class cls2) {
        return new C6557Oo0oOOo0oO(cls, cls2);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C6557Oo0oOOo0oO m18290oOooooOooo(Class cls) {
        return new C6557Oo0oOOo0oO(oOooOoOooO.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6557Oo0oOOo0oO.class != obj.getClass()) {
            return false;
        }
        C6557Oo0oOOo0oO c6557Oo0oOOo0oO = (C6557Oo0oOOo0oO) obj;
        if (this.f18358oOooooOooo.equals(c6557Oo0oOOo0oO.f18358oOooooOooo)) {
            return this.f18357oOooOoOooO.equals(c6557Oo0oOOo0oO.f18357oOooOoOooO);
        }
        return false;
    }

    public int hashCode() {
        return (this.f18358oOooooOooo.hashCode() * 31) + this.f18357oOooOoOooO.hashCode();
    }

    public String toString() {
        if (this.f18357oOooOoOooO == oOooOoOooO.class) {
            return this.f18358oOooooOooo.getName();
        }
        return "@" + this.f18357oOooOoOooO.getName() + " " + this.f18358oOooooOooo.getName();
    }
}
