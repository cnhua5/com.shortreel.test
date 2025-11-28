package com.kwai.network.a;

import java.util.Collections;

/* loaded from: classes6.dex */
public class mf<K, A> extends xe<K, A> {
    public mf(hi<A> hiVar) {
        super(Collections.EMPTY_LIST);
        a(hiVar);
    }

    @Override // com.kwai.network.a.xe
    public A a(fi<K> fiVar, float f) {
        return f();
    }

    @Override // com.kwai.network.a.xe
    public float b() {
        return 1.0f;
    }

    @Override // com.kwai.network.a.xe
    public A f() {
        hi<A> hiVar = this.e;
        float f = this.d;
        return hiVar.a(0.0f, 0.0f, null, null, f, f, f);
    }

    @Override // com.kwai.network.a.xe
    public void g() {
        if (this.e != null) {
            super.g();
        }
    }
}
