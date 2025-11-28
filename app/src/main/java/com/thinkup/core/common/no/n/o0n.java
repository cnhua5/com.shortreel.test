package com.thinkup.core.common.no.n;

/* loaded from: classes7.dex */
final class o0n {
    static final int m = 1024;
    static final int o = 8192;
    o0n m0;
    o0n mo;
    final byte[] n;
    int o0;
    boolean om;
    boolean on;
    int oo;

    public o0n() {
        this.n = new byte[8192];
        this.on = true;
        this.om = false;
    }

    public final o0n m() {
        return new o0n((byte[]) this.n.clone(), this.o0, this.oo, false, true);
    }

    public final o0n n() {
        o0n o0nVar = this.m0;
        o0n o0nVar2 = o0nVar != this ? o0nVar : null;
        o0n o0nVar3 = this.mo;
        o0nVar3.m0 = o0nVar;
        this.m0.mo = o0nVar3;
        this.m0 = null;
        this.mo = null;
        return o0nVar2;
    }

    public final o0n o() {
        this.om = true;
        return new o0n(this.n, this.o0, this.oo, true, false);
    }

    public final void o0() {
        o0n o0nVar = this.mo;
        if (o0nVar == this) {
            throw new IllegalStateException();
        }
        if (o0nVar.on) {
            int i = this.oo - this.o0;
            if (i > (8192 - o0nVar.oo) + (o0nVar.om ? 0 : o0nVar.o0)) {
                return;
            }
            o(o0nVar, i);
            n();
            oo0.o(this);
        }
    }

    public final o0n o(o0n o0nVar) {
        o0nVar.mo = this;
        o0nVar.m0 = this.m0;
        this.m0.mo = o0nVar;
        this.m0 = o0nVar;
        return o0nVar;
    }

    public o0n(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.n = bArr;
        this.o0 = i;
        this.oo = i2;
        this.om = z;
        this.on = z2;
    }

    public final o0n o(int i) {
        o0n o0nVarO;
        if (i > 0 && i <= this.oo - this.o0) {
            if (i >= 1024) {
                o0nVarO = o();
            } else {
                o0nVarO = oo0.o();
                System.arraycopy(this.n, this.o0, o0nVarO.n, 0, i);
            }
            o0nVarO.oo = o0nVarO.o0 + i;
            this.o0 += i;
            this.mo.o(o0nVarO);
            return o0nVarO;
        }
        throw new IllegalArgumentException();
    }

    public final void o(o0n o0nVar, int i) {
        if (o0nVar.on) {
            int i2 = o0nVar.oo;
            if (i2 + i > 8192) {
                if (!o0nVar.om) {
                    int i3 = o0nVar.o0;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = o0nVar.n;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        o0nVar.oo -= o0nVar.o0;
                        o0nVar.o0 = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.n, this.o0, o0nVar.n, o0nVar.oo, i);
            o0nVar.oo += i;
            this.o0 += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
