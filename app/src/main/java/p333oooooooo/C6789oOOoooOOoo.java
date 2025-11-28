package p333oooooooo;

import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.oOOooşoOOooವş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6789oOOoooOOoo extends AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f19625oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f19626oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f19627oOooooOooo;

    /* renamed from: ooooɶooooΧɶ.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6790oOooooOooo extends AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO.AbstractC0740oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public String f19628oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f19629oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f19630oOooooOooo;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO.AbstractC0740oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO.AbstractC0740oOooOoOooO mo19655oOOoooOOoo(String str) {
            if (str == null) {
                throw new NullPointerException("Null libraryName");
            }
            this.f19630oOooooOooo = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO.AbstractC0740oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO.AbstractC0740oOooOoOooO mo19656oOoOoOoO(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildId");
            }
            this.f19628oOoOoOoO = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO.AbstractC0740oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO mo19657oOooOoOooO() {
            String str;
            String str2;
            String str3 = this.f19629oOooOoOooO;
            if (str3 != null && (str = this.f19630oOooooOooo) != null && (str2 = this.f19628oOoOoOoO) != null) {
                return new C6789oOOoooOOoo(str3, str, str2);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f19629oOooOoOooO == null) {
                sb.append(" arch");
            }
            if (this.f19630oOooooOooo == null) {
                sb.append(" libraryName");
            }
            if (this.f19628oOoOoOoO == null) {
                sb.append(" buildId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO.AbstractC0740oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO.AbstractC0740oOooOoOooO mo19658oOooooOooo(String str) {
            if (str == null) {
                throw new NullPointerException("Null arch");
            }
            this.f19629oOooOoOooO = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO) {
            AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO abstractC0739oOooOoOooO = (AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO) obj;
            if (this.f19626oOooOoOooO.equals(abstractC0739oOooOoOooO.mo19654oOooooOooo()) && this.f19627oOooooOooo.equals(abstractC0739oOooOoOooO.mo19652oOOoooOOoo()) && this.f19625oOoOoOoO.equals(abstractC0739oOooOoOooO.mo19653oOoOoOoO())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f19626oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19627oOooooOooo.hashCode()) * 1000003) ^ this.f19625oOoOoOoO.hashCode();
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public String mo19652oOOoooOOoo() {
        return this.f19627oOooooOooo;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo19653oOoOoOoO() {
        return this.f19625oOoOoOoO;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public String mo19654oOooooOooo() {
        return this.f19626oOooOoOooO;
    }

    public String toString() {
        return "BuildIdMappingForArch{arch=" + this.f19626oOooOoOooO + ", libraryName=" + this.f19627oOooooOooo + ", buildId=" + this.f19625oOoOoOoO + "}";
    }

    public C6789oOOoooOOoo(String str, String str2, String str3) {
        this.f19626oOooOoOooO = str;
        this.f19627oOooooOooo = str2;
        this.f19625oOoOoOoO = str3;
    }
}
