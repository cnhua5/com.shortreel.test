package com.thinkup.expressad.out;

/* loaded from: classes7.dex */
public class n {
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 1;
    public static final int o0 = 4;
    public static final int oo = 5;
    private int om;
    private int on;

    public n(int i, int i2) {
        if (i == 1) {
            this.om = 90;
            this.on = 320;
            return;
        }
        if (i == 2) {
            this.om = 250;
            this.on = 300;
            return;
        }
        if (i == 3) {
            if (com.thinkup.expressad.foundation.m0.nm.on(com.thinkup.core.common.n.o0n.m().on()) < 720) {
                this.om = 50;
                this.on = 320;
                return;
            } else {
                this.om = 90;
                this.on = 728;
                return;
            }
        }
        if (i == 4) {
            this.om = 50;
            this.on = 320;
        } else {
            if (i != 5) {
                return;
            }
            this.om = i2;
            this.on = 0;
        }
    }

    private void n() {
        if (com.thinkup.expressad.foundation.m0.nm.on(com.thinkup.core.common.n.o0n.m().on()) < 720) {
            this.om = 50;
            this.on = 320;
        } else {
            this.om = 90;
            this.on = 728;
        }
    }

    public final int m() {
        return this.on;
    }

    public final int o() {
        return this.om;
    }
}
