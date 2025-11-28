package p333oooooooo;

import java.util.List;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O0ooO0oo extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final List f19546oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f19547oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f19548oOooooOooo;

    /* renamed from: ooooɶooooΧɶ.O0ooŵO0ooॷŵ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6766oOooooOooo extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0729oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public byte f19549oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public List f19550oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f19551oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f19552oOooooOooo;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0729oOooOoOooO
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0729oOooOoOooO mo19507oOOoooOOoo(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f19551oOooOoOooO = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0729oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0729oOooOoOooO mo19508oOoOoOoO(int i) {
            this.f19552oOooooOooo = i;
            this.f19549oOOoooOOoo = (byte) (this.f19549oOOoooOOoo | 1);
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0729oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o mo19509oOooOoOooO() {
            String str;
            List list;
            if (this.f19549oOOoooOOoo == 1 && (str = this.f19551oOooOoOooO) != null && (list = this.f19550oOoOoOoO) != null) {
                return new O0ooO0oo(str, this.f19552oOooooOooo, list);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f19551oOooOoOooO == null) {
                sb.append(" name");
            }
            if ((1 & this.f19549oOOoooOOoo) == 0) {
                sb.append(" importance");
            }
            if (this.f19550oOoOoOoO == null) {
                sb.append(" frames");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0729oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0729oOooOoOooO mo19510oOooooOooo(List list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f19550oOoOoOoO = list;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o) {
            AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o abstractC0728O000oO000o = (AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o) obj;
            if (this.f19547oOooOoOooO.equals(abstractC0728O000oO000o.mo19504oOOoooOOoo()) && this.f19548oOooooOooo == abstractC0728O000oO000o.mo19505oOoOoOoO() && this.f19546oOoOoOoO.equals(abstractC0728O000oO000o.mo19506oOooooOooo())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f19547oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19548oOooooOooo) * 1000003) ^ this.f19546oOoOoOoO.hashCode();
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String mo19504oOOoooOOoo() {
        return this.f19547oOooOoOooO;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int mo19505oOoOoOoO() {
        return this.f19548oOooooOooo;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public List mo19506oOooooOooo() {
        return this.f19546oOoOoOoO;
    }

    public String toString() {
        return "Thread{name=" + this.f19547oOooOoOooO + ", importance=" + this.f19548oOooooOooo + ", frames=" + this.f19546oOoOoOoO + "}";
    }

    public O0ooO0oo(String str, int i, List list) {
        this.f19547oOooOoOooO = str;
        this.f19548oOooooOooo = i;
        this.f19546oOoOoOoO = list;
    }
}
