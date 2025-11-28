package p312ooOOOooOOO;

import p312ooOOOooOOO.O0ooO0oo;

/* renamed from: ooOOOȁooOOOԚȁ.O0OOoŨO0OOoચŨ */
/* loaded from: classes4.dex */
public final class O0OOoO0OOo extends O0ooO0oo {

    /* renamed from: oOooOęoOooOၑę */
    public final Integer f18697oOooOoOooO;

    /* renamed from: ooOOOȁooOOOԚȁ.O0OOoŨO0OOoચŨ$oOoooĚoOoooюĚ */
    public static final class C6621oOooooOooo extends O0ooO0oo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public Integer f18698oOooOoOooO;

        @Override // p312ooOOOooOOO.O0ooO0oo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public O0ooO0oo mo18677oOooOoOooO() {
            return new O0OOoO0OOo(this.f18698oOooOoOooO);
        }

        @Override // p312ooOOOooOOO.O0ooO0oo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public O0ooO0oo.oOooOoOooO mo18678oOooooOooo(Integer num) {
            this.f18698oOooOoOooO = num;
            return this;
        }
    }

    public /* synthetic */ O0OOoO0OOo(Integer num, oOooOoOooO oooooooooo) {
        this(num);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O0ooO0oo)) {
            return false;
        }
        Integer num = this.f18697oOooOoOooO;
        Integer numMo18676oOooooOooo = ((O0ooO0oo) obj).mo18676oOooooOooo();
        return num == null ? numMo18676oOooooOooo == null : num.equals(numMo18676oOooooOooo);
    }

    public int hashCode() {
        Integer num = this.f18697oOooOoOooO;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    @Override // p312ooOOOooOOO.O0ooO0oo
    /* renamed from: oOoooĚoOoooюĚ */
    public Integer mo18676oOooooOooo() {
        return this.f18697oOooOoOooO;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f18697oOooOoOooO + "}";
    }

    public O0OOoO0OOo(Integer num) {
        this.f18697oOooOoOooO = num;
    }
}
