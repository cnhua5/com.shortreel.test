package p325ooo0ooo0;

/* renamed from: ooo0ɴooo0นɴ.oOoooĚoOoooюĚ */
/* loaded from: classes5.dex */
public final class C6694oOooooOooo extends O0Oo0O0Oo0 {

    /* renamed from: O000oŠO000o͗Š */
    public final String f19211O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final long f19212O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public final String f19213oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final String f19214oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final String f19215oOooooOooo;

    public C6694oOooooOooo(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f19215oOooooOooo = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f19214oOoOoOoO = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f19213oOOoooOOoo = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f19211O000oO000o = str4;
        this.f19212O00ooO00oo = j;
    }

    @Override // p325ooo0ooo0.O0Oo0O0Oo0
    /* renamed from: O000oŠO000o͗Š */
    public String mo19137O000oO000o() {
        return this.f19215oOooooOooo;
    }

    @Override // p325ooo0ooo0.O0Oo0O0Oo0
    /* renamed from: O00ooťO00ooӂť */
    public long mo19138O00ooO00oo() {
        return this.f19212O00ooO00oo;
    }

    @Override // p325ooo0ooo0.O0Oo0O0Oo0
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public String mo19139O0O0oO0O0o() {
        return this.f19211O000oO000o;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O0Oo0O0Oo0) {
            O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) obj;
            if (this.f19215oOooooOooo.equals(o0Oo0O0Oo0.mo19137O000oO000o()) && this.f19214oOoOoOoO.equals(o0Oo0O0Oo0.mo19142oOoOoOoO()) && this.f19213oOOoooOOoo.equals(o0Oo0O0Oo0.mo19141oOOoooOOoo()) && this.f19211O000oO000o.equals(o0Oo0O0Oo0.mo19139O0O0oO0O0o()) && this.f19212O00ooO00oo == o0Oo0O0Oo0.mo19138O00ooO00oo()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f19215oOooooOooo.hashCode() ^ 1000003) * 1000003) ^ this.f19214oOoOoOoO.hashCode()) * 1000003) ^ this.f19213oOOoooOOoo.hashCode()) * 1000003) ^ this.f19211O000oO000o.hashCode()) * 1000003;
        long j = this.f19212O00ooO00oo;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    @Override // p325ooo0ooo0.O0Oo0O0Oo0
    /* renamed from: oOOooşoOOooವş */
    public String mo19141oOOoooOOoo() {
        return this.f19213oOOoooOOoo;
    }

    @Override // p325ooo0ooo0.O0Oo0O0Oo0
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo19142oOoOoOoO() {
        return this.f19214oOoOoOoO;
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f19215oOooooOooo + ", parameterKey=" + this.f19214oOoOoOoO + ", parameterValue=" + this.f19213oOOoooOOoo + ", variantId=" + this.f19211O000oO000o + ", templateVersion=" + this.f19212O00ooO00oo + "}";
    }
}
