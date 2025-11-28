package p312ooOOOooOOO;

/* renamed from: ooOOOȁooOOOԚȁ.O0o0OŮO0o0OࢎŮ */
/* loaded from: classes4.dex */
public final class C6626O0o0OO0o0O extends AbstractC6636OOoOOOoO {

    /* renamed from: oOooOęoOooOၑę */
    public final long f18733oOooOoOooO;

    public C6626O0o0OO0o0O(long j) {
        this.f18733oOooOoOooO = j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof AbstractC6636OOoOOOoO) && this.f18733oOooOoOooO == ((AbstractC6636OOoOOOoO) obj).mo18716oOoOoOoO();
    }

    public int hashCode() {
        long j = this.f18733oOooOoOooO;
        return ((int) (j ^ (j >>> 32))) ^ 1000003;
    }

    @Override // p312ooOOOooOOO.AbstractC6636OOoOOOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public long mo18716oOoOoOoO() {
        return this.f18733oOooOoOooO;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f18733oOooOoOooO + "}";
    }
}
