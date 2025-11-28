package p031O0oO0O0oO0;

import androidx.core.util.Pair;

/* renamed from: O0oO0űO0oO0ƙű.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0Oo0O0Oo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Object f634oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Object f635oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m538oOooOoOooO(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return m538oOooOoOooO(pair.first, this.f634oOooOoOooO) && m538oOooOoOooO(pair.second, this.f635oOooooOooo);
    }

    public int hashCode() {
        Object obj = this.f634oOooOoOooO;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f635oOooooOooo;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m539oOooooOooo(Object obj, Object obj2) {
        this.f634oOooOoOooO = obj;
        this.f635oOooooOooo = obj2;
    }

    public String toString() {
        return "Pair{" + this.f634oOooOoOooO + " " + this.f635oOooooOooo + "}";
    }
}
