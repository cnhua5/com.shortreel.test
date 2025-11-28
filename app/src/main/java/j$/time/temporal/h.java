package j$.time.temporal;

import j$.time.Duration;

/* loaded from: classes2.dex */
public enum h implements r {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");

    public final String a;

    static {
        Duration.q(31556952L, 0);
        Duration.q(7889238L, 0);
    }

    h(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.r
    public final l q(l lVar, long j) {
        int i = b.a[ordinal()];
        if (i == 1) {
            return lVar.g(Math.addExact(lVar.d(r0), j), i.c);
        }
        if (i == 2) {
            return lVar.j(j / 4, ChronoUnit.YEARS).j((j % 4) * 3, ChronoUnit.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
