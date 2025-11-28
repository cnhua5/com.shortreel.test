package com.thinkup.basead.exoplayer.mo;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.onn;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mo.om;
import com.thinkup.basead.exoplayer.no;
import java.util.List;

/* loaded from: classes7.dex */
public final class o extends m {
    public static final int m = 25000;
    public static final int n = 25000;
    public static final int o = 10000;
    public static final float o0 = 0.75f;
    public static final long om = 2000;
    public static final float oo = 0.75f;
    private final com.thinkup.basead.exoplayer.mm.o0 mm;
    private final long mn;
    private final long n0;
    private final float nm;
    private final float nn;
    private final long no;
    private final long o00;
    private float o0m;
    private int o0n;
    private final com.thinkup.basead.exoplayer.mn.n o0o;
    private int oo0;
    private long ooo;

    /* renamed from: com.thinkup.basead.exoplayer.mo.o$o, reason: collision with other inner class name */
    public static final class C0471o implements om.o {
        private final int m;
        private final com.thinkup.basead.exoplayer.mn.n m0;
        private final int n;
        private final com.thinkup.basead.exoplayer.mm.o0 o;
        private final int o0;
        private final float om;
        private final long on;
        private final float oo;

        public C0471o(com.thinkup.basead.exoplayer.mm.o0 o0Var) {
            this(o0Var, 10000, 25000, 25000, 0.75f, com.thinkup.basead.exoplayer.mn.n.o);
        }

        private o m(onn onnVar, int... iArr) {
            return new o(onnVar, iArr, this.o, this.m, this.n, this.o0, this.oo, this.om, this.on, this.m0);
        }

        @Override // com.thinkup.basead.exoplayer.mo.om.o
        public final /* synthetic */ om o(onn onnVar, int[] iArr) {
            return new o(onnVar, iArr, this.o, this.m, this.n, this.o0, this.oo, this.om, this.on, this.m0);
        }

        private C0471o(com.thinkup.basead.exoplayer.mm.o0 o0Var, int i, int i2, int i3, float f) {
            this(o0Var, i, i2, i3, f, com.thinkup.basead.exoplayer.mn.n.o);
        }

        private C0471o(com.thinkup.basead.exoplayer.mm.o0 o0Var, int i, int i2, int i3, float f, com.thinkup.basead.exoplayer.mn.n nVar) {
            this.o = o0Var;
            this.m = i;
            this.n = i2;
            this.o0 = i3;
            this.oo = f;
            this.om = 0.75f;
            this.on = 2000L;
            this.m0 = nVar;
        }
    }

    private o(onn onnVar, int[] iArr, com.thinkup.basead.exoplayer.mm.o0 o0Var) {
        this(onnVar, iArr, o0Var, 10000L, 25000L, 25000L, 0.75f, 0.75f, 2000L, com.thinkup.basead.exoplayer.mn.n.o);
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final int m() {
        return this.o0n;
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final int n() {
        return this.oo0;
    }

    @Override // com.thinkup.basead.exoplayer.mo.m, com.thinkup.basead.exoplayer.mo.om
    public final void o() {
        this.ooo = -9223372036854775807L;
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    @Nullable
    public final Object o0() {
        return null;
    }

    public o(onn onnVar, int[] iArr, com.thinkup.basead.exoplayer.mm.o0 o0Var, long j, long j2, long j3, float f, float f2, long j4, com.thinkup.basead.exoplayer.mn.n nVar) {
        super(onnVar, iArr);
        this.mm = o0Var;
        this.mn = j * 1000;
        this.n0 = j2 * 1000;
        this.no = j3 * 1000;
        this.nm = f;
        this.nn = f2;
        this.o00 = j4;
        this.o0o = nVar;
        this.o0m = 1.0f;
        this.oo0 = 1;
        this.ooo = -9223372036854775807L;
        this.o0n = o(Long.MIN_VALUE);
    }

    private long m(long j) {
        return (j == -9223372036854775807L || j > this.mn) ? this.mn : (long) (j * this.nn);
    }

    @Override // com.thinkup.basead.exoplayer.mo.m, com.thinkup.basead.exoplayer.mo.om
    public final void o(float f) {
        this.o0m = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    @Override // com.thinkup.basead.exoplayer.mo.om
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(long r6, long r8) {
        /*
            r5 = this;
            com.thinkup.basead.exoplayer.mn.n r0 = r5.o0o
            long r0 = r0.o()
            int r2 = r5.o0n
            int r3 = r5.o(r0)
            r5.o0n = r3
            if (r3 != r2) goto L11
            goto L56
        L11:
            boolean r0 = r5.m(r2, r0)
            if (r0 != 0) goto L4f
            com.thinkup.basead.exoplayer.no r0 = r5.o(r2)
            int r1 = r5.o0n
            com.thinkup.basead.exoplayer.no r1 = r5.o(r1)
            int r1 = r1.o0
            int r0 = r0.o0
            if (r1 <= r0) goto L45
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 == 0) goto L3c
            long r3 = r5.mn
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 > 0) goto L3c
            float r8 = (float) r8
            float r9 = r5.nn
            float r8 = r8 * r9
            long r8 = (long) r8
            goto L3e
        L3c:
            long r8 = r5.mn
        L3e:
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 >= 0) goto L45
            r5.o0n = r2
            goto L4f
        L45:
            if (r1 >= r0) goto L4f
            long r8 = r5.n0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 < 0) goto L4f
            r5.o0n = r2
        L4f:
            int r6 = r5.o0n
            if (r6 == r2) goto L56
            r6 = 3
            r5.oo0 = r6
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mo.o.o(long, long):void");
    }

    @Override // com.thinkup.basead.exoplayer.mo.m, com.thinkup.basead.exoplayer.mo.om
    public final int o(long j, List<? extends com.thinkup.basead.exoplayer.m0.m.mo> list) {
        int i;
        int i2;
        long jO = this.o0o.o();
        long j2 = this.ooo;
        if (j2 != -9223372036854775807L && jO - j2 < this.o00) {
            return list.size();
        }
        this.ooo = jO;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        if (m00.m(list.get(size - 1).on - j, this.o0m) >= this.no) {
            no noVarO = o(o(jO));
            for (int i3 = 0; i3 < size; i3++) {
                com.thinkup.basead.exoplayer.m0.m.mo moVar = list.get(i3);
                no noVar = moVar.o0;
                if (m00.m(moVar.on - j, this.o0m) >= this.no && noVar.o0 < noVarO.o0 && (i = noVar.nm) != -1 && i < 720 && (i2 = noVar.no) != -1 && i2 < 1280 && i < noVarO.nm) {
                    return i3;
                }
            }
        }
        return size;
    }

    private int o(long j) {
        long jO = (long) (this.mm.o() * this.nm);
        int i = 0;
        for (int i2 = 0; i2 < this.m0; i2++) {
            if (j == Long.MIN_VALUE || !m(i2, j)) {
                if (Math.round(o(i2).o0 * this.o0m) <= jO) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }
}
