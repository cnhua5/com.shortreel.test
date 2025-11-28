package p333oooooooo;

import java.util.List;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O00ooO00oo extends AbstractC6781OoOoOoOo.oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f19406oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f19407oOooooOooo;

    /* renamed from: ooooɶooooΧɶ.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6746oOooooOooo extends AbstractC6781OoOoOoOo.oOOoooOOoo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public List f19408oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f19409oOooooOooo;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOOoooOOoo.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.oOOoooOOoo.oOooOoOooO mo19358oOoOoOoO(String str) {
            this.f19409oOooooOooo = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOOoooOOoo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.oOOoooOOoo mo19359oOooOoOooO() {
            List list = this.f19408oOooOoOooO;
            if (list != null) {
                return new O00ooO00oo(list, this.f19409oOooooOooo);
            }
            throw new IllegalStateException("Missing required properties: files");
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOOoooOOoo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.oOOoooOOoo.oOooOoOooO mo19360oOooooOooo(List list) {
            if (list == null) {
                throw new NullPointerException("Null files");
            }
            this.f19408oOooOoOooO = list;
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.oOOoooOOoo) {
            AbstractC6781OoOoOoOo.oOOoooOOoo oooooooooo = (AbstractC6781OoOoOoOo.oOOoooOOoo) obj;
            if (this.f19406oOooOoOooO.equals(oooooooooo.mo19357oOooooOooo()) && ((str = this.f19407oOooooOooo) != null ? str.equals(oooooooooo.mo19356oOoOoOoO()) : oooooooooo.mo19356oOoOoOoO() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f19406oOooOoOooO.hashCode() ^ 1000003) * 1000003;
        String str = this.f19407oOooooOooo;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String mo19356oOoOoOoO() {
        return this.f19407oOooooOooo;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public List mo19357oOooooOooo() {
        return this.f19406oOooOoOooO;
    }

    public String toString() {
        return "FilesPayload{files=" + this.f19406oOooOoOooO + ", orgId=" + this.f19407oOooooOooo + "}";
    }

    public O00ooO00oo(List list, String str) {
        this.f19406oOooOoOooO = list;
        this.f19407oOooooOooo = str;
    }
}
