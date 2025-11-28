package com.thinkup.basead.exoplayer.m0;

import com.thinkup.basead.exoplayer.m0.o0m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;

/* loaded from: classes7.dex */
final class ooo implements o0m, o0m.o {
    private omm m0;
    private final m0 n;
    public final o0m[] o;
    private m00 om;
    private o0m[] on;
    private o0m.o oo;
    private final ArrayList<o0m> o0 = new ArrayList<>();
    private final IdentityHashMap<omo, Integer> m = new IdentityHashMap<>();

    public ooo(m0 m0Var, o0m... o0mVarArr) {
        this.n = m0Var;
        this.o = o0mVarArr;
        this.m0 = m0Var.o(new omm[0]);
    }

    private void om() {
        this.oo.o((o0m.o) this);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final void a_(long j) {
        this.m0.a_(j);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final m00 m() {
        return this.om;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final boolean n(long j) {
        if (this.o0.isEmpty()) {
            return this.m0.n(j);
        }
        int size = this.o0.size();
        for (int i = 0; i < size; i++) {
            this.o0.get(i).n(j);
        }
        return false;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o(o0m.o oVar, long j) {
        this.oo = oVar;
        Collections.addAll(this.o0, this.o);
        for (o0m o0mVar : this.o) {
            o0mVar.o(this, j);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final long o0() {
        return this.m0.o0();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final long oo() {
        return this.m0.oo();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long m(long j) {
        long jM = this.on[0].m(j);
        int i = 1;
        while (true) {
            o0m[] o0mVarArr = this.on;
            if (i >= o0mVarArr.length) {
                return jM;
            }
            if (o0mVarArr[i].m(jM) != jM) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long n() {
        long jN = this.o[0].n();
        int i = 1;
        while (true) {
            o0m[] o0mVarArr = this.o;
            if (i >= o0mVarArr.length) {
                if (jN != -9223372036854775807L) {
                    for (o0m o0mVar : this.on) {
                        if (o0mVar != this.o[0] && o0mVar.m(jN) != jN) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                }
                return jN;
            }
            if (o0mVarArr[i].n() != -9223372036854775807L) {
                throw new IllegalStateException("Child reported discontinuity.");
            }
            i++;
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o() {
        for (o0m o0mVar : this.o) {
            o0mVar.o();
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long o(com.thinkup.basead.exoplayer.mo.om[] omVarArr, boolean[] zArr, omo[] omoVarArr, boolean[] zArr2, long j) {
        com.thinkup.basead.exoplayer.mo.om[] omVarArr2 = omVarArr;
        int[] iArr = new int[omVarArr2.length];
        int[] iArr2 = new int[omVarArr2.length];
        for (int i = 0; i < omVarArr2.length; i++) {
            omo omoVar = omoVarArr[i];
            iArr[i] = omoVar == null ? -1 : this.m.get(omoVar).intValue();
            iArr2[i] = -1;
            com.thinkup.basead.exoplayer.mo.om omVar = omVarArr2[i];
            if (omVar != null) {
                onn onnVarOm = omVar.om();
                int i2 = 0;
                while (true) {
                    o0m[] o0mVarArr = this.o;
                    if (i2 >= o0mVarArr.length) {
                        break;
                    }
                    if (o0mVarArr[i2].m().o(onnVarOm) != -1) {
                        iArr2[i] = i2;
                        break;
                    }
                    i2++;
                }
            }
        }
        this.m.clear();
        int length = omVarArr2.length;
        omo[] omoVarArr2 = new omo[length];
        omo[] omoVarArr3 = new omo[omVarArr2.length];
        com.thinkup.basead.exoplayer.mo.om[] omVarArr3 = new com.thinkup.basead.exoplayer.mo.om[omVarArr2.length];
        ArrayList arrayList = new ArrayList(this.o.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.o.length) {
            for (int i4 = 0; i4 < omVarArr2.length; i4++) {
                com.thinkup.basead.exoplayer.mo.om omVar2 = null;
                omoVarArr3[i4] = iArr[i4] == i3 ? omoVarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    omVar2 = omVarArr2[i4];
                }
                omVarArr3[i4] = omVar2;
            }
            int i5 = i3;
            long jO = this.o[i3].o(omVarArr3, zArr, omoVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jO;
            } else if (jO != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            int i6 = 0;
            boolean z = false;
            while (i6 < omVarArr2.length) {
                if (iArr2[i6] == i5) {
                    com.thinkup.basead.exoplayer.mn.o.m(omoVarArr3[i6] != null);
                    omoVarArr2[i6] = omoVarArr3[i6];
                    this.m.put(omoVarArr3[i6], Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    com.thinkup.basead.exoplayer.mn.o.m(omoVarArr3[i6] == null);
                }
                i6++;
                omVarArr2 = omVarArr;
            }
            if (z) {
                arrayList.add(this.o[i5]);
            }
            i3 = i5 + 1;
            omVarArr2 = omVarArr;
        }
        System.arraycopy(omoVarArr2, 0, omoVarArr, 0, length);
        o0m[] o0mVarArr2 = new o0m[arrayList.size()];
        this.on = o0mVarArr2;
        arrayList.toArray(o0mVarArr2);
        this.m0 = this.n.o(this.on);
        return j2;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o(long j, boolean z) {
        for (o0m o0mVar : this.on) {
            o0mVar.o(j, z);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long o(long j, com.thinkup.basead.exoplayer.ono onoVar) {
        return this.on[0].o(j, onoVar);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m.o
    public final void o(o0m o0mVar) {
        this.o0.remove(o0mVar);
        if (this.o0.isEmpty()) {
            int i = 0;
            for (o0m o0mVar2 : this.o) {
                i += o0mVar2.m().m;
            }
            onn[] onnVarArr = new onn[i];
            int i2 = 0;
            for (o0m o0mVar3 : this.o) {
                m00 m00VarM = o0mVar3.m();
                int i3 = m00VarM.m;
                int i4 = 0;
                while (i4 < i3) {
                    onnVarArr[i2] = m00VarM.o(i4);
                    i4++;
                    i2++;
                }
            }
            this.om = new m00(onnVarArr);
            this.oo.o((o0m) this);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm.o
    public final /* bridge */ /* synthetic */ void o(omm ommVar) {
        this.oo.o((o0m.o) this);
    }
}
