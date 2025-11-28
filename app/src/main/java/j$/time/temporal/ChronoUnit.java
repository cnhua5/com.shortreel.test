package j$.time.temporal;

import j$.time.Duration;

/* loaded from: classes2.dex */
public enum ChronoUnit implements r {
    NANOS("Nanos", Duration.r(1)),
    MICROS("Micros", Duration.r(1000)),
    MILLIS("Millis", Duration.r(1000000)),
    SECONDS("Seconds", Duration.q(1, 0)),
    MINUTES("Minutes", Duration.q(60, 0)),
    HOURS("Hours", Duration.q(com.thinkup.expressad.om.o.m.mmm, 0)),
    HALF_DAYS("HalfDays", Duration.q(43200, 0)),
    DAYS("Days", Duration.q(com.thinkup.expressad.om.o.m.om0m, 0)),
    WEEKS("Weeks", Duration.q(604800, 0)),
    MONTHS("Months", Duration.q(2629746, 0)),
    YEARS("Years", Duration.q(31556952, 0)),
    DECADES("Decades", Duration.q(315569520, 0)),
    CENTURIES("Centuries", Duration.q(3155695200L, 0)),
    MILLENNIA("Millennia", Duration.q(31556952000L, 0)),
    ERAS("Eras", Duration.q(31556952000000000L, 0)),
    FOREVER("Forever", Duration.ofSeconds(Long.MAX_VALUE, 999999999));

    public final String a;
    public final Duration b;

    ChronoUnit(String str, Duration duration) {
        this.a = str;
        this.b = duration;
    }

    public Duration getDuration() {
        return this.b;
    }

    @Override // j$.time.temporal.r
    public final l q(l lVar, long j) {
        return lVar.j(j, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
