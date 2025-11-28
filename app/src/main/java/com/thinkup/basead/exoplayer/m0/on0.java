package com.thinkup.basead.exoplayer.m0;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.onn;

/* loaded from: classes7.dex */
public final class on0 extends com.thinkup.basead.exoplayer.onn {
    private static final Object m = new Object();
    private final long m0;
    private final boolean mm;

    @Nullable
    private final Object mn;
    private final boolean mo;
    private final long n;
    private final long o0;
    private final long om;
    private final long on;
    private final long oo;

    private on0(long j, boolean z, boolean z2) {
        this(j, z, z2, null);
    }

    @Override // com.thinkup.basead.exoplayer.onn
    public final int m() {
        return 1;
    }

    @Override // com.thinkup.basead.exoplayer.onn
    public final int n() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030 A[PHI: r1
  0x0030: PHI (r1v4 long) = (r1v3 long), (r1v3 long), (r1v6 long) binds: [B:8:0x0014, B:10:0x001a, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.thinkup.basead.exoplayer.onn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.basead.exoplayer.onn.m o(int r17, com.thinkup.basead.exoplayer.onn.m r18, boolean r19, long r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = 1
            r2 = r17
            com.thinkup.basead.exoplayer.mn.o.o(r2, r1)
            if (r19 == 0) goto Le
            java.lang.Object r1 = r0.mn
        Lc:
            r3 = r1
            goto L10
        Le:
            r1 = 0
            goto Lc
        L10:
            long r1 = r0.m0
            boolean r9 = r0.mm
            if (r9 == 0) goto L30
            r4 = 0
            int r4 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r4 == 0) goto L30
            long r4 = r0.om
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L29
        L27:
            r10 = r6
            goto L31
        L29:
            long r1 = r1 + r20
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 <= 0) goto L30
            goto L27
        L30:
            r10 = r1
        L31:
            long r4 = r0.n
            long r6 = r0.o0
            boolean r8 = r0.mo
            long r12 = r0.om
            long r14 = r0.on
            r2 = r18
            com.thinkup.basead.exoplayer.onn$m r1 = r2.o(r3, r4, r6, r8, r9, r10, r12, r14)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.m0.on0.o(int, com.thinkup.basead.exoplayer.onn$m, boolean, long):com.thinkup.basead.exoplayer.onn$m");
    }

    public on0(long j, boolean z, boolean z2, @Nullable Object obj) {
        this(j, j, z, z2, obj, (byte) 0);
    }

    private on0(long j, long j2, boolean z, boolean z2, @Nullable Object obj, byte b) {
        this(j, j2, z, z2, obj);
    }

    private on0(long j, long j2, boolean z, boolean z2, @Nullable Object obj) {
        this.n = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        this.oo = j;
        this.om = j2;
        this.on = 0L;
        this.m0 = 0L;
        this.mo = z;
        this.mm = z2;
        this.mn = obj;
    }

    @Override // com.thinkup.basead.exoplayer.onn
    public final onn.o o(int i, onn.o oVar, boolean z) {
        com.thinkup.basead.exoplayer.mn.o.o(i, 1);
        return oVar.o(null, z ? m : null, this.oo, -this.on);
    }

    @Override // com.thinkup.basead.exoplayer.onn
    public final int o(Object obj) {
        return m.equals(obj) ? 0 : -1;
    }
}
