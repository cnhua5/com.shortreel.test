package com.thinkup.basead.exoplayer.m;

import com.thinkup.basead.exoplayer.m.om;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
final class o00 implements om {
    private int m = -1;
    private int n = -1;
    private int o0 = 0;
    private ByteBuffer om;
    private boolean on;
    private ByteBuffer oo;

    public o00() {
        ByteBuffer byteBuffer = om.o;
        this.oo = byteBuffer;
        this.om = byteBuffer;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int m() {
        return this.n;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void m0() {
        this.om = om.o;
        this.on = false;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void mo() {
        m0();
        this.m = -1;
        this.n = -1;
        this.o0 = 0;
        this.oo = om.o;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int n() {
        return 2;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean o(int i, int i2, int i3) throws om.o {
        if (i3 != 3 && i3 != 2 && i3 != Integer.MIN_VALUE && i3 != 1073741824) {
            throw new om.o(i, i2, i3);
        }
        if (this.m == i && this.n == i2 && this.o0 == i3) {
            return false;
        }
        this.m = i;
        this.n = i2;
        this.o0 = i3;
        return true;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int o0() {
        return this.m;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final ByteBuffer om() {
        ByteBuffer byteBuffer = this.om;
        this.om = om.o;
        return byteBuffer;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean on() {
        return this.on && this.om == om.o;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void oo() {
        this.on = true;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean o() {
        int i = this.o0;
        return (i == 0 || i == 2) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083 A[ADDED_TO_REGION, LOOP:2: B:25:0x0083->B:26:0x0085, LOOP_START, PHI: r0
  0x0083: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:16:0x0043, B:26:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.thinkup.basead.exoplayer.m.om
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(java.nio.ByteBuffer r8) {
        /*
            r7 = this;
            int r0 = r8.position()
            int r1 = r8.limit()
            int r2 = r1 - r0
            int r3 = r7.o0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 3
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r6) goto L23
            if (r3 == r5) goto L20
            if (r3 != r4) goto L1a
            int r2 = r2 / 2
            goto L25
        L1a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L20:
            int r2 = r2 * 2
            goto L25
        L23:
            int r2 = r2 / r5
            goto L20
        L25:
            java.nio.ByteBuffer r3 = r7.oo
            int r3 = r3.capacity()
            if (r3 >= r2) goto L3c
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocateDirect(r2)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r2 = r2.order(r3)
            r7.oo = r2
            goto L41
        L3c:
            java.nio.ByteBuffer r2 = r7.oo
            r2.clear()
        L41:
            int r2 = r7.o0
            if (r2 == r6) goto L83
            if (r2 == r5) goto L6a
            if (r2 != r4) goto L64
        L49:
            if (r0 >= r1) goto L9e
            java.nio.ByteBuffer r2 = r7.oo
            int r3 = r0 + 2
            byte r3 = r8.get(r3)
            r2.put(r3)
            java.nio.ByteBuffer r2 = r7.oo
            int r3 = r0 + 3
            byte r3 = r8.get(r3)
            r2.put(r3)
            int r0 = r0 + 4
            goto L49
        L64:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L6a:
            if (r0 >= r1) goto L9e
            java.nio.ByteBuffer r2 = r7.oo
            r3 = 0
            r2.put(r3)
            java.nio.ByteBuffer r2 = r7.oo
            byte r3 = r8.get(r0)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 + (-128)
            byte r3 = (byte) r3
            r2.put(r3)
            int r0 = r0 + 1
            goto L6a
        L83:
            if (r0 >= r1) goto L9e
            java.nio.ByteBuffer r2 = r7.oo
            int r3 = r0 + 1
            byte r3 = r8.get(r3)
            r2.put(r3)
            java.nio.ByteBuffer r2 = r7.oo
            int r3 = r0 + 2
            byte r3 = r8.get(r3)
            r2.put(r3)
            int r0 = r0 + 3
            goto L83
        L9e:
            int r0 = r8.limit()
            r8.position(r0)
            java.nio.ByteBuffer r8 = r7.oo
            r8.flip()
            java.nio.ByteBuffer r8 = r7.oo
            r7.om = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.m.o00.o(java.nio.ByteBuffer):void");
    }
}
