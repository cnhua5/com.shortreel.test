package p312ooOOOooOOO;

import java.util.List;

/* renamed from: ooOOOȁooOOOԚȁ.oOOooşoOOooವş */
/* loaded from: classes4.dex */
public final class oOOoooOOoo extends AbstractC6629O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę */
    public final List f18797oOooOoOooO;

    public oOOoooOOoo(List list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f18797oOooOoOooO = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6629O0oO0O0oO0) {
            return this.f18797oOooOoOooO.equals(((AbstractC6629O0oO0O0oO0) obj).mo18724oOoOoOoO());
        }
        return false;
    }

    public int hashCode() {
        return this.f18797oOooOoOooO.hashCode() ^ 1000003;
    }

    @Override // p312ooOOOooOOO.AbstractC6629O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş */
    public List mo18724oOoOoOoO() {
        return this.f18797oOooOoOooO;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f18797oOooOoOooO + "}";
    }
}
