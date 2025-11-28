package com.kwai.network.a;

import java.util.List;

/* loaded from: classes6.dex */
public class bv extends dv {
    public final /* synthetic */ List c;
    public final /* synthetic */ cv d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv(cv cvVar, String str, List list) {
        super(str);
        this.d = cvVar;
        this.c = list;
    }

    @Override // com.kwai.network.a.dv
    public void a(int i, String str) {
        cv.a.a(this.c);
    }

    @Override // com.kwai.network.a.dv
    public void a() {
        xu<yu> xuVar = cv.a;
        if (xuVar.size() > 0) {
            cv.a(this.d, xuVar.remove(10));
        }
    }
}
