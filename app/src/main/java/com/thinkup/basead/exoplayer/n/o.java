package com.thinkup.basead.exoplayer.n;

/* loaded from: classes7.dex */
public abstract class o {
    private int o;

    public final boolean m() {
        return n(Integer.MIN_VALUE);
    }

    public final boolean n() {
        return n(4);
    }

    public void o() {
        this.o = 0;
    }

    public final boolean o0() {
        return n(1);
    }

    private void o0(int i) {
        this.o = (~i) & this.o;
    }

    public final void m(int i) {
        this.o = i | this.o;
    }

    public final boolean n(int i) {
        return (this.o & i) == i;
    }

    public final void o(int i) {
        this.o = i;
    }
}
