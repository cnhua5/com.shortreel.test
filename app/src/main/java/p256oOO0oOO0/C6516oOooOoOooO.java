package p256oOO0oOO0;

/* renamed from: oOO0ɥoOO0గɥ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6516oOooOoOooO extends AbstractC6515O0o0OO0o0O {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f18118oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f18119oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f18120oOooooOooo;

    public C6516oOooOoOooO(long j, long j2, long j3) {
        this.f18119oOooOoOooO = j;
        this.f18120oOooooOooo = j2;
        this.f18118oOoOoOoO = j3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6515O0o0OO0o0O) {
            AbstractC6515O0o0OO0o0O abstractC6515O0o0OO0o0O = (AbstractC6515O0o0OO0o0O) obj;
            if (this.f18119oOooOoOooO == abstractC6515O0o0OO0o0O.mo18049oOoOoOoO() && this.f18120oOooooOooo == abstractC6515O0o0OO0o0O.mo18050oOooooOooo() && this.f18118oOoOoOoO == abstractC6515O0o0OO0o0O.mo18048oOOoooOOoo()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f18119oOooOoOooO;
        long j2 = this.f18120oOooooOooo;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f18118oOoOoOoO;
        return i ^ ((int) ((j3 >>> 32) ^ j3));
    }

    @Override // p256oOO0oOO0.AbstractC6515O0o0OO0o0O
    /* renamed from: oOOooşoOOooವş */
    public long mo18048oOOoooOOoo() {
        return this.f18118oOoOoOoO;
    }

    @Override // p256oOO0oOO0.AbstractC6515O0o0OO0o0O
    /* renamed from: oOoOŞoOoO๓Ş */
    public long mo18049oOoOoOoO() {
        return this.f18119oOooOoOooO;
    }

    @Override // p256oOO0oOO0.AbstractC6515O0o0OO0o0O
    /* renamed from: oOoooĚoOoooюĚ */
    public long mo18050oOooooOooo() {
        return this.f18120oOooooOooo;
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f18119oOooOoOooO + ", elapsedRealtime=" + this.f18120oOooooOooo + ", uptimeMillis=" + this.f18118oOoOoOoO + "}";
    }
}
