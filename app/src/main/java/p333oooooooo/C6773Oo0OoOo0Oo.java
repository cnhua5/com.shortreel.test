package p333oooooooo;

import java.util.List;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.Oo0OoƃOo0Oo෦ƃ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6773Oo0OoOo0Oo extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f19590oOooOoOooO;

    /* renamed from: ooooɶooooΧɶ.Oo0OoƃOo0Oo෦ƃ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6774oOooooOooo extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public List f19591oOooOoOooO;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo mo19551oOooOoOooO() {
            List list = this.f19591oOooOoOooO;
            if (list != null) {
                return new C6773Oo0OoOo0Oo(list);
            }
            throw new IllegalStateException("Missing required properties: rolloutAssignments");
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo.oOooOoOooO mo19552oOooooOooo(List list) {
            if (list == null) {
                throw new NullPointerException("Null rolloutAssignments");
            }
            this.f19591oOooOoOooO = list;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo) {
            return this.f19590oOooOoOooO.equals(((AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo) obj).mo19550oOooooOooo());
        }
        return false;
    }

    public int hashCode() {
        return this.f19590oOooOoOooO.hashCode() ^ 1000003;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public List mo19550oOooooOooo() {
        return this.f19590oOooOoOooO;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f19590oOooOoOooO + "}";
    }

    public C6773Oo0OoOo0Oo(List list) {
        this.f19590oOooOoOooO = list;
    }
}
