package com.google.common.base;

/* renamed from: com.google.common.base.O0ooŵO0ooॷŵ */
/* loaded from: classes5.dex */
public final class O0ooO0oo extends AbstractC5155O0o0OO0o0O {
    private static final long serialVersionUID = 0;
    private final Object reference;

    public O0ooO0oo(Object obj) {
        this.reference = obj;
    }

    public boolean equals(Object obj) {
        if (obj instanceof O0ooO0oo) {
            return this.reference.equals(((O0ooO0oo) obj).reference);
        }
        return false;
    }

    public int hashCode() {
        return this.reference.hashCode() + 1502476572;
    }

    @Override // com.google.common.base.AbstractC5155O0o0OO0o0O
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo10678oOoOoOoO() {
        return true;
    }

    @Override // com.google.common.base.AbstractC5155O0o0OO0o0O
    /* renamed from: oOoooĚoOoooюĚ */
    public Object mo10679oOooooOooo() {
        return this.reference;
    }

    public String toString() {
        return "Optional.of(" + this.reference + ")";
    }
}
