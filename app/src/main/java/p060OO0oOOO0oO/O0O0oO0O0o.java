package p060OO0oOOO0oO;

import kotlin.UByte;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;

/* renamed from: OO0oOȶOO0oOګȶ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0O0oO0O0o {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final long[] f1598oOOoooOOoo = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f1599oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final byte[] f1600oOooOoOooO = new byte[8];

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f1601oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m1256oOoOoOoO(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = f1598oOOoooOOoo;
            if (i2 >= jArr.length) {
                return -1;
            }
            if ((jArr[i2] & i) != 0) {
                return i2 + 1;
            }
            i2++;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static long m1257oOooOoOooO(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~f1598oOOoooOOoo[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m1258O000oO000o() {
        this.f1601oOooooOooo = 0;
        this.f1599oOoOoOoO = 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long m1259oOOoooOOoo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, boolean z, boolean z2, int i) {
        if (this.f1601oOooooOooo == 0) {
            if (!interfaceC1313O0o0OO0o0O.readFully(this.f1600oOooOoOooO, 0, 1, z)) {
                return -1L;
            }
            int iM1256oOoOoOoO = m1256oOoOoOoO(this.f1600oOooOoOooO[0] & UByte.MAX_VALUE);
            this.f1599oOoOoOoO = iM1256oOoOoOoO;
            if (iM1256oOoOoOoO == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f1601oOooooOooo = 1;
        }
        int i2 = this.f1599oOoOoOoO;
        if (i2 > i) {
            this.f1601oOooooOooo = 0;
            return -2L;
        }
        if (i2 != 1) {
            interfaceC1313O0o0OO0o0O.readFully(this.f1600oOooOoOooO, 1, i2 - 1);
        }
        this.f1601oOooooOooo = 0;
        return m1257oOooOoOooO(this.f1600oOooOoOooO, this.f1599oOoOoOoO, z2);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m1260oOooooOooo() {
        return this.f1599oOoOoOoO;
    }
}
