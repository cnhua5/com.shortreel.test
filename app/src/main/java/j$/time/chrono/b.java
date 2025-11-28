package j$.time.chrono;

import j$.time.temporal.ChronoUnit;

/* loaded from: classes2.dex */
public interface b extends j$.time.temporal.l, j$.time.temporal.n, Comparable {
    @Override // j$.time.temporal.l
    b g(long j, j$.time.temporal.p pVar);

    m getChronology();

    int hashCode();

    @Override // j$.time.temporal.l
    b j(long j, j$.time.temporal.r rVar);

    String toString();

    default e y(j$.time.k kVar) {
        return new g(this, kVar);
    }

    default n z() {
        return getChronology().s(d(j$.time.temporal.a.ERA));
    }

    @Override // j$.time.temporal.m
    default boolean e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).isDateBased();
        }
        return pVar != null && pVar.q(this);
    }

    @Override // j$.time.temporal.l
    default b a(long j, j$.time.temporal.r rVar) {
        return d.q(getChronology(), super.a(j, rVar));
    }

    @Override // j$.time.temporal.m
    default Object b(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.q.a || aVar == j$.time.temporal.q.e || aVar == j$.time.temporal.q.d || aVar == j$.time.temporal.q.g) {
            return null;
        }
        if (aVar == j$.time.temporal.q.b) {
            return getChronology();
        }
        if (aVar == j$.time.temporal.q.c) {
            return ChronoUnit.DAYS;
        }
        return aVar.a(this);
    }

    @Override // j$.time.temporal.n
    default j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.g(x(), j$.time.temporal.a.EPOCH_DAY);
    }

    default long x() {
        return f(j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // java.lang.Comparable
    /* renamed from: C */
    default int compareTo(b bVar) {
        int iCompare = Long.compare(x(), bVar.x());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((a) getChronology()).k().compareTo(bVar.getChronology().k());
    }
}
