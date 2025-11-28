package j$.time.chrono;

import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;
import java.util.Objects;

/* loaded from: classes2.dex */
public interface e extends j$.time.temporal.l, j$.time.temporal.n, Comparable {
    j n(ZoneOffset zoneOffset);

    b toLocalDate();

    j$.time.k toLocalTime();

    default m getChronology() {
        return toLocalDate().getChronology();
    }

    @Override // j$.time.temporal.l
    default e a(long j, j$.time.temporal.r rVar) {
        return g.q(getChronology(), super.a(j, rVar));
    }

    @Override // j$.time.temporal.m
    default Object b(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.q.a || aVar == j$.time.temporal.q.e || aVar == j$.time.temporal.q.d) {
            return null;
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

    @Override // j$.time.temporal.n
    default j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.g(toLocalDate().x(), j$.time.temporal.a.EPOCH_DAY).g(toLocalTime().L(), j$.time.temporal.a.NANO_OF_DAY);
    }

    default long p(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((toLocalDate().x() * com.thinkup.expressad.om.o.m.om0m) + toLocalTime().M()) - zoneOffset.getTotalSeconds();
    }

    @Override // java.lang.Comparable
    /* renamed from: A */
    default int compareTo(e eVar) {
        int iCompareTo = toLocalDate().compareTo(eVar.toLocalDate());
        return (iCompareTo == 0 && (iCompareTo = toLocalTime().compareTo(eVar.toLocalTime())) == 0) ? ((a) getChronology()).k().compareTo(eVar.getChronology().k()) : iCompareTo;
    }
}
