package j$.time.chrono;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;

/* loaded from: classes2.dex */
public interface j extends j$.time.temporal.l, Comparable {
    ZoneOffset getOffset();

    ZoneId getZone();

    j t(ZoneId zoneId);

    e toLocalDateTime();

    @Override // j$.time.temporal.m
    default j$.time.temporal.t i(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar != j$.time.temporal.a.INSTANT_SECONDS && pVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return toLocalDateTime().i(pVar);
            }
            return ((j$.time.temporal.a) pVar).b;
        }
        return pVar.r(this);
    }

    @Override // j$.time.temporal.m
    default int d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = i.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                throw new j$.time.temporal.s("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i == 2) {
                return getOffset().getTotalSeconds();
            }
            return toLocalDateTime().d(pVar);
        }
        return super.d(pVar);
    }

    @Override // j$.time.temporal.m
    default long f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = i.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                return toEpochSecond();
            }
            if (i == 2) {
                return getOffset().getTotalSeconds();
            }
            return toLocalDateTime().f(pVar);
        }
        return pVar.B(this);
    }

    default b toLocalDate() {
        return toLocalDateTime().toLocalDate();
    }

    default j$.time.k toLocalTime() {
        return toLocalDateTime().toLocalTime();
    }

    default m getChronology() {
        return toLocalDate().getChronology();
    }

    @Override // j$.time.temporal.l
    default j u(j$.time.temporal.n nVar) {
        return l.q(getChronology(), nVar.c(this));
    }

    @Override // j$.time.temporal.l
    default j a(long j, j$.time.temporal.r rVar) {
        return l.q(getChronology(), super.a(j, rVar));
    }

    @Override // j$.time.temporal.m
    default Object b(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.q.e || aVar == j$.time.temporal.q.a) {
            return getZone();
        }
        if (aVar == j$.time.temporal.q.d) {
            return getOffset();
        }
        if (aVar == j$.time.temporal.q.g) {
            return toLocalTime();
        }
        if (aVar == j$.time.temporal.q.b) {
            return getChronology();
        }
        if (aVar == j$.time.temporal.q.c) {
            return ChronoUnit.NANOS;
        }
        return aVar.a(this);
    }

    default long toEpochSecond() {
        return ((toLocalDate().x() * com.thinkup.expressad.om.o.m.om0m) + toLocalTime().M()) - getOffset().getTotalSeconds();
    }

    @Override // java.lang.Comparable
    /* renamed from: m */
    default int compareTo(j jVar) {
        int iCompare = Long.compare(toEpochSecond(), jVar.toEpochSecond());
        return (iCompare == 0 && (iCompare = toLocalTime().d - jVar.toLocalTime().d) == 0 && (iCompare = toLocalDateTime().compareTo(jVar.toLocalDateTime())) == 0 && (iCompare = getZone().k().compareTo(jVar.getZone().k())) == 0) ? ((a) getChronology()).k().compareTo(jVar.getChronology().k()) : iCompare;
    }
}
