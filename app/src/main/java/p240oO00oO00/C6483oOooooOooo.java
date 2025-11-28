package p240oO00oO00;

import p240oO00oO00.O00ooO00oo;

/* renamed from: oO00ʠoO00๋ʠ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6483oOooooOooo extends O00ooO00oo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O00ooO00oo.EnumC6480oOooooOooo f17872oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f17873oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f17874oOooooOooo;

    /* renamed from: oO00ʠoO00๋ʠ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
    public static final class C0700oOooooOooo extends O00ooO00oo.oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public byte f17875oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public O00ooO00oo.EnumC6480oOooooOooo f17876oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f17877oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public long f17878oOooooOooo;

        @Override // p240oO00oO00.O00ooO00oo.oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public O00ooO00oo.oOooOoOooO mo17833oOOoooOOoo(long j) {
            this.f17878oOooooOooo = j;
            this.f17875oOOoooOOoo = (byte) (this.f17875oOOoooOOoo | 1);
            return this;
        }

        @Override // p240oO00oO00.O00ooO00oo.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public O00ooO00oo.oOooOoOooO mo17834oOoOoOoO(String str) {
            this.f17877oOooOoOooO = str;
            return this;
        }

        @Override // p240oO00oO00.O00ooO00oo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public O00ooO00oo mo17835oOooOoOooO() {
            if (this.f17875oOOoooOOoo == 1) {
                return new C6483oOooooOooo(this.f17877oOooOoOooO, this.f17878oOooooOooo, this.f17876oOoOoOoO);
            }
            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
        }

        @Override // p240oO00oO00.O00ooO00oo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public O00ooO00oo.oOooOoOooO mo17836oOooooOooo(O00ooO00oo.EnumC6480oOooooOooo enumC6480oOooooOooo) {
            this.f17876oOoOoOoO = enumC6480oOooooOooo;
            return this;
        }
    }

    public boolean equals(Object obj) {
        O00ooO00oo.EnumC6480oOooooOooo enumC6480oOooooOooo;
        if (obj == this) {
            return true;
        }
        if (obj instanceof O00ooO00oo) {
            O00ooO00oo o00ooO00oo = (O00ooO00oo) obj;
            String str = this.f17873oOooOoOooO;
            if (str != null ? str.equals(o00ooO00oo.mo17831oOoOoOoO()) : o00ooO00oo.mo17831oOoOoOoO() == null) {
                if (this.f17874oOooooOooo == o00ooO00oo.mo17830oOOoooOOoo() && ((enumC6480oOooooOooo = this.f17872oOoOoOoO) != null ? enumC6480oOooooOooo.equals(o00ooO00oo.mo17832oOooooOooo()) : o00ooO00oo.mo17832oOooooOooo() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f17873oOooOoOooO;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f17874oOooooOooo;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        O00ooO00oo.EnumC6480oOooooOooo enumC6480oOooooOooo = this.f17872oOoOoOoO;
        return i ^ (enumC6480oOooooOooo != null ? enumC6480oOooooOooo.hashCode() : 0);
    }

    @Override // p240oO00oO00.O00ooO00oo
    /* renamed from: oOOooşoOOooವş */
    public long mo17830oOOoooOOoo() {
        return this.f17874oOooooOooo;
    }

    @Override // p240oO00oO00.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo17831oOoOoOoO() {
        return this.f17873oOooOoOooO;
    }

    @Override // p240oO00oO00.O00ooO00oo
    /* renamed from: oOoooĚoOoooюĚ */
    public O00ooO00oo.EnumC6480oOooooOooo mo17832oOooooOooo() {
        return this.f17872oOoOoOoO;
    }

    public String toString() {
        return "TokenResult{token=" + this.f17873oOooOoOooO + ", tokenExpirationTimestamp=" + this.f17874oOooooOooo + ", responseCode=" + this.f17872oOoOoOoO + "}";
    }

    public C6483oOooooOooo(String str, long j, O00ooO00oo.EnumC6480oOooooOooo enumC6480oOooooOooo) {
        this.f17873oOooOoOooO = str;
        this.f17874oOooooOooo = j;
        this.f17872oOoOoOoO = enumC6480oOooooOooo;
    }
}
