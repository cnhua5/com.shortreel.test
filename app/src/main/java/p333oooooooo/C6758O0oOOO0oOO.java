package p333oooooooo;

import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6758O0oOOO0oOO extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f19508oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f19509oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f19510oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f19511oOooooOooo;

    /* renamed from: ooooɶooooΧɶ.O0oOOŲO0oOOࢲŲ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6759oOooooOooo extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.AbstractC0736oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public byte f19512O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public String f19513oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public String f19514oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public long f19515oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public long f19516oOooooOooo;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.AbstractC0736oOooOoOooO
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.AbstractC0736oOooOoOooO mo19470O000oO000o(String str) {
            this.f19513oOOoooOOoo = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.AbstractC0736oOooOoOooO
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.AbstractC0736oOooOoOooO mo19471oOOoooOOoo(long j) {
            this.f19516oOooooOooo = j;
            this.f19512O000oO000o = (byte) (this.f19512O000oO000o | 2);
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.AbstractC0736oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.AbstractC0736oOooOoOooO mo19472oOoOoOoO(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f19514oOoOoOoO = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.AbstractC0736oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO mo19473oOooOoOooO() {
            String str;
            if (this.f19512O000oO000o == 3 && (str = this.f19514oOoOoOoO) != null) {
                return new C6758O0oOOO0oOO(this.f19515oOooOoOooO, this.f19516oOooooOooo, str, this.f19513oOOoooOOoo);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f19512O000oO000o & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((this.f19512O000oO000o & 2) == 0) {
                sb.append(" size");
            }
            if (this.f19514oOoOoOoO == null) {
                sb.append(" name");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.AbstractC0736oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.AbstractC0736oOooOoOooO mo19474oOooooOooo(long j) {
            this.f19515oOooOoOooO = j;
            this.f19512O000oO000o = (byte) (this.f19512O000oO000o | 1);
            return this;
        }
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String mo19466O000oO000o() {
        return this.f19508oOOoooOOoo;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO) {
            AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO abstractC0735oOooOoOooO = (AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO) obj;
            if (this.f19510oOooOoOooO == abstractC0735oOooOoOooO.mo19469oOooooOooo() && this.f19511oOooooOooo == abstractC0735oOooOoOooO.mo19467oOOoooOOoo() && this.f19509oOoOoOoO.equals(abstractC0735oOooOoOooO.mo19468oOoOoOoO()) && ((str = this.f19508oOOoooOOoo) != null ? str.equals(abstractC0735oOooOoOooO.mo19466O000oO000o()) : abstractC0735oOooOoOooO.mo19466O000oO000o() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f19510oOooOoOooO;
        long j2 = this.f19511oOooooOooo;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f19509oOoOoOoO.hashCode()) * 1000003;
        String str = this.f19508oOOoooOOoo;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long mo19467oOOoooOOoo() {
        return this.f19511oOooooOooo;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String mo19468oOoOoOoO() {
        return this.f19509oOoOoOoO;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long mo19469oOooooOooo() {
        return this.f19510oOooOoOooO;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f19510oOooOoOooO + ", size=" + this.f19511oOooooOooo + ", name=" + this.f19509oOoOoOoO + ", uuid=" + this.f19508oOOoooOOoo + "}";
    }

    public C6758O0oOOO0oOO(long j, long j2, String str, String str2) {
        this.f19510oOooOoOooO = j;
        this.f19511oOooooOooo = j2;
        this.f19509oOoOoOoO = str;
        this.f19508oOOoooOOoo = str2;
    }
}
