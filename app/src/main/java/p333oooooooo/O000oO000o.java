package p333oooooooo;

import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O000oO000o extends AbstractC6781OoOoOoOo.oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f19402oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f19403oOooooOooo;

    /* renamed from: ooooɶooooΧɶ.O000oŠO000o͗Š$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6745oOooooOooo extends AbstractC6781OoOoOoOo.oOoOoOoO.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f19404oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f19405oOooooOooo;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOoOoOoO.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.oOoOoOoO.oOooOoOooO mo19353oOoOoOoO(String str) {
            if (str == null) {
                throw new NullPointerException("Null value");
            }
            this.f19405oOooooOooo = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOoOoOoO.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.oOoOoOoO mo19354oOooOoOooO() {
            String str;
            String str2 = this.f19404oOooOoOooO;
            if (str2 != null && (str = this.f19405oOooooOooo) != null) {
                return new O000oO000o(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f19404oOooOoOooO == null) {
                sb.append(" key");
            }
            if (this.f19405oOooooOooo == null) {
                sb.append(" value");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOoOoOoO.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.oOoOoOoO.oOooOoOooO mo19355oOooooOooo(String str) {
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            this.f19404oOooOoOooO = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.oOoOoOoO) {
            AbstractC6781OoOoOoOo.oOoOoOoO oooooooo = (AbstractC6781OoOoOoOo.oOoOoOoO) obj;
            if (this.f19402oOooOoOooO.equals(oooooooo.mo19352oOooooOooo()) && this.f19403oOooooOooo.equals(oooooooo.mo19351oOoOoOoO())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19402oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19403oOooooOooo.hashCode();
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String mo19351oOoOoOoO() {
        return this.f19403oOooooOooo;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String mo19352oOooooOooo() {
        return this.f19402oOooOoOooO;
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f19402oOooOoOooO + ", value=" + this.f19403oOooooOooo + "}";
    }

    public O000oO000o(String str, String str2) {
        this.f19402oOooOoOooO = str;
        this.f19403oOooooOooo = str2;
    }
}
