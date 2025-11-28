package j$.time;

import j$.time.temporal.ChronoUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class y implements j$.time.temporal.l, j$.time.chrono.j, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;
    public final LocalDateTime a;
    public final ZoneOffset b;
    public final ZoneId c;

    public static y r(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new y(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        j$.time.zone.f fVarQ = zoneId.q();
        List listF = fVarQ.f(localDateTime);
        if (listF.size() == 1) {
            zoneOffset = (ZoneOffset) listF.get(0);
        } else if (listF.size() != 0) {
            if (zoneOffset == null || !listF.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) listF.get(0);
                Objects.requireNonNull(zoneOffset, "offset");
            }
        } else {
            Object objE = fVarQ.e(localDateTime);
            j$.time.zone.b bVar = objE instanceof j$.time.zone.b ? (j$.time.zone.b) objE : null;
            localDateTime = localDateTime.G(Duration.q(bVar.d.getTotalSeconds() - bVar.c.getTotalSeconds(), 0).getSeconds());
            zoneOffset = bVar.d;
        }
        return new y(localDateTime, zoneId, zoneOffset);
    }

    public static y q(long j, int i, ZoneId zoneId) {
        ZoneOffset zoneOffsetD = zoneId.q().d(Instant.ofEpochSecond(j, i));
        return new y(LocalDateTime.E(j, i, zoneOffsetD), zoneId, zoneOffsetD);
    }

    public y(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.a = localDateTime;
        this.b = zoneOffset;
        this.c = zoneId;
    }

    @Override // j$.time.temporal.m
    public final boolean e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return true;
        }
        return pVar != null && pVar.q(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t i(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) pVar).b;
            }
            return this.a.i(pVar);
        }
        return pVar.r(this);
    }

    @Override // j$.time.temporal.m
    public final int d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = x.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                throw new j$.time.temporal.s("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i == 2) {
                return this.b.getTotalSeconds();
            }
            return this.a.d(pVar);
        }
        return super.d(pVar);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = x.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                return toEpochSecond();
            }
            if (i == 2) {
                return this.b.getTotalSeconds();
            }
            return this.a.f(pVar);
        }
        return pVar.B(this);
    }

    @Override // j$.time.chrono.j
    public final ZoneOffset getOffset() {
        return this.b;
    }

    @Override // j$.time.chrono.j
    public final ZoneId getZone() {
        return this.c;
    }

    @Override // j$.time.chrono.j
    public final j$.time.chrono.j t(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.c.equals(zoneId) ? this : r(this.a, zoneId, this.b);
    }

    @Override // j$.time.chrono.j
    public final j$.time.chrono.e toLocalDateTime() {
        return this.a;
    }

    @Override // j$.time.chrono.j
    public final j$.time.chrono.b toLocalDate() {
        return this.a.a;
    }

    @Override // j$.time.chrono.j
    public final k toLocalTime() {
        return this.a.b;
    }

    @Override // j$.time.chrono.j
    /* renamed from: D, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final y u(h hVar) {
        return r(LocalDateTime.D(hVar, this.a.b), this.c, this.b);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l g(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            int i = x.a[aVar.ordinal()];
            if (i == 1) {
                return q(j, this.a.b.d, this.c);
            }
            if (i != 2) {
                return r(this.a.g(j, pVar), this.c, this.b);
            }
            ZoneOffset zoneOffsetH = ZoneOffset.H(aVar.b.a(j, aVar));
            return (zoneOffsetH.equals(this.b) || !this.c.q().f(this.a).contains(zoneOffsetH)) ? this : new y(this.a, this.c, zoneOffsetH);
        }
        return (y) pVar.D(this, j);
    }

    @Override // j$.time.temporal.l
    /* renamed from: B */
    public final y j(long j, j$.time.temporal.r rVar) {
        if (rVar instanceof ChronoUnit) {
            ChronoUnit chronoUnit = (ChronoUnit) rVar;
            if (chronoUnit.compareTo(ChronoUnit.DAYS) >= 0 && chronoUnit != ChronoUnit.FOREVER) {
                return r(this.a.j(j, rVar), this.c, this.b);
            }
            LocalDateTime localDateTimeJ = this.a.j(j, rVar);
            ZoneOffset zoneOffset = this.b;
            ZoneId zoneId = this.c;
            Objects.requireNonNull(localDateTimeJ, "localDateTime");
            Objects.requireNonNull(zoneOffset, "offset");
            Objects.requireNonNull(zoneId, "zone");
            if (zoneId.q().f(localDateTimeJ).contains(zoneOffset)) {
                return new y(localDateTimeJ, zoneId, zoneOffset);
            }
            return q(localDateTimeJ.p(zoneOffset), localDateTimeJ.b.d, zoneId);
        }
        return (y) rVar.q(this, j);
    }

    @Override // j$.time.temporal.l
    public final j$.time.chrono.j a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? j(Long.MAX_VALUE, rVar).j(1L, rVar) : j(-j, rVar);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? j(Long.MAX_VALUE, rVar).j(1L, rVar) : j(-j, rVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.q.f) {
            return this.a.a;
        }
        return super.b(aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (this.a.equals(yVar.a) && this.b.equals(yVar.b) && this.c.equals(yVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() ^ this.b.b) ^ Integer.rotateLeft(this.c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.a.toString() + this.b.c;
        ZoneOffset zoneOffset = this.b;
        ZoneId zoneId = this.c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    private Object writeReplace() {
        return new r((byte) 6, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
