package p333oooooooo;

import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.Oo0o0ƄOo0o0కƄ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class Oo0o0Oo0o0 extends AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean f19592oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f19593oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f19594oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f19595oOooooOooo;

    /* renamed from: ooooɶooooΧɶ.Oo0o0ƄOo0o0కƄ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6775oOooooOooo extends AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public byte f19596O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean f19597oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public String f19598oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int f19599oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f19600oOooooOooo;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.oOooOoOooO
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.oOooOoOooO mo19557O000oO000o(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f19600oOooooOooo = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.oOooOoOooO
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.oOooOoOooO mo19558oOOoooOOoo(int i) {
            this.f19599oOooOoOooO = i;
            this.f19596O000oO000o = (byte) (this.f19596O000oO000o | 1);
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.oOooOoOooO mo19559oOoOoOoO(boolean z) {
            this.f19597oOOoooOOoo = z;
            this.f19596O000oO000o = (byte) (this.f19596O000oO000o | 2);
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o mo19560oOooOoOooO() {
            String str;
            String str2;
            if (this.f19596O000oO000o == 3 && (str = this.f19600oOooooOooo) != null && (str2 = this.f19598oOoOoOoO) != null) {
                return new Oo0o0Oo0o0(this.f19599oOooOoOooO, str, str2, this.f19597oOOoooOOoo);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f19596O000oO000o & 1) == 0) {
                sb.append(" platform");
            }
            if (this.f19600oOooooOooo == null) {
                sb.append(" version");
            }
            if (this.f19598oOoOoOoO == null) {
                sb.append(" buildVersion");
            }
            if ((this.f19596O000oO000o & 2) == 0) {
                sb.append(" jailbroken");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.oOooOoOooO mo19561oOooooOooo(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f19598oOoOoOoO = str;
            return this;
        }
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean mo19553O000oO000o() {
        return this.f19592oOOoooOOoo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o) {
            AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o abstractC0723O000oO000o = (AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o) obj;
            if (this.f19594oOooOoOooO == abstractC0723O000oO000o.mo19555oOoOoOoO() && this.f19595oOooooOooo.equals(abstractC0723O000oO000o.mo19554oOOoooOOoo()) && this.f19593oOoOoOoO.equals(abstractC0723O000oO000o.mo19556oOooooOooo()) && this.f19592oOOoooOOoo == abstractC0723O000oO000o.mo19553O000oO000o()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f19594oOooOoOooO ^ 1000003) * 1000003) ^ this.f19595oOooooOooo.hashCode()) * 1000003) ^ this.f19593oOoOoOoO.hashCode()) * 1000003) ^ (this.f19592oOOoooOOoo ? 1231 : 1237);
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String mo19554oOOoooOOoo() {
        return this.f19595oOooooOooo;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int mo19555oOoOoOoO() {
        return this.f19594oOooOoOooO;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String mo19556oOooooOooo() {
        return this.f19593oOoOoOoO;
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f19594oOooOoOooO + ", version=" + this.f19595oOooooOooo + ", buildVersion=" + this.f19593oOoOoOoO + ", jailbroken=" + this.f19592oOOoooOOoo + "}";
    }

    public Oo0o0Oo0o0(int i, String str, String str2, boolean z) {
        this.f19594oOooOoOooO = i;
        this.f19595oOooooOooo = str;
        this.f19593oOoOoOoO = str2;
        this.f19592oOOoooOOoo = z;
    }
}
