package com.thinkup.core.common.ooo;

import android.os.CountDownTimer;
import android.util.Log;

/* loaded from: classes7.dex */
public abstract class o0n {
    private static final String o = "CountDownTimerExt";
    private CountDownTimer m;
    private long n = 500;
    private boolean o0 = true;
    private long om;
    private long oo;

    public o0n(long j) {
        this.oo = j;
        this.om = j;
    }

    private long m0() {
        return this.om;
    }

    private boolean mo() {
        return !this.o0;
    }

    private void n(long j) {
        this.oo = j;
    }

    private void o(boolean z) {
        this.o0 = z;
    }

    private boolean om() {
        return this.o0;
    }

    private long on() {
        return this.oo;
    }

    public final void m(long j) {
        this.om = j;
    }

    public abstract void o();

    public abstract void o(long j);

    public final void o0() {
        if (this.o0) {
            return;
        }
        try {
            this.m.cancel();
        } catch (Throwable unused) {
        }
        this.o0 = true;
    }

    public final void oo() throws Throwable {
        if (this.o0) {
            o(this.om, this.n);
        }
    }

    private void o(long j, long j2, long j3) throws Throwable {
        this.oo = j;
        this.om = j2;
        this.n = j3;
        m();
    }

    public final void m() throws Throwable {
        o(this.om, this.n);
    }

    public final void n() {
        try {
            this.m.cancel();
        } catch (Throwable unused) {
        }
        this.o0 = true;
        this.om = this.oo;
    }

    private synchronized void o(long j, long j2) throws Throwable {
        Throwable th;
        try {
            try {
                this.om = j;
                this.n = j2;
                if (this.oo > 0 && j2 > 0) {
                    if (!this.o0) {
                        try {
                            n();
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                    if (this.o0) {
                        CountDownTimer countDownTimer = new CountDownTimer(this.om, this.n) { // from class: com.thinkup.core.common.ooo.o0n.1
                            @Override // android.os.CountDownTimer
                            public final void onFinish() {
                                o0n.this.o();
                                o0n.this.n();
                            }

                            @Override // android.os.CountDownTimer
                            public final void onTick(long j3) {
                                o0n.this.m(j3);
                                o0n.this.o(j3);
                            }
                        };
                        this.m = countDownTimer;
                        try {
                            countDownTimer.start();
                        } catch (Throwable unused) {
                        }
                        this.o0 = false;
                        return;
                    }
                    Log.d(o, "ignore start");
                    return;
                }
                Log.d(o, "invalid parameter");
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }
}
