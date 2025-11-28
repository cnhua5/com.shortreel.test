package com.kwai.network.a;

/* loaded from: classes6.dex */
public abstract class mj implements bj {
    public final String a;

    public mj(String str) {
        this.a = str;
    }

    @Override // com.kwai.network.a.bj
    public abstract Object a(aj ajVar, Object obj);

    public void b(aj ajVar, Object obj) {
        throw new IllegalArgumentException("set not supported on " + this.a);
    }

    public String toString() {
        return this.a;
    }
}
