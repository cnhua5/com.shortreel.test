package p333oooooooo;

import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes5.dex */
public final class OOOoOOOo extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean f19553oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f19554oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f19555oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f19556oOooooOooo;

    /* renamed from: ooooɶooooΧɶ.OOOoźOOOoօź$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6767oOooooOooo extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.AbstractC0726oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public byte f19557O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean f19558oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f19559oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f19560oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f19561oOooooOooo;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.AbstractC0726oOooOoOooO
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.AbstractC0726oOooOoOooO mo19515O000oO000o(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f19560oOooOoOooO = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.AbstractC0726oOooOoOooO
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.AbstractC0726oOooOoOooO mo19516oOOoooOOoo(int i) {
            this.f19561oOooooOooo = i;
            this.f19557O000oO000o = (byte) (this.f19557O000oO000o | 1);
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.AbstractC0726oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.AbstractC0726oOooOoOooO mo19517oOoOoOoO(int i) {
            this.f19559oOoOoOoO = i;
            this.f19557O000oO000o = (byte) (this.f19557O000oO000o | 2);
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.AbstractC0726oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO mo19518oOooOoOooO() {
            String str;
            if (this.f19557O000oO000o == 7 && (str = this.f19560oOooOoOooO) != null) {
                return new OOOoOOOo(str, this.f19561oOooooOooo, this.f19559oOoOoOoO, this.f19558oOOoooOOoo);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f19560oOooOoOooO == null) {
                sb.append(" processName");
            }
            if ((this.f19557O000oO000o & 1) == 0) {
                sb.append(" pid");
            }
            if ((this.f19557O000oO000o & 2) == 0) {
                sb.append(" importance");
            }
            if ((this.f19557O000oO000o & 4) == 0) {
                sb.append(" defaultProcess");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.AbstractC0726oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.AbstractC0726oOooOoOooO mo19519oOooooOooo(boolean z) {
            this.f19558oOOoooOOoo = z;
            this.f19557O000oO000o = (byte) (this.f19557O000oO000o | 4);
            return this;
        }
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean mo19511O000oO000o() {
        return this.f19553oOOoooOOoo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO) {
            AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO oooooooo = (AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO) obj;
            if (this.f19555oOooOoOooO.equals(oooooooo.mo19512oOOoooOOoo()) && this.f19556oOooooOooo == oooooooo.mo19513oOoOoOoO() && this.f19554oOoOoOoO == oooooooo.mo19514oOooooOooo() && this.f19553oOOoooOOoo == oooooooo.mo19511O000oO000o()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f19555oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19556oOooooOooo) * 1000003) ^ this.f19554oOoOoOoO) * 1000003) ^ (this.f19553oOOoooOOoo ? 1231 : 1237);
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String mo19512oOOoooOOoo() {
        return this.f19555oOooOoOooO;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int mo19513oOoOoOoO() {
        return this.f19556oOooooOooo;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int mo19514oOooooOooo() {
        return this.f19554oOoOoOoO;
    }

    public String toString() {
        return "ProcessDetails{processName=" + this.f19555oOooOoOooO + ", pid=" + this.f19556oOooooOooo + ", importance=" + this.f19554oOoOoOoO + ", defaultProcess=" + this.f19553oOOoooOOoo + "}";
    }

    public OOOoOOOo(String str, int i, int i2, boolean z) {
        this.f19555oOooOoOooO = str;
        this.f19556oOooooOooo = i;
        this.f19554oOoOoOoO = i2;
        this.f19553oOOoooOOoo = z;
    }
}
