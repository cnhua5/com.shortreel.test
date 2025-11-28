package com.google.common.base;

/* renamed from: com.google.common.base.oOooOęoOooOၑę */
/* loaded from: classes5.dex */
public final class C5169oOooOoOooO extends AbstractC5155O0o0OO0o0O {

    /* renamed from: oOOooşoOOooವş */
    public static final C5169oOooOoOooO f12385oOOoooOOoo = new C5169oOooOoOooO();
    private static final long serialVersionUID = 0;

    /* renamed from: O000oŠO000o͗Š */
    public static AbstractC5155O0o0OO0o0O m10741O000oO000o() {
        return f12385oOOoooOOoo;
    }

    private Object readResolve() {
        return f12385oOOoooOOoo;
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    public int hashCode() {
        return 2040732332;
    }

    @Override // com.google.common.base.AbstractC5155O0o0OO0o0O
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo10678oOoOoOoO() {
        return false;
    }

    @Override // com.google.common.base.AbstractC5155O0o0OO0o0O
    /* renamed from: oOoooĚoOoooюĚ */
    public Object mo10679oOooooOooo() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public String toString() {
        return "Optional.absent()";
    }
}
