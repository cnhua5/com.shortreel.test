package p140OoOoOoOo;

/* renamed from: OoOoȮOoOoՏȮ.Oo0oOƆOo0oOࡂƆ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1323Oo0oOOo0oO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final C1323Oo0oOOo0oO f4100oOoOoOoO = new C1323Oo0oOOo0oO(0, 0);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f4101oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f4102oOooooOooo;

    public C1323Oo0oOOo0oO(long j, long j2) {
        this.f4101oOooOoOooO = j;
        this.f4102oOooooOooo = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1323Oo0oOOo0oO.class == obj.getClass()) {
            C1323Oo0oOOo0oO c1323Oo0oOOo0oO = (C1323Oo0oOOo0oO) obj;
            if (this.f4101oOooOoOooO == c1323Oo0oOOo0oO.f4101oOooOoOooO && this.f4102oOooooOooo == c1323Oo0oOOo0oO.f4102oOooooOooo) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f4101oOooOoOooO) * 31) + ((int) this.f4102oOooooOooo);
    }

    public String toString() {
        return "[timeUs=" + this.f4101oOooOoOooO + ", position=" + this.f4102oOooooOooo + "]";
    }
}
