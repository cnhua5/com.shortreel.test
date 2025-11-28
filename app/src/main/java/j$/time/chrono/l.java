package j$.time.chrono;

import j$.time.Duration;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class l implements j, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;
    public final transient g a;
    public final transient ZoneOffset b;
    public final transient ZoneId c;

    public static l r(ZoneId zoneId, ZoneOffset zoneOffset, g gVar) {
        Objects.requireNonNull(gVar, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new l(zoneId, (ZoneOffset) zoneId, gVar);
        }
        j$.time.zone.f fVarQ = zoneId.q();
        LocalDateTime localDateTimeR = LocalDateTime.r(gVar);
        List listF = fVarQ.f(localDateTimeR);
        if (listF.size() == 1) {
            zoneOffset = (ZoneOffset) listF.get(0);
        } else if (listF.size() != 0) {
            if (zoneOffset == null || !listF.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) listF.get(0);
            }
            gVar = gVar;
        } else {
            Object objE = fVarQ.e(localDateTimeR);
            j$.time.zone.b bVar = objE instanceof j$.time.zone.b ? (j$.time.zone.b) objE : null;
            gVar = gVar.B(gVar.a, 0L, 0L, Duration.q(bVar.d.getTotalSeconds() - bVar.c.getTotalSeconds(), 0).getSeconds(), 0L);
            zoneOffset = bVar.d;
        }
        Objects.requireNonNull(zoneOffset, "offset");
        return new l(zoneId, zoneOffset, gVar);
    }

    public static l q(m mVar, j$.time.temporal.l lVar) {
        l lVar2 = (l) lVar;
        if (mVar.equals(lVar2.getChronology())) {
            return lVar2;
        }
        throw new ClassCastException("Chronology mismatch, required: " + mVar.k() + ", actual: " + lVar2.getChronology().k());
    }

    public l(ZoneId zoneId, ZoneOffset zoneOffset, g gVar) {
        Objects.requireNonNull(gVar, "dateTime");
        this.a = gVar;
        Objects.requireNonNull(zoneOffset, "offset");
        this.b = zoneOffset;
        Objects.requireNonNull(zoneId, "zone");
        this.c = zoneId;
    }

    @Override // j$.time.chrono.j
    public final ZoneOffset getOffset() {
        return this.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() ^ this.b.b) ^ Integer.rotateLeft(this.c.hashCode(), 3);
    }

    @Override // j$.time.chrono.j
    public final e toLocalDateTime() {
        return this.a;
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

    @Override // j$.time.chrono.j
    public final ZoneId getZone() {
        return this.c;
    }

    @Override // j$.time.chrono.j
    public final j t(ZoneId zoneId) {
        return r(zoneId, this.b, this.a);
    }

    @Override // j$.time.temporal.m
    public final boolean e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return true;
        }
        return pVar != null && pVar.q(this);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l g(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            int i = k.a[aVar.ordinal()];
            if (i == 1) {
                return j(j - toEpochSecond(), ChronoUnit.SECONDS);
            }
            if (i == 2) {
                ZoneOffset zoneOffsetH = ZoneOffset.H(aVar.b.a(j, aVar));
                Instant instantOfEpochSecond = Instant.ofEpochSecond(this.a.p(zoneOffsetH), r5.b.d);
                ZoneId zoneId = this.c;
                m chronology = getChronology();
                ZoneOffset zoneOffsetD = zoneId.q().d(instantOfEpochSecond);
                Objects.requireNonNull(zoneOffsetD, "offset");
                return new l(zoneId, zoneOffsetD, (g) chronology.w(LocalDateTime.E(instantOfEpochSecond.getEpochSecond(), instantOfEpochSecond.getNano(), zoneOffsetD)));
            }
            return r(this.c, this.b, this.a.g(j, pVar));
        }
        return q(getChronology(), pVar.D(this, j));
    }

    @Override // j$.time.temporal.l
    /* renamed from: B */
    public final l j(long j, j$.time.temporal.r rVar) {
        if (rVar instanceof ChronoUnit) {
            return (l) u(this.a.j(j, rVar));
        }
        return q(getChronology(), rVar.q(this, j));
    }

    private Object writeReplace() {
        return new f0((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && compareTo((j) obj) == 0;
    }
}
