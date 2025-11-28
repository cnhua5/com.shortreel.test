package com.thinkup.basead.exoplayer.m0;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.m0.oo0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public abstract class n implements o0n {
    private com.thinkup.basead.exoplayer.m0 n;
    private com.thinkup.basead.exoplayer.onn o0;
    private Object oo;
    private final ArrayList<o0n.m> o = new ArrayList<>(1);
    private final oo0.o m = new oo0.o();

    public abstract void o();

    public abstract void o(com.thinkup.basead.exoplayer.m0 m0Var, boolean z);

    public final void o(com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj) {
        this.o0 = onnVar;
        this.oo = obj;
        Iterator<o0n.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(this, onnVar, obj);
        }
    }

    public final oo0.o o(@Nullable o0n.o oVar) {
        return this.m.o(0, oVar, 0L);
    }

    private oo0.o o(o0n.o oVar, long j) {
        com.thinkup.basead.exoplayer.mn.o.o(oVar != null);
        return this.m.o(0, oVar, j);
    }

    public final oo0.o o(int i, @Nullable o0n.o oVar) {
        return this.m.o(i, oVar, 0L);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void o(Handler handler, oo0 oo0Var) {
        this.m.o(handler, oo0Var);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void o(oo0 oo0Var) {
        this.m.o(oo0Var);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void o(com.thinkup.basead.exoplayer.m0 m0Var, boolean z, o0n.m mVar) {
        com.thinkup.basead.exoplayer.m0 m0Var2 = this.n;
        com.thinkup.basead.exoplayer.mn.o.o(m0Var2 == null || m0Var2 == m0Var);
        this.o.add(mVar);
        if (this.n == null) {
            this.n = m0Var;
            o(m0Var, z);
        } else {
            com.thinkup.basead.exoplayer.onn onnVar = this.o0;
            if (onnVar != null) {
                mVar.o(this, onnVar, this.oo);
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void o(o0n.m mVar) {
        this.o.remove(mVar);
        if (this.o.isEmpty()) {
            this.n = null;
            this.o0 = null;
            this.oo = null;
            o();
        }
    }
}
