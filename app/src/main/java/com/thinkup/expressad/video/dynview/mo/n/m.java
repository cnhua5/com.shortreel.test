package com.thinkup.expressad.video.dynview.mo.n;

import android.os.CountDownTimer;

/* loaded from: classes7.dex */
public final class m {
    private static final long o = 1000;
    private long m = 0;
    private long n;
    private com.thinkup.expressad.video.dynview.mo.n.o o0;
    private o oo;

    public static class o extends CountDownTimer {
        private com.thinkup.expressad.video.dynview.mo.n.o o;

        public o(long j, long j2) {
            super(j, j2);
        }

        public final void o(com.thinkup.expressad.video.dynview.mo.n.o oVar) {
            this.o = oVar;
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            com.thinkup.expressad.video.dynview.mo.n.o oVar = this.o;
            if (oVar != null) {
                oVar.o();
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            com.thinkup.expressad.video.dynview.mo.n.o oVar = this.o;
            if (oVar != null) {
                oVar.o(j);
            }
        }
    }

    private void o0() {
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

    public final void m() {
        if (this.oo == null) {
            o0();
        }
        this.oo.start();
    }

    public final void n() {
        o oVar = this.oo;
        if (oVar != null) {
            oVar.cancel();
            this.oo = null;
        }
    }

    public final m o() {
        this.n = 1000L;
        return this;
    }

    public final m o(com.thinkup.expressad.video.dynview.mo.n.o oVar) {
        this.o0 = oVar;
        return this;
    }

    public final m o(long j) {
        this.m = j;
        return this;
    }

    public final void o(long j, com.thinkup.expressad.video.dynview.mo.n.o oVar) {
        this.m = j;
        this.o0 = oVar;
        o0();
        o oVar2 = this.oo;
        if (oVar2 != null) {
            oVar2.start();
        }
    }
}
