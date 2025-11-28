package j$.time.chrono;

import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class g implements e, j$.time.temporal.l, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;
    public final transient b a;
    public final transient j$.time.k b;

    public static g q(m mVar, j$.time.temporal.l lVar) {
        g gVar = (g) lVar;
        if (mVar.equals(gVar.getChronology())) {
            return gVar;
        }
        throw new ClassCastException("Chronology mismatch, required: " + mVar.k() + ", actual: " + gVar.getChronology().k());
    }

    public g(b bVar, j$.time.k kVar) {
        Objects.requireNonNull(kVar, "time");
        this.a = bVar;
        this.b = kVar;
    }

    public final g E(j$.time.temporal.l lVar, j$.time.k kVar) {
        b bVar = this.a;
        return (bVar == lVar && this.b == kVar) ? this : new g(d.q(bVar.getChronology(), lVar), kVar);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    @Override // j$.time.chrono.e
    public final b toLocalDate() {
        return this.a;
    }

    public final String toString() {
        return this.a.toString() + "T" + this.b.toString();
    }

    @Override // j$.time.chrono.e
    public final j$.time.k toLocalTime() {
        return this.b;
    }

    @Override // j$.time.temporal.m
    public final boolean e(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar != null && pVar.q(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        return aVar.isDateBased() || aVar.F();
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t i(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return (((j$.time.temporal.a) pVar).F() ? this.b : this.a).i(pVar);
        }
        return pVar.r(this);
    }

    @Override // j$.time.temporal.m
    public final int d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).F() ? this.b.d(pVar) : this.a.d(pVar);
        }
        return i(pVar).a(f(pVar), pVar);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).F() ? this.b.f(pVar) : this.a.f(pVar);
        }
        return pVar.B(this);
    }

    @Override // j$.time.temporal.l
    /* renamed from: h */
    public final j$.time.temporal.l u(j$.time.h hVar) {
        return E(hVar, this.b);
    }

    @Override // j$.time.temporal.l
    /* renamed from: D */
    public final g g(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) pVar).F()) {
                return E(this.a, this.b.g(j, pVar));
            }
            return E(this.a.g(j, pVar), this.b);
        }
        return q(this.a.getChronology(), pVar.D(this, j));
    }

    @Override // j$.time.temporal.l
    /* renamed from: r */
    public final g j(long j, j$.time.temporal.r rVar) {
        if (!(rVar instanceof ChronoUnit)) {
            return q(this.a.getChronology(), rVar.q(this, j));
        }
        switch (f.a[((ChronoUnit) rVar).ordinal()]) {
            case 1:
                return B(this.a, 0L, 0L, 0L, j);
            case 2:
                g gVarE = E(this.a.j(j / 86400000000L, (j$.time.temporal.r) ChronoUnit.DAYS), this.b);
                return gVarE.B(gVarE.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                g gVarE2 = E(this.a.j(j / 86400000, (j$.time.temporal.r) ChronoUnit.DAYS), this.b);
                return gVarE2.B(gVarE2.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return B(this.a, 0L, 0L, j, 0L);
            case 5:
                return B(this.a, 0L, j, 0L, 0L);
            case 6:
                return B(this.a, j, 0L, 0L, 0L);
            case 7:
                g gVarE3 = E(this.a.j(j / 256, (j$.time.temporal.r) ChronoUnit.DAYS), this.b);
                return gVarE3.B(gVarE3.a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return E(this.a.j(j, rVar), this.b);
        }
    }

    public final g B(b bVar, long j, long j2, long j3, long j4) {
        if ((j | j2 | j3 | j4) == 0) {
            return E(bVar, this.b);
        }
        long j5 = j / 24;
        long j6 = j5 + (j2 / 1440) + (j3 / com.thinkup.expressad.om.o.m.om0m) + (j4 / 86400000000000L);
        long j7 = ((j % 24) * 3600000000000L) + ((j2 % 1440) * 60000000000L) + ((j3 % com.thinkup.expressad.om.o.m.om0m) * 1000000000) + (j4 % 86400000000000L);
        long jL = this.b.L();
        long j8 = j7 + jL;
        long jFloorDiv = Math.floorDiv(j8, 86400000000000L) + j6;
        long jFloorMod = Math.floorMod(j8, 86400000000000L);
        return E(bVar.j(jFloorDiv, (j$.time.temporal.r) ChronoUnit.DAYS), jFloorMod == jL ? this.b : j$.time.k.E(jFloorMod));
    }

    @Override // j$.time.chrono.e
    public final j n(ZoneOffset zoneOffset) {
        return l.r(zoneOffset, null, this);
    }

    private Object writeReplace() {
        return new f0((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && compareTo((e) obj) == 0;
    }
}
