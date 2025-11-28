package com.thinkup.basead.exoplayer.oo.o;

import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.o00;
import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.basead.exoplayer.oo.mn;
import com.thinkup.basead.exoplayer.oo.o.m;
import com.thinkup.basead.exoplayer.oo.o.o;
import com.thinkup.basead.exoplayer.oo0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class on implements com.thinkup.basead.exoplayer.oo.mn, com.thinkup.basead.exoplayer.oo.oo {
    private static final int m0 = 2;
    private static final long mm = 262144;
    private static final long mn = 10485760;
    private static final int om = 0;
    private static final int on = 1;
    public static final int oo = 1;
    private final int n0;
    private final o0n nm;
    private final o0n nn;
    private final o0n no;
    private final ArrayDeque<o.C0481o> o00;
    private int o0m;
    private long o0n;
    private int o0o;
    private int om0;
    private m[] omm;
    private long[][] omn;
    private com.thinkup.basead.exoplayer.oo.on omo;
    private int on0;
    private boolean onm;
    private long ono;
    private int oo0;
    private int oom;
    private int oon;
    private o0n ooo;
    public static final com.thinkup.basead.exoplayer.oo.m0 o0 = new com.thinkup.basead.exoplayer.oo.m0() { // from class: com.thinkup.basead.exoplayer.oo.o.on.1
        @Override // com.thinkup.basead.exoplayer.oo.m0
        public final com.thinkup.basead.exoplayer.oo.oo[] o() {
            return new com.thinkup.basead.exoplayer.oo.oo[]{new on()};
        }
    };
    private static final int mo = m00.om("qt  ");

    public static final class m {
        public final no m;
        public final com.thinkup.basead.exoplayer.oo.no n;
        public final mm o;
        public int o0;

        public m(mm mmVar, no noVar, com.thinkup.basead.exoplayer.oo.no noVar2) {
            this.o = mmVar;
            this.m = noVar;
            this.n = noVar2;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface n {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    public on() {
        this(0);
    }

    private void o0() {
        this.o0o = 0;
        this.oo0 = 0;
    }

    @Override // com.thinkup.basead.exoplayer.oo.mn
    public final long m() {
        return this.ono;
    }

    @Override // com.thinkup.basead.exoplayer.oo.oo
    public final void n() {
    }

    @Override // com.thinkup.basead.exoplayer.oo.mn
    public final boolean o() {
        return true;
    }

    public on(int i) {
        this.n0 = i;
        this.nn = new o0n(16);
        this.o00 = new ArrayDeque<>();
        this.no = new o0n(o00.o);
        this.nm = new o0n(4);
        this.oom = -1;
    }

    private boolean m(com.thinkup.basead.exoplayer.oo.om omVar) throws oo0 {
        if (this.oo0 == 0) {
            if (!omVar.o(this.nn.o, 0, 8, true)) {
                return false;
            }
            this.oo0 = 8;
            this.nn.n(0);
            this.o0n = this.nn.m0();
            this.o0m = this.nn.mo();
        }
        long j = this.o0n;
        if (j == 1) {
            omVar.m(this.nn.o, 8, 8);
            this.oo0 += 8;
            this.o0n = this.nn.nm();
        } else if (j == 0) {
            long jO0 = omVar.o0();
            if (jO0 == -1 && !this.o00.isEmpty()) {
                jO0 = this.o00.peek().omo0;
            }
            if (jO0 != -1) {
                this.o0n = (jO0 - omVar.n()) + this.oo0;
            }
        }
        long j2 = this.o0n;
        int i = this.oo0;
        if (j2 < i) {
            throw new oo0("Atom size less than header length (unsupported).");
        }
        int i2 = this.o0m;
        if (i2 == com.thinkup.basead.exoplayer.oo.o.o.m0o || i2 == com.thinkup.basead.exoplayer.oo.o.o.m0n || i2 == com.thinkup.basead.exoplayer.oo.o.o.mo0 || i2 == com.thinkup.basead.exoplayer.oo.o.o.moo || i2 == com.thinkup.basead.exoplayer.oo.o.o.mom || i2 == com.thinkup.basead.exoplayer.oo.o.o.mnn) {
            long jN = (omVar.n() + this.o0n) - this.oo0;
            this.o00.push(new o.C0481o(this.o0m, jN));
            if (this.o0n == this.oo0) {
                m(jN);
            } else {
                o0();
            }
        } else if (i2 == com.thinkup.basead.exoplayer.oo.o.o.n0o || i2 == com.thinkup.basead.exoplayer.oo.o.o.m0m || i2 == com.thinkup.basead.exoplayer.oo.o.o.n0m || i2 == com.thinkup.basead.exoplayer.oo.o.o.n0n || i2 == com.thinkup.basead.exoplayer.oo.o.o.o0om || i2 == com.thinkup.basead.exoplayer.oo.o.o.o0on || i2 == com.thinkup.basead.exoplayer.oo.o.o.o0m0 || i2 == com.thinkup.basead.exoplayer.oo.o.o.n00 || i2 == com.thinkup.basead.exoplayer.oo.o.o.o0mo || i2 == com.thinkup.basead.exoplayer.oo.o.o.o0mm || i2 == com.thinkup.basead.exoplayer.oo.o.o.o0mn || i2 == com.thinkup.basead.exoplayer.oo.o.o.o0n0 || i2 == com.thinkup.basead.exoplayer.oo.o.o.o0no || i2 == com.thinkup.basead.exoplayer.oo.o.o.mnm || i2 == com.thinkup.basead.exoplayer.oo.o.o.om || i2 == com.thinkup.basead.exoplayer.oo.o.o.ooo0) {
            com.thinkup.basead.exoplayer.mn.o.m(i == 8);
            com.thinkup.basead.exoplayer.mn.o.m(this.o0n <= 2147483647L);
            o0n o0nVar = new o0n((int) this.o0n);
            this.ooo = o0nVar;
            System.arraycopy(this.nn.o, 0, o0nVar.o, 0, 8);
            this.o0o = 1;
        } else {
            this.ooo = null;
            this.o0o = 1;
        }
        return true;
    }

    private int n(com.thinkup.basead.exoplayer.oo.om omVar, com.thinkup.basead.exoplayer.oo.mm mmVar) {
        long j;
        long j2;
        long jN = omVar.n();
        if (this.oom == -1) {
            boolean z = true;
            boolean z2 = true;
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            long j3 = Long.MAX_VALUE;
            long j4 = Long.MAX_VALUE;
            long j5 = Long.MAX_VALUE;
            j = 262144;
            while (true) {
                m[] mVarArr = this.omm;
                j2 = 0;
                if (i >= mVarArr.length) {
                    break;
                }
                m mVar = mVarArr[i];
                int i4 = mVar.o0;
                no noVar = mVar.m;
                if (i4 != noVar.m) {
                    long j6 = noVar.n[i4];
                    long j7 = this.omn[i][i4];
                    long j8 = j6 - jN;
                    boolean z3 = j8 < 0 || j8 >= 262144;
                    if ((!z3 && z) || (z3 == z && j8 < j5)) {
                        i3 = i;
                        z = z3;
                        j4 = j7;
                        j5 = j8;
                    }
                    if (j7 < j3) {
                        i2 = i;
                        z2 = z3;
                        j3 = j7;
                    }
                }
                i++;
            }
            int i5 = (j3 == Long.MAX_VALUE || !z2 || j4 < j3 + mn) ? i3 : i2;
            this.oom = i5;
            if (i5 == -1) {
                return -1;
            }
        } else {
            j = 262144;
            j2 = 0;
        }
        m mVar2 = this.omm[this.oom];
        com.thinkup.basead.exoplayer.oo.no noVar2 = mVar2.n;
        int i6 = mVar2.o0;
        no noVar3 = mVar2.m;
        long j9 = noVar3.n[i6];
        int i7 = noVar3.o0[i6];
        long j10 = (j9 - jN) + this.oon;
        if (j10 < j2 || j10 >= j) {
            mmVar.o = j9;
            return 1;
        }
        if (mVar2.o.mo == 1) {
            j10 += 8;
            i7 -= 8;
        }
        omVar.n((int) j10);
        int i8 = mVar2.o.n0;
        if (i8 == 0) {
            while (true) {
                int i9 = this.oon;
                if (i9 >= i7) {
                    break;
                }
                int iO = noVar2.o(omVar, i7 - i9, false);
                this.oon += iO;
                this.om0 -= iO;
            }
        } else {
            byte[] bArr = this.nm.o;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i10 = 4 - i8;
            while (this.oon < i7) {
                int i11 = this.om0;
                if (i11 == 0) {
                    omVar.m(this.nm.o, i10, i8);
                    this.nm.n(0);
                    this.om0 = this.nm.no();
                    this.no.n(0);
                    noVar2.o(this.no, 4);
                    this.oon += 4;
                    i7 += i10;
                } else {
                    int iO2 = noVar2.o(omVar, i11, false);
                    this.oon += iO2;
                    this.om0 -= iO2;
                }
            }
        }
        int i12 = i7;
        no noVar4 = mVar2.m;
        noVar2.o(noVar4.om[i6], noVar4.on[i6], i12, 0, null);
        mVar2.o0++;
        this.oom = -1;
        this.oon = 0;
        this.om0 = 0;
        return 0;
    }

    @Override // com.thinkup.basead.exoplayer.oo.oo
    public final boolean o(com.thinkup.basead.exoplayer.oo.om omVar) {
        return mo.m(omVar);
    }

    private void o0(long j) {
        for (m mVar : this.omm) {
            no noVar = mVar.m;
            int iO = noVar.o(j);
            if (iO == -1) {
                iO = noVar.m(j);
            }
            mVar.o0 = iO;
        }
    }

    @Override // com.thinkup.basead.exoplayer.oo.oo
    public final void o(com.thinkup.basead.exoplayer.oo.on onVar) {
        this.omo = onVar;
    }

    @Override // com.thinkup.basead.exoplayer.oo.oo
    public final void o(long j, long j2) {
        this.o00.clear();
        this.oo0 = 0;
        this.oom = -1;
        this.oon = 0;
        this.om0 = 0;
        if (j == 0) {
            o0();
            return;
        }
        m[] mVarArr = this.omm;
        if (mVarArr != null) {
            for (m mVar : mVarArr) {
                no noVar = mVar.m;
                int iO = noVar.o(j2);
                if (iO == -1) {
                    iO = noVar.m(j2);
                }
                mVar.o0 = iO;
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.oo.oo
    public final int o(com.thinkup.basead.exoplayer.oo.om omVar, com.thinkup.basead.exoplayer.oo.mm mmVar) throws oo0 {
        long j;
        long j2;
        boolean z;
        while (true) {
            int i = this.o0o;
            boolean z2 = false;
            if (i == 0) {
                if (this.oo0 == 0) {
                    if (!omVar.o(this.nn.o, 0, 8, true)) {
                        return -1;
                    }
                    this.oo0 = 8;
                    this.nn.n(0);
                    this.o0n = this.nn.m0();
                    this.o0m = this.nn.mo();
                }
                long j3 = this.o0n;
                if (j3 == 1) {
                    omVar.m(this.nn.o, 8, 8);
                    this.oo0 += 8;
                    this.o0n = this.nn.nm();
                } else if (j3 == 0) {
                    long jO0 = omVar.o0();
                    if (jO0 == -1 && !this.o00.isEmpty()) {
                        jO0 = this.o00.peek().omo0;
                    }
                    if (jO0 != -1) {
                        this.o0n = (jO0 - omVar.n()) + this.oo0;
                    }
                }
                long j4 = this.o0n;
                int i2 = this.oo0;
                if (j4 >= i2) {
                    int i3 = this.o0m;
                    if (i3 != com.thinkup.basead.exoplayer.oo.o.o.m0o && i3 != com.thinkup.basead.exoplayer.oo.o.o.m0n && i3 != com.thinkup.basead.exoplayer.oo.o.o.mo0 && i3 != com.thinkup.basead.exoplayer.oo.o.o.moo && i3 != com.thinkup.basead.exoplayer.oo.o.o.mom && i3 != com.thinkup.basead.exoplayer.oo.o.o.mnn) {
                        if (i3 != com.thinkup.basead.exoplayer.oo.o.o.n0o && i3 != com.thinkup.basead.exoplayer.oo.o.o.m0m && i3 != com.thinkup.basead.exoplayer.oo.o.o.n0m && i3 != com.thinkup.basead.exoplayer.oo.o.o.n0n && i3 != com.thinkup.basead.exoplayer.oo.o.o.o0om && i3 != com.thinkup.basead.exoplayer.oo.o.o.o0on && i3 != com.thinkup.basead.exoplayer.oo.o.o.o0m0 && i3 != com.thinkup.basead.exoplayer.oo.o.o.n00 && i3 != com.thinkup.basead.exoplayer.oo.o.o.o0mo && i3 != com.thinkup.basead.exoplayer.oo.o.o.o0mm && i3 != com.thinkup.basead.exoplayer.oo.o.o.o0mn && i3 != com.thinkup.basead.exoplayer.oo.o.o.o0n0 && i3 != com.thinkup.basead.exoplayer.oo.o.o.o0no && i3 != com.thinkup.basead.exoplayer.oo.o.o.mnm && i3 != com.thinkup.basead.exoplayer.oo.o.o.om && i3 != com.thinkup.basead.exoplayer.oo.o.o.ooo0) {
                            this.ooo = null;
                            this.o0o = 1;
                        } else {
                            com.thinkup.basead.exoplayer.mn.o.m(i2 == 8);
                            com.thinkup.basead.exoplayer.mn.o.m(this.o0n <= 2147483647L);
                            o0n o0nVar = new o0n((int) this.o0n);
                            this.ooo = o0nVar;
                            System.arraycopy(this.nn.o, 0, o0nVar.o, 0, 8);
                            this.o0o = 1;
                        }
                    } else {
                        long jN = (omVar.n() + this.o0n) - this.oo0;
                        this.o00.push(new o.C0481o(this.o0m, jN));
                        if (this.o0n == this.oo0) {
                            m(jN);
                        } else {
                            o0();
                        }
                    }
                } else {
                    throw new oo0("Atom size less than header length (unsupported).");
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        long jN2 = omVar.n();
                        if (this.oom == -1) {
                            int i4 = -1;
                            int i5 = -1;
                            boolean z3 = true;
                            boolean z4 = true;
                            int i6 = 0;
                            long j5 = Long.MAX_VALUE;
                            long j6 = Long.MAX_VALUE;
                            long j7 = Long.MAX_VALUE;
                            j = 0;
                            while (true) {
                                m[] mVarArr = this.omm;
                                j2 = 262144;
                                if (i6 >= mVarArr.length) {
                                    break;
                                }
                                m mVar = mVarArr[i6];
                                int i7 = mVar.o0;
                                no noVar = mVar.m;
                                if (i7 != noVar.m) {
                                    long j8 = noVar.n[i7];
                                    long j9 = this.omn[i6][i7];
                                    long j10 = j8 - jN2;
                                    boolean z5 = j10 < 0 || j10 >= 262144;
                                    if ((!z5 && z3) || (z5 == z3 && j10 < j7)) {
                                        i5 = i6;
                                        z3 = z5;
                                        j6 = j9;
                                        j7 = j10;
                                    }
                                    if (j9 < j5) {
                                        i4 = i6;
                                        z4 = z5;
                                        j5 = j9;
                                    }
                                }
                                i6++;
                            }
                            int i8 = (j5 == Long.MAX_VALUE || !z4 || j6 < j5 + mn) ? i5 : i4;
                            this.oom = i8;
                            if (i8 == -1) {
                                return -1;
                            }
                        } else {
                            j = 0;
                            j2 = 262144;
                        }
                        m mVar2 = this.omm[this.oom];
                        com.thinkup.basead.exoplayer.oo.no noVar2 = mVar2.n;
                        int i9 = mVar2.o0;
                        no noVar3 = mVar2.m;
                        long j11 = noVar3.n[i9];
                        int i10 = noVar3.o0[i9];
                        long j12 = (j11 - jN2) + this.oon;
                        if (j12 >= j && j12 < j2) {
                            if (mVar2.o.mo == 1) {
                                j12 += 8;
                                i10 -= 8;
                            }
                            omVar.n((int) j12);
                            int i11 = mVar2.o.n0;
                            if (i11 == 0) {
                                while (true) {
                                    int i12 = this.oon;
                                    if (i12 >= i10) {
                                        break;
                                    }
                                    int iO = noVar2.o(omVar, i10 - i12, false);
                                    this.oon += iO;
                                    this.om0 -= iO;
                                }
                            } else {
                                byte[] bArr = this.nm.o;
                                bArr[0] = 0;
                                bArr[1] = 0;
                                bArr[2] = 0;
                                int i13 = 4 - i11;
                                while (this.oon < i10) {
                                    int i14 = this.om0;
                                    if (i14 == 0) {
                                        omVar.m(this.nm.o, i13, i11);
                                        this.nm.n(0);
                                        this.om0 = this.nm.no();
                                        this.no.n(0);
                                        noVar2.o(this.no, 4);
                                        this.oon += 4;
                                        i10 += i13;
                                    } else {
                                        int iO2 = noVar2.o(omVar, i14, false);
                                        this.oon += iO2;
                                        this.om0 -= iO2;
                                    }
                                }
                            }
                            int i15 = i10;
                            no noVar4 = mVar2.m;
                            noVar2.o(noVar4.om[i9], noVar4.on[i9], i15, 0, null);
                            mVar2.o0++;
                            this.oom = -1;
                            this.oon = 0;
                            this.om0 = 0;
                            return 0;
                        }
                        mmVar.o = j11;
                        return 1;
                    }
                    throw new IllegalStateException();
                }
                long j13 = this.o0n - this.oo0;
                long jN3 = omVar.n() + j13;
                o0n o0nVar2 = this.ooo;
                if (o0nVar2 != null) {
                    omVar.m(o0nVar2.o, this.oo0, (int) j13);
                    if (this.o0m == com.thinkup.basead.exoplayer.oo.o.o.om) {
                        o0n o0nVar3 = this.ooo;
                        o0nVar3.n(8);
                        if (o0nVar3.mo() != mo) {
                            o0nVar3.o0(4);
                            while (o0nVar3.o() > 0) {
                                if (o0nVar3.mo() == mo) {
                                    z = true;
                                    break;
                                }
                            }
                            z = false;
                            this.onm = z;
                        } else {
                            z = true;
                            this.onm = z;
                        }
                    } else if (!this.o00.isEmpty()) {
                        this.o00.peek().o(new o.m(this.o0m, this.ooo));
                    }
                } else if (j13 < 262144) {
                    omVar.n((int) j13);
                } else {
                    mmVar.o = omVar.n() + j13;
                    z2 = true;
                }
                m(jN3);
                if (z2 && this.o0o != 2) {
                    return 1;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m(com.thinkup.basead.exoplayer.oo.om r10, com.thinkup.basead.exoplayer.oo.mm r11) throws com.thinkup.basead.exoplayer.oo0 {
        /*
            r9 = this;
            long r0 = r9.o0n
            int r2 = r9.oo0
            long r2 = (long) r2
            long r0 = r0 - r2
            long r2 = r10.n()
            long r2 = r2 + r0
            com.thinkup.basead.exoplayer.mn.o0n r4 = r9.ooo
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L64
            byte[] r11 = r4.o
            int r4 = r9.oo0
            int r0 = (int) r0
            r10.m(r11, r4, r0)
            int r10 = r9.o0m
            int r11 = com.thinkup.basead.exoplayer.oo.o.o.om
            if (r10 != r11) goto L47
            com.thinkup.basead.exoplayer.mn.o0n r10 = r9.ooo
            r11 = 8
            r10.n(r11)
            int r11 = r10.mo()
            int r0 = com.thinkup.basead.exoplayer.oo.o.on.mo
            if (r11 != r0) goto L30
        L2e:
            r10 = r5
            goto L44
        L30:
            r11 = 4
            r10.o0(r11)
        L34:
            int r11 = r10.o()
            if (r11 <= 0) goto L43
            int r11 = r10.mo()
            int r0 = com.thinkup.basead.exoplayer.oo.o.on.mo
            if (r11 != r0) goto L34
            goto L2e
        L43:
            r10 = r6
        L44:
            r9.onm = r10
            goto L6f
        L47:
            java.util.ArrayDeque<com.thinkup.basead.exoplayer.oo.o.o$o> r10 = r9.o00
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L6f
            java.util.ArrayDeque<com.thinkup.basead.exoplayer.oo.o.o$o> r10 = r9.o00
            java.lang.Object r10 = r10.peek()
            com.thinkup.basead.exoplayer.oo.o.o$o r10 = (com.thinkup.basead.exoplayer.oo.o.o.C0481o) r10
            com.thinkup.basead.exoplayer.oo.o.o$m r11 = new com.thinkup.basead.exoplayer.oo.o.o$m
            int r0 = r9.o0m
            com.thinkup.basead.exoplayer.mn.o0n r1 = r9.ooo
            r11.<init>(r0, r1)
            r10.o(r11)
            goto L6f
        L64:
            r7 = 262144(0x40000, double:1.295163E-318)
            int r4 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r4 >= 0) goto L71
            int r11 = (int) r0
            r10.n(r11)
        L6f:
            r10 = r6
            goto L79
        L71:
            long r7 = r10.n()
            long r7 = r7 + r0
            r11.o = r7
            r10 = r5
        L79:
            r9.m(r2)
            if (r10 == 0) goto L84
            int r10 = r9.o0o
            r11 = 2
            if (r10 == r11) goto L84
            return r5
        L84:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.oo.o.on.m(com.thinkup.basead.exoplayer.oo.om, com.thinkup.basead.exoplayer.oo.mm):boolean");
    }

    private int n(long j) {
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            m[] mVarArr = this.omm;
            if (i3 >= mVarArr.length) {
                break;
            }
            m mVar = mVarArr[i3];
            int i4 = mVar.o0;
            no noVar = mVar.m;
            if (i4 != noVar.m) {
                long j5 = noVar.n[i4];
                long j6 = this.omn[i3][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= 262144;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    z2 = z3;
                    j3 = j6;
                    i2 = i3;
                    j4 = j7;
                }
                if (j6 < j2) {
                    z = z3;
                    j2 = j6;
                    i = i3;
                }
            }
            i3++;
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + mn) ? i2 : i;
    }

    private void m(long j) throws oo0 {
        while (!this.o00.isEmpty() && this.o00.peek().omo0 == j) {
            o.C0481o c0481oPop = this.o00.pop();
            if (c0481oPop.om0n == com.thinkup.basead.exoplayer.oo.o.o.m0o) {
                o(c0481oPop);
                this.o00.clear();
                this.o0o = 2;
            } else if (!this.o00.isEmpty()) {
                this.o00.peek().o(c0481oPop);
            }
        }
        if (this.o0o != 2) {
            o0();
        }
    }

    private static boolean m(int i) {
        return i == com.thinkup.basead.exoplayer.oo.o.o.m0o || i == com.thinkup.basead.exoplayer.oo.o.o.m0n || i == com.thinkup.basead.exoplayer.oo.o.o.mo0 || i == com.thinkup.basead.exoplayer.oo.o.o.moo || i == com.thinkup.basead.exoplayer.oo.o.o.mom || i == com.thinkup.basead.exoplayer.oo.o.o.mnn;
    }

    @Override // com.thinkup.basead.exoplayer.oo.mn
    public final mn.o o(long j) {
        long j2;
        long j3;
        int iM;
        m[] mVarArr = this.omm;
        if (mVarArr.length == 0) {
            return new mn.o(com.thinkup.basead.exoplayer.oo.n0.o);
        }
        int i = this.on0;
        long jO = -1;
        if (i != -1) {
            no noVar = mVarArr[i].m;
            int iO = o(noVar, j);
            if (iO == -1) {
                return new mn.o(com.thinkup.basead.exoplayer.oo.n0.o);
            }
            long j4 = noVar.om[iO];
            j2 = noVar.n[iO];
            if (j4 >= j || iO >= noVar.m - 1 || (iM = noVar.m(j)) == -1 || iM == iO) {
                j3 = -9223372036854775807L;
            } else {
                j3 = noVar.om[iM];
                jO = noVar.n[iM];
            }
            j = j4;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            m[] mVarArr2 = this.omm;
            if (i2 >= mVarArr2.length) {
                break;
            }
            if (i2 != this.on0) {
                no noVar2 = mVarArr2[i2].m;
                long jO2 = o(noVar2, j, j2);
                if (j3 != -9223372036854775807L) {
                    jO = o(noVar2, j3, jO);
                }
                j2 = jO2;
            }
            i2++;
        }
        com.thinkup.basead.exoplayer.oo.n0 n0Var = new com.thinkup.basead.exoplayer.oo.n0(j, j2);
        if (j3 == -9223372036854775807L) {
            return new mn.o(n0Var);
        }
        return new mn.o(n0Var, new com.thinkup.basead.exoplayer.oo.n0(j3, jO));
    }

    private void o(o.C0481o c0481o) throws oo0 {
        com.thinkup.basead.exoplayer.on.o oVarO;
        ArrayList<no> arrayListO;
        ArrayList arrayList = new ArrayList();
        com.thinkup.basead.exoplayer.oo.mo moVar = new com.thinkup.basead.exoplayer.oo.mo();
        o.m mVarO0 = c0481o.o0(com.thinkup.basead.exoplayer.oo.o.o.ooo0);
        if (mVarO0 != null) {
            oVarO = com.thinkup.basead.exoplayer.oo.o.m.o(mVarO0, this.onm);
            if (oVarO != null) {
                moVar.o(oVarO);
            }
        } else {
            oVarO = null;
        }
        int i = 1;
        int i2 = 0;
        try {
            arrayListO = o(c0481o, moVar, (this.n0 & 1) != 0);
        } catch (m.on unused) {
            moVar = new com.thinkup.basead.exoplayer.oo.mo();
            arrayListO = o(c0481o, moVar, true);
        }
        int size = arrayListO.size();
        int size2 = -1;
        long jMax = -9223372036854775807L;
        while (i2 < size) {
            no noVar = arrayListO.get(i2);
            mm mmVar = noVar.o;
            m mVar = new m(mmVar, noVar, this.omo.o(i2, mmVar.o0));
            com.thinkup.basead.exoplayer.no noVarO = mmVar.m0.o(noVar.oo + 30);
            if (mmVar.o0 == i) {
                if (moVar.o()) {
                    noVarO = noVarO.o(moVar.m, moVar.n);
                }
                if (oVarO != null) {
                    noVarO = noVarO.o(oVarO);
                }
            }
            mVar.n.o(noVarO);
            com.thinkup.basead.exoplayer.oo.mo moVar2 = moVar;
            com.thinkup.basead.exoplayer.on.o oVar = oVarO;
            long j = mmVar.on;
            if (j == -9223372036854775807L) {
                j = noVar.m0;
            }
            jMax = Math.max(jMax, j);
            if (mmVar.o0 == 2 && size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(mVar);
            i2++;
            oVarO = oVar;
            moVar = moVar2;
            i = 1;
        }
        this.on0 = size2;
        this.ono = jMax;
        m[] mVarArr = (m[]) arrayList.toArray(new m[arrayList.size()]);
        this.omm = mVarArr;
        this.omn = o(mVarArr);
        this.omo.c_();
        this.omo.o(this);
    }

    private ArrayList<no> o(o.C0481o c0481o, com.thinkup.basead.exoplayer.oo.mo moVar, boolean z) throws oo0 {
        boolean z2;
        ArrayList<no> arrayList = new ArrayList<>();
        int i = 0;
        while (i < c0481o.omom.size()) {
            o.C0481o c0481o2 = c0481o.omom.get(i);
            if (c0481o2.om0n == com.thinkup.basead.exoplayer.oo.o.o.m0n) {
                z2 = z;
                mm mmVarO = com.thinkup.basead.exoplayer.oo.o.m.o(c0481o2, c0481o.o0(com.thinkup.basead.exoplayer.oo.o.o.m0m), -9223372036854775807L, (com.thinkup.basead.exoplayer.o0.oo) null, z2, this.onm);
                if (mmVarO != null) {
                    no noVarO = com.thinkup.basead.exoplayer.oo.o.m.o(mmVarO, c0481o2.oo(com.thinkup.basead.exoplayer.oo.o.o.mo0).oo(com.thinkup.basead.exoplayer.oo.o.o.moo).oo(com.thinkup.basead.exoplayer.oo.o.o.mom), moVar);
                    if (noVarO.m != 0) {
                        arrayList.add(noVarO);
                    }
                }
            } else {
                z2 = z;
            }
            i++;
            z = z2;
        }
        return arrayList;
    }

    private static long[][] o(m[] mVarArr) {
        long[][] jArr = new long[mVarArr.length][];
        int[] iArr = new int[mVarArr.length];
        long[] jArr2 = new long[mVarArr.length];
        boolean[] zArr = new boolean[mVarArr.length];
        for (int i = 0; i < mVarArr.length; i++) {
            jArr[i] = new long[mVarArr[i].m.m];
            jArr2[i] = mVarArr[i].m.om[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < mVarArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < mVarArr.length; i4++) {
                if (!zArr[i4]) {
                    long j3 = jArr2[i4];
                    if (j3 <= j2) {
                        i3 = i4;
                        j2 = j3;
                    }
                }
            }
            int i5 = iArr[i3];
            long[] jArr3 = jArr[i3];
            jArr3[i5] = j;
            no noVar = mVarArr[i3].m;
            j += noVar.o0[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr3.length) {
                jArr2[i3] = noVar.om[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    private static long o(no noVar, long j, long j2) {
        int iO = o(noVar, j);
        return iO == -1 ? j2 : Math.min(noVar.n[iO], j2);
    }

    private static int o(no noVar, long j) {
        int iO = noVar.o(j);
        return iO == -1 ? noVar.m(j) : iO;
    }

    private static boolean o(o0n o0nVar) {
        o0nVar.n(8);
        if (o0nVar.mo() == mo) {
            return true;
        }
        o0nVar.o0(4);
        while (o0nVar.o() > 0) {
            if (o0nVar.mo() == mo) {
                return true;
            }
        }
        return false;
    }

    private static boolean o(int i) {
        return i == com.thinkup.basead.exoplayer.oo.o.o.n0o || i == com.thinkup.basead.exoplayer.oo.o.o.m0m || i == com.thinkup.basead.exoplayer.oo.o.o.n0m || i == com.thinkup.basead.exoplayer.oo.o.o.n0n || i == com.thinkup.basead.exoplayer.oo.o.o.o0om || i == com.thinkup.basead.exoplayer.oo.o.o.o0on || i == com.thinkup.basead.exoplayer.oo.o.o.o0m0 || i == com.thinkup.basead.exoplayer.oo.o.o.n00 || i == com.thinkup.basead.exoplayer.oo.o.o.o0mo || i == com.thinkup.basead.exoplayer.oo.o.o.o0mm || i == com.thinkup.basead.exoplayer.oo.o.o.o0mn || i == com.thinkup.basead.exoplayer.oo.o.o.o0n0 || i == com.thinkup.basead.exoplayer.oo.o.o.o0no || i == com.thinkup.basead.exoplayer.oo.o.o.mnm || i == com.thinkup.basead.exoplayer.oo.o.o.om || i == com.thinkup.basead.exoplayer.oo.o.o.ooo0;
    }
}
