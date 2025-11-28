package p120Oo0oOo0o;

import java.util.Arrays;
import java.util.Random;

/* renamed from: Oo0oɈOo0oٰɈ.OoO0oƋOoO0oǯƋ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC1209OoO0oOoO0o {

    /* renamed from: Oo0oɈOo0oٰɈ.OoO0oƋOoO0oǯƋ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements InterfaceC1209OoO0oOoO0o {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int[] f3303oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Random f3304oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int[] f3305oOooooOooo;

        public oOooOoOooO(int i) {
            this(i, new Random());
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static int[] m2656oOooOoOooO(int i, Random random) {
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = i2 + 1;
                int iNextInt = random.nextInt(i3);
                iArr[i2] = iArr[iNextInt];
                iArr[iNextInt] = i2;
                i2 = i3;
            }
            return iArr;
        }

        @Override // p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o
        public InterfaceC1209OoO0oOoO0o cloneAndClear() {
            return new oOooOoOooO(0, new Random(this.f3304oOooOoOooO.nextLong()));
        }

        @Override // p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o
        public InterfaceC1209OoO0oOoO0o cloneAndInsert(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            int i4 = 0;
            while (i4 < i2) {
                iArr[i4] = this.f3304oOooOoOooO.nextInt(this.f3305oOooooOooo.length + 1);
                int i5 = i4 + 1;
                int iNextInt = this.f3304oOooOoOooO.nextInt(i5);
                iArr2[i4] = iArr2[iNextInt];
                iArr2[iNextInt] = i4 + i;
                i4 = i5;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f3305oOooooOooo.length + i2];
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.f3305oOooooOooo;
                if (i3 >= iArr4.length + i2) {
                    return new oOooOoOooO(iArr3, new Random(this.f3304oOooOoOooO.nextLong()));
                }
                if (i6 >= i2 || i7 != iArr[i6]) {
                    int i8 = i7 + 1;
                    int i9 = iArr4[i7];
                    iArr3[i3] = i9;
                    if (i9 >= i) {
                        iArr3[i3] = i9 + i2;
                    }
                    i7 = i8;
                } else {
                    iArr3[i3] = iArr2[i6];
                    i6++;
                }
                i3++;
            }
        }

        @Override // p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o
        public InterfaceC1209OoO0oOoO0o cloneAndRemove(int i, int i2) {
            int i3 = i2 - i;
            int[] iArr = new int[this.f3305oOooooOooo.length - i3];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.f3305oOooooOooo;
                if (i4 >= iArr2.length) {
                    return new oOooOoOooO(iArr, new Random(this.f3304oOooOoOooO.nextLong()));
                }
                int i6 = iArr2[i4];
                if (i6 < i || i6 >= i2) {
                    int i7 = i4 - i5;
                    if (i6 >= i) {
                        i6 -= i3;
                    }
                    iArr[i7] = i6;
                } else {
                    i5++;
                }
                i4++;
            }
        }

        @Override // p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o
        public int getFirstIndex() {
            int[] iArr = this.f3305oOooooOooo;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o
        public int getLastIndex() {
            int[] iArr = this.f3305oOooooOooo;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o
        public int getLength() {
            return this.f3305oOooooOooo.length;
        }

        @Override // p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o
        public int getNextIndex(int i) {
            int i2 = this.f3303oOoOoOoO[i] + 1;
            int[] iArr = this.f3305oOooooOooo;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o
        public int getPreviousIndex(int i) {
            int i2 = this.f3303oOoOoOoO[i] - 1;
            if (i2 >= 0) {
                return this.f3305oOooooOooo[i2];
            }
            return -1;
        }

        public oOooOoOooO(int i, Random random) {
            this(m2656oOooOoOooO(i, random), random);
        }

        public oOooOoOooO(int[] iArr, Random random) {
            this.f3305oOooooOooo = iArr;
            this.f3304oOooOoOooO = random;
            this.f3303oOoOoOoO = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.f3303oOoOoOoO[iArr[i]] = i;
            }
        }
    }

    InterfaceC1209OoO0oOoO0o cloneAndClear();

    InterfaceC1209OoO0oOoO0o cloneAndInsert(int i, int i2);

    InterfaceC1209OoO0oOoO0o cloneAndRemove(int i, int i2);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int i);

    int getPreviousIndex(int i);
}
