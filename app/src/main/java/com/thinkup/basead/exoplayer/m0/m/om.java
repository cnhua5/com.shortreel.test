package com.thinkup.basead.exoplayer.m0.m;

import android.util.Log;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.m.on;
import com.thinkup.basead.exoplayer.m0.om0;
import com.thinkup.basead.exoplayer.m0.omm;
import com.thinkup.basead.exoplayer.m0.omo;
import com.thinkup.basead.exoplayer.m0.oo0;
import com.thinkup.basead.exoplayer.mm.oo0;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.nm;
import com.thinkup.basead.exoplayer.no;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class om<T extends on> implements omm, omo, oo0.o<n>, oo0.o0 {
    private static final String o0 = "ChunkSampleStream";
    long m;
    private final T m0;
    private final oo0.o mm;
    private final int mn;
    private final omm.o<om<T>> mo;
    boolean n;
    private final ArrayList<com.thinkup.basead.exoplayer.m0.m.o> nm;
    private final List<com.thinkup.basead.exoplayer.m0.m.o> nn;
    public final int o;
    private final om0 o00;
    private final com.thinkup.basead.exoplayer.m0.m.m o0m;
    private no o0n;
    private final om0[] o0o;
    private final no[] om;
    private final boolean[] on;
    private final int[] oo;

    @Nullable
    private m<T> oo0;
    private long oom;
    private long ooo;
    private final com.thinkup.basead.exoplayer.mm.oo0 n0 = new com.thinkup.basead.exoplayer.mm.oo0("Loader:ChunkSampleStream");
    private final oo no = new oo();

    public interface m<T extends on> {
        void o();
    }

    private om(int i, int[] iArr, no[] noVarArr, T t, omm.o<om<T>> oVar, com.thinkup.basead.exoplayer.mm.m mVar, long j, int i2, oo0.o oVar2) {
        this.o = i;
        this.oo = iArr;
        this.om = noVarArr;
        this.m0 = t;
        this.mo = oVar;
        this.mm = oVar2;
        this.mn = i2;
        ArrayList<com.thinkup.basead.exoplayer.m0.m.o> arrayList = new ArrayList<>();
        this.nm = arrayList;
        this.nn = Collections.unmodifiableList(arrayList);
        int i3 = 0;
        int length = iArr == null ? 0 : iArr.length;
        this.o0o = new om0[length];
        this.on = new boolean[length];
        int i4 = length + 1;
        int[] iArr2 = new int[i4];
        om0[] om0VarArr = new om0[i4];
        om0 om0Var = new om0(mVar);
        this.o00 = om0Var;
        iArr2[0] = i;
        om0VarArr[0] = om0Var;
        while (i3 < length) {
            om0 om0Var2 = new om0(mVar);
            this.o0o[i3] = om0Var2;
            int i5 = i3 + 1;
            om0VarArr[i5] = om0Var2;
            iArr2[i5] = iArr[i3];
            i3 = i5;
        }
        this.o0m = new com.thinkup.basead.exoplayer.m0.m.m(iArr2, om0VarArr);
        this.ooo = j;
        this.oom = j;
    }

    private long m0() {
        return this.m0.o();
    }

    private com.thinkup.basead.exoplayer.m0.m.o mm() {
        return this.nm.get(r0.size() - 1);
    }

    private void mo() {
        this.oo0 = null;
        this.o00.mm();
        for (om0 om0Var : this.o0o) {
            om0Var.mm();
        }
        this.n0.o(this);
    }

    private T om() {
        return this.m0;
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm
    public final void a_(long j) {
        int size;
        int iN;
        if (this.n0.o() || o() || (size = this.nm.size()) <= (iN = this.m0.n())) {
            return;
        }
        while (true) {
            if (iN >= size) {
                iN = size;
                break;
            } else if (!o(iN)) {
                break;
            } else {
                iN++;
            }
        }
        if (iN == size) {
            return;
        }
        long j2 = mm().m0;
        com.thinkup.basead.exoplayer.m0.m.o oVarO0 = o0(iN);
        if (this.nm.isEmpty()) {
            this.ooo = this.oom;
        }
        this.n = false;
        this.mm.o(this.o, oVarO0.on, j2);
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.o
    public final /* synthetic */ int o(oo0.n nVar, long j, long j2, IOException iOException) {
        boolean z;
        n nVar2 = (n) nVar;
        long jO0 = nVar2.o0();
        boolean z2 = nVar2 instanceof com.thinkup.basead.exoplayer.m0.m.o;
        int size = this.nm.size() - 1;
        boolean z3 = (jO0 != 0 && z2 && o(size)) ? false : true;
        if (!this.m0.om()) {
            z = false;
        } else if (z3) {
            if (z2) {
                com.thinkup.basead.exoplayer.mn.o.m(o0(size) == nVar2);
                if (this.nm.isEmpty()) {
                    this.ooo = this.oom;
                }
            }
            z = true;
        } else {
            Log.w(o0, "Ignoring attempt to cancel non-cancelable load.");
            z = false;
        }
        this.mm.o(nVar2.m, nVar2.n, this.o, nVar2.o0, nVar2.oo, nVar2.om, nVar2.on, nVar2.m0, j, j2, jO0, iOException, z);
        if (!z) {
            return 0;
        }
        this.mo.o(this);
        return 2;
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.o0
    public final void on() {
        this.o00.o();
        for (om0 om0Var : this.o0o) {
            om0Var.o();
        }
    }

    private void m(long j) {
        com.thinkup.basead.exoplayer.m0.m.o oVar;
        boolean zM;
        this.oom = j;
        this.o00.mo();
        if (o()) {
            zM = false;
        } else {
            for (int i = 0; i < this.nm.size(); i++) {
                oVar = this.nm.get(i);
                long j2 = oVar.on;
                if (j2 == j && oVar.o == -9223372036854775807L) {
                    break;
                } else {
                    if (j2 > j) {
                        break;
                    }
                }
            }
            oVar = null;
            if (oVar != null) {
                zM = this.o00.m(oVar.o(0));
                this.m = Long.MIN_VALUE;
            } else {
                zM = this.o00.o(j, (j > oo() ? 1 : (j == oo() ? 0 : -1)) < 0) != -1;
                this.m = this.oom;
            }
        }
        if (zM) {
            for (om0 om0Var : this.o0o) {
                om0Var.mo();
                om0Var.o(j, false);
            }
            return;
        }
        this.ooo = j;
        this.n = false;
        this.nm.clear();
        if (this.n0.o()) {
            this.n0.m();
            return;
        }
        this.o00.o();
        for (om0 om0Var2 : this.o0o) {
            om0Var2.o();
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.omo
    public final void n() throws IOException {
        this.n0.n();
        this.n0.o();
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm
    public final long o0() {
        if (this.n) {
            return Long.MIN_VALUE;
        }
        if (o()) {
            return this.ooo;
        }
        long jMax = this.oom;
        com.thinkup.basead.exoplayer.m0.m.o oVarMm = mm();
        if (!oVarMm.om()) {
            if (this.nm.size() > 1) {
                oVarMm = this.nm.get(r2.size() - 2);
            } else {
                oVarMm = null;
            }
        }
        if (oVarMm != null) {
            jMax = Math.max(jMax, oVarMm.m0);
        }
        return Math.max(jMax, this.o00.on());
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm
    public final long oo() {
        if (o()) {
            return this.ooo;
        }
        if (this.n) {
            return Long.MIN_VALUE;
        }
        return mm().m0;
    }

    public final class o implements omo {
        private final om0 n;
        public final om<T> o;
        private final int o0;
        private boolean oo;

        public o(om<T> omVar, om0 om0Var, int i) {
            this.o = omVar;
            this.n = om0Var;
            this.o0 = i;
        }

        private void o0() {
            if (this.oo) {
                return;
            }
            om.this.mm.o(om.this.oo[this.o0], om.this.om[this.o0], 0, (Object) null, om.this.oom);
            this.oo = true;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final boolean m() {
            om omVar = om.this;
            if (omVar.n) {
                return true;
            }
            return !omVar.o() && this.n.n();
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final void n() {
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final int o(long j) {
            int iO;
            if (!om.this.n || j <= this.n.on()) {
                iO = this.n.o(j, true);
                if (iO == -1) {
                    iO = 0;
                }
            } else {
                iO = this.n.mn();
            }
            if (iO > 0) {
                o0();
            }
            return iO;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final int o(nm nmVar, com.thinkup.basead.exoplayer.n.oo ooVar, boolean z) {
            if (om.this.o()) {
                return -3;
            }
            om0 om0Var = this.n;
            om omVar = om.this;
            int iO = om0Var.o(nmVar, ooVar, z, omVar.n, omVar.m);
            if (iO == -4) {
                o0();
            }
            return iO;
        }

        private void o() {
            com.thinkup.basead.exoplayer.mn.o.m(om.this.on[this.o0]);
            om.this.on[this.o0] = false;
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm
    public final boolean n(long j) {
        if (this.n || this.n0.o()) {
            return false;
        }
        boolean zO = o();
        if (!zO) {
            mm();
        }
        oo ooVar = this.no;
        boolean z = ooVar.m;
        n nVar = ooVar.o;
        ooVar.o = null;
        ooVar.m = false;
        if (z) {
            this.ooo = -9223372036854775807L;
            this.n = true;
            return true;
        }
        if (nVar == null) {
            return false;
        }
        if (nVar instanceof com.thinkup.basead.exoplayer.m0.m.o) {
            com.thinkup.basead.exoplayer.m0.m.o oVar = (com.thinkup.basead.exoplayer.m0.m.o) nVar;
            if (zO) {
                long j2 = oVar.on;
                long j3 = this.ooo;
                if (j2 == j3) {
                    j3 = Long.MIN_VALUE;
                }
                this.m = j3;
                this.ooo = -9223372036854775807L;
            }
            oVar.o(this.o0m);
            this.nm.add(oVar);
        }
        this.mm.o(nVar.m, nVar.n, this.o, nVar.o0, nVar.oo, nVar.om, nVar.on, nVar.m0, this.n0.o(nVar, this, this.mn));
        return true;
    }

    private com.thinkup.basead.exoplayer.m0.m.o o0(int i) {
        com.thinkup.basead.exoplayer.m0.m.o oVar = this.nm.get(i);
        ArrayList<com.thinkup.basead.exoplayer.m0.m.o> arrayList = this.nm;
        m00.o((List) arrayList, i, arrayList.size());
        int i2 = 0;
        this.o00.o(oVar.o(0));
        while (true) {
            om0[] om0VarArr = this.o0o;
            if (i2 >= om0VarArr.length) {
                return oVar;
            }
            om0 om0Var = om0VarArr[i2];
            i2++;
            om0Var.o(oVar.o(i2));
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.o
    public final /* synthetic */ void o(oo0.n nVar, long j, long j2) {
        n nVar2 = (n) nVar;
        this.mm.o(nVar2.m, nVar2.n, this.o, nVar2.o0, nVar2.oo, nVar2.om, nVar2.on, nVar2.m0, j, j2, nVar2.o0());
        this.mo.o(this);
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.o
    public final /* synthetic */ void o(oo0.n nVar, long j, long j2, boolean z) {
        n nVar2 = (n) nVar;
        this.mm.m(nVar2.m, nVar2.n, this.o, nVar2.o0, nVar2.oo, nVar2.om, nVar2.on, nVar2.m0, j, j2, nVar2.o0());
        if (z) {
            return;
        }
        this.o00.o();
        for (om0 om0Var : this.o0o) {
            om0Var.o();
        }
        this.mo.o(this);
    }

    private void n(int i) {
        com.thinkup.basead.exoplayer.m0.m.o oVar = this.nm.get(i);
        no noVar = oVar.o0;
        if (!noVar.equals(this.o0n)) {
            this.mm.o(this.o, noVar, oVar.oo, oVar.om, oVar.on);
        }
        this.o0n = noVar;
    }

    @Override // com.thinkup.basead.exoplayer.m0.omo
    public final boolean m() {
        if (this.n) {
            return true;
        }
        return !o() && this.o00.n();
    }

    private void m(int i) {
        int iM = m(i, 0);
        if (iM > 0) {
            m00.o((List) this.nm, 0, iM);
        }
    }

    private void o(long j, boolean z) {
        int iO0 = this.o00.o0();
        this.o00.o(j, z, true);
        int iO02 = this.o00.o0();
        if (iO02 > iO0) {
            long jM0 = this.o00.m0();
            int i = 0;
            while (true) {
                om0[] om0VarArr = this.o0o;
                if (i >= om0VarArr.length) {
                    break;
                }
                om0VarArr[i].o(jM0, z, this.on[i]);
                i++;
            }
            int iM = m(iO02, 0);
            if (iM > 0) {
                m00.o((List) this.nm, 0, iM);
            }
        }
    }

    private int m(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.nm.size()) {
                return this.nm.size() - 1;
            }
        } while (this.nm.get(i2).o(0) <= i);
        return i2 - 1;
    }

    private om<T>.o o(long j, int i) {
        for (int i2 = 0; i2 < this.o0o.length; i2++) {
            if (this.oo[i2] == i) {
                com.thinkup.basead.exoplayer.mn.o.m(!this.on[i2]);
                this.on[i2] = true;
                this.o0o[i2].mo();
                this.o0o[i2].o(j, true);
                return new o(this, this.o0o[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    private void o(@Nullable m<T> mVar) {
        this.oo0 = mVar;
        this.o00.mm();
        for (om0 om0Var : this.o0o) {
            om0Var.mm();
        }
        this.n0.o(this);
    }

    @Override // com.thinkup.basead.exoplayer.m0.omo
    public final int o(nm nmVar, com.thinkup.basead.exoplayer.n.oo ooVar, boolean z) {
        if (o()) {
            return -3;
        }
        int iO = this.o00.o(nmVar, ooVar, z, this.n, this.m);
        if (iO == -4) {
            o(this.o00.oo(), 1);
        }
        return iO;
    }

    @Override // com.thinkup.basead.exoplayer.m0.omo
    public final int o(long j) {
        int iMn = 0;
        if (o()) {
            return 0;
        }
        if (this.n && j > this.o00.on()) {
            iMn = this.o00.mn();
        } else {
            int iO = this.o00.o(j, true);
            if (iO != -1) {
                iMn = iO;
            }
        }
        if (iMn > 0) {
            o(this.o00.oo(), iMn);
        }
        return iMn;
    }

    private void o(n nVar, long j, long j2) {
        this.mm.o(nVar.m, nVar.n, this.o, nVar.o0, nVar.oo, nVar.om, nVar.on, nVar.m0, j, j2, nVar.o0());
        this.mo.o(this);
    }

    private void o(n nVar, long j, long j2, boolean z) {
        this.mm.m(nVar.m, nVar.n, this.o, nVar.o0, nVar.oo, nVar.om, nVar.on, nVar.m0, j, j2, nVar.o0());
        if (z) {
            return;
        }
        this.o00.o();
        for (om0 om0Var : this.o0o) {
            om0Var.o();
        }
        this.mo.o(this);
    }

    private int o(n nVar, long j, long j2, IOException iOException) {
        boolean z;
        long jO0 = nVar.o0();
        boolean z2 = nVar instanceof com.thinkup.basead.exoplayer.m0.m.o;
        int size = this.nm.size() - 1;
        boolean z3 = (jO0 != 0 && z2 && o(size)) ? false : true;
        if (!this.m0.om()) {
            z = false;
        } else if (z3) {
            if (z2) {
                com.thinkup.basead.exoplayer.mn.o.m(o0(size) == nVar);
                if (this.nm.isEmpty()) {
                    this.ooo = this.oom;
                }
            }
            z = true;
        } else {
            Log.w(o0, "Ignoring attempt to cancel non-cancelable load.");
            z = false;
        }
        this.mm.o(nVar.m, nVar.n, this.o, nVar.o0, nVar.oo, nVar.om, nVar.on, nVar.m0, j, j2, jO0, iOException, z);
        if (!z) {
            return 0;
        }
        this.mo.o(this);
        return 2;
    }

    private static boolean o(n nVar) {
        return nVar instanceof com.thinkup.basead.exoplayer.m0.m.o;
    }

    private boolean o(int i) {
        int iOo;
        com.thinkup.basead.exoplayer.m0.m.o oVar = this.nm.get(i);
        if (this.o00.oo() > oVar.o(0)) {
            return true;
        }
        int i2 = 0;
        do {
            om0[] om0VarArr = this.o0o;
            if (i2 >= om0VarArr.length) {
                return false;
            }
            iOo = om0VarArr[i2].oo();
            i2++;
        } while (iOo <= oVar.o(i2));
        return true;
    }

    public final boolean o() {
        return this.ooo != -9223372036854775807L;
    }

    private void o(int i, int i2) {
        int iM = m(i - i2, 0);
        int iM2 = i2 == 1 ? iM : m(i - 1, iM);
        while (iM <= iM2) {
            n(iM);
            iM++;
        }
    }
}
