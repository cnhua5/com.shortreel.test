package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.io.Serializable;
import java.util.Comparator;

/* renamed from: com.google.common.collect.O0oO0űO0oO0ƙű */
/* loaded from: classes5.dex */
public final class C5177O0oO0O0oO0 extends AbstractC5213OoooOooo implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator<Object> comparator;

    public C5177O0oO0O0oO0(Comparator comparator) {
        this.comparator = (Comparator) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(comparator);
    }

    @Override // com.google.common.collect.AbstractC5213OoooOooo, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.comparator.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5177O0oO0O0oO0) {
            return this.comparator.equals(((C5177O0oO0O0oO0) obj).comparator);
        }
        return false;
    }

    public int hashCode() {
        return this.comparator.hashCode();
    }

    public String toString() {
        return this.comparator.toString();
    }
}
