package j$.time.temporal;

import com.ss.ttm.player.MediaPlayer;

/* loaded from: classes2.dex */
public abstract class g extends Enum implements p {
    public static final g DAY_OF_QUARTER;
    public static final g QUARTER_OF_YEAR;
    public static final g WEEK_BASED_YEAR;
    public static final g WEEK_OF_WEEK_BASED_YEAR;
    public static final int[] a;
    public static final /* synthetic */ g[] b;

    @Override // j$.time.temporal.p
    public final boolean isDateBased() {
        return true;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) b.clone();
    }

    static {
        g gVar = new g() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.p
            public final t range() {
                return t.f(90L, 92L);
            }

            @Override // j$.time.temporal.p
            public final boolean q(m mVar) {
                if (!mVar.e(a.DAY_OF_YEAR) || !mVar.e(a.MONTH_OF_YEAR) || !mVar.e(a.YEAR)) {
                    return false;
                }
                g gVar2 = i.a;
                return j$.time.chrono.m.l(mVar).equals(j$.time.chrono.t.c);
            }

            @Override // j$.time.temporal.p
            public final t r(m mVar) {
                if (!q(mVar)) {
                    throw new s("Unsupported field: DayOfQuarter");
                }
                long jF = mVar.f(g.QUARTER_OF_YEAR);
                if (jF == 1) {
                    long jF2 = mVar.f(a.YEAR);
                    j$.time.chrono.t.c.getClass();
                    return j$.time.chrono.t.r(jF2) ? t.e(1L, 91L) : t.e(1L, 90L);
                }
                if (jF == 2) {
                    return t.e(1L, 91L);
                }
                if (jF == 3 || jF == 4) {
                    return t.e(1L, 92L);
                }
                return range();
            }

            @Override // j$.time.temporal.p
            public final long B(m mVar) {
                if (!q(mVar)) {
                    throw new s("Unsupported field: DayOfQuarter");
                }
                int iD = mVar.d(a.DAY_OF_YEAR);
                int iD2 = mVar.d(a.MONTH_OF_YEAR);
                long jF = mVar.f(a.YEAR);
                int i = (iD2 - 1) / 3;
                j$.time.chrono.t.c.getClass();
                return iD - g.a[i + (j$.time.chrono.t.r(jF) ? 4 : 0)];
            }

            @Override // j$.time.temporal.p
            public final l D(l lVar, long j) {
                long jB = B(lVar);
                range().b(j, this);
                a aVar = a.DAY_OF_YEAR;
                return lVar.g((j - jB) + lVar.f(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = gVar;
        g gVar2 = new g() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.p
            public final t range() {
                return t.e(1L, 4L);
            }

            @Override // j$.time.temporal.p
            public final boolean q(m mVar) {
                if (!mVar.e(a.MONTH_OF_YEAR)) {
                    return false;
                }
                g gVar3 = i.a;
                return j$.time.chrono.m.l(mVar).equals(j$.time.chrono.t.c);
            }

            @Override // j$.time.temporal.p
            public final long B(m mVar) {
                if (!q(mVar)) {
                    throw new s("Unsupported field: QuarterOfYear");
                }
                return (mVar.f(a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // j$.time.temporal.p
            public final t r(m mVar) {
                if (!q(mVar)) {
                    throw new s("Unsupported field: QuarterOfYear");
                }
                return range();
            }

            @Override // j$.time.temporal.p
            public final l D(l lVar, long j) {
                long jB = B(lVar);
                range().b(j, this);
                a aVar = a.MONTH_OF_YEAR;
                return lVar.g(((j - jB) * 3) + lVar.f(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = gVar2;
        g gVar3 = new g() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.p
            public final t range() {
                return t.f(52L, 53L);
            }

            @Override // j$.time.temporal.p
            public final boolean q(m mVar) {
                if (!mVar.e(a.EPOCH_DAY)) {
                    return false;
                }
                g gVar4 = i.a;
                return j$.time.chrono.m.l(mVar).equals(j$.time.chrono.t.c);
            }

            @Override // j$.time.temporal.p
            public final t r(m mVar) {
                if (!q(mVar)) {
                    throw new s("Unsupported field: WeekOfWeekBasedYear");
                }
                return t.e(1L, g.G(g.F(j$.time.h.B(mVar))));
            }

            @Override // j$.time.temporal.p
            public final long B(m mVar) {
                if (!q(mVar)) {
                    throw new s("Unsupported field: WeekOfWeekBasedYear");
                }
                return g.E(j$.time.h.B(mVar));
            }

            @Override // j$.time.temporal.p
            public final l D(l lVar, long j) {
                range().b(j, this);
                return lVar.j(Math.subtractExact(j, B(lVar)), ChronoUnit.WEEKS);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = gVar3;
        g gVar4 = new g() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.p
            public final t range() {
                return a.YEAR.b;
            }

            @Override // j$.time.temporal.p
            public final boolean q(m mVar) {
                if (!mVar.e(a.EPOCH_DAY)) {
                    return false;
                }
                g gVar5 = i.a;
                return j$.time.chrono.m.l(mVar).equals(j$.time.chrono.t.c);
            }

            @Override // j$.time.temporal.p
            public final long B(m mVar) {
                if (q(mVar)) {
                    return g.F(j$.time.h.B(mVar));
                }
                throw new s("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.p
            public final t r(m mVar) {
                if (!q(mVar)) {
                    throw new s("Unsupported field: WeekBasedYear");
                }
                return range();
            }

            @Override // j$.time.temporal.p
            public final l D(l lVar, long j) {
                if (!q(lVar)) {
                    throw new s("Unsupported field: WeekBasedYear");
                }
                int iA = a.YEAR.b.a(j, g.WEEK_BASED_YEAR);
                j$.time.h hVarB = j$.time.h.B(lVar);
                int iD = hVarB.d(a.DAY_OF_WEEK);
                int iE = g.E(hVarB);
                if (iE == 53 && g.G(iA) == 52) {
                    iE = 52;
                }
                return lVar.u(j$.time.h.I(iA, 1, 4).L(((iE - 1) * 7) + (iD - r6.d(r0))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = gVar4;
        b = new g[]{gVar, gVar2, gVar3, gVar4};
        a = new int[]{0, 90, 181, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_REQ_FINSIH_TIME, 0, 91, 182, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME};
    }

    public static int G(int i) {
        j$.time.h hVarI = j$.time.h.I(i, 1, 1);
        if (hVarI.E() != j$.time.e.THURSDAY) {
            return (hVarI.E() == j$.time.e.WEDNESDAY && hVarI.G()) ? 53 : 52;
        }
        return 53;
    }

    public static int E(j$.time.h hVar) {
        int iOrdinal = hVar.E().ordinal();
        int iF = hVar.F() - 1;
        int i = (3 - iOrdinal) + iF;
        int i2 = i - ((i / 7) * 7);
        int i3 = i2 - 3;
        if (i3 < -3) {
            i3 = i2 + 4;
        }
        if (iF < i3) {
            return (int) t.e(1L, G(F(hVar.R(180).N(-1L)))).d;
        }
        int i4 = ((iF - i3) / 7) + 1;
        if (i4 != 53 || i3 == -3 || (i3 == -2 && hVar.G())) {
            return i4;
        }
        return 1;
    }

    public static int F(j$.time.h hVar) {
        int i = hVar.a;
        int iF = hVar.F();
        if (iF <= 3) {
            return iF - hVar.E().ordinal() < -2 ? i - 1 : i;
        }
        if (iF >= 363) {
            return ((iF - MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD) - (hVar.G() ? 1 : 0)) - hVar.E().ordinal() >= 0 ? i + 1 : i;
        }
        return i;
    }
}
