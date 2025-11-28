package com.kwai.network.a;

import java.util.List;

/* loaded from: classes6.dex */
public class zi implements bj {
    public final List<ej> a;

    public zi(List<ej> list, String str) {
        this.a = list;
    }

    @Override // com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        Object objA = null;
        for (ej ejVar : this.a) {
            objA = ejVar.a(ajVar, ejVar);
            if (objA instanceof wj) {
                return ((wj) objA).a;
            }
        }
        return objA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x021c, code lost:
    
        return new com.kwai.network.a.zi(r1, r13.a.substring(r0, r13.e));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.kwai.network.a.zi a(com.kwai.network.a.gj r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.zi.a(com.kwai.network.a.gj, java.lang.String):com.kwai.network.a.zi");
    }
}
