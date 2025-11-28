package p333oooooooo;

import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6762O0oo0O0oo0 extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f19528oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f19529oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f19530oOooooOooo;

    /* renamed from: ooooɶooooΧɶ.O0oo0ŴO0oo0ဉŴ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6763oOooooOooo extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo.AbstractC0733oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public byte f19531oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public long f19532oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f19533oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f19534oOooooOooo;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo.AbstractC0733oOooOoOooO
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo.AbstractC0733oOooOoOooO mo19489oOOoooOOoo(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f19533oOooOoOooO = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo.AbstractC0733oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo.AbstractC0733oOooOoOooO mo19490oOoOoOoO(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.f19534oOooooOooo = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo.AbstractC0733oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo mo19491oOooOoOooO() {
            String str;
            String str2;
            if (this.f19531oOOoooOOoo == 1 && (str = this.f19533oOooOoOooO) != null && (str2 = this.f19534oOooooOooo) != null) {
                return new C6762O0oo0O0oo0(str, str2, this.f19532oOoOoOoO);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f19533oOooOoOooO == null) {
                sb.append(" name");
            }
            if (this.f19534oOooooOooo == null) {
                sb.append(" code");
            }
            if ((1 & this.f19531oOOoooOOoo) == 0) {
                sb.append(" address");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo.AbstractC0733oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo.AbstractC0733oOooOoOooO mo19492oOooooOooo(long j) {
            this.f19532oOoOoOoO = j;
            this.f19531oOOoooOOoo = (byte) (this.f19531oOOoooOOoo | 1);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo) {
            AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo abstractC0732oOOoooOOoo = (AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo) obj;
            if (this.f19529oOooOoOooO.equals(abstractC0732oOOoooOOoo.mo19486oOOoooOOoo()) && this.f19530oOooooOooo.equals(abstractC0732oOOoooOOoo.mo19487oOoOoOoO()) && this.f19528oOoOoOoO == abstractC0732oOOoooOOoo.mo19488oOooooOooo()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f19529oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19530oOooooOooo.hashCode()) * 1000003;
        long j = this.f19528oOoOoOoO;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String mo19486oOOoooOOoo() {
        return this.f19529oOooOoOooO;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String mo19487oOoOoOoO() {
        return this.f19530oOooooOooo;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long mo19488oOooooOooo() {
        return this.f19528oOoOoOoO;
    }

    public String toString() {
        return "Signal{name=" + this.f19529oOooOoOooO + ", code=" + this.f19530oOooooOooo + ", address=" + this.f19528oOoOoOoO + "}";
    }

    public C6762O0oo0O0oo0(String str, String str2, long j) {
        this.f19529oOooOoOooO = str;
        this.f19530oOooooOooo = str2;
        this.f19528oOoOoOoO = j;
    }
}
