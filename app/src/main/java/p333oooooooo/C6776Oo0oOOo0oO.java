package p333oooooooo;

import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.Oo0oOƆOo0oOࡂƆ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6776Oo0oOOo0oO extends AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f19601oOooOoOooO;

    /* renamed from: ooooɶooooΧɶ.Oo0oOƆOo0oOࡂƆ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6777oOooooOooo extends AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f19602oOooOoOooO;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo mo19563oOooOoOooO() {
            String str = this.f19602oOooOoOooO;
            if (str != null) {
                return new C6776Oo0oOOo0oO(str);
            }
            throw new IllegalStateException("Missing required properties: identifier");
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo.oOooOoOooO mo19564oOooooOooo(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f19602oOooOoOooO = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo) {
            return this.f19601oOooOoOooO.equals(((AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo) obj).mo19562oOooooOooo());
        }
        return false;
    }

    public int hashCode() {
        return this.f19601oOooOoOooO.hashCode() ^ 1000003;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String mo19562oOooooOooo() {
        return this.f19601oOooOoOooO;
    }

    public String toString() {
        return "User{identifier=" + this.f19601oOooOoOooO + "}";
    }

    public C6776Oo0oOOo0oO(String str) {
        this.f19601oOooOoOooO = str;
    }
}
