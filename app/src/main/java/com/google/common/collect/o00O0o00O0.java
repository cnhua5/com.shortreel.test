package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.io.Serializable;

/* renamed from: com.google.common.collect.o00O0ƥo00O0υƥ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class o00O0o00O0 extends AbstractC5213OoooOooo implements Serializable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final o00O0o00O0 f12515oOOoooOOoo = new o00O0o00O0();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f12515oOOoooOOoo;
    }

    @Override // com.google.common.collect.AbstractC5213OoooOooo
    /* renamed from: O000oŠO000o͗Š */
    public AbstractC5213OoooOooo mo11041O000oO000o() {
        return AbstractC5213OoooOooo.m11062oOoOoOoO();
    }

    @Override // com.google.common.collect.AbstractC5213OoooOooo, java.util.Comparator
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
