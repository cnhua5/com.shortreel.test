package com.thinkup.expressad.mbbanner.o.oo;

import android.os.Handler;
import android.os.Looper;
import com.thinkup.expressad.foundation.o0.oo;
import com.thinkup.expressad.foundation.oo.n;
import java.util.Objects;

/* loaded from: classes7.dex */
public class o {
    private static final String o = "o";
    private final Handler m = new Handler(Looper.getMainLooper());
    private boolean n;

    public final void m(final com.thinkup.expressad.mbbanner.o.n.m mVar, final n nVar) {
        Objects.toString(nVar);
        this.m.post(new Runnable() { // from class: com.thinkup.expressad.mbbanner.o.oo.o.4
            @Override // java.lang.Runnable
            public final void run() {
                if (mVar != null) {
                    nVar.o(o.this.n);
                    mVar.m();
                }
            }
        });
    }

    private void o(boolean z) {
        this.n = z;
    }

    private boolean o() {
        return this.n;
    }

    private void o(final com.thinkup.expressad.mbbanner.o.n.m mVar, final oo ooVar, final String str) {
        this.m.post(new Runnable() { // from class: com.thinkup.expressad.mbbanner.o.oo.o.1
            @Override // java.lang.Runnable
            public final void run() {
                com.thinkup.expressad.mbbanner.o.n.m mVar2 = mVar;
                if (mVar2 != null) {
                    oo ooVar2 = ooVar;
                    boolean unused = o.this.n;
                    mVar2.o(ooVar2);
                }
            }
        });
    }

    public final void o(final com.thinkup.expressad.mbbanner.o.n.m mVar, final n nVar) {
        this.m.post(new Runnable() { // from class: com.thinkup.expressad.mbbanner.o.oo.o.2
            @Override // java.lang.Runnable
            public final void run() {
                if (mVar != null) {
                    nVar.o(o.this.n);
                    mVar.o(nVar);
                }
            }
        });
    }

    public final void o(final com.thinkup.expressad.mbbanner.o.n.m mVar, final String str) {
        this.m.post(new Runnable() { // from class: com.thinkup.expressad.mbbanner.o.oo.o.3
            @Override // java.lang.Runnable
            public final void run() {
                com.thinkup.expressad.mbbanner.o.n.m mVar2 = mVar;
                if (mVar2 != null) {
                    boolean unused = o.this.n;
                    mVar2.o();
                }
            }
        });
    }
}
