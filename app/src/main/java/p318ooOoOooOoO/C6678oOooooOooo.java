package p318ooOoOooOoO;

import p318ooOoOooOoO.O0O0oO0O0o;

/* renamed from: ooOoOȄooOoOͿȄ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6678oOooooOooo extends O0O0oO0O0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0O0oO0O0o.oOooOoOooO f19094oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f19095oOooooOooo;

    public C6678oOooooOooo(O0O0oO0O0o.oOooOoOooO oooooooooo, long j) {
        if (oooooooooo == null) {
            throw new NullPointerException("Null status");
        }
        this.f19094oOooOoOooO = oooooooooo;
        this.f19095oOooooOooo = j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O0O0oO0O0o) {
            O0O0oO0O0o o0O0oO0O0o = (O0O0oO0O0o) obj;
            if (this.f19094oOooOoOooO.equals(o0O0oO0O0o.mo18992oOoOoOoO()) && this.f19095oOooooOooo == o0O0oO0O0o.mo18993oOooooOooo()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f19094oOooOoOooO.hashCode() ^ 1000003) * 1000003;
        long j = this.f19095oOooooOooo;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    @Override // p318ooOoOooOoO.O0O0oO0O0o
    /* renamed from: oOoOŞoOoO๓Ş */
    public O0O0oO0O0o.oOooOoOooO mo18992oOoOoOoO() {
        return this.f19094oOooOoOooO;
    }

    @Override // p318ooOoOooOoO.O0O0oO0O0o
    /* renamed from: oOoooĚoOoooюĚ */
    public long mo18993oOooooOooo() {
        return this.f19095oOooooOooo;
    }

    public String toString() {
        return "BackendResponse{status=" + this.f19094oOooOoOooO + ", nextRequestWaitMillis=" + this.f19095oOooooOooo + "}";
    }
}
