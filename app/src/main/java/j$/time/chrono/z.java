package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class z implements n, Serializable {
    public static final z d;
    public static final z[] e;
    private static final long serialVersionUID = 1466499369062886794L;
    public final transient int a;
    public final transient j$.time.h b;
    public final transient String c;

    static {
        z zVar = new z(-1, j$.time.h.I(1868, 1, 1), "Meiji");
        d = zVar;
        e = new z[]{zVar, new z(0, j$.time.h.I(1912, 7, 30), "Taisho"), new z(1, j$.time.h.I(1926, 12, 25), "Showa"), new z(2, j$.time.h.I(1989, 1, 8), "Heisei"), new z(3, j$.time.h.I(2019, 5, 1), "Reiwa")};
    }

    public final z l() {
        if (this == e[r0.length - 1]) {
            return null;
        }
        return o(this.a + 1);
    }

    public z(int i, j$.time.h hVar, String str) {
        this.a = i;
        this.b = hVar;
        this.c = str;
    }

    public static z o(int i) {
        int i2 = i + 1;
        if (i2 >= 0) {
            z[] zVarArr = e;
            if (i2 < zVarArr.length) {
                return zVarArr[i2];
            }
        }
        throw new j$.time.c("Invalid era: " + i);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static j$.time.chrono.z k(j$.time.h r6) {
        /*
            j$.time.h r0 = j$.time.chrono.y.d
            r1 = 1
            if (r0 == 0) goto Lf
            r6.getClass()
            int r0 = r6.q(r0)
            if (r0 >= 0) goto L1d
            goto L1b
        Lf:
            long r2 = r6.x()
            long r4 = r0.x()
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L1d
        L1b:
            r0 = r1
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 != 0) goto L38
            j$.time.chrono.z[] r0 = j$.time.chrono.z.e
            int r0 = r0.length
            int r0 = r0 - r1
        L24:
            if (r0 < 0) goto L36
            j$.time.chrono.z[] r1 = j$.time.chrono.z.e
            r1 = r1[r0]
            j$.time.h r2 = r1.b
            int r2 = r6.compareTo(r2)
            if (r2 < 0) goto L33
            return r1
        L33:
            int r0 = r0 + (-1)
            goto L24
        L36:
            r6 = 0
            return r6
        L38:
            j$.time.c r6 = new j$.time.c
            java.lang.String r0 = "JapaneseDate before Meiji 6 are not supported"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.chrono.z.k(j$.time.h):j$.time.chrono.z");
    }

    @Override // j$.time.chrono.n
    public final int getValue() {
        return this.a;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t i(j$.time.temporal.p pVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        if (pVar == aVar) {
            return w.c.r(aVar);
        }
        return super.i(pVar);
    }

    public final String toString() {
        return this.c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 5, this);
    }
}
