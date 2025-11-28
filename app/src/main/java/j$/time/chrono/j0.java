package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class j0 extends d {
    private static final long serialVersionUID = -8722293800195731463L;
    public final transient j$.time.h a;

    @Override // j$.time.chrono.b
    public final e y(j$.time.k kVar) {
        return new g(this, kVar);
    }

    public j0(j$.time.h hVar) {
        Objects.requireNonNull(hVar, "isoDate");
        this.a = hVar;
    }

    @Override // j$.time.chrono.b
    public final m getChronology() {
        return h0.c;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        h0.c.getClass();
        return this.a.hashCode() ^ 146118545;
    }

    @Override // j$.time.chrono.b
    public final n z() {
        return F() >= 1 ? k0.BE : k0.BEFORE_BE;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t i(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.r(this);
        }
        if (!e(pVar)) {
            throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        int i = i0.a[aVar.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return this.a.i(pVar);
        }
        if (i != 4) {
            return h0.c.r(aVar);
        }
        j$.time.temporal.t tVar = j$.time.temporal.a.YEAR.b;
        return j$.time.temporal.t.e(1L, F() <= 0 ? (-(tVar.a + 543)) + 1 : 543 + tVar.d);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = i0.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 4) {
                int iF = F();
                if (iF < 1) {
                    iF = 1 - iF;
                }
                return iF;
            }
            if (i == 5) {
                return ((F() * 12) + this.a.b) - 1;
            }
            if (i == 6) {
                return F();
            }
            if (i != 7) {
                return this.a.f(pVar);
            }
            return F() < 1 ? 0 : 1;
        }
        return pVar.B(this);
    }

    public final int F() {
        return this.a.a + 543;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0049  */
    @Override // j$.time.chrono.d, j$.time.temporal.l
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final j$.time.chrono.j0 g(long r8, j$.time.temporal.p r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof j$.time.temporal.a
            if (r0 == 0) goto L9f
            r0 = r10
            j$.time.temporal.a r0 = (j$.time.temporal.a) r0
            long r1 = r7.f(r0)
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 != 0) goto L10
            return r7
        L10:
            int[] r1 = j$.time.chrono.i0.a
            int r2 = r0.ordinal()
            r2 = r1[r2]
            r3 = 7
            r4 = 6
            r5 = 4
            if (r2 == r5) goto L49
            r6 = 5
            if (r2 == r6) goto L25
            if (r2 == r4) goto L49
            if (r2 == r3) goto L49
            goto L5f
        L25:
            j$.time.chrono.h0 r10 = j$.time.chrono.h0.c
            j$.time.temporal.t r10 = r10.r(r0)
            r10.b(r8, r0)
            int r10 = r7.F()
            long r0 = (long) r10
            r2 = 12
            long r0 = r0 * r2
            j$.time.h r10 = r7.a
            short r2 = r10.b
            long r2 = (long) r2
            long r0 = r0 + r2
            r2 = 1
            long r0 = r0 - r2
            long r8 = r8 - r0
            j$.time.h r8 = r10.M(r8)
            j$.time.chrono.j0 r8 = r7.H(r8)
            return r8
        L49:
            j$.time.chrono.h0 r2 = j$.time.chrono.h0.c
            j$.time.temporal.t r2 = r2.r(r0)
            int r2 = r2.a(r8, r0)
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r5) goto L88
            if (r0 == r4) goto L7b
            if (r0 == r3) goto L6a
        L5f:
            j$.time.h r0 = r7.a
            j$.time.h r8 = r0.g(r8, r10)
            j$.time.chrono.j0 r8 = r7.H(r8)
            return r8
        L6a:
            j$.time.h r8 = r7.a
            int r9 = r7.F()
            int r9 = (-542) - r9
            j$.time.h r8 = r8.S(r9)
            j$.time.chrono.j0 r8 = r7.H(r8)
            return r8
        L7b:
            j$.time.h r8 = r7.a
            int r2 = r2 + (-543)
            j$.time.h r8 = r8.S(r2)
            j$.time.chrono.j0 r8 = r7.H(r8)
            return r8
        L88:
            j$.time.h r8 = r7.a
            int r9 = r7.F()
            r10 = 1
            if (r9 < r10) goto L92
            goto L94
        L92:
            int r2 = 1 - r2
        L94:
            int r2 = r2 + (-543)
            j$.time.h r8 = r8.S(r2)
            j$.time.chrono.j0 r8 = r7.H(r8)
            return r8
        L9f:
            j$.time.chrono.b r8 = super.g(r8, r10)
            j$.time.chrono.j0 r8 = (j$.time.chrono.j0) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.chrono.j0.g(long, j$.time.temporal.p):j$.time.chrono.j0");
    }

    @Override // j$.time.chrono.d
    /* renamed from: E */
    public final b u(j$.time.temporal.n nVar) {
        return (j0) super.u(nVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    /* renamed from: h */
    public final j$.time.temporal.l u(j$.time.h hVar) {
        return (j0) super.u(hVar);
    }

    @Override // j$.time.chrono.d
    public final b D(long j) {
        return H(this.a.N(j));
    }

    @Override // j$.time.chrono.d
    public final b B(long j) {
        return H(this.a.M(j));
    }

    @Override // j$.time.chrono.d
    public final b r(long j) {
        return H(this.a.L(j));
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.l
    public final b j(long j, j$.time.temporal.r rVar) {
        return (j0) super.j(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    public final j$.time.temporal.l j(long j, j$.time.temporal.r rVar) {
        return (j0) super.j(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    public final b a(long j, j$.time.temporal.r rVar) {
        return (j0) super.a(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    public final j$.time.temporal.l a(long j, j$.time.temporal.r rVar) {
        return (j0) super.a(j, rVar);
    }

    public final j0 H(j$.time.h hVar) {
        return hVar.equals(this.a) ? this : new j0(hVar);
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
        if (obj instanceof j0) {
            return this.a.equals(((j0) obj).a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 8, this);
    }
}
