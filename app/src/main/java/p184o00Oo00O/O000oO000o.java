package p184o00Oo00O;

import java.util.Arrays;

/* renamed from: o00Oɝo00Oඉɝ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O000oO000o {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f16231O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean f16232oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f16233oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public oOooOoOooO f16234oOooOoOooO = new oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOooOoOooO f16235oOooooOooo = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public long f16230O000oO000o = -9223372036854775807L;

    /* renamed from: o00Oɝo00Oඉɝ.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public long f16236O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public long f16237O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final boolean[] f16238O0O0oO0O0o = new boolean[15];

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public int f16239O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public long f16240oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public long f16241oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public long f16242oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public long f16243oOooooOooo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static int m16176oOoOoOoO(long j) {
            return (int) (j % 15);
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean m16177O000oO000o() {
            return this.f16240oOOoooOOoo > 15 && this.f16239O0OOoO0OOo == 0;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public void m16178O00ooO00oo(long j) {
            long j2 = this.f16240oOOoooOOoo;
            if (j2 == 0) {
                this.f16242oOooOoOooO = j;
            } else if (j2 == 1) {
                long j3 = j - this.f16242oOooOoOooO;
                this.f16243oOooooOooo = j3;
                this.f16237O00ooO00oo = j3;
                this.f16236O000oO000o = 1L;
            } else {
                long j4 = j - this.f16241oOoOoOoO;
                int iM16176oOoOoOoO = m16176oOoOoOoO(j2);
                if (Math.abs(j4 - this.f16243oOooooOooo) <= 1000000) {
                    this.f16236O000oO000o++;
                    this.f16237O00ooO00oo += j4;
                    boolean[] zArr = this.f16238O0O0oO0O0o;
                    if (zArr[iM16176oOoOoOoO]) {
                        zArr[iM16176oOoOoOoO] = false;
                        this.f16239O0OOoO0OOo--;
                    }
                } else {
                    boolean[] zArr2 = this.f16238O0O0oO0O0o;
                    if (!zArr2[iM16176oOoOoOoO]) {
                        zArr2[iM16176oOoOoOoO] = true;
                        this.f16239O0OOoO0OOo++;
                    }
                }
            }
            this.f16240oOOoooOOoo++;
            this.f16241oOoOoOoO = j;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public void m16179O0O0oO0O0o() {
            this.f16240oOOoooOOoo = 0L;
            this.f16236O000oO000o = 0L;
            this.f16237O00ooO00oo = 0L;
            this.f16239O0OOoO0OOo = 0;
            Arrays.fill(this.f16238O0O0oO0O0o, false);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean m16180oOOoooOOoo() {
            long j = this.f16240oOOoooOOoo;
            if (j == 0) {
                return false;
            }
            return this.f16238O0O0oO0O0o[m16176oOoOoOoO(j - 1)];
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public long m16181oOooOoOooO() {
            long j = this.f16236O000oO000o;
            if (j == 0) {
                return 0L;
            }
            return this.f16237O00ooO00oo / j;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public long m16182oOooooOooo() {
            return this.f16237O00ooO00oo;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m16169O000oO000o() {
        return this.f16234oOooOoOooO.m16177O000oO000o();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m16170O00ooO00oo(long j) {
        this.f16234oOooOoOooO.m16178O00ooO00oo(j);
        if (this.f16234oOooOoOooO.m16177O000oO000o() && !this.f16232oOOoooOOoo) {
            this.f16233oOoOoOoO = false;
        } else if (this.f16230O000oO000o != -9223372036854775807L) {
            if (!this.f16233oOoOoOoO || this.f16235oOooooOooo.m16180oOOoooOOoo()) {
                this.f16235oOooooOooo.m16179O0O0oO0O0o();
                this.f16235oOooooOooo.m16178O00ooO00oo(this.f16230O000oO000o);
            }
            this.f16233oOoOoOoO = true;
            this.f16235oOooooOooo.m16178O00ooO00oo(j);
        }
        if (this.f16233oOoOoOoO && this.f16235oOooooOooo.m16177O000oO000o()) {
            oOooOoOooO oooooooooo = this.f16234oOooOoOooO;
            this.f16234oOooOoOooO = this.f16235oOooooOooo;
            this.f16235oOooooOooo = oooooooooo;
            this.f16233oOoOoOoO = false;
            this.f16232oOOoooOOoo = false;
        }
        this.f16230O000oO000o = j;
        this.f16231O00ooO00oo = this.f16234oOooOoOooO.m16177O000oO000o() ? 0 : this.f16231O00ooO00oo + 1;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m16171O0O0oO0O0o() {
        this.f16234oOooOoOooO.m16179O0O0oO0O0o();
        this.f16235oOooooOooo.m16179O0O0oO0O0o();
        this.f16233oOoOoOoO = false;
        this.f16230O000oO000o = -9223372036854775807L;
        this.f16231O00ooO00oo = 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long m16172oOOoooOOoo() {
        if (m16169O000oO000o()) {
            return this.f16234oOooOoOooO.m16182oOooooOooo();
        }
        return -9223372036854775807L;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m16173oOoOoOoO() {
        return this.f16231O00ooO00oo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long m16174oOooOoOooO() {
        if (m16169O000oO000o()) {
            return this.f16234oOooOoOooO.m16181oOooOoOooO();
        }
        return -9223372036854775807L;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public float m16175oOooooOooo() {
        if (m16169O000oO000o()) {
            return (float) (1.0E9d / this.f16234oOooOoOooO.m16181oOooOoOooO());
        }
        return -1.0f;
    }
}
