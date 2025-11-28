package com.thinkup.expressad.foundation.on.m0;

/* loaded from: classes7.dex */
public abstract class o implements Runnable {
    public static long o0;
    public InterfaceC0571o om;
    public m oo = m.READY;

    public enum m {
        READY,
        RUNNING,
        PAUSE,
        CANCEL,
        FINISH;

        private static /* synthetic */ m[] o() {
            return new m[]{READY, RUNNING, PAUSE, CANCEL, FINISH};
        }
    }

    /* renamed from: com.thinkup.expressad.foundation.on.m0.o$o, reason: collision with other inner class name */
    public interface InterfaceC0571o {
        void o(m mVar);
    }

    public o() {
        o0++;
    }

    private void o(m mVar) {
        this.oo = mVar;
        InterfaceC0571o interfaceC0571o = this.om;
        if (interfaceC0571o != null) {
            interfaceC0571o.o(mVar);
        }
    }

    private m o0() {
        return this.oo;
    }

    public static long oo() {
        return o0;
    }

    public abstract void m();

    public abstract void n();

    public abstract void o();

    public final void om() {
        m mVar = this.oo;
        m mVar2 = m.CANCEL;
        if (mVar != mVar2) {
            o(mVar2);
        }
    }

    public final void on() {
        m mVar = this.oo;
        if (mVar == m.PAUSE || mVar == m.CANCEL || mVar == m.FINISH) {
            return;
        }
        o(m.RUNNING);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.oo == m.READY) {
                o(m.RUNNING);
                o();
                o(m.FINISH);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void o(InterfaceC0571o interfaceC0571o) {
        this.om = interfaceC0571o;
    }
}
