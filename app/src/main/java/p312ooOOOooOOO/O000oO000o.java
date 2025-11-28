package p312ooOOOooOOO;

import p312ooOOOooOOO.AbstractC6630O0oOOO0oOO;

/* renamed from: ooOOOȁooOOOԚȁ.O000oŠO000o͗Š */
/* loaded from: classes4.dex */
public final class O000oO000o extends AbstractC6630O0oOOO0oOO {

    /* renamed from: oOooOęoOooOၑę */
    public final AbstractC6630O0oOOO0oOO.EnumC6631oOooooOooo f18685oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final AbstractC6640oOooOoOooO f18686oOooooOooo;

    /* renamed from: ooOOOȁooOOOԚȁ.O000oŠO000o͗Š$oOoooĚoOoooюĚ */
    public static final class C6618oOooooOooo extends AbstractC6630O0oOOO0oOO.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public AbstractC6630O0oOOO0oOO.EnumC6631oOooooOooo f18687oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public AbstractC6640oOooOoOooO f18688oOooooOooo;

        @Override // p312ooOOOooOOO.AbstractC6630O0oOOO0oOO.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public AbstractC6630O0oOOO0oOO.oOooOoOooO mo18663oOoOoOoO(AbstractC6630O0oOOO0oOO.EnumC6631oOooooOooo enumC6631oOooooOooo) {
            this.f18687oOooOoOooO = enumC6631oOooooOooo;
            return this;
        }

        @Override // p312ooOOOooOOO.AbstractC6630O0oOOO0oOO.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public AbstractC6630O0oOOO0oOO mo18664oOooOoOooO() {
            return new O000oO000o(this.f18687oOooOoOooO, this.f18688oOooooOooo);
        }

        @Override // p312ooOOOooOOO.AbstractC6630O0oOOO0oOO.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public AbstractC6630O0oOOO0oOO.oOooOoOooO mo18665oOooooOooo(AbstractC6640oOooOoOooO abstractC6640oOooOoOooO) {
            this.f18688oOooooOooo = abstractC6640oOooOoOooO;
            return this;
        }
    }

    public /* synthetic */ O000oO000o(AbstractC6630O0oOOO0oOO.EnumC6631oOooooOooo enumC6631oOooooOooo, AbstractC6640oOooOoOooO abstractC6640oOooOoOooO, oOooOoOooO oooooooooo) {
        this(enumC6631oOooooOooo, abstractC6640oOooOoOooO);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6630O0oOOO0oOO) {
            AbstractC6630O0oOOO0oOO abstractC6630O0oOOO0oOO = (AbstractC6630O0oOOO0oOO) obj;
            AbstractC6630O0oOOO0oOO.EnumC6631oOooooOooo enumC6631oOooooOooo = this.f18685oOooOoOooO;
            if (enumC6631oOooooOooo != null ? enumC6631oOooooOooo.equals(abstractC6630O0oOOO0oOO.mo18661oOoOoOoO()) : abstractC6630O0oOOO0oOO.mo18661oOoOoOoO() == null) {
                AbstractC6640oOooOoOooO abstractC6640oOooOoOooO = this.f18686oOooooOooo;
                if (abstractC6640oOooOoOooO != null ? abstractC6640oOooOoOooO.equals(abstractC6630O0oOOO0oOO.mo18662oOooooOooo()) : abstractC6630O0oOOO0oOO.mo18662oOooooOooo() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC6630O0oOOO0oOO.EnumC6631oOooooOooo enumC6631oOooooOooo = this.f18685oOooOoOooO;
        int iHashCode = ((enumC6631oOooooOooo == null ? 0 : enumC6631oOooooOooo.hashCode()) ^ 1000003) * 1000003;
        AbstractC6640oOooOoOooO abstractC6640oOooOoOooO = this.f18686oOooooOooo;
        return iHashCode ^ (abstractC6640oOooOoOooO != null ? abstractC6640oOooOoOooO.hashCode() : 0);
    }

    @Override // p312ooOOOooOOO.AbstractC6630O0oOOO0oOO
    /* renamed from: oOoOŞoOoO๓Ş */
    public AbstractC6630O0oOOO0oOO.EnumC6631oOooooOooo mo18661oOoOoOoO() {
        return this.f18685oOooOoOooO;
    }

    @Override // p312ooOOOooOOO.AbstractC6630O0oOOO0oOO
    /* renamed from: oOoooĚoOoooюĚ */
    public AbstractC6640oOooOoOooO mo18662oOooooOooo() {
        return this.f18686oOooooOooo;
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f18685oOooOoOooO + ", androidClientInfo=" + this.f18686oOooooOooo + "}";
    }

    public O000oO000o(AbstractC6630O0oOOO0oOO.EnumC6631oOooooOooo enumC6631oOooooOooo, AbstractC6640oOooOoOooO abstractC6640oOooOoOooO) {
        this.f18685oOooOoOooO = enumC6631oOooooOooo;
        this.f18686oOooooOooo = abstractC6640oOooOoOooO;
    }
}
