package p331oooooooo;

import java.util.Set;
import p331oooooooo.O00ooO00oo;

/* renamed from: ooooȏoooo࣢ȏ.oOoOŞoOoO๓Ş */
/* loaded from: classes4.dex */
public final class C6741oOoOoOoO extends O00ooO00oo.AbstractC6731oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Set f19394oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final long f19395oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final long f19396oOooooOooo;

    /* renamed from: ooooȏoooo࣢ȏ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ */
    public static final class C6742oOooooOooo extends O00ooO00oo.AbstractC6731oOooooOooo.oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş */
        public Set f19397oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public Long f19398oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public Long f19399oOooooOooo;

        @Override // p331oooooooo.O00ooO00oo.AbstractC6731oOooooOooo.oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public O00ooO00oo.AbstractC6731oOooooOooo.oOooOoOooO mo19321oOOoooOOoo(long j) {
            this.f19399oOooooOooo = Long.valueOf(j);
            return this;
        }

        @Override // p331oooooooo.O00ooO00oo.AbstractC6731oOooooOooo.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public O00ooO00oo.AbstractC6731oOooooOooo.oOooOoOooO mo19322oOoOoOoO(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f19397oOoOoOoO = set;
            return this;
        }

        @Override // p331oooooooo.O00ooO00oo.AbstractC6731oOooooOooo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public O00ooO00oo.AbstractC6731oOooooOooo mo19323oOooOoOooO() {
            String str = "";
            if (this.f19398oOooOoOooO == null) {
                str = " delta";
            }
            if (this.f19399oOooooOooo == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f19397oOoOoOoO == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new C6741oOoOoOoO(this.f19398oOooOoOooO.longValue(), this.f19399oOooooOooo.longValue(), this.f19397oOoOoOoO);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p331oooooooo.O00ooO00oo.AbstractC6731oOooooOooo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public O00ooO00oo.AbstractC6731oOooooOooo.oOooOoOooO mo19324oOooooOooo(long j) {
            this.f19398oOooOoOooO = Long.valueOf(j);
            return this;
        }
    }

    public /* synthetic */ C6741oOoOoOoO(long j, long j2, Set set, oOooOoOooO oooooooooo) {
        this(j, j2, set);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O00ooO00oo.AbstractC6731oOooooOooo) {
            O00ooO00oo.AbstractC6731oOooooOooo abstractC6731oOooooOooo = (O00ooO00oo.AbstractC6731oOooooOooo) obj;
            if (this.f19395oOooOoOooO == abstractC6731oOooooOooo.mo19320oOooooOooo() && this.f19396oOooooOooo == abstractC6731oOooooOooo.mo19318oOOoooOOoo() && this.f19394oOoOoOoO.equals(abstractC6731oOooooOooo.mo19319oOoOoOoO())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f19395oOooOoOooO;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.f19396oOooooOooo;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f19394oOoOoOoO.hashCode();
    }

    @Override // p331oooooooo.O00ooO00oo.AbstractC6731oOooooOooo
    /* renamed from: oOOooşoOOooವş */
    public long mo19318oOOoooOOoo() {
        return this.f19396oOooooOooo;
    }

    @Override // p331oooooooo.O00ooO00oo.AbstractC6731oOooooOooo
    /* renamed from: oOoOŞoOoO๓Ş */
    public Set mo19319oOoOoOoO() {
        return this.f19394oOoOoOoO;
    }

    @Override // p331oooooooo.O00ooO00oo.AbstractC6731oOooooOooo
    /* renamed from: oOoooĚoOoooюĚ */
    public long mo19320oOooooOooo() {
        return this.f19395oOooOoOooO;
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f19395oOooOoOooO + ", maxAllowedDelay=" + this.f19396oOooooOooo + ", flags=" + this.f19394oOoOoOoO + "}";
    }

    public C6741oOoOoOoO(long j, long j2, Set set) {
        this.f19395oOooOoOooO = j;
        this.f19396oOooooOooo = j2;
        this.f19394oOoOoOoO = set;
    }
}
