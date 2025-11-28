package com.kwai.network.a;

import java.util.List;

/* loaded from: classes6.dex */
public class af extends cf<ng> {
    public final ng g;

    public af(List<fi<ng>> list) {
        super(list);
        ng ngVar = list.get(0).b;
        int iA = ngVar != null ? ngVar.a() : 0;
        this.g = new ng(new float[iA], new int[iA]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.xe
    public Object a(fi fiVar, float f) {
        ng ngVar = this.g;
        ng ngVar2 = (ng) fiVar.b;
        ng ngVar3 = (ng) fiVar.c;
        ngVar.getClass();
        if (ngVar2.b.length == ngVar3.b.length) {
            for (int i = 0; i < ngVar2.b.length; i++) {
                ngVar.a[i] = aa.a(ngVar2.a[i], ngVar3.a[i], f);
                ngVar.b[i] = aa.a(f, ngVar2.b[i], ngVar3.b[i]);
            }
            return this.g;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + ngVar2.b.length + " vs " + ngVar3.b.length + ")");
    }
}
