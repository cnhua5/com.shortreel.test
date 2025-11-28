package com.kwai.network.a;

import java.util.Iterator;

/* loaded from: classes6.dex */
public final class m implements p {
    public final /* synthetic */ o a;
    public final /* synthetic */ p b;
    public final /* synthetic */ sw c;
    public final /* synthetic */ Iterator d;

    public m(o oVar, p pVar, sw swVar, Iterator it) {
        this.a = oVar;
        this.b = pVar;
        this.c = swVar;
        this.d = it;
    }

    @Override // com.kwai.network.a.p
    public void a(Object obj) {
        u uVar = (u) obj;
        if (this.a.d) {
            this.b.a(this.c.a, null);
        } else {
            this.b.a(uVar);
            this.a.a(this.d, this.c, this.b);
        }
    }

    @Override // com.kwai.network.a.p
    public void a(Object obj, Object obj2) {
        Object obj3 = (v) obj;
        u uVar = (u) obj2;
        p pVar = this.b;
        if (obj3 == null) {
            obj3 = this.c.a;
        }
        pVar.a(obj3, uVar);
    }

    @Override // com.kwai.network.a.p
    public void a() {
        if (this.a.d) {
            this.b.a(this.c.a, null);
        } else {
            this.a.a(this.d, this.c, this.b);
        }
    }
}
