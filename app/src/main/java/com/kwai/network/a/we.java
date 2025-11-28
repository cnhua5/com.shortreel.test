package com.kwai.network.a;

import com.kwai.network.a.bh;
import com.kwai.network.a.xe;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class we implements he, xe.a {
    public final String a;
    public final List<xe.a> b = new ArrayList();
    public final bh.a c;
    public final xe<?, Float> d;
    public final xe<?, Float> e;
    public final xe<?, Float> f;

    public we(ch chVar, bh bhVar) {
        this.a = bhVar.b();
        this.c = bhVar.e();
        xe<Float, Float> xeVarA = bhVar.d().a();
        this.d = xeVarA;
        xe<Float, Float> xeVarA2 = bhVar.a().a();
        this.e = xeVarA2;
        xe<Float, Float> xeVarA3 = bhVar.c().a();
        this.f = xeVarA3;
        chVar.a(xeVarA);
        chVar.a(xeVarA2);
        chVar.a(xeVarA3);
        xeVarA.a(this);
        xeVarA2.a(this);
        xeVarA3.a(this);
    }

    @Override // com.kwai.network.a.xe.a
    public void a() {
        for (int i = 0; i < this.b.size(); i++) {
            this.b.get(i).a();
        }
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.a;
    }

    @Override // com.kwai.network.a.he
    public void a(List<he> list, List<he> list2) {
    }
}
