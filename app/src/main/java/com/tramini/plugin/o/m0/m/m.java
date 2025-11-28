package com.tramini.plugin.o.m0.m;

/* loaded from: classes7.dex */
public abstract class m implements Runnable {
    private int o = 0;
    protected n o0;

    private int m() {
        return this.o;
    }

    public abstract void o();

    public final void o(int i) {
        this.o = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        o();
    }
}
