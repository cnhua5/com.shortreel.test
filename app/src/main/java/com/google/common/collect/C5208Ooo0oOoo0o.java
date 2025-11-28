package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.io.Serializable;

/* renamed from: com.google.common.collect.Ooo0oƘOoo0oฑƘ */
/* loaded from: classes5.dex */
public final class C5208Ooo0oOoo0o extends AbstractC5213OoooOooo implements Serializable {

    /* renamed from: oOOooşoOOooವş */
    public static final C5208Ooo0oOoo0o f12490oOOoooOOoo = new C5208Ooo0oOoo0o();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f12490oOOoooOOoo;
    }

    @Override // com.google.common.collect.AbstractC5213OoooOooo
    /* renamed from: O000oŠO000o͗Š */
    public AbstractC5213OoooOooo mo11041O000oO000o() {
        return o00O0o00O0.f12515oOOoooOOoo;
    }

    @Override // com.google.common.collect.AbstractC5213OoooOooo, java.util.Comparator
    /* renamed from: O00ooťO00ooӂť */
    public int compare(Comparable comparable, Comparable comparable2) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(comparable);
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
