package com.thinkup.basead.exoplayer.oo.o;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.o00;
import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.basead.exoplayer.mn.ono;
import com.thinkup.basead.exoplayer.o0.oo;
import com.thinkup.basead.exoplayer.oo.mn;
import com.thinkup.basead.exoplayer.oo.no;
import com.thinkup.basead.exoplayer.oo.o.o;
import com.thinkup.basead.exoplayer.oo0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class oo implements com.thinkup.basead.exoplayer.oo.oo {
    public static final int m0 = 16;
    private static final String mm = "FragmentedMp4Extractor";
    private static final int mo = 8;
    private static final int nm = 0;
    private static final int nn = 1;
    private static final int o00 = 2;
    private static final int o0m = 4;
    private static final int o0o = 3;
    public static final int om = 2;
    public static final int on = 4;
    public static final int oo = 1;

    @Nullable
    private final com.thinkup.basead.exoplayer.oo.no m00;
    private int m0m;
    private long m0n;
    private int m0o;
    private long mm0;
    private long mmm;
    private n mmn;
    private long mmo;
    private int mn0;
    private int mnm;
    private boolean mnn;
    private int mno;
    private int mo0;
    private long mom;
    private int mon;
    private o0n moo;
    private com.thinkup.basead.exoplayer.oo.on n00;
    private com.thinkup.basead.exoplayer.oo.no[] n0m;
    private boolean n0n;
    private com.thinkup.basead.exoplayer.oo.no[] n0o;
    private final int o0n;
    private final o0n om0;
    private final o0n omm;

    @Nullable
    private final ono omn;
    private final o0n omo;
    private final o0n on0;
    private final ArrayDeque<o.C0481o> onm;
    private final ArrayDeque<m> onn;
    private final byte[] ono;

    @Nullable
    private final mm oo0;

    @Nullable
    private final com.thinkup.basead.exoplayer.o0.oo oom;
    private final SparseArray<n> oon;
    private final List<com.thinkup.basead.exoplayer.no> ooo;
    public static final com.thinkup.basead.exoplayer.oo.m0 o0 = new com.thinkup.basead.exoplayer.oo.m0() { // from class: com.thinkup.basead.exoplayer.oo.o.oo.1
        @Override // com.thinkup.basead.exoplayer.oo.m0
        public final com.thinkup.basead.exoplayer.oo.oo[] o() {
            return new com.thinkup.basead.exoplayer.oo.oo[]{new oo()};
        }
    };
    private static final int mn = m00.om("seig");
    private static final byte[] n0 = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final com.thinkup.basead.exoplayer.no no = com.thinkup.basead.exoplayer.no.o((String) null, "application/x-emsg");

    public static final class m {
        public final int m;
        public final long o;

        public m(long j, int i) {
            this.o = j;
            this.m = i;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    public oo() {
        this(0);
    }

    private boolean m(com.thinkup.basead.exoplayer.oo.om omVar) throws oo0 {
        if (this.mo0 == 0) {
            if (!omVar.o(this.on0.o, 0, 8, true)) {
                return false;
            }
            this.mo0 = 8;
            this.on0.n(0);
            this.m0n = this.on0.m0();
            this.m0m = this.on0.mo();
        }
        long j = this.m0n;
        if (j == 1) {
            omVar.m(this.on0.o, 8, 8);
            this.mo0 += 8;
            this.m0n = this.on0.nm();
        } else if (j == 0) {
            long jO0 = omVar.o0();
            if (jO0 == -1 && !this.onm.isEmpty()) {
                jO0 = this.onm.peek().omo0;
            }
            if (jO0 != -1) {
                this.m0n = (jO0 - omVar.n()) + this.mo0;
            }
        }
        if (this.m0n < this.mo0) {
            throw new oo0("Atom size less than header length (unsupported).");
        }
        long jN = omVar.n() - this.mo0;
        if (this.m0m == com.thinkup.basead.exoplayer.oo.o.o.mmm) {
            int size = this.oon.size();
            for (int i = 0; i < size; i++) {
                n0 n0Var = this.oon.valueAt(i).m;
                n0Var.m = jN;
                n0Var.o0 = jN;
                n0Var.n = jN;
            }
        }
        int i2 = this.m0m;
        if (i2 == com.thinkup.basead.exoplayer.oo.o.o.no) {
            this.mmn = null;
            this.mom = this.m0n + jN;
            if (!this.n0n) {
                this.n00.o(new mn.m(this.mmo, jN));
                this.n0n = true;
            }
            this.m0o = 2;
            return true;
        }
        if (i2 == com.thinkup.basead.exoplayer.oo.o.o.m0o || i2 == com.thinkup.basead.exoplayer.oo.o.o.m0n || i2 == com.thinkup.basead.exoplayer.oo.o.o.mo0 || i2 == com.thinkup.basead.exoplayer.oo.o.o.moo || i2 == com.thinkup.basead.exoplayer.oo.o.o.mom || i2 == com.thinkup.basead.exoplayer.oo.o.o.mmm || i2 == com.thinkup.basead.exoplayer.oo.o.o.mmn || i2 == com.thinkup.basead.exoplayer.oo.o.o.mn0 || i2 == com.thinkup.basead.exoplayer.oo.o.o.mnn) {
            long jN2 = (omVar.n() + this.m0n) - 8;
            this.onm.push(new o.C0481o(this.m0m, jN2));
            if (this.m0n == this.mo0) {
                o(jN2);
            } else {
                o();
            }
        } else if (i2 == com.thinkup.basead.exoplayer.oo.o.o.n0m || i2 == com.thinkup.basead.exoplayer.oo.o.o.n0o || i2 == com.thinkup.basead.exoplayer.oo.o.o.m0m || i2 == com.thinkup.basead.exoplayer.oo.o.o.m00 || i2 == com.thinkup.basead.exoplayer.oo.o.o.n0n || i2 == com.thinkup.basead.exoplayer.oo.o.o.on0 || i2 == com.thinkup.basead.exoplayer.oo.o.o.ono || i2 == com.thinkup.basead.exoplayer.oo.o.o.mnm || i2 == com.thinkup.basead.exoplayer.oo.o.o.onm || i2 == com.thinkup.basead.exoplayer.oo.o.o.onn || i2 == com.thinkup.basead.exoplayer.oo.o.o.no0 || i2 == com.thinkup.basead.exoplayer.oo.o.o.nn0 || i2 == com.thinkup.basead.exoplayer.oo.o.o.nno || i2 == com.thinkup.basead.exoplayer.oo.o.o.o00o || i2 == com.thinkup.basead.exoplayer.oo.o.o.o000 || i2 == com.thinkup.basead.exoplayer.oo.o.o.nnm || i2 == com.thinkup.basead.exoplayer.oo.o.o.nnn || i2 == com.thinkup.basead.exoplayer.oo.o.o.n00 || i2 == com.thinkup.basead.exoplayer.oo.o.o.mno || i2 == com.thinkup.basead.exoplayer.oo.o.o.oomm) {
            if (this.mo0 != 8) {
                throw new oo0("Leaf atom defines extended atom size (unsupported).");
            }
            long j2 = this.m0n;
            if (j2 > 2147483647L) {
                throw new oo0("Leaf atom with length > 2147483647 (unsupported).");
            }
            o0n o0nVar = new o0n((int) j2);
            this.moo = o0nVar;
            System.arraycopy(this.on0.o, 0, o0nVar.o, 0, 8);
            this.m0o = 1;
        } else {
            if (this.m0n > 2147483647L) {
                throw new oo0("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.moo = null;
            this.m0o = 1;
        }
        return true;
    }

    private static long o0(o0n o0nVar) {
        o0nVar.n(8);
        return com.thinkup.basead.exoplayer.oo.o.o.o(o0nVar.mo()) == 1 ? o0nVar.nm() : o0nVar.m0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [int] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.thinkup.basead.exoplayer.oo.no] */
    private boolean oo(com.thinkup.basead.exoplayer.oo.om omVar) throws oo0 {
        ?? r17;
        no.o oVar;
        boolean z;
        int i;
        int iO;
        int i2;
        int i3 = 4;
        int i4 = 1;
        if (this.m0o == 3) {
            if (this.mmn == null) {
                SparseArray<n> sparseArray = this.oon;
                int size = sparseArray.size();
                long j = Long.MAX_VALUE;
                n nVar = null;
                for (int i5 = 0; i5 < size; i5++) {
                    n nVarValueAt = sparseArray.valueAt(i5);
                    int i6 = nVarValueAt.on;
                    n0 n0Var = nVarValueAt.m;
                    if (i6 != n0Var.oo) {
                        long j2 = n0Var.on[i6];
                        if (j2 < j) {
                            nVar = nVarValueAt;
                            j = j2;
                        }
                    }
                }
                i2 = 0;
                if (nVar == null) {
                    int iN = (int) (this.mom - omVar.n());
                    if (iN < 0) {
                        throw new oo0("Offset to end of mdat was negative.");
                    }
                    omVar.n(iN);
                    o();
                    return false;
                }
                int iN2 = (int) (nVar.m.on[nVar.on] - omVar.n());
                if (iN2 < 0) {
                    Log.w(mm, "Ignoring negative offset to sample data.");
                    iN2 = 0;
                }
                omVar.n(iN2);
                this.mmn = nVar;
            } else {
                i2 = 0;
            }
            n nVar2 = this.mmn;
            int[] iArr = nVar2.m.mo;
            int i7 = nVar2.oo;
            int i8 = iArr[i7];
            this.mn0 = i8;
            if (i7 < nVar2.m0) {
                omVar.n(i8);
                n.o(this.mmn);
                if (!this.mmn.m()) {
                    this.mmn = null;
                }
                this.m0o = 3;
                return true;
            }
            if (nVar2.n.mo == 1) {
                this.mn0 = i8 - 8;
                omVar.n(8);
            }
            int iN3 = this.mmn.n();
            this.mno = iN3;
            this.mn0 += iN3;
            this.m0o = 4;
            this.mnm = i2;
        }
        n nVar3 = this.mmn;
        n0 n0Var2 = nVar3.m;
        mm mmVar = nVar3.n;
        ?? r9 = nVar3.o;
        int i9 = nVar3.oo;
        long jM = n0Var2.m(i9) * 1000;
        ono onoVar = this.omn;
        if (onoVar != null) {
            jM = onoVar.m(jM);
        }
        int i10 = mmVar.n0;
        if (i10 == 0) {
            r17 = 1;
            while (true) {
                int i11 = this.mno;
                int i12 = this.mn0;
                if (i11 >= i12) {
                    break;
                }
                this.mno += r9.o(omVar, i12 - i11, false);
            }
        } else {
            byte[] bArr = this.omo.o;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i13 = i10 + 1;
            int i14 = 4 - i10;
            while (this.mno < this.mn0) {
                int i15 = this.mnm;
                if (i15 == 0) {
                    omVar.m(bArr, i14, i13);
                    this.omo.n(0);
                    this.mnm = this.omo.no() - i4;
                    this.om0.n(0);
                    r9.o(this.om0, i3);
                    r9.o(this.omo, i4);
                    this.mnn = (this.n0m.length <= 0 || !o00.o(mmVar.m0.m0, bArr[i3])) ? 0 : i4;
                    this.mno += 5;
                    this.mn0 += i14;
                } else {
                    if (this.mnn) {
                        this.omm.o(i15);
                        omVar.m(this.omm.o, 0, this.mnm);
                        r9.o(this.omm, this.mnm);
                        iO = this.mnm;
                        o0n o0nVar = this.omm;
                        int iO2 = o00.o(o0nVar.o, o0nVar.m());
                        i = i4;
                        this.omm.n("video/hevc".equals(mmVar.m0.m0) ? 1 : 0);
                        this.omm.m(iO2);
                    } else {
                        i = i4;
                        iO = r9.o(omVar, i15, false);
                    }
                    this.mno += iO;
                    this.mnm -= iO;
                    i4 = i;
                    i3 = 4;
                }
            }
            r17 = i4;
        }
        boolean z2 = n0Var2.n0[i9];
        if (n0Var2.no) {
            ?? r1 = (z2 ? 1 : 0) | 0;
            mn mnVarO = n0Var2.nn;
            if (mnVarO == null) {
                mnVarO = mmVar.o(n0Var2.o.o);
            }
            oVar = mnVarO.n;
            z = r1;
        } else {
            oVar = null;
            z = z2;
        }
        r9.o(jM, z, this.mn0, 0, oVar);
        while (!this.onn.isEmpty()) {
            m mVarRemoveFirst = this.onn.removeFirst();
            this.mon -= mVarRemoveFirst.m;
            long jM2 = mVarRemoveFirst.o + jM;
            ono onoVar2 = this.omn;
            if (onoVar2 != null) {
                jM2 = onoVar2.m(jM2);
            }
            long j3 = jM2;
            for (com.thinkup.basead.exoplayer.oo.no noVar : this.n0o) {
                noVar.o(j3, 1, mVarRemoveFirst.m, this.mon, null);
            }
        }
        if (!this.mmn.m()) {
            this.mmn = null;
        }
        this.m0o = 3;
        return r17;
    }

    @Override // com.thinkup.basead.exoplayer.oo.oo
    public final void n() {
    }

    @Override // com.thinkup.basead.exoplayer.oo.oo
    public final boolean o(com.thinkup.basead.exoplayer.oo.om omVar) {
        return mo.o(omVar);
    }

    public oo(int i) {
        this(i, null);
    }

    private void n(com.thinkup.basead.exoplayer.oo.om omVar) throws oo0 {
        long jNm;
        long jNm2;
        int i = ((int) this.m0n) - this.mo0;
        o0n o0nVar = this.moo;
        if (o0nVar != null) {
            omVar.m(o0nVar.o, 8, i);
            o.m mVar = new o.m(this.m0m, this.moo);
            long jN = omVar.n();
            if (this.onm.isEmpty()) {
                int i2 = mVar.om0n;
                if (i2 == com.thinkup.basead.exoplayer.oo.o.o.m00) {
                    o0n o0nVar2 = mVar.omo0;
                    o0nVar2.n(8);
                    int iO = com.thinkup.basead.exoplayer.oo.o.o.o(o0nVar2.mo());
                    o0nVar2.o0(4);
                    long jM0 = o0nVar2.m0();
                    if (iO == 0) {
                        jNm = o0nVar2.m0();
                        jNm2 = o0nVar2.m0();
                    } else {
                        jNm = o0nVar2.nm();
                        jNm2 = o0nVar2.nm();
                    }
                    long j = jN + jNm2;
                    long jO = m00.o(jNm, 1000000L, jM0);
                    o0nVar2.o0(2);
                    int iOo = o0nVar2.oo();
                    int[] iArr = new int[iOo];
                    long[] jArr = new long[iOo];
                    long[] jArr2 = new long[iOo];
                    long[] jArr3 = new long[iOo];
                    long j2 = jNm;
                    long jO2 = jO;
                    int i3 = 0;
                    while (i3 < iOo) {
                        int iMo = o0nVar2.mo();
                        if ((iMo & Integer.MIN_VALUE) != 0) {
                            throw new oo0("Unhandled indirect reference");
                        }
                        long jM02 = o0nVar2.m0();
                        iArr[i3] = iMo & Integer.MAX_VALUE;
                        jArr[i3] = j;
                        jArr3[i3] = jO2;
                        long j3 = j2 + jM02;
                        long[] jArr4 = jArr;
                        long[] jArr5 = jArr2;
                        int i4 = i3;
                        jO2 = m00.o(j3, 1000000L, jM0);
                        jArr5[i4] = jO2 - jArr3[i4];
                        o0nVar2.o0(4);
                        j += iArr[i4];
                        int i5 = i4 + 1;
                        jArr2 = jArr5;
                        j2 = j3;
                        i3 = i5;
                        jArr = jArr4;
                    }
                    Pair pairCreate = Pair.create(Long.valueOf(jO), new com.thinkup.basead.exoplayer.oo.o(iArr, jArr, jArr2, jArr3));
                    this.mmm = ((Long) pairCreate.first).longValue();
                    this.n00.o((com.thinkup.basead.exoplayer.oo.mn) pairCreate.second);
                    this.n0n = true;
                } else if (i2 == com.thinkup.basead.exoplayer.oo.o.o.oomm) {
                    o0n o0nVar3 = mVar.omo0;
                    com.thinkup.basead.exoplayer.oo.no[] noVarArr = this.n0o;
                    if (noVarArr != null && noVarArr.length != 0) {
                        o0nVar3.n(12);
                        int iO2 = o0nVar3.o();
                        o0nVar3.o00();
                        o0nVar3.o00();
                        long jO3 = m00.o(o0nVar3.m0(), 1000000L, o0nVar3.m0());
                        for (com.thinkup.basead.exoplayer.oo.no noVar : this.n0o) {
                            o0nVar3.n(12);
                            noVar.o(o0nVar3, iO2);
                        }
                        long j4 = this.mmm;
                        if (j4 != -9223372036854775807L) {
                            long jM = j4 + jO3;
                            ono onoVar = this.omn;
                            if (onoVar != null) {
                                jM = onoVar.m(jM);
                            }
                            long j5 = jM;
                            for (com.thinkup.basead.exoplayer.oo.no noVar2 : this.n0o) {
                                noVar2.o(j5, 1, iO2, 0, null);
                            }
                        } else {
                            this.onn.addLast(new m(jO3, iO2));
                            this.mon += iO2;
                        }
                    }
                }
            } else {
                this.onm.peek().o(mVar);
            }
        } else {
            omVar.n(i);
        }
        o(omVar.n());
    }

    @Override // com.thinkup.basead.exoplayer.oo.oo
    public final void o(com.thinkup.basead.exoplayer.oo.on onVar) {
        this.n00 = onVar;
        mm mmVar = this.oo0;
        if (mmVar != null) {
            n nVar = new n(onVar.o(0, mmVar.o0));
            nVar.o(this.oo0, new com.thinkup.basead.exoplayer.oo.o.n(0, 0, 0, 0));
            this.oon.put(0, nVar);
            m();
            this.n00.c_();
        }
    }

    private oo(int i, @Nullable ono onoVar) {
        this(i, onoVar, null, null);
    }

    public static final class n {
        public int m0;
        public mm n;
        public final com.thinkup.basead.exoplayer.oo.no o;
        public com.thinkup.basead.exoplayer.oo.o.n o0;
        public int om;
        public int on;
        public int oo;
        public final n0 m = new n0();
        private final o0n mo = new o0n(1);
        private final o0n mm = new o0n();

        public n(com.thinkup.basead.exoplayer.oo.no noVar) {
            this.o = noVar;
        }

        private void o0() {
            n0 n0Var = this.m;
            if (n0Var.no) {
                o0n o0nVar = n0Var.o0o;
                int i = oo().o0;
                if (i != 0) {
                    o0nVar.o0(i);
                }
                if (this.m.nm[this.oo]) {
                    o0nVar.o0(o0nVar.oo() * 6);
                }
            }
        }

        private mn oo() {
            n0 n0Var = this.m;
            int i = n0Var.o.o;
            mn mnVar = n0Var.nn;
            return mnVar != null ? mnVar : this.n.o(i);
        }

        public final boolean m() {
            this.oo++;
            int i = this.om + 1;
            this.om = i;
            int[] iArr = this.m.m0;
            int i2 = this.on;
            if (i != iArr[i2]) {
                return true;
            }
            this.on = i2 + 1;
            this.om = 0;
            return false;
        }

        public final int n() {
            o0n o0nVar;
            if (!this.m.no) {
                return 0;
            }
            mn mnVarOo = oo();
            int length = mnVarOo.o0;
            if (length != 0) {
                o0nVar = this.m.o0o;
            } else {
                byte[] bArr = mnVarOo.oo;
                this.mm.o(bArr, bArr.length);
                o0n o0nVar2 = this.mm;
                length = bArr.length;
                o0nVar = o0nVar2;
            }
            boolean z = this.m.nm[this.oo];
            o0n o0nVar3 = this.mo;
            o0nVar3.o[0] = (byte) ((z ? 128 : 0) | length);
            o0nVar3.n(0);
            this.o.o(this.mo, 1);
            this.o.o(o0nVar, length);
            if (!z) {
                return length + 1;
            }
            o0n o0nVar4 = this.m.o0o;
            int iOo = o0nVar4.oo();
            o0nVar4.o0(-2);
            int i = (iOo * 6) + 2;
            this.o.o(o0nVar4, i);
            return length + 1 + i;
        }

        public final void o(mm mmVar, com.thinkup.basead.exoplayer.oo.o.n nVar) {
            this.n = (mm) com.thinkup.basead.exoplayer.mn.o.o(mmVar);
            this.o0 = (com.thinkup.basead.exoplayer.oo.o.n) com.thinkup.basead.exoplayer.mn.o.o(nVar);
            this.o.o(mmVar.m0);
            o();
        }

        public final void o(com.thinkup.basead.exoplayer.o0.oo ooVar) {
            mn mnVarO = this.n.o(this.m.o.o);
            this.o.o(this.n.m0.o(ooVar.o(mnVarO != null ? mnVarO.m : null)));
        }

        public final void o() {
            this.m.o();
            this.oo = 0;
            this.on = 0;
            this.om = 0;
            this.m0 = 0;
        }

        public final void o(long j) {
            long jO = com.thinkup.basead.exoplayer.m.o(j);
            int i = this.oo;
            while (true) {
                n0 n0Var = this.m;
                if (i >= n0Var.om || n0Var.m(i) >= jO) {
                    return;
                }
                if (this.m.n0[i]) {
                    this.m0 = i;
                }
                i++;
            }
        }

        public static /* synthetic */ void o(n nVar) {
            n0 n0Var = nVar.m;
            if (n0Var.no) {
                o0n o0nVar = n0Var.o0o;
                int i = nVar.oo().o0;
                if (i != 0) {
                    o0nVar.o0(i);
                }
                if (nVar.m.nm[nVar.oo]) {
                    o0nVar.o0(o0nVar.oo() * 6);
                }
            }
        }
    }

    private oo(int i, @Nullable ono onoVar, @Nullable mm mmVar, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar) {
        this(i, onoVar, mmVar, ooVar, Collections.EMPTY_LIST);
    }

    private void o0(com.thinkup.basead.exoplayer.oo.om omVar) throws oo0 {
        int size = this.oon.size();
        n nVarValueAt = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            n0 n0Var = this.oon.valueAt(i).m;
            if (n0Var.o0m) {
                long j2 = n0Var.o0;
                if (j2 < j) {
                    nVarValueAt = this.oon.valueAt(i);
                    j = j2;
                }
            }
        }
        if (nVarValueAt == null) {
            this.m0o = 3;
            return;
        }
        int iN = (int) (j - omVar.n());
        if (iN >= 0) {
            omVar.n(iN);
            n0 n0Var2 = nVarValueAt.m;
            omVar.m(n0Var2.o0o.o, 0, n0Var2.o00);
            n0Var2.o0o.n(0);
            n0Var2.o0m = false;
            return;
        }
        throw new oo0("Offset to encryption data was negative.");
    }

    private oo(int i, @Nullable ono onoVar, @Nullable mm mmVar, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar, List<com.thinkup.basead.exoplayer.no> list) {
        this(i, onoVar, mmVar, ooVar, list, null);
    }

    private oo(int i, @Nullable ono onoVar, @Nullable mm mmVar, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar, List<com.thinkup.basead.exoplayer.no> list, @Nullable com.thinkup.basead.exoplayer.oo.no noVar) {
        this.o0n = i | (mmVar != null ? 8 : 0);
        this.omn = onoVar;
        this.oo0 = mmVar;
        this.oom = ooVar;
        this.ooo = Collections.unmodifiableList(list);
        this.m00 = noVar;
        this.on0 = new o0n(16);
        this.om0 = new o0n(o00.o);
        this.omo = new o0n(5);
        this.omm = new o0n();
        this.ono = new byte[16];
        this.onm = new ArrayDeque<>();
        this.onn = new ArrayDeque<>();
        this.oon = new SparseArray<>();
        this.mmo = -9223372036854775807L;
        this.mm0 = -9223372036854775807L;
        this.mmm = -9223372036854775807L;
        o();
    }

    @Override // com.thinkup.basead.exoplayer.oo.oo
    public final void o(long j, long j2) {
        int size = this.oon.size();
        for (int i = 0; i < size; i++) {
            this.oon.valueAt(i).o();
        }
        this.onn.clear();
        this.mon = 0;
        this.mm0 = j2;
        this.onm.clear();
        o();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        r2 = r28.mmn;
        r3 = r2.m.mo;
        r7 = r2.oo;
        r3 = r3[r7];
        r28.mn0 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0092, code lost:
    
        if (r7 >= r2.m0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0094, code lost:
    
        r29.n(r3);
        com.thinkup.basead.exoplayer.oo.o.oo.n.o(r28.mmn);
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a2, code lost:
    
        if (r28.mmn.m() != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a4, code lost:
    
        r28.mmn = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
    
        r28.m0o = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a8, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        if (r2.n.mo != 1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b2, code lost:
    
        r28.mn0 = r3 - 8;
        r29.n(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b8, code lost:
    
        r2 = r28.mmn.n();
        r28.mno = r2;
        r28.mn0 += r2;
        r28.m0o = 4;
        r28.mnm = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ce, code lost:
    
        r2 = r28.mmn;
        r3 = r2.m;
        r5 = r2.n;
        r7 = r2.o;
        r2 = r2.oo;
        r8 = r3.m(r2) * 1000;
        r10 = r28.omn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e1, code lost:
    
        if (r10 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e3, code lost:
    
        r8 = r10.m(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e7, code lost:
    
        r19 = r8;
        r8 = r5.n0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00eb, code lost:
    
        if (r8 == 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ed, code lost:
    
        r9 = r28.omo.o;
        r9[0] = 0;
        r9[1] = 0;
        r9[r30] = 0;
        r10 = r8 + 1;
        r8 = 4 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0103, code lost:
    
        if (r28.mno >= r28.mn0) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0105, code lost:
    
        r12 = r28.mnm;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0107, code lost:
    
        if (r12 != 0) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0109, code lost:
    
        r29.m(r9, r8, r10);
        r28.omo.n(0);
        r28.mnm = r28.omo.no() - r6;
        r28.om0.n(0);
        r7.o(r28.om0, 4);
        r7.o(r28.omo, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x012e, code lost:
    
        if (r28.n0m.length <= 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x013a, code lost:
    
        if (com.thinkup.basead.exoplayer.mn.o00.o(r5.m0.m0, r9[4]) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x013c, code lost:
    
        r12 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013e, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x013f, code lost:
    
        r28.mnn = r12;
        r28.mno += 5;
        r28.mn0 += r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014f, code lost:
    
        if (r28.mnn == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0151, code lost:
    
        r28.omm.o(r12);
        r29.m(r28.omm.o, 0, r28.mnm);
        r7.o(r28.omm, r28.mnm);
        r12 = r28.mnm;
        r13 = r28.omm;
        r13 = com.thinkup.basead.exoplayer.mn.o00.o(r13.o, r13.m());
        r28.omm.n("video/hevc".equals(r5.m0.m0) ? 1 : 0);
        r28.omm.m(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x018a, code lost:
    
        r12 = r7.o(r29, r12, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x018f, code lost:
    
        r28.mno += r12;
        r28.mnm -= r12;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019c, code lost:
    
        r6 = r28.mno;
        r8 = r28.mn0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a0, code lost:
    
        if (r6 >= r8) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a2, code lost:
    
        r28.mno += r7.o(r29, r8 - r6, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01ae, code lost:
    
        r1 = r3.n0[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01b4, code lost:
    
        if (r3.no == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b6, code lost:
    
        r1 = (r1 ? 1 : 0) | 0;
        r2 = r3.nn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01bb, code lost:
    
        if (r2 == null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01be, code lost:
    
        r2 = r5.o(r3.o.o);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01c6, code lost:
    
        r24 = r2.n;
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01cd, code lost:
    
        r24 = null;
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01d0, code lost:
    
        r7.o(r19, r1, r28.mn0, 0, r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01e1, code lost:
    
        if (r28.onn.isEmpty() != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e3, code lost:
    
        r1 = r28.onn.removeFirst();
        r28.mon -= r1.m;
        r2 = r19 + r1.o;
        r5 = r28.omn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01f8, code lost:
    
        if (r5 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01fa, code lost:
    
        r2 = r5.m(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01fe, code lost:
    
        r22 = r2;
        r2 = r28.n0o;
        r3 = r2.length;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0204, code lost:
    
        if (r5 >= r3) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0206, code lost:
    
        r2[r5].o(r22, 1, r1.m, r28.mon, null);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0220, code lost:
    
        if (r28.mmn.m() != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0222, code lost:
    
        r28.mmn = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0224, code lost:
    
        r28.m0o = 3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r21v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.thinkup.basead.exoplayer.oo.no] */
    @Override // com.thinkup.basead.exoplayer.oo.oo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int o(com.thinkup.basead.exoplayer.oo.om r29, com.thinkup.basead.exoplayer.oo.mm r30) throws com.thinkup.basead.exoplayer.oo0 {
        /*
            Method dump skipped, instructions count: 1469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.oo.o.oo.o(com.thinkup.basead.exoplayer.oo.om, com.thinkup.basead.exoplayer.oo.mm):int");
    }

    private void m(o.C0481o c0481o) throws oo0 {
        int i = 0;
        com.thinkup.basead.exoplayer.mn.o.m(this.oo0 == null, "Unexpected moov box.");
        com.thinkup.basead.exoplayer.o0.oo ooVarO = this.oom;
        if (ooVarO == null) {
            ooVarO = o(c0481o.omoo);
        }
        com.thinkup.basead.exoplayer.o0.oo ooVar = ooVarO;
        o.C0481o c0481oOo = c0481o.oo(com.thinkup.basead.exoplayer.oo.o.o.mn0);
        SparseArray sparseArray = new SparseArray();
        int size = c0481oOo.omoo.size();
        long jN = -9223372036854775807L;
        for (int i2 = 0; i2 < size; i2++) {
            o.m mVar = c0481oOo.omoo.get(i2);
            int i3 = mVar.om0n;
            if (i3 == com.thinkup.basead.exoplayer.oo.o.o.onm) {
                Pair<Integer, com.thinkup.basead.exoplayer.oo.o.n> pairM = m(mVar.omo0);
                sparseArray.put(((Integer) pairM.first).intValue(), (com.thinkup.basead.exoplayer.oo.o.n) pairM.second);
            } else if (i3 == com.thinkup.basead.exoplayer.oo.o.o.mno) {
                jN = n(mVar.omo0);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = c0481o.omom.size();
        for (int i4 = 0; i4 < size2; i4++) {
            o.C0481o c0481o2 = c0481o.omom.get(i4);
            if (c0481o2.om0n == com.thinkup.basead.exoplayer.oo.o.o.m0n) {
                mm mmVarO = com.thinkup.basead.exoplayer.oo.o.m.o(c0481o2, c0481o.o0(com.thinkup.basead.exoplayer.oo.o.o.m0m), jN, ooVar, (this.o0n & 16) != 0, false);
                if (mmVarO != null) {
                    sparseArray2.put(mmVarO.n, mmVarO);
                }
            }
        }
        int size3 = sparseArray2.size();
        if (this.oon.size() == 0) {
            while (i < size3) {
                mm mmVar = (mm) sparseArray2.valueAt(i);
                n nVar = new n(this.n00.o(i, mmVar.o0));
                nVar.o(mmVar, o((SparseArray<com.thinkup.basead.exoplayer.oo.o.n>) sparseArray, mmVar.n));
                this.oon.put(mmVar.n, nVar);
                this.mmo = Math.max(this.mmo, mmVar.on);
                i++;
            }
            m();
            this.n00.c_();
            return;
        }
        com.thinkup.basead.exoplayer.mn.o.m(this.oon.size() == size3);
        while (i < size3) {
            mm mmVar2 = (mm) sparseArray2.valueAt(i);
            this.oon.get(mmVar2.n).o(mmVar2, o((SparseArray<com.thinkup.basead.exoplayer.oo.o.n>) sparseArray, mmVar2.n));
            i++;
        }
    }

    private void n(o.C0481o c0481o) throws oo0 {
        o(c0481o, this.oon, this.o0n, this.ono);
        com.thinkup.basead.exoplayer.o0.oo ooVarO = this.oom != null ? null : o(c0481o.omoo);
        if (ooVarO != null) {
            int size = this.oon.size();
            for (int i = 0; i < size; i++) {
                this.oon.valueAt(i).o(ooVarO);
            }
        }
        if (this.mm0 != -9223372036854775807L) {
            int size2 = this.oon.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.oon.valueAt(i2).o(this.mm0);
            }
            this.mm0 = -9223372036854775807L;
        }
    }

    private static long n(o0n o0nVar) {
        o0nVar.n(8);
        return com.thinkup.basead.exoplayer.oo.o.o.o(o0nVar.mo()) == 0 ? o0nVar.m0() : o0nVar.nm();
    }

    private void m() {
        int i;
        if (this.n0o == null) {
            com.thinkup.basead.exoplayer.oo.no[] noVarArr = new com.thinkup.basead.exoplayer.oo.no[2];
            this.n0o = noVarArr;
            com.thinkup.basead.exoplayer.oo.no noVar = this.m00;
            if (noVar != null) {
                noVarArr[0] = noVar;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.o0n & 4) != 0) {
                noVarArr[i] = this.n00.o(this.oon.size(), 4);
                i++;
            }
            com.thinkup.basead.exoplayer.oo.no[] noVarArr2 = (com.thinkup.basead.exoplayer.oo.no[]) Arrays.copyOf(this.n0o, i);
            this.n0o = noVarArr2;
            for (com.thinkup.basead.exoplayer.oo.no noVar2 : noVarArr2) {
                noVar2.o(no);
            }
        }
        if (this.n0m == null) {
            this.n0m = new com.thinkup.basead.exoplayer.oo.no[this.ooo.size()];
            for (int i2 = 0; i2 < this.n0m.length; i2++) {
                com.thinkup.basead.exoplayer.oo.no noVarO = this.n00.o(this.oon.size() + 1 + i2, 3);
                noVarO.o(this.ooo.get(i2));
                this.n0m[i2] = noVarO;
            }
        }
    }

    private static Pair<Integer, com.thinkup.basead.exoplayer.oo.o.n> m(o0n o0nVar) {
        o0nVar.n(12);
        return Pair.create(Integer.valueOf(o0nVar.mo()), new com.thinkup.basead.exoplayer.oo.o.n(o0nVar.no() - 1, o0nVar.no(), o0nVar.no(), o0nVar.mo()));
    }

    private static void m(o.C0481o c0481o, SparseArray<n> sparseArray, int i, byte[] bArr) throws oo0 {
        n nVarO = o(c0481o.o0(com.thinkup.basead.exoplayer.oo.o.o.ono).omo0, sparseArray);
        if (nVarO == null) {
            return;
        }
        n0 n0Var = nVarO.m;
        long jO0 = n0Var.o0n;
        nVarO.o();
        int i2 = com.thinkup.basead.exoplayer.oo.o.o.on0;
        if (c0481o.o0(i2) != null && (i & 2) == 0) {
            jO0 = o0(c0481o.o0(i2).omo0);
        }
        o(c0481o, nVarO, jO0, i);
        mn mnVarO = nVarO.n.o(n0Var.o.o);
        o.m mVarO0 = c0481o.o0(com.thinkup.basead.exoplayer.oo.o.o.nn0);
        if (mVarO0 != null) {
            o(mnVarO, mVarO0.omo0, n0Var);
        }
        o.m mVarO02 = c0481o.o0(com.thinkup.basead.exoplayer.oo.o.o.nno);
        if (mVarO02 != null) {
            o(mVarO02.omo0, n0Var);
        }
        o.m mVarO03 = c0481o.o0(com.thinkup.basead.exoplayer.oo.o.o.o00o);
        if (mVarO03 != null) {
            o(mVarO03.omo0, 0, n0Var);
        }
        o.m mVarO04 = c0481o.o0(com.thinkup.basead.exoplayer.oo.o.o.nnm);
        o.m mVarO05 = c0481o.o0(com.thinkup.basead.exoplayer.oo.o.o.nnn);
        if (mVarO04 != null && mVarO05 != null) {
            o(mVarO04.omo0, mVarO05.omo0, mnVarO != null ? mnVarO.m : null, n0Var);
        }
        int size = c0481o.omoo.size();
        for (int i3 = 0; i3 < size; i3++) {
            o.m mVar = c0481o.omoo.get(i3);
            if (mVar.om0n == com.thinkup.basead.exoplayer.oo.o.o.o000) {
                o(mVar.omo0, n0Var, bArr);
            }
        }
    }

    @Nullable
    private static n m(SparseArray<n> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i);
    }

    private static void m(o0n o0nVar, n0 n0Var) throws oo0 {
        o(o0nVar, 0, n0Var);
    }

    private void m(long j) {
        while (!this.onn.isEmpty()) {
            m mVarRemoveFirst = this.onn.removeFirst();
            this.mon -= mVarRemoveFirst.m;
            long jM = mVarRemoveFirst.o + j;
            ono onoVar = this.omn;
            if (onoVar != null) {
                jM = onoVar.m(jM);
            }
            long j2 = jM;
            for (com.thinkup.basead.exoplayer.oo.no noVar : this.n0o) {
                noVar.o(j2, 1, mVarRemoveFirst.m, this.mon, null);
            }
        }
    }

    private static boolean m(int i) {
        return i == com.thinkup.basead.exoplayer.oo.o.o.m0o || i == com.thinkup.basead.exoplayer.oo.o.o.m0n || i == com.thinkup.basead.exoplayer.oo.o.o.mo0 || i == com.thinkup.basead.exoplayer.oo.o.o.moo || i == com.thinkup.basead.exoplayer.oo.o.o.mom || i == com.thinkup.basead.exoplayer.oo.o.o.mmm || i == com.thinkup.basead.exoplayer.oo.o.o.mmn || i == com.thinkup.basead.exoplayer.oo.o.o.mn0 || i == com.thinkup.basead.exoplayer.oo.o.o.mnn;
    }

    private void o() {
        this.m0o = 0;
        this.mo0 = 0;
    }

    private void o(long j) throws oo0 {
        while (!this.onm.isEmpty() && this.onm.peek().omo0 == j) {
            o(this.onm.pop());
        }
        o();
    }

    private void o(o.m mVar, long j) throws oo0 {
        long jNm;
        long jNm2;
        if (!this.onm.isEmpty()) {
            this.onm.peek().o(mVar);
            return;
        }
        int i = mVar.om0n;
        if (i == com.thinkup.basead.exoplayer.oo.o.o.m00) {
            o0n o0nVar = mVar.omo0;
            o0nVar.n(8);
            int iO = com.thinkup.basead.exoplayer.oo.o.o.o(o0nVar.mo());
            o0nVar.o0(4);
            long jM0 = o0nVar.m0();
            if (iO == 0) {
                jNm = o0nVar.m0();
                jNm2 = o0nVar.m0();
            } else {
                jNm = o0nVar.nm();
                jNm2 = o0nVar.nm();
            }
            long j2 = j + jNm2;
            long jO = m00.o(jNm, 1000000L, jM0);
            o0nVar.o0(2);
            int iOo = o0nVar.oo();
            int[] iArr = new int[iOo];
            long[] jArr = new long[iOo];
            long[] jArr2 = new long[iOo];
            long[] jArr3 = new long[iOo];
            long j3 = j2;
            long jO2 = jO;
            int i2 = 0;
            while (i2 < iOo) {
                int iMo = o0nVar.mo();
                if ((iMo & Integer.MIN_VALUE) == 0) {
                    long jM02 = o0nVar.m0();
                    iArr[i2] = iMo & Integer.MAX_VALUE;
                    jArr[i2] = j3;
                    jArr3[i2] = jO2;
                    jNm += jM02;
                    long[] jArr4 = jArr2;
                    jO2 = m00.o(jNm, 1000000L, jM0);
                    jArr4[i2] = jO2 - jArr3[i2];
                    o0nVar.o0(4);
                    j3 += iArr[i2];
                    i2++;
                    jArr2 = jArr4;
                    jArr = jArr;
                } else {
                    throw new oo0("Unhandled indirect reference");
                }
            }
            Pair pairCreate = Pair.create(Long.valueOf(jO), new com.thinkup.basead.exoplayer.oo.o(iArr, jArr, jArr2, jArr3));
            this.mmm = ((Long) pairCreate.first).longValue();
            this.n00.o((com.thinkup.basead.exoplayer.oo.mn) pairCreate.second);
            this.n0n = true;
            return;
        }
        if (i == com.thinkup.basead.exoplayer.oo.o.o.oomm) {
            o0n o0nVar2 = mVar.omo0;
            com.thinkup.basead.exoplayer.oo.no[] noVarArr = this.n0o;
            if (noVarArr == null || noVarArr.length == 0) {
                return;
            }
            o0nVar2.n(12);
            int iO2 = o0nVar2.o();
            o0nVar2.o00();
            o0nVar2.o00();
            long jO3 = m00.o(o0nVar2.m0(), 1000000L, o0nVar2.m0());
            for (com.thinkup.basead.exoplayer.oo.no noVar : this.n0o) {
                o0nVar2.n(12);
                noVar.o(o0nVar2, iO2);
            }
            long j4 = this.mmm;
            if (j4 != -9223372036854775807L) {
                long jM = j4 + jO3;
                ono onoVar = this.omn;
                if (onoVar != null) {
                    jM = onoVar.m(jM);
                }
                long j5 = jM;
                for (com.thinkup.basead.exoplayer.oo.no noVar2 : this.n0o) {
                    noVar2.o(j5, 1, iO2, 0, null);
                }
                return;
            }
            this.onn.addLast(new m(jO3, iO2));
            this.mon += iO2;
        }
    }

    private void o(o.C0481o c0481o) throws oo0 {
        int i = c0481o.om0n;
        if (i == com.thinkup.basead.exoplayer.oo.o.o.m0o) {
            m(c0481o);
        } else if (i == com.thinkup.basead.exoplayer.oo.o.o.mmm) {
            n(c0481o);
        } else {
            if (this.onm.isEmpty()) {
                return;
            }
            this.onm.peek().o(c0481o);
        }
    }

    private static com.thinkup.basead.exoplayer.oo.o.n o(SparseArray<com.thinkup.basead.exoplayer.oo.o.n> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (com.thinkup.basead.exoplayer.oo.o.n) com.thinkup.basead.exoplayer.mn.o.o(sparseArray.get(i));
    }

    private void o(o0n o0nVar) {
        com.thinkup.basead.exoplayer.oo.no[] noVarArr = this.n0o;
        if (noVarArr == null || noVarArr.length == 0) {
            return;
        }
        o0nVar.n(12);
        int iO = o0nVar.o();
        o0nVar.o00();
        o0nVar.o00();
        long jO = m00.o(o0nVar.m0(), 1000000L, o0nVar.m0());
        for (com.thinkup.basead.exoplayer.oo.no noVar : this.n0o) {
            o0nVar.n(12);
            noVar.o(o0nVar, iO);
        }
        long j = this.mmm;
        if (j != -9223372036854775807L) {
            long jM = j + jO;
            ono onoVar = this.omn;
            if (onoVar != null) {
                jM = onoVar.m(jM);
            }
            long j2 = jM;
            for (com.thinkup.basead.exoplayer.oo.no noVar2 : this.n0o) {
                noVar2.o(j2, 1, iO, 0, null);
            }
            return;
        }
        this.onn.addLast(new m(jO, iO));
        this.mon += iO;
    }

    private static void o(o.C0481o c0481o, SparseArray<n> sparseArray, int i, byte[] bArr) throws oo0 {
        int size = c0481o.omom.size();
        for (int i2 = 0; i2 < size; i2++) {
            o.C0481o c0481o2 = c0481o.omom.get(i2);
            if (c0481o2.om0n == com.thinkup.basead.exoplayer.oo.o.o.mmn) {
                m(c0481o2, sparseArray, i, bArr);
            }
        }
    }

    private static void o(o.C0481o c0481o, n nVar, long j, int i) {
        n nVar2;
        long j2;
        int i2;
        List<o.m> list = c0481o.omoo;
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            o.m mVar = list.get(i6);
            if (mVar.om0n == com.thinkup.basead.exoplayer.oo.o.o.onn) {
                o0n o0nVar = mVar.omo0;
                o0nVar.n(12);
                int iNo = o0nVar.no();
                if (iNo > 0) {
                    i5 += iNo;
                    i4++;
                }
            }
        }
        nVar.on = 0;
        nVar.om = 0;
        nVar.oo = 0;
        nVar.m.o(i4, i5);
        int i7 = 0;
        int iO = 0;
        while (i3 < size) {
            o.m mVar2 = list.get(i3);
            if (mVar2.om0n == com.thinkup.basead.exoplayer.oo.o.o.onn) {
                o0n o0nVar2 = mVar2.omo0;
                nVar2 = nVar;
                j2 = j;
                i2 = i;
                iO = o(nVar2, i7, j2, i2, o0nVar2, iO);
                i7++;
            } else {
                nVar2 = nVar;
                j2 = j;
                i2 = i;
            }
            i3++;
            nVar = nVar2;
            j = j2;
            i = i2;
        }
    }

    private static void o(mn mnVar, o0n o0nVar, n0 n0Var) throws oo0 {
        int i;
        int i2 = mnVar.o0;
        o0nVar.n(8);
        if ((com.thinkup.basead.exoplayer.oo.o.o.m(o0nVar.mo()) & 1) == 1) {
            o0nVar.o0(8);
        }
        int iO0 = o0nVar.o0();
        int iNo = o0nVar.no();
        if (iNo == n0Var.om) {
            if (iO0 == 0) {
                boolean[] zArr = n0Var.nm;
                i = 0;
                for (int i3 = 0; i3 < iNo; i3++) {
                    int iO02 = o0nVar.o0();
                    i += iO02;
                    zArr[i3] = iO02 > i2;
                }
            } else {
                i = iO0 * iNo;
                Arrays.fill(n0Var.nm, 0, iNo, iO0 > i2);
            }
            n0Var.o(i);
            return;
        }
        throw new oo0("Length mismatch: " + iNo + ", " + n0Var.om);
    }

    private static void o(o0n o0nVar, n0 n0Var) throws oo0 {
        o0nVar.n(8);
        int iMo = o0nVar.mo();
        if ((com.thinkup.basead.exoplayer.oo.o.o.m(iMo) & 1) == 1) {
            o0nVar.o0(8);
        }
        int iNo = o0nVar.no();
        if (iNo == 1) {
            n0Var.o0 += com.thinkup.basead.exoplayer.oo.o.o.o(iMo) == 0 ? o0nVar.m0() : o0nVar.nm();
            return;
        }
        throw new oo0("Unexpected saio entry count: ".concat(String.valueOf(iNo)));
    }

    private static n o(o0n o0nVar, SparseArray<n> sparseArray) {
        o0nVar.n(8);
        int iM = com.thinkup.basead.exoplayer.oo.o.o.m(o0nVar.mo());
        n nVarM = m(sparseArray, o0nVar.mo());
        if (nVarM == null) {
            return null;
        }
        if ((iM & 1) != 0) {
            long jNm = o0nVar.nm();
            n0 n0Var = nVarM.m;
            n0Var.n = jNm;
            n0Var.o0 = jNm;
        }
        com.thinkup.basead.exoplayer.oo.o.n nVar = nVarM.o0;
        nVarM.m.o = new com.thinkup.basead.exoplayer.oo.o.n((iM & 2) != 0 ? o0nVar.no() - 1 : nVar.o, (iM & 8) != 0 ? o0nVar.no() : nVar.m, (iM & 16) != 0 ? o0nVar.no() : nVar.n, (iM & 32) != 0 ? o0nVar.no() : nVar.o0);
        return nVarM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int[]] */
    private static int o(n nVar, int i, long j, int i2, o0n o0nVar, int i3) {
        ?? r27;
        boolean z;
        int iNo;
        boolean z2;
        int iMo;
        int i4;
        int i5;
        o0nVar.n(8);
        int iM = com.thinkup.basead.exoplayer.oo.o.o.m(o0nVar.mo());
        mm mmVar = nVar.n;
        n0 n0Var = nVar.m;
        com.thinkup.basead.exoplayer.oo.o.n nVar2 = n0Var.o;
        n0Var.m0[i] = o0nVar.no();
        long[] jArr = n0Var.on;
        long j2 = n0Var.n;
        jArr[i] = j2;
        if ((iM & 1) != 0) {
            jArr[i] = j2 + o0nVar.mo();
        }
        boolean z3 = (iM & 4) != 0;
        int iNo2 = nVar2.o0;
        if (z3) {
            iNo2 = o0nVar.no();
        }
        boolean z4 = (iM & 256) != 0;
        boolean z5 = (iM & 512) != 0;
        boolean z6 = (iM & 1024) != 0;
        boolean z7 = (iM & 2048) != 0;
        long[] jArr2 = mmVar.mm;
        long jO = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            r27 = 0;
            z = true;
            jO = m00.o(mmVar.mn[0], 1000L, mmVar.oo);
        } else {
            r27 = 0;
            z = true;
        }
        int[] iArr = n0Var.mo;
        ?? r7 = n0Var.mm;
        long[] jArr3 = n0Var.mn;
        boolean z8 = z;
        boolean[] zArr = n0Var.n0;
        boolean z9 = z7;
        boolean z10 = (mmVar.o0 != 2 || (i2 & 1) == 0) ? r27 : z8;
        int i6 = i3 + n0Var.m0[i];
        boolean z11 = z3;
        long j3 = mmVar.oo;
        int i7 = i3;
        long j4 = i > 0 ? n0Var.o0n : j;
        while (i7 < i6) {
            if (z4) {
                iNo = o0nVar.no();
            } else {
                iNo = nVar2.m;
            }
            int iNo3 = z5 ? o0nVar.no() : nVar2.n;
            if (i7 == 0 && z11) {
                z2 = z10;
                iMo = iNo2;
            } else if (z6) {
                z2 = z10;
                iMo = o0nVar.mo();
            } else {
                z2 = z10;
                iMo = nVar2.o0;
            }
            if (z9) {
                i4 = iMo;
                i5 = i6;
                r7[i7] = (int) ((o0nVar.mo() * 1000) / j3);
            } else {
                i4 = iMo;
                i5 = i6;
                r7[i7] = r27;
            }
            long j5 = j4;
            jArr3[i7] = m00.o(j4, 1000L, j3) - jO;
            iArr[i7] = iNo3;
            zArr[i7] = (((i4 >> 16) & 1) != 0 || (z2 && i7 != 0)) ? r27 : z8;
            j4 = j5 + iNo;
            i7++;
            z10 = z2;
            i6 = i5;
        }
        int i8 = i6;
        n0Var.o0n = j4;
        return i8;
    }

    private static void o(o0n o0nVar, n0 n0Var, byte[] bArr) throws oo0 {
        o0nVar.n(8);
        o0nVar.o(bArr, 0, 16);
        if (Arrays.equals(bArr, n0)) {
            o(o0nVar, 16, n0Var);
        }
    }

    private static void o(o0n o0nVar, int i, n0 n0Var) throws oo0 {
        o0nVar.n(i + 8);
        int iM = com.thinkup.basead.exoplayer.oo.o.o.m(o0nVar.mo());
        if ((iM & 1) == 0) {
            boolean z = (iM & 2) != 0;
            int iNo = o0nVar.no();
            if (iNo == n0Var.om) {
                Arrays.fill(n0Var.nm, 0, iNo, z);
                n0Var.o(o0nVar.o());
                n0Var.o(o0nVar);
                return;
            } else {
                throw new oo0("Length mismatch: " + iNo + ", " + n0Var.om);
            }
        }
        throw new oo0("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    private static void o(o0n o0nVar, o0n o0nVar2, String str, n0 n0Var) throws oo0 {
        byte[] bArr;
        o0nVar.n(8);
        int iMo = o0nVar.mo();
        int iMo2 = o0nVar.mo();
        int i = mn;
        if (iMo2 != i) {
            return;
        }
        if (com.thinkup.basead.exoplayer.oo.o.o.o(iMo) == 1) {
            o0nVar.o0(4);
        }
        if (o0nVar.mo() == 1) {
            o0nVar2.n(8);
            int iMo3 = o0nVar2.mo();
            if (o0nVar2.mo() != i) {
                return;
            }
            int iO = com.thinkup.basead.exoplayer.oo.o.o.o(iMo3);
            if (iO == 1) {
                if (o0nVar2.m0() == 0) {
                    throw new oo0("Variable length description in sgpd found (unsupported)");
                }
            } else if (iO >= 2) {
                o0nVar2.o0(4);
            }
            if (o0nVar2.m0() == 1) {
                o0nVar2.o0(1);
                int iO0 = o0nVar2.o0();
                int i2 = (iO0 & 240) >> 4;
                int i3 = iO0 & 15;
                if (o0nVar2.o0() == 1) {
                    int iO02 = o0nVar2.o0();
                    byte[] bArr2 = new byte[16];
                    o0nVar2.o(bArr2, 0, 16);
                    if (iO02 == 0) {
                        int iO03 = o0nVar2.o0();
                        bArr = new byte[iO03];
                        o0nVar2.o(bArr, 0, iO03);
                    } else {
                        bArr = null;
                    }
                    byte[] bArr3 = bArr;
                    n0Var.no = true;
                    n0Var.nn = new mn(true, str, iO02, bArr2, i2, i3, bArr3);
                    return;
                }
                return;
            }
            throw new oo0("Entry count in sgpd != 1 (unsupported).");
        }
        throw new oo0("Entry count in sbgp != 1 (unsupported).");
    }

    private static Pair<Long, com.thinkup.basead.exoplayer.oo.o> o(o0n o0nVar, long j) throws oo0 {
        long jNm;
        long jNm2;
        o0nVar.n(8);
        int iO = com.thinkup.basead.exoplayer.oo.o.o.o(o0nVar.mo());
        o0nVar.o0(4);
        long jM0 = o0nVar.m0();
        if (iO == 0) {
            jNm = o0nVar.m0();
            jNm2 = o0nVar.m0();
        } else {
            jNm = o0nVar.nm();
            jNm2 = o0nVar.nm();
        }
        long j2 = j + jNm2;
        long jO = m00.o(jNm, 1000000L, jM0);
        o0nVar.o0(2);
        int iOo = o0nVar.oo();
        int[] iArr = new int[iOo];
        long[] jArr = new long[iOo];
        long[] jArr2 = new long[iOo];
        long[] jArr3 = new long[iOo];
        long j3 = j2;
        long jO2 = jO;
        int i = 0;
        while (i < iOo) {
            int iMo = o0nVar.mo();
            if ((Integer.MIN_VALUE & iMo) == 0) {
                long jM02 = o0nVar.m0();
                iArr[i] = iMo & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = jO2;
                jNm += jM02;
                long[] jArr4 = jArr3;
                jO2 = m00.o(jNm, 1000000L, jM0);
                jArr2[i] = jO2 - jArr4[i];
                o0nVar.o0(4);
                j3 += iArr[i];
                i++;
                jArr3 = jArr4;
            } else {
                throw new oo0("Unhandled indirect reference");
            }
        }
        return Pair.create(Long.valueOf(jO), new com.thinkup.basead.exoplayer.oo.o(iArr, jArr, jArr2, jArr3));
    }

    private static n o(SparseArray<n> sparseArray) {
        int size = sparseArray.size();
        n nVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            n nVarValueAt = sparseArray.valueAt(i);
            int i2 = nVarValueAt.on;
            n0 n0Var = nVarValueAt.m;
            if (i2 != n0Var.oo) {
                long j2 = n0Var.on[i2];
                if (j2 < j) {
                    nVar = nVarValueAt;
                    j = j2;
                }
            }
        }
        return nVar;
    }

    private static com.thinkup.basead.exoplayer.o0.oo o(List<o.m> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            o.m mVar = list.get(i);
            if (mVar.om0n == com.thinkup.basead.exoplayer.oo.o.o.no0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = mVar.omo0.o;
                UUID uuidO = m0.o(bArr);
                if (uuidO == null) {
                    Log.w(mm, "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new oo.o(uuidO, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new com.thinkup.basead.exoplayer.o0.oo(arrayList);
    }

    private static boolean o(int i) {
        return i == com.thinkup.basead.exoplayer.oo.o.o.n0m || i == com.thinkup.basead.exoplayer.oo.o.o.n0o || i == com.thinkup.basead.exoplayer.oo.o.o.m0m || i == com.thinkup.basead.exoplayer.oo.o.o.m00 || i == com.thinkup.basead.exoplayer.oo.o.o.n0n || i == com.thinkup.basead.exoplayer.oo.o.o.on0 || i == com.thinkup.basead.exoplayer.oo.o.o.ono || i == com.thinkup.basead.exoplayer.oo.o.o.mnm || i == com.thinkup.basead.exoplayer.oo.o.o.onm || i == com.thinkup.basead.exoplayer.oo.o.o.onn || i == com.thinkup.basead.exoplayer.oo.o.o.no0 || i == com.thinkup.basead.exoplayer.oo.o.o.nn0 || i == com.thinkup.basead.exoplayer.oo.o.o.nno || i == com.thinkup.basead.exoplayer.oo.o.o.o00o || i == com.thinkup.basead.exoplayer.oo.o.o.o000 || i == com.thinkup.basead.exoplayer.oo.o.o.nnm || i == com.thinkup.basead.exoplayer.oo.o.o.nnn || i == com.thinkup.basead.exoplayer.oo.o.o.n00 || i == com.thinkup.basead.exoplayer.oo.o.o.mno || i == com.thinkup.basead.exoplayer.oo.o.o.oomm;
    }
}
