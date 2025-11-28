package com.kwai.network.a;

import com.kwai.network.library.neo2.rpn.util.ExtraFunctions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class fj {
    public static final fj d;
    public static final Comparator<nj> e = new a();
    public final dj[] a;
    public final HashMap<String, dj> b;
    public final ArrayList<nj> c;

    public static class a implements Comparator<nj> {
        @Override // java.util.Comparator
        public int compare(nj njVar, nj njVar2) {
            return Integer.compare(njVar.a(), njVar2.a());
        }
    }

    static {
        fj fjVar = new fj();
        d = fjVar;
        dj[] djVarArr = {dj.i, dj.j, dj.g, dj.f, dj.h, dj.k, dj.l, dj.m, dj.n, dj.o, dj.p, dj.q, dj.r, dj.s, dj.v, dj.w, dj.x, dj.y, dj.z, dj.A, dj.B, dj.t, dj.u};
        for (int i = 0; i < 23; i++) {
            dj djVar = djVarArr[i];
            if (djVar.a.length() == 1) {
                fjVar.a[djVar.a.charAt(0)] = djVar;
            }
            fjVar.b.put(djVar.a, djVar);
        }
        cj[] cjVarArr = {cj.C, cj.D, cj.E, cj.F, cj.G, cj.H, cj.I, cj.J, cj.K, cj.L, cj.M, cj.N, cj.O, cj.P, cj.Q, cj.R, cj.S, cj.T, cj.U, cj.V, cj.W, cj.X, cj.Y, cj.Z, cj.a0, cj.b0, cj.c0, cj.d0, cj.n0, cj.o0, cj.e0, cj.f0, cj.g0, cj.h0, cj.i0, cj.j0, cj.k0, cj.l0, cj.m0, cj.w0, cj.x0, cj.y0, cj.p0, cj.q0, cj.r0, cj.s0, cj.t0, cj.u0, cj.v0, cj.B0, cj.C0, cj.D0, cj.E0, cj.F0, cj.z0, cj.A0, cj.H0, cj.G0, cj.I0, cj.J0, cj.K0, cj.L0, cj.M0, cj.N0};
        for (int i2 = 0; i2 < 64; i2++) {
            fjVar.a(cjVarArr[i2]);
        }
        cj[] cjVarArr2 = {ExtraFunctions.f13347oOooOoOooO, ExtraFunctions.f13348oOooooOooo, ExtraFunctions.f13346oOoOoOoO};
        for (int i3 = 0; i3 < 3; i3++) {
            fjVar.a(cjVarArr2[i3]);
        }
        fj fjVar2 = d;
        fjVar2.getClass();
        fjVar2.a(hj.c, kj.c, lj.d, ij.d);
    }

    public fj() {
        this.a = new dj[127];
        this.b = new HashMap<>();
        this.c = new ArrayList<>();
    }

    public void a(dj djVar) {
        if (djVar.a.length() == 1) {
            this.a[djVar.a.charAt(0)] = djVar;
        }
        this.b.put(djVar.a, djVar);
    }

    public fj(fj fjVar) {
        int length = fjVar.a.length;
        dj[] djVarArr = new dj[length];
        this.a = djVarArr;
        System.arraycopy(fjVar.a, 0, djVarArr, 0, length);
        this.b = new HashMap<>(fjVar.b);
        this.c = new ArrayList<>(fjVar.c);
    }

    public void a(nj... njVarArr) {
        for (nj njVar : njVarArr) {
            if (!this.c.contains(njVar)) {
                this.c.add(njVar);
            }
        }
        Collections.sort(this.c, e);
    }
}
