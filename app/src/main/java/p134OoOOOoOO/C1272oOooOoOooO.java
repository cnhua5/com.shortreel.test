package p134OoOOOoOO;

import p134OoOOOoOO.O0o00O0o00;

/* renamed from: OoOOʝOoOOǹʝ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1272oOooOoOooO extends O0o00O0o00 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f3851oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f3852oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f3853oOooooOooo;

    /* renamed from: OoOOʝOoOOǹʝ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static final class oOooooOooo extends O0o00O0o00.oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public Long f3854oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f3855oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Long f3856oOooooOooo;

        @Override // p134OoOOOoOO.O0o00O0o00.oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public O0o00O0o00.oOooOoOooO mo3214oOOoooOOoo(long j) {
            this.f3856oOooooOooo = Long.valueOf(j);
            return this;
        }

        @Override // p134OoOOOoOO.O0o00O0o00.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public O0o00O0o00.oOooOoOooO mo3215oOoOoOoO(long j) {
            this.f3854oOoOoOoO = Long.valueOf(j);
            return this;
        }

        @Override // p134OoOOOoOO.O0o00O0o00.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public O0o00O0o00 mo3216oOooOoOooO() {
            String str = "";
            if (this.f3855oOooOoOooO == null) {
                str = " token";
            }
            if (this.f3856oOooooOooo == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f3854oOoOoOoO == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new C1272oOooOoOooO(this.f3855oOooOoOooO, this.f3856oOooooOooo.longValue(), this.f3854oOoOoOoO.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p134OoOOOoOO.O0o00O0o00.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public O0o00O0o00.oOooOoOooO mo3217oOooooOooo(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f3855oOooOoOooO = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O0o00O0o00) {
            O0o00O0o00 o0o00O0o00 = (O0o00O0o00) obj;
            if (this.f3852oOooOoOooO.equals(o0o00O0o00.mo3213oOooooOooo()) && this.f3853oOooooOooo == o0o00O0o00.mo3211oOOoooOOoo() && this.f3851oOoOoOoO == o0o00O0o00.mo3212oOoOoOoO()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f3852oOooOoOooO.hashCode() ^ 1000003) * 1000003;
        long j = this.f3853oOooooOooo;
        long j2 = this.f3851oOoOoOoO;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    @Override // p134OoOOOoOO.O0o00O0o00
    /* renamed from: oOOooşoOOooವş */
    public long mo3211oOOoooOOoo() {
        return this.f3853oOooooOooo;
    }

    @Override // p134OoOOOoOO.O0o00O0o00
    /* renamed from: oOoOŞoOoO๓Ş */
    public long mo3212oOoOoOoO() {
        return this.f3851oOoOoOoO;
    }

    @Override // p134OoOOOoOO.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    public String mo3213oOooooOooo() {
        return this.f3852oOooOoOooO;
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f3852oOooOoOooO + ", tokenExpirationTimestamp=" + this.f3853oOooooOooo + ", tokenCreationTimestamp=" + this.f3851oOoOoOoO + "}";
    }

    public C1272oOooOoOooO(String str, long j, long j2) {
        this.f3852oOooOoOooO = str;
        this.f3853oOooooOooo = j;
        this.f3851oOoOoOoO = j2;
    }
}
