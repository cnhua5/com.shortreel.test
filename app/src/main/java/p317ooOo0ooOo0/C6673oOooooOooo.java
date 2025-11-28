package p317ooOo0ooOo0;

/* renamed from: ooOo0ǾooOo0পǾ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6673oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f19067oOooOoOooO;

    public C6673oOooooOooo(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f19067oOooOoOooO = str;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C6673oOooooOooo m18980oOooooOooo(String str) {
        return new C6673oOooooOooo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6673oOooooOooo) {
            return this.f19067oOooOoOooO.equals(((C6673oOooooOooo) obj).f19067oOooOoOooO);
        }
        return false;
    }

    public int hashCode() {
        return this.f19067oOooOoOooO.hashCode() ^ 1000003;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String m18981oOooOoOooO() {
        return this.f19067oOooOoOooO;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f19067oOooOoOooO + "\"}";
    }
}
