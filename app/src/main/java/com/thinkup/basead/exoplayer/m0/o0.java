package com.thinkup.basead.exoplayer.m0;

import com.thinkup.basead.exoplayer.m0.o0m;

/* loaded from: classes7.dex */
public final class o0 implements o0m, o0m.o {
    long m;
    long n;
    public final o0m o;
    private o0m.o o0;
    private long om;
    private o[] oo = new o[0];

    public final class o implements omo {
        private boolean n;
        public final omo o;

        public o(omo omoVar) {
            this.o = omoVar;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final boolean m() {
            return !o0.this.om() && this.o.m();
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final void n() {
            this.o.n();
        }

        public final void o() {
            this.n = false;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final int o(com.thinkup.basead.exoplayer.nm nmVar, com.thinkup.basead.exoplayer.n.oo ooVar, boolean z) {
            if (o0.this.om()) {
                return -3;
            }
            if (this.n) {
                ooVar.o(4);
                return -4;
            }
            int iO = this.o.o(nmVar, ooVar, z);
            if (iO == -5) {
                com.thinkup.basead.exoplayer.no noVar = nmVar.o;
                int i = noVar.om0;
                if (i != 0 || noVar.omo != 0) {
                    o0 o0Var = o0.this;
                    if (o0Var.m != 0) {
                        i = 0;
                    }
                    nmVar.o = noVar.o(i, o0Var.n == Long.MIN_VALUE ? noVar.omo : 0);
                }
                return -5;
            }
            o0 o0Var2 = o0.this;
            long j = o0Var2.n;
            if (j == Long.MIN_VALUE || ((iO != -4 || ooVar.om < j) && !(iO == -3 && o0Var2.o0() == Long.MIN_VALUE))) {
                return iO;
            }
            ooVar.o();
            ooVar.o(4);
            this.n = true;
            return -4;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final int o(long j) {
            if (o0.this.om()) {
                return -3;
            }
            return this.o.o(j);
        }
    }

    public o0(o0m o0mVar, boolean z, long j, long j2) {
        this.o = o0mVar;
        this.om = z ? j : -9223372036854775807L;
        this.m = j;
        this.n = j2;
    }

    private void on() {
        this.o0.o((o0m.o) this);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final void a_(long j) {
        this.o.a_(j);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final m00 m() {
        return this.o.m();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long n() {
        if (om()) {
            long j = this.om;
            this.om = -9223372036854775807L;
            long jN = n();
            return jN != -9223372036854775807L ? jN : j;
        }
        long jN2 = this.o.n();
        if (jN2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        com.thinkup.basead.exoplayer.mn.o.m(jN2 >= this.m);
        long j2 = this.n;
        com.thinkup.basead.exoplayer.mn.o.m(j2 == Long.MIN_VALUE || jN2 <= j2);
        return jN2;
    }

    public final void o(long j, long j2) {
        this.m = j;
        this.n = j2;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final long o0() {
        long jO0 = this.o.o0();
        if (jO0 != Long.MIN_VALUE) {
            long j = this.n;
            if (j == Long.MIN_VALUE || jO0 < j) {
                return jO0;
            }
        }
        return Long.MIN_VALUE;
    }

    public final boolean om() {
        return this.om != -9223372036854775807L;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final long oo() {
        long jOo = this.o.oo();
        if (jOo != Long.MIN_VALUE) {
            long j = this.n;
            if (j == Long.MIN_VALUE || jOo < j) {
                return jOo;
            }
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // com.thinkup.basead.exoplayer.m0.o0m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.om = r0
            com.thinkup.basead.exoplayer.m0.o0$o[] r0 = r5.oo
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.o()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.thinkup.basead.exoplayer.m0.o0m r0 = r5.o
            long r0 = r0.m(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L34
            long r6 = r5.m
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L35
            long r6 = r5.n
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L34
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L35
        L34:
            r2 = 1
        L35:
            com.thinkup.basead.exoplayer.mn.o.m(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.m0.o0.m(long):long");
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o(o0m.o oVar, long j) {
        this.o0 = oVar;
        this.o.o(this, j);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o() {
        this.o.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    @Override // com.thinkup.basead.exoplayer.m0.o0m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long o(com.thinkup.basead.exoplayer.mo.om[] r15, boolean[] r16, com.thinkup.basead.exoplayer.m0.omo[] r17, boolean[] r18, long r19) {
        /*
            r14 = this;
            r0 = r17
            int r1 = r0.length
            com.thinkup.basead.exoplayer.m0.o0$o[] r1 = new com.thinkup.basead.exoplayer.m0.o0.o[r1]
            r14.oo = r1
            int r1 = r0.length
            com.thinkup.basead.exoplayer.m0.omo[] r5 = new com.thinkup.basead.exoplayer.m0.omo[r1]
            r1 = 0
            r2 = r1
        Lc:
            int r3 = r0.length
            r9 = 0
            if (r2 >= r3) goto L21
            com.thinkup.basead.exoplayer.m0.o0$o[] r3 = r14.oo
            r4 = r0[r2]
            com.thinkup.basead.exoplayer.m0.o0$o r4 = (com.thinkup.basead.exoplayer.m0.o0.o) r4
            r3[r2] = r4
            if (r4 == 0) goto L1c
            com.thinkup.basead.exoplayer.m0.omo r9 = r4.o
        L1c:
            r5[r2] = r9
            int r2 = r2 + 1
            goto Lc
        L21:
            com.thinkup.basead.exoplayer.m0.o0m r2 = r14.o
            r3 = r15
            r4 = r16
            r6 = r18
            r7 = r19
            long r10 = r2.o(r3, r4, r5, r6, r7)
            boolean r2 = r14.om()
            if (r2 == 0) goto L59
            long r6 = r14.m
            int r2 = (r19 > r6 ? 1 : (r19 == r6 ? 0 : -1))
            if (r2 != 0) goto L59
            r12 = 0
            int r2 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r2 == 0) goto L59
            int r2 = r15.length
            r4 = r1
        L42:
            if (r4 >= r2) goto L59
            r6 = r15[r4]
            if (r6 == 0) goto L56
            com.thinkup.basead.exoplayer.no r6 = r6.m0()
            java.lang.String r6 = r6.m0
            boolean r6 = com.thinkup.basead.exoplayer.mn.nn.o(r6)
            if (r6 != 0) goto L56
            r2 = r10
            goto L5e
        L56:
            int r4 = r4 + 1
            goto L42
        L59:
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L5e:
            r14.om = r2
            int r15 = (r10 > r19 ? 1 : (r10 == r19 ? 0 : -1))
            if (r15 == 0) goto L79
            long r2 = r14.m
            int r15 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r15 < 0) goto L77
            long r2 = r14.n
            r6 = -9223372036854775808
            int r15 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r15 == 0) goto L79
            int r15 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r15 > 0) goto L77
            goto L79
        L77:
            r15 = r1
            goto L7a
        L79:
            r15 = 1
        L7a:
            com.thinkup.basead.exoplayer.mn.o.m(r15)
        L7d:
            int r15 = r0.length
            if (r1 >= r15) goto La7
            r15 = r5[r1]
            if (r15 != 0) goto L89
            com.thinkup.basead.exoplayer.m0.o0$o[] r15 = r14.oo
            r15[r1] = r9
            goto L9e
        L89:
            r2 = r0[r1]
            if (r2 == 0) goto L95
            com.thinkup.basead.exoplayer.m0.o0$o[] r2 = r14.oo
            r2 = r2[r1]
            com.thinkup.basead.exoplayer.m0.omo r2 = r2.o
            if (r2 == r15) goto L9e
        L95:
            com.thinkup.basead.exoplayer.m0.o0$o[] r2 = r14.oo
            com.thinkup.basead.exoplayer.m0.o0$o r3 = new com.thinkup.basead.exoplayer.m0.o0$o
            r3.<init>(r15)
            r2[r1] = r3
        L9e:
            com.thinkup.basead.exoplayer.m0.o0$o[] r15 = r14.oo
            r15 = r15[r1]
            r0[r1] = r15
            int r1 = r1 + 1
            goto L7d
        La7:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.m0.o0.o(com.thinkup.basead.exoplayer.mo.om[], boolean[], com.thinkup.basead.exoplayer.m0.omo[], boolean[], long):long");
    }

    private com.thinkup.basead.exoplayer.ono m(long j, com.thinkup.basead.exoplayer.ono onoVar) {
        long jO = com.thinkup.basead.exoplayer.mn.m00.o(onoVar.om, j - this.m);
        long j2 = onoVar.on;
        long j3 = this.n;
        long jO2 = com.thinkup.basead.exoplayer.mn.m00.o(j2, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (jO == onoVar.om && jO2 == onoVar.on) ? onoVar : new com.thinkup.basead.exoplayer.ono(jO, jO2);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final boolean n(long j) {
        return this.o.n(j);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o(long j, boolean z) {
        this.o.o(j, z);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long o(long j, com.thinkup.basead.exoplayer.ono onoVar) {
        long j2 = this.m;
        if (j == j2) {
            return j2;
        }
        long jO = com.thinkup.basead.exoplayer.mn.m00.o(onoVar.om, j - j2);
        long j3 = onoVar.on;
        long j4 = this.n;
        long jO2 = com.thinkup.basead.exoplayer.mn.m00.o(j3, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (jO != onoVar.om || jO2 != onoVar.on) {
            onoVar = new com.thinkup.basead.exoplayer.ono(jO, jO2);
        }
        return this.o.o(j, onoVar);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m.o
    public final void o(o0m o0mVar) {
        this.o0.o((o0m) this);
    }

    private static boolean o(long j, com.thinkup.basead.exoplayer.mo.om[] omVarArr) {
        if (j != 0) {
            for (com.thinkup.basead.exoplayer.mo.om omVar : omVarArr) {
                if (omVar != null && !com.thinkup.basead.exoplayer.mn.nn.o(omVar.m0().m0)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm.o
    public final /* bridge */ /* synthetic */ void o(omm ommVar) {
        this.o0.o((o0m.o) this);
    }
}
