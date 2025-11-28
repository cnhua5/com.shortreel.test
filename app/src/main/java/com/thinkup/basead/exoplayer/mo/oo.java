package com.thinkup.basead.exoplayer.mo;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.m00;
import com.thinkup.basead.exoplayer.m0.onn;
import com.thinkup.basead.exoplayer.omm;
import com.thinkup.basead.exoplayer.omn;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* loaded from: classes7.dex */
public abstract class oo extends m0 {

    @Nullable
    private o o;

    public static final class o {
        public static final int m = 1;
        public static final int n = 2;
        public static final int o = 0;
        public static final int o0 = 3;
        private final m00[] m0;
        private final int[][][] mm;
        private final m00 mn;
        private final int[] mo;
        private final int om;
        private final int[] on;

        @Deprecated
        public final int oo;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.thinkup.basead.exoplayer.mo.oo$o$o, reason: collision with other inner class name */
        public @interface InterfaceC0472o {
        }

        public o(int[] iArr, m00[] m00VarArr, int[] iArr2, int[][][] iArr3, m00 m00Var) {
            this.on = iArr;
            this.m0 = m00VarArr;
            this.mm = iArr3;
            this.mo = iArr2;
            this.mn = m00Var;
            int length = iArr.length;
            this.om = length;
            this.oo = length;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0025, code lost:
        
            r1 = r1 + 1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private int n(int r8) {
            /*
                r7 = this;
                int[][][] r0 = r7.mm
                r8 = r0[r8]
                r0 = 0
                r1 = r0
                r2 = r1
            L7:
                int r3 = r8.length
                if (r1 >= r3) goto L28
                r3 = r0
            Lb:
                r4 = r8[r1]
                int r5 = r4.length
                if (r3 >= r5) goto L25
                r4 = r4[r3]
                r4 = r4 & 7
                r5 = 3
                if (r4 == r5) goto L1d
                r6 = 4
                if (r4 == r6) goto L1c
                r4 = 1
                goto L1e
            L1c:
                return r5
            L1d:
                r4 = 2
            L1e:
                int r2 = java.lang.Math.max(r2, r4)
                int r3 = r3 + 1
                goto Lb
            L25:
                int r1 = r1 + 1
                goto L7
            L28:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mo.oo.o.n(int):int");
        }

        @Deprecated
        private int o0(int i) {
            int i2;
            int iMax = 0;
            for (int i3 = 0; i3 < this.om; i3++) {
                if (this.on[i3] == i) {
                    int[][] iArr = this.mm[i3];
                    int i4 = 0;
                    int iMax2 = 0;
                    while (true) {
                        if (i4 >= iArr.length) {
                            break;
                        }
                        int i5 = 0;
                        while (true) {
                            int[] iArr2 = iArr[i4];
                            if (i5 < iArr2.length) {
                                int i6 = iArr2[i5] & 7;
                                if (i6 == 3) {
                                    i2 = 2;
                                } else {
                                    if (i6 == 4) {
                                        iMax2 = 3;
                                        break;
                                    }
                                    i2 = 1;
                                }
                                iMax2 = Math.max(iMax2, i2);
                                i5++;
                            }
                        }
                        i4++;
                    }
                    iMax = Math.max(iMax, iMax2);
                }
            }
            return iMax;
        }

        private int oo(int i) {
            int i2;
            int iMax = 0;
            for (int i3 = 0; i3 < this.om; i3++) {
                if (this.on[i3] == i) {
                    int[][] iArr = this.mm[i3];
                    int i4 = 0;
                    int iMax2 = 0;
                    while (true) {
                        if (i4 >= iArr.length) {
                            break;
                        }
                        int i5 = 0;
                        while (true) {
                            int[] iArr2 = iArr[i4];
                            if (i5 < iArr2.length) {
                                int i6 = iArr2[i5] & 7;
                                if (i6 == 3) {
                                    i2 = 2;
                                } else {
                                    if (i6 == 4) {
                                        iMax2 = 3;
                                        break;
                                    }
                                    i2 = 1;
                                }
                                iMax2 = Math.max(iMax2, i2);
                                i5++;
                            }
                        }
                        i4++;
                    }
                    iMax = Math.max(iMax, iMax2);
                }
            }
            return iMax;
        }

        public final m00 m(int i) {
            return this.m0[i];
        }

        public final int o() {
            return this.om;
        }

        @Deprecated
        private int m(int i, int i2, int i3) {
            return o(i, i2, i3);
        }

        public final int o(int i) {
            return this.on[i];
        }

        public final m00 m() {
            return this.mn;
        }

        public final int o(int i, int i2, int i3) {
            return this.mm[i][i2][i3] & 7;
        }

        public final int o(int i, int i2) {
            int i3 = this.m0[i].o(i2).o;
            int[] iArr = new int[i3];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                if (o(i, i2, i6) == 4) {
                    iArr[i5] = i6;
                    i5++;
                }
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i5);
            int iMin = 16;
            int i7 = 0;
            String str = null;
            boolean z = false;
            while (i4 < iArrCopyOf.length) {
                String str2 = this.m0[i].o(i2).o(iArrCopyOf[i4]).m0;
                int i8 = i7 + 1;
                if (i7 == 0) {
                    str = str2;
                } else {
                    z |= !com.thinkup.basead.exoplayer.mn.m00.o((Object) str, (Object) str2);
                }
                iMin = Math.min(iMin, this.mm[i][i2][i4] & 24);
                i4++;
                i7 = i8;
            }
            return z ? Math.min(iMin, this.mo[i]) : iMin;
        }

        @Deprecated
        private m00 n() {
            return this.mn;
        }

        private int o(int i, int i2, int[] iArr) {
            int i3 = 0;
            int iMin = 16;
            String str = null;
            boolean z = false;
            int i4 = 0;
            while (i3 < iArr.length) {
                String str2 = this.m0[i].o(i2).o(iArr[i3]).m0;
                int i5 = i4 + 1;
                if (i4 == 0) {
                    str = str2;
                } else {
                    z |= !com.thinkup.basead.exoplayer.mn.m00.o((Object) str, (Object) str2);
                }
                iMin = Math.min(iMin, this.mm[i][i2][i3] & 24);
                i3++;
                i4 = i5;
            }
            return z ? Math.min(iMin, this.mo[i]) : iMin;
        }
    }

    public abstract Pair<omn[], om[]> o(o oVar, int[][][] iArr, int[] iArr2);

    @Nullable
    public final o o() {
        return this.o;
    }

    @Override // com.thinkup.basead.exoplayer.mo.m0
    public final void o(Object obj) {
        this.o = (o) obj;
    }

    @Override // com.thinkup.basead.exoplayer.mo.m0
    public final mo o(omm[] ommVarArr, m00 m00Var) {
        int[] iArr;
        int[] iArr2 = new int[ommVarArr.length + 1];
        int length = ommVarArr.length + 1;
        onn[][] onnVarArr = new onn[length][];
        int[][][] iArr3 = new int[ommVarArr.length + 1][][];
        for (int i = 0; i < length; i++) {
            int i2 = m00Var.m;
            onnVarArr[i] = new onn[i2];
            iArr3[i] = new int[i2][];
        }
        int length2 = ommVarArr.length;
        int[] iArr4 = new int[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            iArr4[i3] = ommVarArr[i3].no();
        }
        for (int i4 = 0; i4 < m00Var.m; i4++) {
            onn onnVarO = m00Var.o(i4);
            int length3 = ommVarArr.length;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= ommVarArr.length) {
                    break;
                }
                omm ommVar = ommVarArr[i5];
                for (int i7 = 0; i7 < onnVarO.o; i7++) {
                    int iO = ommVar.o(onnVarO.o(i7)) & 7;
                    if (iO > i6) {
                        if (iO == 4) {
                            length3 = i5;
                            break;
                        }
                        length3 = i5;
                        i6 = iO;
                    }
                }
                i5++;
            }
            if (length3 == ommVarArr.length) {
                iArr = new int[onnVarO.o];
            } else {
                omm ommVar2 = ommVarArr[length3];
                int[] iArr5 = new int[onnVarO.o];
                for (int i8 = 0; i8 < onnVarO.o; i8++) {
                    iArr5[i8] = ommVar2.o(onnVarO.o(i8));
                }
                iArr = iArr5;
            }
            int i9 = iArr2[length3];
            onnVarArr[length3][i9] = onnVarO;
            iArr3[length3][i9] = iArr;
            iArr2[length3] = i9 + 1;
        }
        m00[] m00VarArr = new m00[ommVarArr.length];
        int[] iArr6 = new int[ommVarArr.length];
        for (int i10 = 0; i10 < ommVarArr.length; i10++) {
            int i11 = iArr2[i10];
            m00VarArr[i10] = new m00((onn[]) com.thinkup.basead.exoplayer.mn.m00.o(onnVarArr[i10], i11));
            iArr3[i10] = (int[][]) com.thinkup.basead.exoplayer.mn.m00.o(iArr3[i10], i11);
            iArr6[i10] = ommVarArr[i10].o();
        }
        o oVar = new o(iArr6, m00VarArr, iArr4, iArr3, new m00((onn[]) com.thinkup.basead.exoplayer.mn.m00.o(onnVarArr[ommVarArr.length], iArr2[ommVarArr.length])));
        Pair<omn[], om[]> pairO = o(oVar, iArr3, iArr4);
        return new mo((omn[]) pairO.first, (om[]) pairO.second, oVar);
    }

    private static int o(omm[] ommVarArr, onn onnVar) {
        int length = ommVarArr.length;
        int i = 0;
        for (int i2 = 0; i2 < ommVarArr.length; i2++) {
            omm ommVar = ommVarArr[i2];
            for (int i3 = 0; i3 < onnVar.o; i3++) {
                int iO = ommVar.o(onnVar.o(i3)) & 7;
                if (iO > i) {
                    if (iO == 4) {
                        return i2;
                    }
                    length = i2;
                    i = iO;
                }
            }
        }
        return length;
    }

    private static int[] o(omm ommVar, onn onnVar) {
        int[] iArr = new int[onnVar.o];
        for (int i = 0; i < onnVar.o; i++) {
            iArr[i] = ommVar.o(onnVar.o(i));
        }
        return iArr;
    }

    private static int[] o(omm[] ommVarArr) {
        int length = ommVarArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = ommVarArr[i].no();
        }
        return iArr;
    }
}
