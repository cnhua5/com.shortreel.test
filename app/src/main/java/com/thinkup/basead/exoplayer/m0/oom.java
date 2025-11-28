package com.thinkup.basead.exoplayer.m0;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0n;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class oom extends om<Integer> {
    private static final int o = -1;
    private final o0n[] m;
    private o m0;
    private final ArrayList<o0n> n;
    private final m0 o0;
    private Object om;
    private int on;
    private com.thinkup.basead.exoplayer.onn oo;

    public static final class o extends IOException {
        public static final int o = 0;
        public final int m = 0;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.thinkup.basead.exoplayer.m0.oom$o$o, reason: collision with other inner class name */
        public @interface InterfaceC0467o {
        }
    }

    private oom(o0n... o0nVarArr) {
        this(new mm(), o0nVarArr);
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.o0n
    public final void m() throws o {
        o oVar = this.m0;
        if (oVar != null) {
            throw oVar;
        }
        super.m();
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.n
    public final void o(com.thinkup.basead.exoplayer.m0 m0Var, boolean z) {
        super.o(m0Var, z);
        for (int i = 0; i < this.m.length; i++) {
            o((oom) Integer.valueOf(i), this.m[i]);
        }
    }

    private oom(m0 m0Var, o0n... o0nVarArr) {
        this.m = o0nVarArr;
        this.o0 = m0Var;
        this.n = new ArrayList<>(Arrays.asList(o0nVarArr));
        this.on = -1;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final o0m o(o0n.o oVar, com.thinkup.basead.exoplayer.mm.m mVar) {
        int length = this.m.length;
        o0m[] o0mVarArr = new o0m[length];
        for (int i = 0; i < length; i++) {
            o0mVarArr[i] = this.m[i].o(oVar, mVar);
        }
        return new ooo(this.o0, o0mVarArr);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void o(o0m o0mVar) {
        ooo oooVar = (ooo) o0mVar;
        int i = 0;
        while (true) {
            o0n[] o0nVarArr = this.m;
            if (i >= o0nVarArr.length) {
                return;
            }
            o0nVarArr[i].o(oooVar.o[i]);
            i++;
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.n
    public final void o() {
        super.o();
        this.oo = null;
        this.om = null;
        this.on = -1;
        this.m0 = null;
        this.n.clear();
        Collections.addAll(this.n, this.m);
    }

    private void o(o0n o0nVar, com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj) {
        if (this.m0 == null) {
            if (this.on == -1) {
                this.on = onnVar.n();
            } else {
                o oVar = onnVar.n() != this.on ? new o() : null;
                this.m0 = oVar;
            }
            this.m0 = oVar;
        }
        if (this.m0 != null) {
            return;
        }
        this.n.remove(o0nVar);
        if (o0nVar == this.m[0]) {
            this.oo = onnVar;
            this.om = obj;
        }
        if (this.n.isEmpty()) {
            o(this.oo, this.om);
        }
    }

    private o o(com.thinkup.basead.exoplayer.onn onnVar) {
        if (this.on == -1) {
            this.on = onnVar.n();
            return null;
        }
        if (onnVar.n() != this.on) {
            return new o();
        }
        return null;
    }

    @Override // com.thinkup.basead.exoplayer.m0.om
    public final /* synthetic */ void o(Integer num, o0n o0nVar, com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj) {
        if (this.m0 == null) {
            if (this.on == -1) {
                this.on = onnVar.n();
            } else {
                o oVar = onnVar.n() != this.on ? new o() : null;
                this.m0 = oVar;
            }
            this.m0 = oVar;
        }
        if (this.m0 == null) {
            this.n.remove(o0nVar);
            if (o0nVar == this.m[0]) {
                this.oo = onnVar;
                this.om = obj;
            }
            if (this.n.isEmpty()) {
                o(this.oo, this.om);
            }
        }
    }
}
