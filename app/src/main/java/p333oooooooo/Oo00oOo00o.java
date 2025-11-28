package p333oooooooo;

import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class Oo00oOo00o extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f19577oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f19578oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo f19579oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f19580oOooooOooo;

    /* renamed from: ooooɶooooΧɶ.Oo00oƀOo00oરƀ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6771oOooooOooo extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public byte f19581O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public long f19582oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public String f19583oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo f19584oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f19585oOooooOooo;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.oOooOoOooO
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.oOooOoOooO mo19540O000oO000o(long j) {
            this.f19582oOOoooOOoo = j;
            this.f19581O000oO000o = (byte) (this.f19581O000oO000o | 1);
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.oOooOoOooO
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.oOooOoOooO mo19541oOOoooOOoo(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo abstractC6782oOooooOooo) {
            if (abstractC6782oOooooOooo == null) {
                throw new NullPointerException("Null rolloutVariant");
            }
            this.f19584oOooOoOooO = abstractC6782oOooooOooo;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.oOooOoOooO mo19542oOoOoOoO(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f19583oOoOoOoO = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o mo19543oOooOoOooO() {
            AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo abstractC6782oOooooOooo;
            String str;
            String str2;
            if (this.f19581O000oO000o == 1 && (abstractC6782oOooooOooo = this.f19584oOooOoOooO) != null && (str = this.f19585oOooooOooo) != null && (str2 = this.f19583oOoOoOoO) != null) {
                return new Oo00oOo00o(abstractC6782oOooooOooo, str, str2, this.f19582oOOoooOOoo);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f19584oOooOoOooO == null) {
                sb.append(" rolloutVariant");
            }
            if (this.f19585oOooooOooo == null) {
                sb.append(" parameterKey");
            }
            if (this.f19583oOoOoOoO == null) {
                sb.append(" parameterValue");
            }
            if ((1 & this.f19581O000oO000o) == 0) {
                sb.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.oOooOoOooO mo19544oOooooOooo(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f19585oOooooOooo = str;
            return this;
        }
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public long mo19536O000oO000o() {
        return this.f19577oOOoooOOoo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o) {
            AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o abstractC0724O000oO000o = (AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o) obj;
            if (this.f19579oOooOoOooO.equals(abstractC0724O000oO000o.mo19537oOOoooOOoo()) && this.f19580oOooooOooo.equals(abstractC0724O000oO000o.mo19539oOooooOooo()) && this.f19578oOoOoOoO.equals(abstractC0724O000oO000o.mo19538oOoOoOoO()) && this.f19577oOOoooOOoo == abstractC0724O000oO000o.mo19536O000oO000o()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((this.f19579oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19580oOooooOooo.hashCode()) * 1000003) ^ this.f19578oOoOoOoO.hashCode()) * 1000003;
        long j = this.f19577oOOoooOOoo;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo mo19537oOOoooOOoo() {
        return this.f19579oOooOoOooO;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String mo19538oOoOoOoO() {
        return this.f19578oOoOoOoO;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String mo19539oOooooOooo() {
        return this.f19580oOooooOooo;
    }

    public String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.f19579oOooOoOooO + ", parameterKey=" + this.f19580oOooooOooo + ", parameterValue=" + this.f19578oOoOoOoO + ", templateVersion=" + this.f19577oOOoooOOoo + "}";
    }

    public Oo00oOo00o(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo abstractC6782oOooooOooo, String str, String str2, long j) {
        this.f19579oOooOoOooO = abstractC6782oOooooOooo;
        this.f19580oOooooOooo = str;
        this.f19578oOoOoOoO = str2;
        this.f19577oOOoooOOoo = j;
    }
}
