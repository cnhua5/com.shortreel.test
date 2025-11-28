package j$.time;

import j$.time.temporal.ChronoUnit;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class k implements j$.time.temporal.l, j$.time.temporal.n, Comparable, Serializable {
    public static final k e;
    public static final k f;
    public static final k g;
    public static final k[] h = new k[24];
    private static final long serialVersionUID = 6414437269572265201L;
    public final byte a;
    public final byte b;
    public final byte c;
    public final int d;

    static {
        int i = 0;
        while (true) {
            k[] kVarArr = h;
            if (i < kVarArr.length) {
                kVarArr[i] = new k(i, 0, 0, 0);
                i++;
            } else {
                k kVar = kVarArr[0];
                g = kVar;
                k kVar2 = kVarArr[12];
                e = kVar;
                f = new k(23, 59, 59, 999999999);
                return;
            }
        }
    }

    public static k E(long j) {
        j$.time.temporal.a.NANO_OF_DAY.E(j);
        int i = (int) (j / 3600000000000L);
        long j2 = j - (i * 3600000000000L);
        int i2 = (int) (j2 / 60000000000L);
        long j3 = j2 - (i2 * 60000000000L);
        int i3 = (int) (j3 / 1000000000);
        return r(i, i2, i3, (int) (j3 - (i3 * 1000000000)));
    }

    public static k B(j$.time.temporal.m mVar) {
        Objects.requireNonNull(mVar, "temporal");
        k kVar = (k) mVar.b(j$.time.temporal.q.g);
        if (kVar != null) {
            return kVar;
        }
        throw new c("Unable to obtain LocalTime from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName());
    }

    public static k r(int i, int i2, int i3, int i4) {
        if ((i2 | i3 | i4) == 0) {
            return h[i];
        }
        return new k(i, i2, i3, i4);
    }

    public k(int i, int i2, int i3, int i4) {
        this.a = (byte) i;
        this.b = (byte) i2;
        this.c = (byte) i3;
        this.d = i4;
    }

    @Override // j$.time.temporal.m
    public final boolean e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).F();
        }
        return pVar != null && pVar.q(this);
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
            if (pVar == j$.time.temporal.a.NANO_OF_DAY) {
                return L();
            }
            if (pVar == j$.time.temporal.a.MICRO_OF_DAY) {
                return L() / 1000;
            }
            return D(pVar);
        }
        return pVar.B(this);
    }

    public final int D(j$.time.temporal.p pVar) {
        switch (j.a[((j$.time.temporal.a) pVar).ordinal()]) {
            case 1:
                return this.d;
            case 2:
                throw new j$.time.temporal.s("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.d / 1000;
            case 4:
                throw new j$.time.temporal.s("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.d / 1000000;
            case 6:
                return (int) (L() / 1000000);
            case 7:
                return this.c;
            case 8:
                return M();
            case 9:
                return this.b;
            case 10:
                return (this.a * 60) + this.b;
            case 11:
                return this.a % 12;
            case 12:
                int i = this.a % 12;
                if (i % 12 == 0) {
                    return 12;
                }
                return i;
            case 13:
                return this.a;
            case 14:
                byte b = this.a;
                if (b == 0) {
                    return 24;
                }
                return b;
            case 15:
                return this.a / 12;
            default:
                throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
    }

    @Override // j$.time.temporal.l
    /* renamed from: h */
    public final j$.time.temporal.l u(h hVar) {
        return (k) hVar.c(this);
    }

    @Override // j$.time.temporal.l
    /* renamed from: N */
    public final k g(long j, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (k) pVar.D(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.E(j);
        switch (j.a[aVar.ordinal()]) {
            case 1:
                return O((int) j);
            case 2:
                return E(j);
            case 3:
                return O(((int) j) * 1000);
            case 4:
                return E(j * 1000);
            case 5:
                return O(((int) j) * 1000000);
            case 6:
                return E(j * 1000000);
            case 7:
                int i = (int) j;
                if (this.c != i) {
                    j$.time.temporal.a.SECOND_OF_MINUTE.E(i);
                    return r(this.a, this.b, i, this.d);
                }
                return this;
            case 8:
                return J(j - M());
            case 9:
                int i2 = (int) j;
                if (this.b != i2) {
                    j$.time.temporal.a.MINUTE_OF_HOUR.E(i2);
                    return r(this.a, i2, this.c, this.d);
                }
                return this;
            case 10:
                return H(j - ((this.a * 60) + this.b));
            case 11:
                return G(j - (this.a % 12));
            case 12:
                if (j == 12) {
                    j = 0;
                }
                return G(j - (this.a % 12));
            case 13:
                int i3 = (int) j;
                if (this.a != i3) {
                    j$.time.temporal.a.HOUR_OF_DAY.E(i3);
                    return r(i3, this.b, this.c, this.d);
                }
                return this;
            case 14:
                if (j == 24) {
                    j = 0;
                }
                int i4 = (int) j;
                if (this.a != i4) {
                    j$.time.temporal.a.HOUR_OF_DAY.E(i4);
                    return r(i4, this.b, this.c, this.d);
                }
                return this;
            case 15:
                return G((j - (this.a / 12)) * 12);
            default:
                throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
    }

    public final k O(int i) {
        if (this.d == i) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.E(i);
        return r(this.a, this.b, this.c, i);
    }

    @Override // j$.time.temporal.l
    /* renamed from: F */
    public final k j(long j, j$.time.temporal.r rVar) {
        if (rVar instanceof ChronoUnit) {
            switch (j.b[((ChronoUnit) rVar).ordinal()]) {
                case 1:
                    return I(j);
                case 2:
                    return I((j % 86400000000L) * 1000);
                case 3:
                    return I((j % 86400000) * 1000000);
                case 4:
                    return J(j);
                case 5:
                    return H(j);
                case 6:
                    return G(j);
                case 7:
                    return G((j % 2) * 12);
                default:
                    throw new j$.time.temporal.s("Unsupported unit: " + rVar);
            }
        }
        return (k) rVar.q(this, j);
    }

    public final k G(long j) {
        return j == 0 ? this : r(((((int) (j % 24)) + this.a) + 24) % 24, this.b, this.c, this.d);
    }

    public final k H(long j) {
        if (j != 0) {
            int i = (this.a * 60) + this.b;
            int i2 = ((((int) (j % 1440)) + i) + 1440) % 1440;
            if (i != i2) {
                return r(i2 / 60, i2 % 60, this.c, this.d);
            }
        }
        return this;
    }

    public final k J(long j) {
        if (j != 0) {
            int i = (this.b * 60) + (this.a * 3600) + this.c;
            int i2 = ((((int) (j % com.thinkup.expressad.om.o.m.om0m)) + i) + 86400) % 86400;
            if (i != i2) {
                return r(i2 / com.thinkup.expressad.om.o.m.mmm0, (i2 / 60) % 60, i2 % 60, this.d);
            }
        }
        return this;
    }

    public final k I(long j) {
        if (j != 0) {
            long jL = L();
            long j2 = (((j % 86400000000000L) + jL) + 86400000000000L) % 86400000000000L;
            if (jL != j2) {
                return r((int) (j2 / 3600000000000L), (int) ((j2 / 60000000000L) % 60), (int) ((j2 / 1000000000) % 60), (int) (j2 % 1000000000));
            }
        }
        return this;
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l a(long j, j$.time.temporal.r rVar) {
        return j == Long.MIN_VALUE ? j(Long.MAX_VALUE, rVar).j(1L, rVar) : j(-j, rVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.q.b || aVar == j$.time.temporal.q.a || aVar == j$.time.temporal.q.e || aVar == j$.time.temporal.q.d) {
            return null;
        }
        if (aVar == j$.time.temporal.q.g) {
            return this;
        }
        if (aVar == j$.time.temporal.q.f) {
            return null;
        }
        if (aVar == j$.time.temporal.q.c) {
            return ChronoUnit.NANOS;
        }
        return aVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.g(L(), j$.time.temporal.a.NANO_OF_DAY);
    }

    public final int M() {
        return (this.b * 60) + (this.a * 3600) + this.c;
    }

    public final long L() {
        return (this.c * 1000000000) + (this.b * 60000000000L) + (this.a * 3600000000000L) + this.d;
    }

    @Override // java.lang.Comparable
    /* renamed from: q */
    public final int compareTo(k kVar) {
        int iCompare = Integer.compare(this.a, kVar.a);
        return (iCompare == 0 && (iCompare = Integer.compare(this.b, kVar.b)) == 0 && (iCompare = Integer.compare(this.c, kVar.c)) == 0) ? Integer.compare(this.d, kVar.d) : iCompare;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.a == kVar.a && this.b == kVar.b && this.c == kVar.c && this.d == kVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jL = L();
        return (int) (jL ^ (jL >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b = this.a;
        byte b2 = this.b;
        byte b3 = this.c;
        int i = this.d;
        sb.append(b < 10 ? "0" : "");
        sb.append((int) b);
        sb.append(b2 < 10 ? ":0" : ":");
        sb.append((int) b2);
        if (b3 > 0 || i > 0) {
            sb.append(b3 < 10 ? ":0" : ":");
            sb.append((int) b3);
            if (i > 0) {
                sb.append('.');
                if (i % 1000000 == 0) {
                    sb.append(Integer.toString((i / 1000000) + 1000).substring(1));
                } else if (i % 1000 == 0) {
                    sb.append(Integer.toString((i / 1000) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i + 1000000000).substring(1));
                }
            }
        }
        return sb.toString();
    }

    private Object writeReplace() {
        return new r((byte) 4, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final void P(DataOutput dataOutput) throws IOException {
        if (this.d == 0) {
            if (this.c == 0) {
                if (this.b == 0) {
                    dataOutput.writeByte(~this.a);
                    return;
                } else {
                    dataOutput.writeByte(this.a);
                    dataOutput.writeByte(~this.b);
                    return;
                }
            }
            dataOutput.writeByte(this.a);
            dataOutput.writeByte(this.b);
            dataOutput.writeByte(~this.c);
            return;
        }
        dataOutput.writeByte(this.a);
        dataOutput.writeByte(this.b);
        dataOutput.writeByte(this.c);
        dataOutput.writeInt(this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [int] */
    public static k K(DataInput dataInput) throws IOException {
        int i;
        int i2;
        int i3 = dataInput.readByte();
        byte b = 0;
        if (i3 < 0) {
            i3 = ~i3;
            i2 = 0;
            i = 0;
        } else {
            byte b2 = dataInput.readByte();
            if (b2 < 0) {
                ?? r7 = ~b2;
                i = 0;
                b = r7;
                i2 = 0;
            } else {
                byte b3 = dataInput.readByte();
                if (b3 < 0) {
                    i2 = ~b3;
                    i = 0;
                    b = b2;
                } else {
                    i = dataInput.readInt();
                    b = b2;
                    i2 = b3;
                }
            }
        }
        j$.time.temporal.a.HOUR_OF_DAY.E(i3);
        j$.time.temporal.a.MINUTE_OF_HOUR.E(b);
        j$.time.temporal.a.SECOND_OF_MINUTE.E(i2);
        j$.time.temporal.a.NANO_OF_SECOND.E(i);
        return r(i3, b, i2, i);
    }
}
