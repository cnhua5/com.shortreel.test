package p324ooo0ooo0;

/* renamed from: ooo0ȇooo0एȇ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final oOoOoOoO f19126oOoOoOoO = new oOooOoOooO().m19055oOooOoOooO();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f19127oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final EnumC6683oOooooOooo f19128oOooooOooo;

    /* renamed from: ooo0ȇooo0एȇ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public long f19129oOooOoOooO = 0;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public EnumC6683oOooooOooo f19130oOooooOooo = EnumC6683oOooooOooo.REASON_UNKNOWN;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public oOooOoOooO m19054oOoOoOoO(EnumC6683oOooooOooo enumC6683oOooooOooo) {
            this.f19130oOooooOooo = enumC6683oOooooOooo;
            return this;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOoOoOoO m19055oOooOoOooO() {
            return new oOoOoOoO(this.f19129oOooOoOooO, this.f19130oOooooOooo);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public oOooOoOooO m19056oOooooOooo(long j) {
            this.f19129oOooOoOooO = j;
            return this;
        }
    }

    /* renamed from: ooo0ȇooo0एȇ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public enum EnumC6683oOooooOooo implements p223o0oO0o0oO0.oOoOoOoO {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        EnumC6683oOooooOooo(int i) {
            this.number_ = i;
        }

        @Override // p223o0oO0o0oO0.oOoOoOoO
        public int getNumber() {
            return this.number_;
        }
    }

    public oOoOoOoO(long j, EnumC6683oOooooOooo enumC6683oOooooOooo) {
        this.f19127oOooOoOooO = j;
        this.f19128oOooooOooo = enumC6683oOooooOooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static oOooOoOooO m19051oOoOoOoO() {
        return new oOooOoOooO();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long m19052oOooOoOooO() {
        return this.f19127oOooOoOooO;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public EnumC6683oOooooOooo m19053oOooooOooo() {
        return this.f19128oOooooOooo;
    }
}
