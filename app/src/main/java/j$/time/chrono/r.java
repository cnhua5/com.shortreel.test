package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class r extends d {
    private static final long serialVersionUID = -5207853542612002020L;
    public final transient p a;
    public final transient int b;
    public final transient int c;
    public final transient int d;

    @Override // j$.time.chrono.b
    public final e y(j$.time.k kVar) {
        return new g(this, kVar);
    }

    public r(p pVar, int i, int i2, int i3) {
        pVar.D(i, i2, i3);
        this.a = pVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public r(p pVar, long j) {
        int i = (int) j;
        pVar.r();
        if (i < pVar.e || i >= pVar.f) {
            throw new j$.time.c("Hijrah date out of range");
        }
        int iBinarySearch = Arrays.binarySearch(pVar.d, i);
        iBinarySearch = iBinarySearch < 0 ? (-iBinarySearch) - 2 : iBinarySearch;
        int i2 = pVar.g;
        int[] iArr = {(iBinarySearch + i2) / 12, ((i2 + iBinarySearch) % 12) + 1, (i - pVar.d[iBinarySearch]) + 1};
        this.a = pVar;
        this.b = iArr[0];
        this.c = iArr[1];
        this.d = iArr[2];
    }

    @Override // j$.time.chrono.b
    public final m getChronology() {
        return this.a;
    }

    @Override // j$.time.chrono.b
    public final n z() {
        return s.AH;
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
        int i = q.a[aVar.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? this.a.G(aVar) : j$.time.temporal.t.e(1L, 5L) : j$.time.temporal.t.e(1L, this.a.H(this.b, 12)) : j$.time.temporal.t.e(1L, this.a.E(this.b, this.c));
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.B(this);
        }
        switch (q.a[((j$.time.temporal.a) pVar).ordinal()]) {
            case 1:
                return this.d;
            case 2:
                return F();
            case 3:
                return ((this.d - 1) / 7) + 1;
            case 4:
                return ((int) Math.floorMod(x() + 3, 7)) + 1;
            case 5:
                return ((this.d - 1) % 7) + 1;
            case 6:
                return ((F() - 1) % 7) + 1;
            case 7:
                return x();
            case 8:
                return ((F() - 1) / 7) + 1;
            case 9:
                return this.c;
            case 10:
                return ((this.b * 12) + this.c) - 1;
            case 11:
                return this.b;
            case 12:
                return this.b;
            case 13:
                return this.b <= 1 ? 0 : 1;
            default:
                throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
        }
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    /* renamed from: J */
    public final r g(long j, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (r) super.g(j, pVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        this.a.G(aVar).b(j, aVar);
        int i = (int) j;
        switch (q.a[aVar.ordinal()]) {
            case 1:
                return I(this.b, this.c, i);
            case 2:
                return r(Math.min(i, this.a.H(this.b, 12)) - F());
            case 3:
                return r((j - f(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return r(j - (((int) Math.floorMod(x() + 3, 7)) + 1));
            case 5:
                return r(j - f(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return r(j - f(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new r(this.a, j);
            case 8:
                return r((j - f(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return I(this.b, i, this.d);
            case 10:
                return B(j - (((this.b * 12) + this.c) - 1));
            case 11:
                if (this.b < 1) {
                    i = 1 - i;
                }
                return I(i, this.c, this.d);
            case 12:
                return I(i, this.c, this.d);
            case 13:
                return I(1 - this.b, this.c, this.d);
            default:
                throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
        }
    }

    public final r I(int i, int i2, int i3) {
        int iE = this.a.E(i, i2);
        if (i3 > iE) {
            i3 = iE;
        }
        return new r(this.a, i, i2, i3);
    }

    @Override // j$.time.chrono.d
    /* renamed from: E */
    public final b u(j$.time.temporal.n nVar) {
        return (r) super.u(nVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    /* renamed from: h */
    public final j$.time.temporal.l u(j$.time.h hVar) {
        return (r) super.u(hVar);
    }

    @Override // j$.time.chrono.b
    public final long x() {
        return this.a.D(this.b, this.c, this.d);
    }

    public final int F() {
        return this.a.H(this.b, this.c - 1) + this.d;
    }

    @Override // j$.time.chrono.d
    public final b D(long j) {
        return j == 0 ? this : I(Math.addExact(this.b, (int) j), this.c, this.d);
    }

    @Override // j$.time.chrono.d
    /* renamed from: H */
    public final r B(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (this.b * 12) + (this.c - 1) + j;
        p pVar = this.a;
        long jFloorDiv = Math.floorDiv(j2, 12L);
        int i = pVar.g;
        if (jFloorDiv >= i / 12 && jFloorDiv <= (((pVar.d.length - 1) + i) / 12) - 1) {
            return I((int) jFloorDiv, ((int) Math.floorMod(j2, 12L)) + 1, this.d);
        }
        throw new j$.time.c("Invalid Hijrah year: " + jFloorDiv);
    }

    @Override // j$.time.chrono.d
    /* renamed from: G */
    public final r r(long j) {
        return new r(this.a, x() + j);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.l
    public final b j(long j, j$.time.temporal.r rVar) {
        return (r) super.j(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    public final j$.time.temporal.l j(long j, j$.time.temporal.r rVar) {
        return (r) super.j(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    public final b a(long j, j$.time.temporal.r rVar) {
        return (r) super.a(j, rVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.l
    public final j$.time.temporal.l a(long j, j$.time.temporal.r rVar) {
        return (r) super.a(j, rVar);
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.b == rVar.b && this.c == rVar.c && this.d == rVar.d && this.a.equals(rVar.a)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        this.a.getClass();
        return (((i << 11) + (i2 << 6)) + i3) ^ ((i & (-2048)) ^ 2100100019);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 6, this);
    }
}
