package com.thinkup.basead.exoplayer;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.m00;
import com.thinkup.basead.exoplayer.m0.o0n;

/* loaded from: classes7.dex */
final class ooo {

    @Nullable
    public final Object m;
    public final m00 m0;
    public volatile long mm;
    public volatile long mn;
    public final com.thinkup.basead.exoplayer.mo.mo mo;
    public final o0n.o n;
    public final onn o;
    public final long o0;
    public final int om;
    public final boolean on;
    public final long oo;

    public ooo(onn onnVar, long j, m00 m00Var, com.thinkup.basead.exoplayer.mo.mo moVar) {
        this(onnVar, null, new o0n.o(0), j, -9223372036854775807L, 1, false, m00Var, moVar);
    }

    public final ooo m(int i) {
        ooo oooVar = new ooo(this.o, this.m, this.n, this.o0, this.oo, i, this.on, this.m0, this.mo);
        o(this, oooVar);
        return oooVar;
    }

    public final ooo o(o0n.o oVar, long j, long j2) {
        return new ooo(this.o, this.m, oVar, j, oVar.o() ? j2 : -9223372036854775807L, this.om, this.on, this.m0, this.mo);
    }

    public ooo(onn onnVar, @Nullable Object obj, o0n.o oVar, long j, long j2, int i, boolean z, m00 m00Var, com.thinkup.basead.exoplayer.mo.mo moVar) {
        this.o = onnVar;
        this.m = obj;
        this.n = oVar;
        this.o0 = j;
        this.oo = j2;
        this.mm = j;
        this.mn = j;
        this.om = i;
        this.on = z;
        this.m0 = m00Var;
        this.mo = moVar;
    }

    public final ooo o(int i) {
        ooo oooVar = new ooo(this.o, this.m, this.n.o(i), this.o0, this.oo, this.om, this.on, this.m0, this.mo);
        o(this, oooVar);
        return oooVar;
    }

    public final ooo o(onn onnVar, Object obj) {
        ooo oooVar = new ooo(onnVar, obj, this.n, this.o0, this.oo, this.om, this.on, this.m0, this.mo);
        o(this, oooVar);
        return oooVar;
    }

    public final ooo o(boolean z) {
        ooo oooVar = new ooo(this.o, this.m, this.n, this.o0, this.oo, this.om, z, this.m0, this.mo);
        o(this, oooVar);
        return oooVar;
    }

    public final ooo o(m00 m00Var, com.thinkup.basead.exoplayer.mo.mo moVar) {
        ooo oooVar = new ooo(this.o, this.m, this.n, this.o0, this.oo, this.om, this.on, m00Var, moVar);
        o(this, oooVar);
        return oooVar;
    }

    private static void o(ooo oooVar, ooo oooVar2) {
        oooVar2.mm = oooVar.mm;
        oooVar2.mn = oooVar.mn;
    }
}
