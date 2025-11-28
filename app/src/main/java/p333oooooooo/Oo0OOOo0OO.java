package p333oooooooo;

import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class Oo0OOOo0OO extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f19586oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f19587oOooooOooo;

    /* renamed from: ooooɶooooΧɶ.Oo0OOƂOo0OOஐƂ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6772oOooooOooo extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f19588oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f19589oOooooOooo;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo.oOooOoOooO mo19547oOoOoOoO(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f19589oOooooOooo = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo mo19548oOooOoOooO() {
            String str;
            String str2 = this.f19588oOooOoOooO;
            if (str2 != null && (str = this.f19589oOooooOooo) != null) {
                return new Oo0OOOo0OO(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f19588oOooOoOooO == null) {
                sb.append(" rolloutId");
            }
            if (this.f19589oOooooOooo == null) {
                sb.append(" variantId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo.oOooOoOooO mo19549oOooooOooo(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f19588oOooOoOooO = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo) {
            AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo abstractC6782oOooooOooo = (AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo) obj;
            if (this.f19586oOooOoOooO.equals(abstractC6782oOooooOooo.mo19546oOooooOooo()) && this.f19587oOooooOooo.equals(abstractC6782oOooooOooo.mo19545oOoOoOoO())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19586oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19587oOooooOooo.hashCode();
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String mo19545oOoOoOoO() {
        return this.f19587oOooooOooo;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String mo19546oOooooOooo() {
        return this.f19586oOooOoOooO;
    }

    public String toString() {
        return "RolloutVariant{rolloutId=" + this.f19586oOooOoOooO + ", variantId=" + this.f19587oOooooOooo + "}";
    }

    public Oo0OOOo0OO(String str, String str2) {
        this.f19586oOooOoOooO = str;
        this.f19587oOooooOooo = str2;
    }
}
