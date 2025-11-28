package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: com.google.common.collect.O0oOoųO0oOoৈų */
/* loaded from: classes5.dex */
public final class C5180O0oOoO0oOo extends AbstractC5213OoooOooo implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator<Object>[] comparators;

    /* JADX WARN: Multi-variable type inference failed */
    public C5180O0oOoO0oOo(Comparator comparator, Comparator comparator2) {
        this.comparators = new Comparator[]{comparator, comparator2};
    }

    @Override // com.google.common.collect.AbstractC5213OoooOooo, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i = 0;
        while (true) {
            Comparator<Object>[] comparatorArr = this.comparators;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5180O0oOoO0oOo) {
            return Arrays.equals(this.comparators, ((C5180O0oOoO0oOo) obj).comparators);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.comparators);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.comparators) + ")";
    }
}
