package com.kwai.network.a;

/* loaded from: classes6.dex */
public class jc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ kc c;

    public jc(kc kcVar, int i, int i2) {
        this.c = kcVar;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        kc kcVar = this.c;
        kcVar.o.a(kcVar.i, kcVar.k.d(), this.a, this.b);
    }
}
