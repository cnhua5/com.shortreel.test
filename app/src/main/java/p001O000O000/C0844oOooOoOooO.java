package p001O000O000;

import p001O000O000.oOOoooOOoo;
import p001O000O000.oOoOoOoO;

/* renamed from: O000ʟO000ǖʟ.oOooOęoOooOၑę */
/* loaded from: classes5.dex */
public final class C0844oOooOoOooO extends oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š */
    public final String f9O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final long f10O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final long f11O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final String f12O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş */
    public final String f13oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final oOoOoOoO.oOooOoOooO f14oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final String f15oOooooOooo;

    /* renamed from: O000ʟO000ǖʟ.oOooOęoOooOၑę$oOoooĚoOoooюĚ */
    public static final class oOooooOooo extends oOOoooOOoo.oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š */
        public long f16O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public long f17O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public String f18O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public byte f19O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş */
        public String f20oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public String f21oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public String f22oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public oOoOoOoO.oOooOoOooO f23oOooooOooo;

        public /* synthetic */ oOooooOooo(oOOoooOOoo oooooooooo, C0000oOooOoOooO c0000oOooOoOooO) {
            this(oooooooooo);
        }

        @Override // p001O000O000.oOOoooOOoo.oOooOoOooO
        /* renamed from: O000oŠO000o͗Š */
        public oOOoooOOoo.oOooOoOooO mo21O000oO000o(String str) {
            this.f18O0O0oO0O0o = str;
            return this;
        }

        @Override // p001O000O000.oOOoooOOoo.oOooOoOooO
        /* renamed from: O00ooťO00ooӂť */
        public oOOoooOOoo.oOooOoOooO mo22O00ooO00oo(String str) {
            this.f20oOOoooOOoo = str;
            return this;
        }

        @Override // p001O000O000.oOOoooOOoo.oOooOoOooO
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public oOOoooOOoo.oOooOoOooO mo23O0O0oO0O0o(oOoOoOoO.oOooOoOooO oooooooooo) {
            if (oooooooooo == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f23oOooooOooo = oooooooooo;
            return this;
        }

        @Override // p001O000O000.oOOoooOOoo.oOooOoOooO
        /* renamed from: O0OOoŨO0OOoચŨ */
        public oOOoooOOoo.oOooOoOooO mo24O0OOoO0OOo(long j) {
            this.f17O00ooO00oo = j;
            this.f19O0OOoO0OOo = (byte) (this.f19O0OOoO0OOo | 2);
            return this;
        }

        @Override // p001O000O000.oOOoooOOoo.oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public oOOoooOOoo.oOooOoOooO mo25oOOoooOOoo(String str) {
            this.f22oOooOoOooO = str;
            return this;
        }

        @Override // p001O000O000.oOOoooOOoo.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public oOOoooOOoo.oOooOoOooO mo26oOoOoOoO(long j) {
            this.f16O000oO000o = j;
            this.f19O0OOoO0OOo = (byte) (this.f19O0OOoO0OOo | 1);
            return this;
        }

        @Override // p001O000O000.oOOoooOOoo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public oOOoooOOoo mo27oOooOoOooO() {
            if (this.f19O0OOoO0OOo == 3 && this.f23oOooooOooo != null) {
                return new C0844oOooOoOooO(this.f22oOooOoOooO, this.f23oOooooOooo, this.f21oOoOoOoO, this.f20oOOoooOOoo, this.f16O000oO000o, this.f17O00ooO00oo, this.f18O0O0oO0O0o);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f23oOooooOooo == null) {
                sb.append(" registrationStatus");
            }
            if ((this.f19O0OOoO0OOo & 1) == 0) {
                sb.append(" expiresInSecs");
            }
            if ((this.f19O0OOoO0OOo & 2) == 0) {
                sb.append(" tokenCreationEpochInSecs");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p001O000O000.oOOoooOOoo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public oOOoooOOoo.oOooOoOooO mo28oOooooOooo(String str) {
            this.f21oOoOoOoO = str;
            return this;
        }

        public oOooooOooo() {
        }

        public oOooooOooo(oOOoooOOoo oooooooooo) {
            this.f22oOooOoOooO = oooooooooo.mo18oOOoooOOoo();
            this.f23oOooooOooo = oooooooooo.mo4O0O0oO0O0o();
            this.f21oOoOoOoO = oooooooooo.mo20oOooooOooo();
            this.f20oOOoooOOoo = oooooooooo.mo3O00ooO00oo();
            this.f16O000oO000o = oooooooooo.mo19oOoOoOoO();
            this.f17O00ooO00oo = oooooooooo.mo5O0OOoO0OOo();
            this.f18O0O0oO0O0o = oooooooooo.mo2O000oO000o();
            this.f19O0OOoO0OOo = (byte) 3;
        }
    }

    public /* synthetic */ C0844oOooOoOooO(String str, oOoOoOoO.oOooOoOooO oooooooooo, String str2, String str3, long j, long j2, String str4, C0000oOooOoOooO c0000oOooOoOooO) {
        this(str, oooooooooo, str2, str3, j, j2, str4);
    }

    @Override // p001O000O000.oOOoooOOoo
    /* renamed from: O000oŠO000o͗Š */
    public String mo2O000oO000o() {
        return this.f12O0OOoO0OOo;
    }

    @Override // p001O000O000.oOOoooOOoo
    /* renamed from: O00ooťO00ooӂť */
    public String mo3O00ooO00oo() {
        return this.f9O000oO000o;
    }

    @Override // p001O000O000.oOOoooOOoo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public oOoOoOoO.oOooOoOooO mo4O0O0oO0O0o() {
        return this.f14oOoOoOoO;
    }

    @Override // p001O000O000.oOOoooOOoo
    /* renamed from: O0OOoŨO0OOoચŨ */
    public long mo5O0OOoO0OOo() {
        return this.f11O0O0oO0O0o;
    }

    @Override // p001O000O000.oOOoooOOoo
    /* renamed from: O0oO0űO0oO0ƙű */
    public oOOoooOOoo.oOooOoOooO mo11O0oO0O0oO0() {
        return new oOooooOooo(this);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof oOOoooOOoo) {
            oOOoooOOoo oooooooooo = (oOOoooOOoo) obj;
            String str4 = this.f15oOooooOooo;
            if (str4 != null ? str4.equals(oooooooooo.mo18oOOoooOOoo()) : oooooooooo.mo18oOOoooOOoo() == null) {
                if (this.f14oOoOoOoO.equals(oooooooooo.mo4O0O0oO0O0o()) && ((str = this.f13oOOoooOOoo) != null ? str.equals(oooooooooo.mo20oOooooOooo()) : oooooooooo.mo20oOooooOooo() == null) && ((str2 = this.f9O000oO000o) != null ? str2.equals(oooooooooo.mo3O00ooO00oo()) : oooooooooo.mo3O00ooO00oo() == null) && this.f10O00ooO00oo == oooooooooo.mo19oOoOoOoO() && this.f11O0O0oO0O0o == oooooooooo.mo5O0OOoO0OOo() && ((str3 = this.f12O0OOoO0OOo) != null ? str3.equals(oooooooooo.mo2O000oO000o()) : oooooooooo.mo2O000oO000o() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f15oOooooOooo;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f14oOoOoOoO.hashCode()) * 1000003;
        String str2 = this.f13oOOoooOOoo;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f9O000oO000o;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f10O00ooO00oo;
        int i = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f11O0O0oO0O0o;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.f12O0OOoO0OOo;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // p001O000O000.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş */
    public String mo18oOOoooOOoo() {
        return this.f15oOooooOooo;
    }

    @Override // p001O000O000.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public long mo19oOoOoOoO() {
        return this.f10O00ooO00oo;
    }

    @Override // p001O000O000.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public String mo20oOooooOooo() {
        return this.f13oOOoooOOoo;
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f15oOooooOooo + ", registrationStatus=" + this.f14oOoOoOoO + ", authToken=" + this.f13oOOoooOOoo + ", refreshToken=" + this.f9O000oO000o + ", expiresInSecs=" + this.f10O00ooO00oo + ", tokenCreationEpochInSecs=" + this.f11O0O0oO0O0o + ", fisError=" + this.f12O0OOoO0OOo + "}";
    }

    public C0844oOooOoOooO(String str, oOoOoOoO.oOooOoOooO oooooooooo, String str2, String str3, long j, long j2, String str4) {
        this.f15oOooooOooo = str;
        this.f14oOoOoOoO = oooooooooo;
        this.f13oOOoooOOoo = str2;
        this.f9O000oO000o = str3;
        this.f10O00ooO00oo = j;
        this.f11O0O0oO0O0o = j2;
        this.f12O0OOoO0OOo = str4;
    }
}
