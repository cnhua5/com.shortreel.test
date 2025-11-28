package com.thinkup.basead.exoplayer;

import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public abstract class o implements omm, omo {
    private final int nm;
    private omn nn;
    private int o00;
    private com.thinkup.basead.exoplayer.m0.omo o0m;
    private no[] o0n;
    private int o0o;
    private long oo0;
    private boolean oom;
    private boolean ooo = true;

    public o(int i) {
        this.nm = i;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final int a_() {
        return this.o0o;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final void b_() {
        com.thinkup.basead.exoplayer.mn.o.m(this.o0o == 1);
        this.o0o = 2;
        nm();
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final omm m() {
        return this;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final void m0() {
        this.oom = true;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final void mm() {
        this.o0m.n();
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final void mn() {
        com.thinkup.basead.exoplayer.mn.o.m(this.o0o == 2);
        this.o0o = 1;
        nn();
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final boolean mo() {
        return this.oom;
    }

    public com.thinkup.basead.exoplayer.mn.nm n() {
        return null;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final void n0() {
        com.thinkup.basead.exoplayer.mn.o.m(this.o0o == 1);
        this.o0o = 0;
        this.o0m = null;
        this.o0n = null;
        this.oom = false;
        o00();
    }

    public void nm() {
    }

    public void nn() {
    }

    @Override // com.thinkup.basead.exoplayer.omm
    public int no() {
        return 0;
    }

    public void o(int i, Object obj) {
    }

    public void o00() {
    }

    public final omn o0m() {
        return this.nn;
    }

    public final int o0n() {
        return this.o00;
    }

    public final no[] o0o() {
        return this.o0n;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final com.thinkup.basead.exoplayer.m0.omo om() {
        return this.o0m;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final boolean on() {
        return this.ooo;
    }

    public final boolean oo0() {
        return this.ooo ? this.oom : this.o0m.m();
    }

    public final int m(long j) {
        return this.o0m.o(j - this.oo0);
    }

    public void o(long j, boolean z) {
    }

    public void o(boolean z) {
    }

    public void o(no[] noVarArr, long j) {
    }

    @Override // com.thinkup.basead.exoplayer.omm, com.thinkup.basead.exoplayer.omo
    public final int o() {
        return this.nm;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final void o(int i) {
        this.o00 = i;
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final void o(omn omnVar, no[] noVarArr, com.thinkup.basead.exoplayer.m0.omo omoVar, long j, boolean z, long j2) {
        com.thinkup.basead.exoplayer.mn.o.m(this.o0o == 0);
        this.nn = omnVar;
        this.o0o = 1;
        o(z);
        o(noVarArr, omoVar, j2);
        o(j, z);
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final void o(no[] noVarArr, com.thinkup.basead.exoplayer.m0.omo omoVar, long j) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.oom);
        this.o0m = omoVar;
        this.ooo = false;
        this.o0n = noVarArr;
        this.oo0 = j;
        o(noVarArr, j);
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final void o(long j) {
        this.oom = false;
        this.ooo = false;
        o(j, false);
    }

    public final int o(nm nmVar, com.thinkup.basead.exoplayer.n.oo ooVar, boolean z) {
        int iO = this.o0m.o(nmVar, ooVar, z);
        if (iO == -4) {
            if (ooVar.n()) {
                this.ooo = true;
                return this.oom ? -4 : -3;
            }
            ooVar.om += this.oo0;
            return iO;
        }
        if (iO == -5) {
            no noVar = nmVar.o;
            long j = noVar.n0;
            if (j != Long.MAX_VALUE) {
                nmVar.o = noVar.o(j + this.oo0);
            }
        }
        return iO;
    }

    public static boolean o(@Nullable com.thinkup.basead.exoplayer.o0.on<?> onVar, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar) {
        if (ooVar == null) {
            return true;
        }
        if (onVar == null) {
            return false;
        }
        return onVar.o(ooVar);
    }
}
