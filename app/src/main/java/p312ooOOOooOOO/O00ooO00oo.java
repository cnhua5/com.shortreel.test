package p312ooOOOooOOO;

import p312ooOOOooOOO.AbstractC6632O0oOoO0oOo;

/* renamed from: ooOOOȁooOOOԚȁ.O00ooťO00ooӂť */
/* loaded from: classes4.dex */
public final class O00ooO00oo extends AbstractC6632O0oOoO0oOo {

    /* renamed from: oOooOęoOooOၑę */
    public final AbstractC6635O0oooO0ooo f18689oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final AbstractC6632O0oOoO0oOo.EnumC6633oOooooOooo f18690oOooooOooo;

    /* renamed from: ooOOOȁooOOOԚȁ.O00ooťO00ooӂť$oOoooĚoOoooюĚ */
    public static final class C6619oOooooOooo extends AbstractC6632O0oOoO0oOo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public AbstractC6635O0oooO0ooo f18691oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public AbstractC6632O0oOoO0oOo.EnumC6633oOooooOooo f18692oOooooOooo;

        @Override // p312ooOOOooOOO.AbstractC6632O0oOoO0oOo.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public AbstractC6632O0oOoO0oOo.oOooOoOooO mo18668oOoOoOoO(AbstractC6632O0oOoO0oOo.EnumC6633oOooooOooo enumC6633oOooooOooo) {
            this.f18692oOooooOooo = enumC6633oOooooOooo;
            return this;
        }

        @Override // p312ooOOOooOOO.AbstractC6632O0oOoO0oOo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public AbstractC6632O0oOoO0oOo mo18669oOooOoOooO() {
            return new O00ooO00oo(this.f18691oOooOoOooO, this.f18692oOooooOooo);
        }

        @Override // p312ooOOOooOOO.AbstractC6632O0oOoO0oOo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public AbstractC6632O0oOoO0oOo.oOooOoOooO mo18670oOooooOooo(AbstractC6635O0oooO0ooo abstractC6635O0oooO0ooo) {
            this.f18691oOooOoOooO = abstractC6635O0oooO0ooo;
            return this;
        }
    }

    public /* synthetic */ O00ooO00oo(AbstractC6635O0oooO0ooo abstractC6635O0oooO0ooo, AbstractC6632O0oOoO0oOo.EnumC6633oOooooOooo enumC6633oOooooOooo, oOooOoOooO oooooooooo) {
        this(abstractC6635O0oooO0ooo, enumC6633oOooooOooo);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6632O0oOoO0oOo) {
            AbstractC6632O0oOoO0oOo abstractC6632O0oOoO0oOo = (AbstractC6632O0oOoO0oOo) obj;
            AbstractC6635O0oooO0ooo abstractC6635O0oooO0ooo = this.f18689oOooOoOooO;
            if (abstractC6635O0oooO0ooo != null ? abstractC6635O0oooO0ooo.equals(abstractC6632O0oOoO0oOo.mo18667oOooooOooo()) : abstractC6632O0oOoO0oOo.mo18667oOooooOooo() == null) {
                AbstractC6632O0oOoO0oOo.EnumC6633oOooooOooo enumC6633oOooooOooo = this.f18690oOooooOooo;
                if (enumC6633oOooooOooo != null ? enumC6633oOooooOooo.equals(abstractC6632O0oOoO0oOo.mo18666oOoOoOoO()) : abstractC6632O0oOoO0oOo.mo18666oOoOoOoO() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC6635O0oooO0ooo abstractC6635O0oooO0ooo = this.f18689oOooOoOooO;
        int iHashCode = ((abstractC6635O0oooO0ooo == null ? 0 : abstractC6635O0oooO0ooo.hashCode()) ^ 1000003) * 1000003;
        AbstractC6632O0oOoO0oOo.EnumC6633oOooooOooo enumC6633oOooooOooo = this.f18690oOooooOooo;
        return iHashCode ^ (enumC6633oOooooOooo != null ? enumC6633oOooooOooo.hashCode() : 0);
    }

    @Override // p312ooOOOooOOO.AbstractC6632O0oOoO0oOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public AbstractC6632O0oOoO0oOo.EnumC6633oOooooOooo mo18666oOoOoOoO() {
        return this.f18690oOooooOooo;
    }

    @Override // p312ooOOOooOOO.AbstractC6632O0oOoO0oOo
    /* renamed from: oOoooĚoOoooюĚ */
    public AbstractC6635O0oooO0ooo mo18667oOooooOooo() {
        return this.f18689oOooOoOooO;
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f18689oOooOoOooO + ", productIdOrigin=" + this.f18690oOooooOooo + "}";
    }

    public O00ooO00oo(AbstractC6635O0oooO0ooo abstractC6635O0oooO0ooo, AbstractC6632O0oOoO0oOo.EnumC6633oOooooOooo enumC6633oOooooOooo) {
        this.f18689oOooOoOooO = abstractC6635O0oooO0ooo;
        this.f18690oOooooOooo = enumC6633oOooooOooo;
    }
}
