package com.thinkup.basead.exoplayer.on;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.thinkup.basead.exoplayer.nm;
import com.thinkup.basead.exoplayer.no;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class on extends com.thinkup.basead.exoplayer.o implements Handler.Callback {
    private static final int nm = 0;
    private static final int nn = 5;
    private final o0 o00;
    private final Handler o0m;
    private final nm o0n;
    private final om o0o;
    private int om0;
    private boolean omm;
    private m omo;
    private final oo oo0;
    private final long[] oom;
    private int oon;
    private final com.thinkup.basead.exoplayer.on.o[] ooo;

    @Deprecated
    public interface o extends om {
    }

    public on(om omVar, Looper looper) {
        this(omVar, looper, o0.o);
    }

    private void m(com.thinkup.basead.exoplayer.on.o oVar) {
        this.o0o.o(oVar);
    }

    private void oon() {
        Arrays.fill(this.ooo, (Object) null);
        this.oon = 0;
        this.om0 = 0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        m((com.thinkup.basead.exoplayer.on.o) message.obj);
        return true;
    }

    @Override // com.thinkup.basead.exoplayer.omm
    public final int o(no noVar) {
        if (this.o00.o(noVar)) {
            return com.thinkup.basead.exoplayer.o.o((com.thinkup.basead.exoplayer.o0.on<?>) null, noVar.mn) ? 4 : 2;
        }
        return 0;
    }

    @Override // com.thinkup.basead.exoplayer.o
    public final void o00() {
        oon();
        this.omo = null;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final boolean oom() {
        return this.omm;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final boolean ooo() {
        return true;
    }

    private on(om omVar, Looper looper, o0 o0Var) {
        super(4);
        this.o0o = (om) com.thinkup.basead.exoplayer.mn.o.o(omVar);
        this.o0m = looper == null ? null : new Handler(looper, this);
        this.o00 = (o0) com.thinkup.basead.exoplayer.mn.o.o(o0Var);
        this.o0n = new nm();
        this.oo0 = new oo();
        this.ooo = new com.thinkup.basead.exoplayer.on.o[5];
        this.oom = new long[5];
    }

    @Override // com.thinkup.basead.exoplayer.o
    public final void o(no[] noVarArr, long j) {
        this.omo = this.o00.m(noVarArr[0]);
    }

    @Override // com.thinkup.basead.exoplayer.o
    public final void o(long j, boolean z) {
        oon();
        this.omm = false;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final void o(long j, long j2) throws com.thinkup.basead.exoplayer.on {
        if (!this.omm && this.om0 < 5) {
            this.oo0.o();
            if (o(this.o0n, (com.thinkup.basead.exoplayer.n.oo) this.oo0, false) == -4) {
                if (this.oo0.n()) {
                    this.omm = true;
                } else if (!this.oo0.m()) {
                    oo ooVar = this.oo0;
                    ooVar.on = this.o0n.o.n0;
                    ooVar.m0();
                    try {
                        int i = (this.oon + this.om0) % 5;
                        this.ooo[i] = this.omo.o(this.oo0);
                        this.oom[i] = this.oo0.om;
                        this.om0++;
                    } catch (n e) {
                        throw com.thinkup.basead.exoplayer.on.o(e, o0n());
                    }
                }
            }
        }
        if (this.om0 > 0) {
            long[] jArr = this.oom;
            int i2 = this.oon;
            if (jArr[i2] <= j) {
                com.thinkup.basead.exoplayer.on.o oVar = this.ooo[i2];
                Handler handler = this.o0m;
                if (handler != null) {
                    handler.obtainMessage(0, oVar).sendToTarget();
                } else {
                    m(oVar);
                }
                com.thinkup.basead.exoplayer.on.o[] oVarArr = this.ooo;
                int i3 = this.oon;
                oVarArr[i3] = null;
                this.oon = (i3 + 1) % 5;
                this.om0--;
            }
        }
    }

    private void o(com.thinkup.basead.exoplayer.on.o oVar) {
        Handler handler = this.o0m;
        if (handler != null) {
            handler.obtainMessage(0, oVar).sendToTarget();
        } else {
            m(oVar);
        }
    }
}
