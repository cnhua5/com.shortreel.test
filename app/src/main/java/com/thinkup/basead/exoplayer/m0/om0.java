package com.thinkup.basead.exoplayer.m0;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.oon;
import com.thinkup.basead.exoplayer.oo.no;
import java.io.EOFException;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class om0 implements com.thinkup.basead.exoplayer.oo.no {
    private static final int m = 32;
    public static final int o = -1;
    private o m0;
    private o mm;
    private com.thinkup.basead.exoplayer.no mn;
    private o mo;
    private final com.thinkup.basead.exoplayer.mm.m n;
    private boolean n0;
    private long nm;
    private long nn;
    private com.thinkup.basead.exoplayer.no no;
    private final int o0;
    private boolean o00;
    private m o0o;
    private final oon.o om;
    private final com.thinkup.basead.exoplayer.mn.o0n on;
    private final oon oo;

    public interface m {
        void mo();
    }

    public om0(com.thinkup.basead.exoplayer.mm.m mVar) {
        this.n = mVar;
        int iO0 = mVar.o0();
        this.o0 = iO0;
        this.oo = new oon();
        this.om = new oon.o();
        this.on = new com.thinkup.basead.exoplayer.mn.o0n(32);
        o oVar = new o(0L, iO0);
        this.m0 = oVar;
        this.mo = oVar;
        this.mm = oVar;
    }

    private void n(int i) {
        this.oo.m(i);
    }

    private void n0() {
        this.oo.o();
        o(this.m0);
        o oVar = new o(0L, this.o0);
        this.m0 = oVar;
        this.mo = oVar;
        this.mm = oVar;
        this.nn = 0L;
        this.n.m();
    }

    private int nm() {
        return this.oo.oo();
    }

    private void nn() {
        n(this.oo.n0());
    }

    private void no() {
        this.o00 = true;
    }

    public final int m() {
        return this.oo.m();
    }

    public final long m0() {
        return this.oo.mo();
    }

    public final void mm() {
        n(this.oo.no());
    }

    public final int mn() {
        return this.oo.mn();
    }

    public final void mo() {
        this.oo.mm();
        this.mo = this.m0;
    }

    public final void o(int i) {
        long jO = this.oo.o(i);
        this.nn = jO;
        if (jO != 0) {
            o oVar = this.m0;
            if (jO != oVar.o) {
                while (this.nn > oVar.m) {
                    oVar = oVar.oo;
                }
                o oVar2 = oVar.oo;
                o(oVar2);
                o oVar3 = new o(oVar.m, this.o0);
                oVar.oo = oVar3;
                if (this.nn == oVar.m) {
                    oVar = oVar3;
                }
                this.mm = oVar;
                if (this.mo == oVar2) {
                    this.mo = oVar3;
                    return;
                }
                return;
            }
        }
        o(this.m0);
        o oVar4 = new o(this.nn, this.o0);
        this.m0 = oVar4;
        this.mo = oVar4;
        this.mm = oVar4;
    }

    public final int o0() {
        return this.oo.n();
    }

    public final com.thinkup.basead.exoplayer.no om() {
        return this.oo.on();
    }

    public final long on() {
        return this.oo.m0();
    }

    public final int oo() {
        return this.oo.o0();
    }

    private int o0(int i) {
        o oVar = this.mm;
        if (!oVar.n) {
            oVar.o(this.n.o(), new o(this.mm.m, this.o0));
        }
        return Math.min(i, (int) (this.mm.m - this.nn));
    }

    private void oo(int i) {
        long j = this.nn + i;
        this.nn = j;
        o oVar = this.mm;
        if (j == oVar.m) {
            this.mm = oVar.oo;
        }
    }

    public final boolean m(int i) {
        return this.oo.n(i);
    }

    public final boolean n() {
        return this.oo.om();
    }

    public static final class o {
        public final long m;
        public boolean n;
        public final long o;

        @Nullable
        public com.thinkup.basead.exoplayer.mm.o o0;

        @Nullable
        public o oo;

        public o(long j, int i) {
            this.o = j;
            this.m = j + i;
        }

        public final void o(com.thinkup.basead.exoplayer.mm.o oVar, o oVar2) {
            this.o0 = oVar;
            this.oo = oVar2;
            this.n = true;
        }

        public final int o(long j) {
            return ((int) (j - this.o)) + this.o0.m;
        }

        public final o o() {
            this.o0 = null;
            o oVar = this.oo;
            this.oo = null;
            return oVar;
        }
    }

    private void m(long j) {
        while (true) {
            o oVar = this.mo;
            if (j < oVar.m) {
                return;
            } else {
                this.mo = oVar.oo;
            }
        }
    }

    private void n(long j) {
        o oVar;
        if (j == -1) {
            return;
        }
        while (true) {
            oVar = this.m0;
            if (j < oVar.m) {
                break;
            }
            this.n.o(oVar.o0);
            this.m0 = this.m0.o();
        }
        if (this.mo.o < oVar.o) {
            this.mo = oVar;
        }
    }

    public final void o(long j, boolean z, boolean z2) {
        n(this.oo.o(j, z, z2));
    }

    public final int o(long j, boolean z) {
        return this.oo.o(j, z);
    }

    public final int o(com.thinkup.basead.exoplayer.nm nmVar, com.thinkup.basead.exoplayer.n.oo ooVar, boolean z, boolean z2, long j) {
        int iO = this.oo.o(nmVar, ooVar, z, z2, this.mn, this.om);
        if (iO == -5) {
            this.mn = nmVar.o;
            return -5;
        }
        if (iO != -4) {
            if (iO == -3) {
                return -3;
            }
            throw new IllegalStateException();
        }
        if (!ooVar.n()) {
            if (ooVar.om < j) {
                ooVar.m(Integer.MIN_VALUE);
            }
            if (ooVar.on()) {
                oon.o oVar = this.om;
                long j2 = oVar.m;
                int iOo = 1;
                this.on.o(1);
                o(j2, this.on.o, 1);
                long j3 = j2 + 1;
                byte b = this.on.o[0];
                boolean z3 = (b & 128) != 0;
                int i = b & 127;
                com.thinkup.basead.exoplayer.n.m mVar = ooVar.o0;
                if (mVar.o == null) {
                    mVar.o = new byte[16];
                }
                o(j3, mVar.o, i);
                long j4 = j3 + i;
                if (z3) {
                    this.on.o(2);
                    o(j4, this.on.o, 2);
                    j4 += 2;
                    iOo = this.on.oo();
                }
                int i2 = iOo;
                com.thinkup.basead.exoplayer.n.m mVar2 = ooVar.o0;
                int[] iArr = mVar2.o0;
                if (iArr == null || iArr.length < i2) {
                    iArr = new int[i2];
                }
                int[] iArr2 = iArr;
                int[] iArr3 = mVar2.oo;
                if (iArr3 == null || iArr3.length < i2) {
                    iArr3 = new int[i2];
                }
                int[] iArr4 = iArr3;
                if (z3) {
                    int i3 = i2 * 6;
                    this.on.o(i3);
                    o(j4, this.on.o, i3);
                    j4 += i3;
                    this.on.n(0);
                    for (int i4 = 0; i4 < i2; i4++) {
                        iArr2[i4] = this.on.oo();
                        iArr4[i4] = this.on.no();
                    }
                } else {
                    iArr2[0] = 0;
                    iArr4[0] = oVar.o - ((int) (j4 - oVar.m));
                }
                no.o oVar2 = oVar.n;
                com.thinkup.basead.exoplayer.n.m mVar3 = ooVar.o0;
                mVar3.o(i2, iArr2, iArr4, oVar2.m, mVar3.o, oVar2.o, oVar2.n, oVar2.o0);
                long j5 = oVar.m;
                int i5 = (int) (j4 - j5);
                oVar.m = j5 + i5;
                oVar.o -= i5;
            }
            ooVar.o0(this.om.o);
            oon.o oVar3 = this.om;
            long j6 = oVar3.m;
            ByteBuffer byteBuffer = ooVar.oo;
            int i6 = oVar3.o;
            m(j6);
            while (i6 > 0) {
                int iMin = Math.min(i6, (int) (this.mo.m - j6));
                o oVar4 = this.mo;
                byteBuffer.put(oVar4.o0.o, oVar4.o(j6), iMin);
                i6 -= iMin;
                j6 += iMin;
                o oVar5 = this.mo;
                if (j6 == oVar5.m) {
                    this.mo = oVar5.oo;
                }
            }
        }
        return -4;
    }

    private void o(com.thinkup.basead.exoplayer.n.oo ooVar, oon.o oVar) {
        long j = oVar.m;
        int iOo = 1;
        this.on.o(1);
        o(j, this.on.o, 1);
        long j2 = j + 1;
        byte b = this.on.o[0];
        boolean z = (b & 128) != 0;
        int i = b & 127;
        com.thinkup.basead.exoplayer.n.m mVar = ooVar.o0;
        if (mVar.o == null) {
            mVar.o = new byte[16];
        }
        o(j2, mVar.o, i);
        long j3 = j2 + i;
        if (z) {
            this.on.o(2);
            o(j3, this.on.o, 2);
            j3 += 2;
            iOo = this.on.oo();
        }
        int i2 = iOo;
        com.thinkup.basead.exoplayer.n.m mVar2 = ooVar.o0;
        int[] iArr = mVar2.o0;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = mVar2.oo;
        if (iArr3 == null || iArr3.length < i2) {
            iArr3 = new int[i2];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i2 * 6;
            this.on.o(i3);
            o(j3, this.on.o, i3);
            j3 += i3;
            this.on.n(0);
            for (int i4 = 0; i4 < i2; i4++) {
                iArr2[i4] = this.on.oo();
                iArr4[i4] = this.on.no();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = oVar.o - ((int) (j3 - oVar.m));
        }
        no.o oVar2 = oVar.n;
        com.thinkup.basead.exoplayer.n.m mVar3 = ooVar.o0;
        mVar3.o(i2, iArr2, iArr4, oVar2.m, mVar3.o, oVar2.o, oVar2.n, oVar2.o0);
        long j4 = oVar.m;
        int i5 = (int) (j3 - j4);
        oVar.m = j4 + i5;
        oVar.o -= i5;
    }

    private void o(long j, ByteBuffer byteBuffer, int i) {
        m(j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (this.mo.m - j));
            o oVar = this.mo;
            byteBuffer.put(oVar.o0.o, oVar.o(j), iMin);
            i -= iMin;
            j += iMin;
            o oVar2 = this.mo;
            if (j == oVar2.m) {
                this.mo = oVar2.oo;
            }
        }
    }

    private void o(long j, byte[] bArr, int i) {
        m(j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (this.mo.m - j));
            o oVar = this.mo;
            System.arraycopy(oVar.o0.o, oVar.o(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += iMin;
            o oVar2 = this.mo;
            if (j == oVar2.m) {
                this.mo = oVar2.oo;
            }
        }
    }

    public final void o(m mVar) {
        this.o0o = mVar;
    }

    public final void o(long j) {
        if (this.nm != j) {
            this.nm = j;
            this.n0 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001d  */
    @Override // com.thinkup.basead.exoplayer.oo.no
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.thinkup.basead.exoplayer.no r7) {
        /*
            r6 = this;
            long r0 = r6.nm
            if (r7 != 0) goto L6
            r0 = 0
            goto L1e
        L6:
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L1d
            long r2 = r7.n0
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L1d
            long r2 = r2 + r0
            com.thinkup.basead.exoplayer.no r0 = r7.o(r2)
            goto L1e
        L1d:
            r0 = r7
        L1e:
            com.thinkup.basead.exoplayer.m0.oon r1 = r6.oo
            boolean r0 = r1.o(r0)
            r6.no = r7
            r7 = 0
            r6.n0 = r7
            com.thinkup.basead.exoplayer.m0.om0$m r7 = r6.o0o
            if (r7 == 0) goto L32
            if (r0 == 0) goto L32
            r7.mo()
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.m0.om0.o(com.thinkup.basead.exoplayer.no):void");
    }

    @Override // com.thinkup.basead.exoplayer.oo.no
    public final int o(com.thinkup.basead.exoplayer.oo.om omVar, int i, boolean z) throws EOFException {
        int iO0 = o0(i);
        o oVar = this.mm;
        int iO = omVar.o(oVar.o0.o, oVar.o(this.nn), iO0);
        if (iO != -1) {
            oo(iO);
            return iO;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.thinkup.basead.exoplayer.oo.no
    public final void o(com.thinkup.basead.exoplayer.mn.o0n o0nVar, int i) {
        while (i > 0) {
            int iO0 = o0(i);
            o oVar = this.mm;
            o0nVar.o(oVar.o0.o, oVar.o(this.nn), iO0);
            i -= iO0;
            oo(iO0);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oo.no
    public final void o(long j, int i, int i2, int i3, no.o oVar) {
        if (this.n0) {
            o(this.no);
        }
        if (this.o00) {
            if ((i & 1) == 0 || !this.oo.o(j)) {
                return;
            } else {
                this.o00 = false;
            }
        }
        this.oo.o(j + this.nm, i, (this.nn - i2) - i3, i2, oVar);
    }

    private void o(o oVar) {
        if (oVar.n) {
            o oVar2 = this.mm;
            boolean z = oVar2.n;
            int i = (z ? 1 : 0) + (((int) (oVar2.o - oVar.o)) / this.o0);
            com.thinkup.basead.exoplayer.mm.o[] oVarArr = new com.thinkup.basead.exoplayer.mm.o[i];
            for (int i2 = 0; i2 < i; i2++) {
                oVarArr[i2] = oVar.o0;
                oVar = oVar.o();
            }
            this.n.o(oVarArr);
        }
    }

    private static com.thinkup.basead.exoplayer.no o(com.thinkup.basead.exoplayer.no noVar, long j) {
        if (noVar == null) {
            return null;
        }
        if (j == 0) {
            return noVar;
        }
        long j2 = noVar.n0;
        return j2 != Long.MAX_VALUE ? noVar.o(j2 + j) : noVar;
    }

    public final void o() {
        this.oo.o();
        o(this.m0);
        o oVar = new o(0L, this.o0);
        this.m0 = oVar;
        this.mo = oVar;
        this.mm = oVar;
        this.nn = 0L;
        this.n.m();
    }
}
