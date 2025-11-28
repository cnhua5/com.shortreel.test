package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* loaded from: classes2.dex */
public final class y extends d {
    public static final j$.time.h d = j$.time.h.I(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;
    public final transient j$.time.h a;
    public final transient z b;
    public final transient int c;

    @Override // j$.time.chrono.b
    public final e y(j$.time.k kVar) {
        return new g(this, kVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y(j$.time.h r7) {
        /*
            r6 = this;
            r6.<init>()
            j$.time.h r0 = j$.time.chrono.y.d
            r1 = 1
            if (r0 == 0) goto L12
            r7.getClass()
            int r0 = r7.q(r0)
            if (r0 >= 0) goto L20
            goto L1e
        L12:
            long r2 = r7.x()
            long r4 = r0.x()
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L20
        L1e:
            r0 = r1
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 != 0) goto L36
            j$.time.chrono.z r0 = j$.time.chrono.z.k(r7)
            r6.b = r0
            int r2 = r7.a
            j$.time.h r0 = r0.b
            int r0 = r0.a
            int r2 = r2 - r0
            int r2 = r2 + r1
            r6.c = r2
            r6.a = r7
            return
        L36:
            j$.time.c r7 = new j$.time.c
            java.lang.String r0 = "JapaneseDate before Meiji 6 is not supported"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.chrono.y.<init>(j$.time.h):void");
    }

    @Override // j$.time.chrono.b
    public final m getChronology() {
        return w.c;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        w.c.getClass();
        return this.a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.b
    public final n z() {
        return this.b;
    }

    @Override // j$.time.chrono.b, j$.time.temporal.m
    public final boolean e(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || pVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || pVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || pVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).isDateBased();
        }
        return pVar != null && pVar.q(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0060  */
    @Override // j$.time.temporal.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final j$.time.temporal.t i(j$.time.temporal.p r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof j$.time.temporal.a
            if (r0 == 0) goto L99
            boolean r0 = r5.e(r6)
            if (r0 == 0) goto L8d
            j$.time.temporal.a r6 = (j$.time.temporal.a) r6
            int[] r0 = j$.time.chrono.x.a
            int r1 = r6.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 1
            if (r0 == r1) goto L81
            r4 = 2
            if (r0 == r4) goto L48
            r4 = 3
            if (r0 == r4) goto L26
            j$.time.chrono.w r0 = j$.time.chrono.w.c
            j$.time.temporal.t r6 = r0.r(r6)
            return r6
        L26:
            j$.time.chrono.z r6 = r5.b
            j$.time.h r0 = r6.b
            int r0 = r0.a
            j$.time.chrono.z r6 = r6.l()
            if (r6 == 0) goto L3e
            j$.time.h r6 = r6.b
            int r6 = r6.a
            int r6 = r6 - r0
            int r6 = r6 + r1
            long r0 = (long) r6
            j$.time.temporal.t r6 = j$.time.temporal.t.e(r2, r0)
            return r6
        L3e:
            r6 = 999999999(0x3b9ac9ff, float:0.004723787)
            int r6 = r6 - r0
            long r0 = (long) r6
            j$.time.temporal.t r6 = j$.time.temporal.t.e(r2, r0)
            return r6
        L48:
            j$.time.chrono.z r6 = r5.b
            j$.time.chrono.z r6 = r6.l()
            if (r6 == 0) goto L60
            j$.time.h r6 = r6.b
            int r0 = r6.a
            j$.time.h r4 = r5.a
            int r4 = r4.a
            if (r0 != r4) goto L60
            int r6 = r6.F()
            int r6 = r6 - r1
            goto L6d
        L60:
            j$.time.h r6 = r5.a
            boolean r6 = r6.G()
            if (r6 == 0) goto L6b
            r6 = 366(0x16e, float:5.13E-43)
            goto L6d
        L6b:
            r6 = 365(0x16d, float:5.11E-43)
        L6d:
            int r0 = r5.c
            if (r0 != r1) goto L7b
            j$.time.chrono.z r0 = r5.b
            j$.time.h r0 = r0.b
            int r0 = r0.F()
            int r0 = r0 - r1
            int r6 = r6 - r0
        L7b:
            long r0 = (long) r6
            j$.time.temporal.t r6 = j$.time.temporal.t.e(r2, r0)
            return r6
        L81:
            j$.time.h r6 = r5.a
            int r6 = r6.H()
            long r0 = (long) r6
            j$.time.temporal.t r6 = j$.time.temporal.t.e(r2, r0)
            return r6
        L8d:
            j$.time.temporal.s r0 = new j$.time.temporal.s
            java.lang.String r1 = "Unsupported field: "
            java.lang.String r6 = j$.time.d.a(r1, r6)
            r0.<init>(r6)
            throw r0
        L99:
            j$.time.temporal.t r6 = r6.r(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.chrono.y.i(j$.time.temporal.p):j$.time.temporal.t");
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.B(this);
        }
        switch (x.a[((j$.time.temporal.a) pVar).ordinal()]) {
            case 2:
                return this.c == 1 ? (this.a.F() - this.b.b.F()) + 1 : this.a.F();
            case 3:
                return this.c;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
            case 8:
                return this.b.a;
            default:
                return this.a.f(pVar);
        }
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    /* renamed from: F */
    public final y g(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            if (f(aVar) == j) {
                return this;
            }
            int[] iArr = x.a;
            int i = iArr[aVar.ordinal()];
            if (i == 3 || i == 8 || i == 9) {
                int iA = w.c.r(aVar).a(j, aVar);
                int i2 = iArr[aVar.ordinal()];
                if (i2 == 3) {
                    return H(this.b, iA);
                }
                if (i2 == 8) {
                    return H(z.o(iA), this.c);
                }
                if (i2 == 9) {
                    return G(this.a.S(iA));
                }
            }
            return G(this.a.g(j, pVar));
        }
        return (y) super.g(j, pVar);
    }

    @Override // j$.time.chrono.d
    /* renamed from: E */
    public final b u(j$.time.temporal.n nVar) {
        return (y) super.u(nVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    /* renamed from: h */
    public final j$.time.temporal.l u(j$.time.h hVar) {
        return (y) super.u(hVar);
    }

    public final y H(z zVar, int i) {
        w.c.getClass();
        if (zVar == null) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        int i2 = zVar.b.a;
        int i3 = (i2 + i) - 1;
        if (i != 1 && (i3 < -999999999 || i3 > 999999999 || i3 < i2 || zVar != z.k(j$.time.h.I(i3, 1, 1)))) {
            throw new j$.time.c("Invalid yearOfEra value");
        }
        return G(this.a.S(i3));
    }

    @Override // j$.time.chrono.d
    public final b D(long j) {
        return G(this.a.N(j));
    }

    @Override // j$.time.chrono.d
    public final b B(long j) {
        return G(this.a.M(j));
    }

    @Override // j$.time.chrono.d
    public final b r(long j) {
        return G(this.a.L(j));
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.l
    public final b j(long j, j$.time.temporal.r rVar) {
        return (y) super.j(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    public final j$.time.temporal.l j(long j, j$.time.temporal.r rVar) {
        return (y) super.j(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    public final b a(long j, j$.time.temporal.r rVar) {
        return (y) super.a(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    public final j$.time.temporal.l a(long j, j$.time.temporal.r rVar) {
        return (y) super.a(j, rVar);
    }

    public final y G(j$.time.h hVar) {
        return hVar.equals(this.a) ? this : new y(hVar);
    }

    @Override // j$.time.chrono.b
    public final long x() {
        return this.a.x();
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            return this.a.equals(((y) obj).a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 4, this);
    }
}
