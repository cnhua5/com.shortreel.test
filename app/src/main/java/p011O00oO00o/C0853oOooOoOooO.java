package p011O00oO00o;

/* renamed from: O00oʣO00oखʣ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C0853oOooOoOooO extends O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f82oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f83oOooooOooo;

    public C0853oOooOoOooO(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f82oOooOoOooO = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f83oOooooOooo = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O00ooO00oo) {
            O00ooO00oo o00ooO00oo = (O00ooO00oo) obj;
            if (this.f82oOooOoOooO.equals(o00ooO00oo.mo84oOooooOooo()) && this.f83oOooooOooo.equals(o00ooO00oo.mo83oOoOoOoO())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f82oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f83oOooooOooo.hashCode();
    }

    @Override // p011O00oO00o.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo83oOoOoOoO() {
        return this.f83oOooooOooo;
    }

    @Override // p011O00oO00o.O00ooO00oo
    /* renamed from: oOoooĚoOoooюĚ */
    public String mo84oOooooOooo() {
        return this.f82oOooOoOooO;
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f82oOooOoOooO + ", version=" + this.f83oOooooOooo + "}";
    }
}
