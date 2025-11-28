package j$.time;

import com.ss.ttm.player.MediaPlayer;
import j$.time.temporal.ChronoUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class h implements j$.time.temporal.l, j$.time.temporal.n, j$.time.chrono.b, Serializable {
    public static final h d = I(-999999999, 1, 1);
    public static final h e = I(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;
    public final int a;
    public final short b;
    public final short c;

    static {
        I(1970, 1, 1);
    }

    public static h I(int i, int i2, int i3) {
        j$.time.temporal.a.YEAR.E(i);
        j$.time.temporal.a.MONTH_OF_YEAR.E(i2);
        j$.time.temporal.a.DAY_OF_MONTH.E(i3);
        return r(i, i2, i3);
    }

    public static h J(long j) {
        long j2;
        j$.time.temporal.a.EPOCH_DAY.E(j);
        long j3 = 719468 + j;
        if (j3 < 0) {
            long j4 = ((j + 719469) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((j5 / 400) + (((j5 / 4) + (j5 * 365)) - (j5 / 100)));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((j5 / 400) + (((j5 / 4) + (365 * j5)) - (j5 / 100)));
        }
        int i = (int) j6;
        int i2 = ((i * 5) + 2) / 153;
        int i3 = ((i2 + 2) % 12) + 1;
        int i4 = (i - (((i2 * 306) + 5) / 10)) + 1;
        long j7 = j5 + j2 + (i2 / 10);
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return new h(aVar.b.a(j7, aVar), i3, i4);
    }

    public static h B(j$.time.temporal.m mVar) {
        Objects.requireNonNull(mVar, "temporal");
        h hVar = (h) mVar.b(j$.time.temporal.q.f);
        if (hVar != null) {
            return hVar;
        }
        throw new c("Unable to obtain LocalDate from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName());
    }

    public static h r(int i, int i2, int i3) {
        int i4 = 28;
        if (i3 > 28) {
            if (i2 != 2) {
                i4 = (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) ? 30 : 31;
            } else {
                j$.time.chrono.t.c.getClass();
                if (j$.time.chrono.t.r(i)) {
                    i4 = 29;
                }
            }
            if (i3 > i4) {
                if (i3 == 29) {
                    throw new c("Invalid date 'February 29' as '" + i + "' is not a leap year");
                }
                throw new c("Invalid date '" + m.D(i2).name() + " " + i3 + "'");
            }
        }
        return new h(i, i2, i3);
    }

    public static h O(int i, int i2, int i3) {
        if (i2 == 2) {
            j$.time.chrono.t.c.getClass();
            i3 = Math.min(i3, j$.time.chrono.t.r((long) i) ? 29 : 28);
        } else if (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) {
            i3 = Math.min(i3, 30);
        }
        return new h(i, i2, i3);
    }

    public h(int i, int i2, int i3) {
        this.a = i;
        this.b = (short) i2;
        this.c = (short) i3;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t i(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.r(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        if (!aVar.isDateBased()) {
            throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
        int i = g.a[aVar.ordinal()];
        if (i == 1) {
            return j$.time.temporal.t.e(1L, H());
        }
        if (i == 2) {
            return j$.time.temporal.t.e(1L, G() ? MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DECODE_TIME : MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME);
        }
        if (i != 3) {
            return i != 4 ? aVar.b : this.a <= 0 ? j$.time.temporal.t.e(1L, 1000000000L) : j$.time.temporal.t.e(1L, 999999999L);
        }
        return j$.time.temporal.t.e(1L, (m.D(this.b) != m.FEBRUARY || G()) ? 5L : 4L);
    }

    @Override // j$.time.temporal.m
    public final int d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return D(pVar);
        }
        return super.d(pVar);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.EPOCH_DAY) {
                return x();
            }
            if (pVar != j$.time.temporal.a.PROLEPTIC_MONTH) {
                return D(pVar);
            }
            return ((this.a * 12) + this.b) - 1;
        }
        return pVar.B(this);
    }

    public final int D(j$.time.temporal.p pVar) {
        switch (g.a[((j$.time.temporal.a) pVar).ordinal()]) {
            case 1:
                return this.c;
            case 2:
                return F();
            case 3:
                return ((this.c - 1) / 7) + 1;
            case 4:
                int i = this.a;
                return i >= 1 ? i : 1 - i;
            case 5:
                return E().getValue();
            case 6:
                return ((this.c - 1) % 7) + 1;
            case 7:
                return ((F() - 1) % 7) + 1;
            case 8:
                throw new j$.time.temporal.s("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((F() - 1) / 7) + 1;
            case 10:
                return this.b;
            case 11:
                throw new j$.time.temporal.s("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.a;
            case 13:
                return this.a >= 1 ? 1 : 0;
            default:
                throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
    }

    @Override // j$.time.chrono.b
    public final j$.time.chrono.m getChronology() {
        return j$.time.chrono.t.c;
    }

    public final int F() {
        return (m.D(this.b).q(G()) + this.c) - 1;
    }

    public final e E() {
        return e.q(((int) Math.floorMod(x() + 3, 7)) + 1);
    }

    public final boolean G() {
        j$.time.chrono.t tVar = j$.time.chrono.t.c;
        long j = this.a;
        tVar.getClass();
        return j$.time.chrono.t.r(j);
    }

    public final int H() {
        short s = this.b;
        return s != 2 ? (s == 4 || s == 6 || s == 9 || s == 11) ? 30 : 31 : G() ? 29 : 28;
    }

    @Override // j$.time.temporal.l
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final h u(j$.time.temporal.n nVar) {
        if (nVar instanceof h) {
            return (h) nVar;
        }
        return (h) nVar.c(this);
    }

    @Override // j$.time.temporal.l
    /* renamed from: P */
    public final h g(long j, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (h) pVar.D(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.E(j);
        switch (g.a[aVar.ordinal()]) {
            case 1:
                int i = (int) j;
                if (this.c != i) {
                    return I(this.a, this.b, i);
                }
                return this;
            case 2:
                return R((int) j);
            case 3:
                return L(Math.multiplyExact(j - f(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH), 7));
            case 4:
                if (this.a < 1) {
                    j = 1 - j;
                }
                return S((int) j);
            case 5:
                return L(j - E().getValue());
            case 6:
                return L(j - f(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return L(j - f(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return J(j);
            case 9:
                return L(Math.multiplyExact(j - f(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR), 7));
            case 10:
                int i2 = (int) j;
                if (this.b != i2) {
                    j$.time.temporal.a.MONTH_OF_YEAR.E(i2);
                    return O(this.a, i2, this.c);
                }
                return this;
            case 11:
                return M(j - (((this.a * 12) + this.b) - 1));
            case 12:
                return S((int) j);
            case 13:
                if (f(j$.time.temporal.a.ERA) != j) {
                    return S(1 - this.a);
                }
                return this;
            default:
                throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
    }

    public final h S(int i) {
        if (this.a == i) {
            return this;
        }
        j$.time.temporal.a.YEAR.E(i);
        return O(i, this.b, this.c);
    }

    public final h R(int i) {
        if (F() == i) {
            return this;
        }
        int i2 = this.a;
        long j = i2;
        j$.time.temporal.a.YEAR.E(j);
        j$.time.temporal.a.DAY_OF_YEAR.E(i);
        j$.time.chrono.t.c.getClass();
        boolean zR = j$.time.chrono.t.r(j);
        if (i == 366 && !zR) {
            throw new c("Invalid date 'DayOfYear 366' as '" + i2 + "' is not a leap year");
        }
        m mVarD = m.D(((i - 1) / 31) + 1);
        if (i > (mVarD.r(zR) + mVarD.q(zR)) - 1) {
            mVarD = m.a[((((int) 1) + 12) + mVarD.ordinal()) % 12];
        }
        return new h(i2, mVarD.getValue(), (i - mVarD.q(zR)) + 1);
    }

    @Override // j$.time.temporal.l
    /* renamed from: K */
    public final h j(long j, j$.time.temporal.r rVar) {
        if (!(rVar instanceof ChronoUnit)) {
            return (h) rVar.q(this, j);
        }
        switch (g.b[((ChronoUnit) rVar).ordinal()]) {
            case 1:
                return L(j);
            case 2:
                return L(Math.multiplyExact(j, 7));
            case 3:
                return M(j);
            case 4:
                return N(j);
            case 5:
                return N(Math.multiplyExact(j, 10));
            case 6:
                return N(Math.multiplyExact(j, 100));
            case 7:
                return N(Math.multiplyExact(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return g(Math.addExact(f(aVar), j), aVar);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + rVar);
        }
    }

    public final h N(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return O(aVar.b.a(this.a + j, aVar), this.b, this.c);
    }

    public final h M(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (this.a * 12) + (this.b - 1) + j;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        long j3 = 12;
        return O(aVar.b.a(Math.floorDiv(j2, j3), aVar), ((int) Math.floorMod(j2, j3)) + 1, this.c);
    }

    public final h L(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = this.c + j;
        if (j2 > 0) {
            if (j2 <= 28) {
                return new h(this.a, this.b, (int) j2);
            }
            if (j2 <= 59) {
                long jH = H();
                if (j2 <= jH) {
                    return new h(this.a, this.b, (int) j2);
                }
                short s = this.b;
                if (s < 12) {
                    return new h(this.a, s + 1, (int) (j2 - jH));
                }
                j$.time.temporal.a.YEAR.E(this.a + 1);
                return new h(this.a + 1, 1, (int) (j2 - jH));
            }
        }
        return J(Math.addExact(x(), j));
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? j(Long.MAX_VALUE, rVar).j(1L, rVar) : j(-j, rVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.a aVar) {
        return aVar == j$.time.temporal.q.f ? this : super.b(aVar);
    }

    @Override // j$.time.chrono.b
    public final j$.time.chrono.e y(k kVar) {
        return LocalDateTime.D(this, kVar);
    }

    @Override // j$.time.chrono.b
    public final long x() {
        long j = this.a;
        long j2 = this.b;
        long j3 = 365 * j;
        long j4 = (((367 * j2) - 362) / 12) + (j >= 0 ? ((j + 399) / 400) + (((3 + j) / 4) - ((99 + j) / 100)) + j3 : j3 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + (this.c - 1);
        if (j2 > 2) {
            j4 = !G() ? j4 - 2 : j4 - 1;
        }
        return j4 - 719528;
    }

    @Override // j$.time.chrono.b, java.lang.Comparable
    /* renamed from: C */
    public final int compareTo(j$.time.chrono.b bVar) {
        if (bVar instanceof h) {
            return q((h) bVar);
        }
        return super.compareTo(bVar);
    }

    public final int q(h hVar) {
        int i = this.a - hVar.a;
        if (i != 0) {
            return i;
        }
        int i2 = this.b - hVar.b;
        return i2 == 0 ? this.c - hVar.c : i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && q((h) obj) == 0;
    }

    @Override // j$.time.chrono.b
    public final int hashCode() {
        int i = this.a;
        return (((i << 11) + (this.b << 6)) + this.c) ^ (i & (-2048));
    }

    @Override // j$.time.chrono.b
    public final String toString() {
        int i = this.a;
        short s = this.b;
        short s2 = this.c;
        int iAbs = Math.abs(i);
        StringBuilder sb = new StringBuilder(10);
        if (iAbs >= 1000) {
            if (i > 9999) {
                sb.append('+');
            }
            sb.append(i);
        } else if (i < 0) {
            sb.append(i - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i + 10000);
            sb.deleteCharAt(0);
        }
        sb.append(s < 10 ? "-0" : "-");
        sb.append((int) s);
        sb.append(s2 < 10 ? "-0" : "-");
        sb.append((int) s2);
        return sb.toString();
    }

    private Object writeReplace() {
        return new r((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
