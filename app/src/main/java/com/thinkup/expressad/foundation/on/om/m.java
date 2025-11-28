package com.thinkup.expressad.foundation.on.om;

/* loaded from: classes7.dex */
public final class m implements no {
    private int m;
    private int m0;
    private final int n;
    private int o;
    private int o0;
    private int om;
    private int on;
    private int oo;

    public m() {
        this((byte) 0);
    }

    @Override // com.thinkup.expressad.foundation.on.om.no
    public final int m() {
        return this.o;
    }

    @Override // com.thinkup.expressad.foundation.on.om.no
    public final int m0() {
        return this.m0;
    }

    @Override // com.thinkup.expressad.foundation.on.om.no
    public final int mo() {
        return this.o0;
    }

    @Override // com.thinkup.expressad.foundation.on.om.no
    public final int n() {
        return this.m;
    }

    @Override // com.thinkup.expressad.foundation.on.om.no
    public final int o() {
        return this.n;
    }

    @Override // com.thinkup.expressad.foundation.on.om.no
    public final boolean o0() {
        int i = this.m + 1;
        this.m = i;
        return i <= this.n;
    }

    @Override // com.thinkup.expressad.foundation.on.om.no
    public final int om() {
        return this.om;
    }

    @Override // com.thinkup.expressad.foundation.on.om.no
    public final int on() {
        return this.on;
    }

    @Override // com.thinkup.expressad.foundation.on.om.no
    public final int oo() {
        return this.oo;
    }

    private m(byte b) {
        this.o0 = 2;
        this.oo = 0;
        this.om = 0;
        this.on = 0;
        this.m0 = 0;
        this.o = 30000;
        this.n = 0;
    }

    private m(int i, int i2, int i3, int i4, int i5, int i6) {
        this.o0 = 2;
        this.oo = 0;
        this.om = 0;
        this.on = 0;
        this.m0 = 0;
        this.oo = Math.max(i, 0);
        this.om = Math.max(i2, 0);
        this.on = Math.max(i3, 0);
        this.m0 = Math.max(i4, 0);
        this.n = Math.max(i5, 0);
        this.o0 = i6;
    }

    public m(char c) {
        this.o0 = 2;
        this.oo = 0;
        this.om = 0;
        this.on = 0;
        this.m0 = 0;
        this.oo = Math.max(5000, 0);
        this.om = Math.max(5000, 0);
        this.on = Math.max(5000, 0);
        this.m0 = Math.max(6000, 0);
        this.n = Math.max(0, 0);
    }
}
