package p312ooOOOooOOO;

import p312ooOOOooOOO.Oo00oOo00o;

/* renamed from: ooOOOȁooOOOԚȁ.O0o0oůO0o0oͻů */
/* loaded from: classes4.dex */
public final class C6627O0o0oO0o0o extends Oo00oOo00o {

    /* renamed from: oOooOęoOooOၑę */
    public final Oo00oOo00o.oOoOoOoO f18734oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final Oo00oOo00o.EnumC6637oOooooOooo f18735oOooooOooo;

    /* renamed from: ooOOOȁooOOOԚȁ.O0o0oůO0o0oͻů$oOoooĚoOoooюĚ */
    public static final class C6628oOooooOooo extends Oo00oOo00o.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public Oo00oOo00o.oOoOoOoO f18736oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public Oo00oOo00o.EnumC6637oOooooOooo f18737oOooooOooo;

        @Override // p312ooOOOooOOO.Oo00oOo00o.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public Oo00oOo00o.oOooOoOooO mo18719oOoOoOoO(Oo00oOo00o.oOoOoOoO oooooooo) {
            this.f18736oOooOoOooO = oooooooo;
            return this;
        }

        @Override // p312ooOOOooOOO.Oo00oOo00o.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public Oo00oOo00o mo18720oOooOoOooO() {
            return new C6627O0o0oO0o0o(this.f18736oOooOoOooO, this.f18737oOooooOooo);
        }

        @Override // p312ooOOOooOOO.Oo00oOo00o.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public Oo00oOo00o.oOooOoOooO mo18721oOooooOooo(Oo00oOo00o.EnumC6637oOooooOooo enumC6637oOooooOooo) {
            this.f18737oOooooOooo = enumC6637oOooooOooo;
            return this;
        }
    }

    public /* synthetic */ C6627O0o0oO0o0o(Oo00oOo00o.oOoOoOoO oooooooo, Oo00oOo00o.EnumC6637oOooooOooo enumC6637oOooooOooo, oOooOoOooO oooooooooo) {
        this(oooooooo, enumC6637oOooooOooo);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Oo00oOo00o) {
            Oo00oOo00o oo00oOo00o = (Oo00oOo00o) obj;
            Oo00oOo00o.oOoOoOoO oooooooo = this.f18734oOooOoOooO;
            if (oooooooo != null ? oooooooo.equals(oo00oOo00o.mo18717oOoOoOoO()) : oo00oOo00o.mo18717oOoOoOoO() == null) {
                Oo00oOo00o.EnumC6637oOooooOooo enumC6637oOooooOooo = this.f18735oOooooOooo;
                if (enumC6637oOooooOooo != null ? enumC6637oOooooOooo.equals(oo00oOo00o.mo18718oOooooOooo()) : oo00oOo00o.mo18718oOooooOooo() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Oo00oOo00o.oOoOoOoO oooooooo = this.f18734oOooOoOooO;
        int iHashCode = ((oooooooo == null ? 0 : oooooooo.hashCode()) ^ 1000003) * 1000003;
        Oo00oOo00o.EnumC6637oOooooOooo enumC6637oOooooOooo = this.f18735oOooooOooo;
        return iHashCode ^ (enumC6637oOooooOooo != null ? enumC6637oOooooOooo.hashCode() : 0);
    }

    @Override // p312ooOOOooOOO.Oo00oOo00o
    /* renamed from: oOoOŞoOoO๓Ş */
    public Oo00oOo00o.oOoOoOoO mo18717oOoOoOoO() {
        return this.f18734oOooOoOooO;
    }

    @Override // p312ooOOOooOOO.Oo00oOo00o
    /* renamed from: oOoooĚoOoooюĚ */
    public Oo00oOo00o.EnumC6637oOooooOooo mo18718oOooooOooo() {
        return this.f18735oOooooOooo;
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f18734oOooOoOooO + ", mobileSubtype=" + this.f18735oOooooOooo + "}";
    }

    public C6627O0o0oO0o0o(Oo00oOo00o.oOoOoOoO oooooooo, Oo00oOo00o.EnumC6637oOooooOooo enumC6637oOooooOooo) {
        this.f18734oOooOoOooO = oooooooo;
        this.f18735oOooooOooo = enumC6637oOooooOooo;
    }
}
