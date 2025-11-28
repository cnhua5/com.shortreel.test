package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import java.io.Serializable;

/* loaded from: classes2.dex */
public abstract class d implements b, j$.time.temporal.l, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    public abstract b B(long j);

    public abstract b D(long j);

    public abstract b r(long j);

    @Override // j$.time.temporal.l
    public /* bridge */ /* synthetic */ j$.time.temporal.l a(long j, j$.time.temporal.r rVar) {
        return a(j, rVar);
    }

    public static b q(m mVar, j$.time.temporal.l lVar) {
        b bVar = (b) lVar;
        if (mVar.equals(bVar.getChronology())) {
            return bVar;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + mVar.k() + ", actual: " + bVar.getChronology().k());
    }

    @Override // j$.time.temporal.l
    public b j(long j, j$.time.temporal.r rVar) {
        boolean z = rVar instanceof ChronoUnit;
        if (!z) {
            if (!z) {
                return q(getChronology(), rVar.q(this, j));
            }
            throw new j$.time.temporal.s("Unsupported unit: " + rVar);
        }
        switch (c.a[((ChronoUnit) rVar).ordinal()]) {
            case 1:
                return r(j);
            case 2:
                return r(Math.multiplyExact(j, 7));
            case 3:
                return B(j);
            case 4:
                return D(j);
            case 5:
                return D(Math.multiplyExact(j, 10));
            case 6:
                return D(Math.multiplyExact(j, 100));
            case 7:
                return D(Math.multiplyExact(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return g(Math.addExact(f(aVar), j), (j$.time.temporal.p) aVar);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + rVar);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && compareTo((b) obj) == 0;
    }

    @Override // j$.time.chrono.b
    public int hashCode() {
        long jX = x();
        return ((int) (jX ^ (jX >>> 32))) ^ getChronology().hashCode();
    }

    @Override // j$.time.temporal.l
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public b u(j$.time.temporal.n nVar) {
        return q(getChronology(), nVar.c(this));
    }

    @Override // j$.time.chrono.b
    public final String toString() {
        long jF = f(j$.time.temporal.a.YEAR_OF_ERA);
        long jF2 = f(j$.time.temporal.a.MONTH_OF_YEAR);
        long jF3 = f(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(getChronology().toString());
        sb.append(" ");
        sb.append(z());
        sb.append(" ");
        sb.append(jF);
        sb.append(jF2 < 10 ? "-0" : "-");
        sb.append(jF2);
        sb.append(jF3 < 10 ? "-0" : "-");
        sb.append(jF3);
        return sb.toString();
    }

    @Override // j$.time.temporal.l
    public b g(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
        }
        return q(getChronology(), pVar.D(this, j));
    }
}
