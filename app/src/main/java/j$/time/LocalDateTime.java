package j$.time;

import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class LocalDateTime implements j$.time.temporal.l, j$.time.temporal.n, j$.time.chrono.e, Serializable {
    public static final LocalDateTime c = D(h.d, k.e);
    public static final LocalDateTime d = D(h.e, k.f);
    private static final long serialVersionUID = 6207766400415563566L;
    public final h a;
    public final k b;

    @Override // j$.time.chrono.e
    public final j$.time.chrono.j n(ZoneOffset zoneOffset) {
        return y.r(this, zoneOffset, null);
    }

    public static LocalDateTime D(h hVar, k kVar) {
        Objects.requireNonNull(hVar, "date");
        Objects.requireNonNull(kVar, "time");
        return new LocalDateTime(hVar, kVar);
    }

    public static LocalDateTime E(long j, int i, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j2 = i;
        j$.time.temporal.a.NANO_OF_SECOND.E(j2);
        return new LocalDateTime(h.J(Math.floorDiv(j + zoneOffset.getTotalSeconds(), 86400)), k.E((((int) Math.floorMod(r5, r7)) * 1000000000) + j2));
    }

    public static LocalDateTime r(j$.time.temporal.m mVar) {
        if (mVar instanceof LocalDateTime) {
            return (LocalDateTime) mVar;
        }
        if (!(mVar instanceof y)) {
            if (mVar instanceof OffsetDateTime) {
                return ((OffsetDateTime) mVar).toLocalDateTime();
            }
            try {
                return new LocalDateTime(h.B(mVar), k.B(mVar));
            } catch (c e) {
                throw new c("Unable to obtain LocalDateTime from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName(), e);
            }
        }
        return ((y) mVar).a;
    }

    public LocalDateTime(h hVar, k kVar) {
        this.a = hVar;
        this.b = kVar;
    }

    public final LocalDateTime J(h hVar, k kVar) {
        return (this.a == hVar && this.b == kVar) ? this : new LocalDateTime(hVar, kVar);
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
            return ((j$.time.temporal.a) pVar).F() ? this.b.i(pVar) : this.a.i(pVar);
        }
        return pVar.r(this);
    }

    @Override // j$.time.temporal.m
    public final int d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).F() ? this.b.d(pVar) : this.a.d(pVar);
        }
        return super.d(pVar);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).F() ? this.b.f(pVar) : this.a.f(pVar);
        }
        return pVar.B(this);
    }

    @Override // j$.time.chrono.e
    public final j$.time.chrono.b toLocalDate() {
        return this.a;
    }

    @Override // j$.time.chrono.e
    public final k toLocalTime() {
        return this.b;
    }

    @Override // j$.time.temporal.l
    /* renamed from: h */
    public final j$.time.temporal.l u(h hVar) {
        return J(hVar, this.b);
    }

    @Override // j$.time.temporal.l
    /* renamed from: I */
    public final LocalDateTime g(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) pVar).F()) {
                return J(this.a, this.b.g(j, pVar));
            }
            return J(this.a.g(j, pVar), this.b);
        }
        return (LocalDateTime) pVar.D(this, j);
    }

    @Override // j$.time.temporal.l
    /* renamed from: F */
    public final LocalDateTime j(long j, j$.time.temporal.r rVar) {
        if (!(rVar instanceof ChronoUnit)) {
            return (LocalDateTime) rVar.q(this, j);
        }
        switch (i.a[((ChronoUnit) rVar).ordinal()]) {
            case 1:
                return H(this.a, 0L, 0L, 0L, j);
            case 2:
                LocalDateTime localDateTimeJ = J(this.a.L(j / 86400000000L), this.b);
                return localDateTimeJ.H(localDateTimeJ.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                LocalDateTime localDateTimeJ2 = J(this.a.L(j / 86400000), this.b);
                return localDateTimeJ2.H(localDateTimeJ2.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return G(j);
            case 5:
                return H(this.a, 0L, j, 0L, 0L);
            case 6:
                return H(this.a, j, 0L, 0L, 0L);
            case 7:
                LocalDateTime localDateTimeJ3 = J(this.a.L(j / 256), this.b);
                return localDateTimeJ3.H(localDateTimeJ3.a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return J(this.a.j(j, rVar), this.b);
        }
    }

    public final LocalDateTime G(long j) {
        return H(this.a, 0L, 0L, j, 0L);
    }

    @Override // j$.time.temporal.l
    public final j$.time.chrono.e a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? j(Long.MAX_VALUE, rVar).j(1L, rVar) : j(-j, rVar);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? j(Long.MAX_VALUE, rVar).j(1L, rVar) : j(-j, rVar);
    }

    public final LocalDateTime H(h hVar, long j, long j2, long j3, long j4) {
        if ((j | j2 | j3 | j4) == 0) {
            return J(hVar, this.b);
        }
        long j5 = (j / 24) + (j2 / 1440) + (j3 / com.thinkup.expressad.om.o.m.om0m) + (j4 / 86400000000000L);
        long j6 = 1;
        long j7 = ((j % 24) * 3600000000000L) + ((j2 % 1440) * 60000000000L) + ((j3 % com.thinkup.expressad.om.o.m.om0m) * 1000000000) + (j4 % 86400000000000L);
        long jL = this.b.L();
        long j8 = (j7 * j6) + jL;
        long jFloorDiv = Math.floorDiv(j8, 86400000000000L) + (j5 * j6);
        long jFloorMod = Math.floorMod(j8, 86400000000000L);
        return J(hVar.L(jFloorDiv), jFloorMod == jL ? this.b : k.E(jFloorMod));
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.q.f) {
            return this.a;
        }
        return super.b(aVar);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.a(this);
    }

    @Override // j$.time.chrono.e, java.lang.Comparable
    /* renamed from: A */
    public final int compareTo(j$.time.chrono.e eVar) {
        if (eVar instanceof LocalDateTime) {
            return q((LocalDateTime) eVar);
        }
        return super.compareTo(eVar);
    }

    public final int q(LocalDateTime localDateTime) {
        int iQ = this.a.q(localDateTime.a);
        return iQ == 0 ? this.b.compareTo(localDateTime.b) : iQ;
    }

    public final boolean B(j$.time.chrono.e eVar) {
        if (eVar instanceof LocalDateTime) {
            return q((LocalDateTime) eVar) < 0;
        }
        long jX = this.a.x();
        long jX2 = eVar.toLocalDate().x();
        if (jX >= jX2) {
            return jX == jX2 && this.b.L() < eVar.toLocalTime().L();
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.a.equals(localDateTime.a) && this.b.equals(localDateTime.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    public final String toString() {
        return this.a.toString() + "T" + this.b.toString();
    }

    private Object writeReplace() {
        return new r((byte) 5, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
