package j$.time;

import j$.time.temporal.ChronoUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class OffsetTime implements j$.time.temporal.l, j$.time.temporal.n, Comparable<OffsetTime>, Serializable {
    public static final /* synthetic */ int c = 0;
    private static final long serialVersionUID = 7264499704384272492L;
    public final k a;
    public final ZoneOffset b;

    @Override // java.lang.Comparable
    public final int compareTo(OffsetTime offsetTime) {
        OffsetTime offsetTime2 = offsetTime;
        if (this.b.equals(offsetTime2.b)) {
            return this.a.compareTo(offsetTime2.a);
        }
        int iCompare = Long.compare(this.a.L() - (this.b.getTotalSeconds() * 1000000000), offsetTime2.a.L() - (offsetTime2.b.getTotalSeconds() * 1000000000));
        return iCompare == 0 ? this.a.compareTo(offsetTime2.a) : iCompare;
    }

    static {
        k kVar = k.e;
        ZoneOffset zoneOffset = ZoneOffset.g;
        kVar.getClass();
        new OffsetTime(kVar, zoneOffset);
        k kVar2 = k.f;
        ZoneOffset zoneOffset2 = ZoneOffset.f;
        kVar2.getClass();
        new OffsetTime(kVar2, zoneOffset2);
    }

    public static OffsetTime now(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        a aVar = zoneId == ZoneOffset.UTC ? a.b : new a(zoneId);
        Objects.requireNonNull(aVar, "clock");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Instant instant = Instant.c;
        long j = 1000;
        Instant instantQ = Instant.q(Math.floorDiv(jCurrentTimeMillis, j), ((int) Math.floorMod(jCurrentTimeMillis, j)) * 1000000);
        ZoneOffset zoneOffsetD = aVar.a.q().d(instantQ);
        Objects.requireNonNull(zoneOffsetD, "zone");
        return new OffsetTime(k.E((((int) Math.floorMod(instantQ.getEpochSecond() + r7.getTotalSeconds(), 86400)) * 1000000000) + instantQ.getNano()), new j$.time.zone.f(zoneOffsetD).d(instantQ));
    }

    public OffsetTime(k kVar, ZoneOffset zoneOffset) {
        Objects.requireNonNull(kVar, "time");
        this.a = kVar;
        Objects.requireNonNull(zoneOffset, "offset");
        this.b = zoneOffset;
    }

    public final OffsetTime r(k kVar, ZoneOffset zoneOffset) {
        return (this.a == kVar && this.b.equals(zoneOffset)) ? this : new OffsetTime(kVar, zoneOffset);
    }

    @Override // j$.time.temporal.m
    public final boolean e(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) pVar).F() || pVar == j$.time.temporal.a.OFFSET_SECONDS : pVar != null && pVar.q(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t i(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return this.a.i(pVar);
            }
            return ((j$.time.temporal.a) pVar).b;
        }
        return pVar.r(this);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return this.b.getTotalSeconds();
            }
            return this.a.f(pVar);
        }
        return pVar.B(this);
    }

    public ZoneOffset getOffset() {
        return this.b;
    }

    @Override // j$.time.temporal.l
    /* renamed from: h */
    public final j$.time.temporal.l u(h hVar) {
        return (OffsetTime) hVar.c(this);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l g(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
                return r(this.a, ZoneOffset.H(aVar.b.a(j, aVar)));
            }
            return r(this.a.g(j, pVar), this.b);
        }
        return (OffsetTime) pVar.D(this, j);
    }

    @Override // j$.time.temporal.l
    /* renamed from: q */
    public final OffsetTime j(long j, j$.time.temporal.r rVar) {
        if (rVar instanceof ChronoUnit) {
            return r(this.a.j(j, rVar), this.b);
        }
        return (OffsetTime) rVar.q(this, j);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? j(Long.MAX_VALUE, rVar).j(1L, rVar) : j(-j, rVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.q.d || aVar == j$.time.temporal.q.e) {
            return this.b;
        }
        if (((aVar == j$.time.temporal.q.a) || (aVar == j$.time.temporal.q.b)) || aVar == j$.time.temporal.q.f) {
            return null;
        }
        if (aVar == j$.time.temporal.q.g) {
            return this.a;
        }
        if (aVar == j$.time.temporal.q.c) {
            return ChronoUnit.NANOS;
        }
        return aVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.g(this.a.L(), j$.time.temporal.a.NANO_OF_DAY).g(this.b.getTotalSeconds(), j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetTime) {
            OffsetTime offsetTime = (OffsetTime) obj;
            if (this.a.equals(offsetTime.a) && this.b.equals(offsetTime.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.b;
    }

    public final String toString() {
        return this.a.toString() + this.b.c;
    }

    private Object writeReplace() {
        return new r((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
