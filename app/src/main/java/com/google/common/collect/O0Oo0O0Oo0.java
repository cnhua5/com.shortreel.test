package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.base.O0O0oO0O0o;
import java.io.Serializable;
import java.util.Objects;

/* renamed from: com.google.common.collect.O0Oo0ũO0Oo0ಒũ */
/* loaded from: classes5.dex */
public final class O0Oo0O0Oo0 extends AbstractC5213OoooOooo implements Serializable {
    private static final long serialVersionUID = 0;
    final O0O0oO0O0o function;
    final AbstractC5213OoooOooo ordering;

    public O0Oo0O0Oo0(O0O0oO0O0o o0O0oO0O0o, AbstractC5213OoooOooo abstractC5213OoooOooo) {
        this.function = (O0O0oO0O0o) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(o0O0oO0O0o);
        this.ordering = (AbstractC5213OoooOooo) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(abstractC5213OoooOooo);
    }

    @Override // com.google.common.collect.AbstractC5213OoooOooo, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.ordering.compare(this.function.apply(obj), this.function.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O0Oo0O0Oo0) {
            O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) obj;
            if (this.function.equals(o0Oo0O0Oo0.function) && this.ordering.equals(o0Oo0O0Oo0.ordering)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.function, this.ordering);
    }

    public String toString() {
        return this.ordering + ".onResultOf(" + this.function + ")";
    }
}
