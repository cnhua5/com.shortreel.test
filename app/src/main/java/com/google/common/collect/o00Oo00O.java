package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.io.Serializable;

/* renamed from: com.google.common.collect.o00OƦo00O॔Ʀ */
/* loaded from: classes5.dex */
public final class o00Oo00O extends AbstractC5213OoooOooo implements Serializable {
    private static final long serialVersionUID = 0;
    final AbstractC5213OoooOooo forwardOrder;

    public o00Oo00O(AbstractC5213OoooOooo abstractC5213OoooOooo) {
        this.forwardOrder = (AbstractC5213OoooOooo) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(abstractC5213OoooOooo);
    }

    @Override // com.google.common.collect.AbstractC5213OoooOooo
    /* renamed from: O000oŠO000o͗Š */
    public AbstractC5213OoooOooo mo11041O000oO000o() {
        return this.forwardOrder;
    }

    @Override // com.google.common.collect.AbstractC5213OoooOooo, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.forwardOrder.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o00Oo00O) {
            return this.forwardOrder.equals(((o00Oo00O) obj).forwardOrder);
        }
        return false;
    }

    public int hashCode() {
        return -this.forwardOrder.hashCode();
    }

    public String toString() {
        return this.forwardOrder + ".reverse()";
    }
}
