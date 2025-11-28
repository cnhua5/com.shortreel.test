package com.thinkup.basead.m.m;

import com.thinkup.basead.m.n;
import com.thinkup.core.api.IOfferClickHandler;
import com.thinkup.core.common.n.o0n;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public final class m implements n.o {
    n.o o;
    private boolean om;
    private final AtomicBoolean oo;
    boolean m = false;
    boolean n = false;
    boolean o0 = false;

    public m() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.oo = atomicBoolean;
        this.om = false;
        atomicBoolean.set(false);
        this.om = false;
        on();
    }

    private void on() {
        this.m = false;
        this.n = false;
        this.o0 = false;
    }

    @Override // com.thinkup.basead.m.n.o
    public final void m() {
        if (this.om || this.n) {
            return;
        }
        this.n = true;
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.m.m.m.1
            @Override // java.lang.Runnable
            public final void run() {
                n.o oVar = m.this.o;
                if (oVar != null) {
                    oVar.m();
                }
            }
        });
    }

    @Override // com.thinkup.basead.m.n.o
    public final void n() {
        this.oo.set(false);
        if (this.om || this.o0) {
            return;
        }
        this.o0 = true;
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.m.m.m.2
            @Override // java.lang.Runnable
            public final void run() {
                n.o oVar = m.this.o;
                if (oVar != null) {
                    oVar.n();
                }
            }
        });
    }

    public final void o(n.o oVar) {
        this.o = oVar;
    }

    public final void o0() {
        this.oo.set(true);
        on();
    }

    public final void om() {
        this.o = null;
        this.oo.set(false);
        this.om = true;
    }

    public final boolean oo() {
        return this.oo.get();
    }

    @Override // com.thinkup.basead.m.n.o
    public final void o() {
        if (this.om || this.m) {
            return;
        }
        this.m = true;
        n.o oVar = this.o;
        if (oVar != null) {
            oVar.o();
        }
    }

    @Override // com.thinkup.basead.m.n.o
    public final void o(boolean z) {
        n.o oVar;
        if (this.om || (oVar = this.o) == null) {
            return;
        }
        oVar.o(z);
    }

    @Override // com.thinkup.basead.m.n.o
    public final boolean o(String str, IOfferClickHandler iOfferClickHandler) {
        n.o oVar = this.o;
        if (oVar != null) {
            return oVar.o(str, iOfferClickHandler);
        }
        return false;
    }
}
