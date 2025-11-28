package com.thinkup.expressad.m0.o;

import android.os.CountDownTimer;

/* loaded from: classes7.dex */
public final class m {
    private static final long o = 1000;
    private long m = 0;
    private long n;
    private com.thinkup.expressad.m0.o.o o0;
    private o oo;

    public static class o extends CountDownTimer {
        private com.thinkup.expressad.m0.o.o o;

        public o(long j, long j2) {
            super(j, j2);
        }

        public final void o(com.thinkup.expressad.m0.o.o oVar) {
            this.o = oVar;
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
        }
    }

    private m m(long j) {
        this.m = j;
        return this;
    }

    private void n() {
        o oVar = this.oo;
        if (oVar != null) {
            oVar.cancel();
            this.oo = null;
        }
    }

    private m o(long j) {
        if (j < 0) {
            j = 1000;
        }
        this.n = j;
        return this;
    }

    private void m() {
        o oVar = this.oo;
        if (oVar == null) {
            if (oVar != null) {
                oVar.cancel();
                this.oo = null;
            }
            if (this.n <= 0) {
                this.n = this.m + 1000;
            }
            o oVar2 = new o(this.m, this.n);
            this.oo = oVar2;
            oVar2.o(this.o0);
        }
        this.oo.start();
    }

    private m o(com.thinkup.expressad.m0.o.o oVar) {
        this.o0 = oVar;
        return this;
    }

    private void o() {
        o oVar = this.oo;
        if (oVar != null) {
            oVar.cancel();
            this.oo = null;
        }
        if (this.n <= 0) {
            this.n = this.m + 1000;
        }
        o oVar2 = new o(this.m, this.n);
        this.oo = oVar2;
        oVar2.o(this.o0);
    }
}
