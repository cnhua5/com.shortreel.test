package com.thinkup.basead.exoplayer.m0;

import java.util.Arrays;
import java.util.Random;

/* loaded from: classes7.dex */
public interface omn {

    public static final class m implements omn {
        private final int o;

        public m(int i) {
            this.o = i;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final int m(int i) {
            int i2 = i - 1;
            if (i2 >= 0) {
                return i2;
            }
            return -1;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final int n() {
            return this.o > 0 ? 0 : -1;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final int o() {
            return this.o;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final omn o0() {
            return new m(0);
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final int m() {
            int i = this.o;
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final omn n(int i) {
            return new m(this.o - 1);
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final int o(int i) {
            int i2 = i + 1;
            if (i2 < this.o) {
                return i2;
            }
            return -1;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final omn o(int i, int i2) {
            return new m(this.o + i2);
        }
    }

    public static class o implements omn {
        private final int[] m;
        private final int[] n;
        private final Random o;

        public o() {
            this(0, new Random());
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final int m(int i) {
            int i2 = this.n[i] - 1;
            if (i2 >= 0) {
                return this.m[i2];
            }
            return -1;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final int n() {
            int[] iArr = this.m;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final int o() {
            return this.m.length;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final omn o0() {
            return new o(0, new Random(this.o.nextLong()));
        }

        private o(int i, long j) {
            this(i, new Random(j));
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final omn n(int i) {
            int[] iArr = new int[this.m.length - 1];
            int i2 = 0;
            boolean z = false;
            while (true) {
                int[] iArr2 = this.m;
                if (i2 >= iArr2.length) {
                    return new o(iArr, new Random(this.o.nextLong()));
                }
                int i3 = iArr2[i2];
                if (i3 == i) {
                    z = true;
                } else {
                    int i4 = z ? i2 - 1 : i2;
                    if (i3 > i) {
                        i3--;
                    }
                    iArr[i4] = i3;
                }
                i2++;
            }
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final int o(int i) {
            int i2 = this.n[i] + 1;
            int[] iArr = this.m;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        private o(int i, Random random) {
            this(o(i, random), random);
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final int m() {
            int[] iArr = this.m;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        private o(int[] iArr, Random random) {
            this.m = iArr;
            this.o = random;
            this.n = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.n[iArr[i]] = i;
            }
        }

        @Override // com.thinkup.basead.exoplayer.m0.omn
        public final omn o(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            int i4 = 0;
            while (i4 < i2) {
                iArr[i4] = this.o.nextInt(this.m.length + 1);
                int i5 = i4 + 1;
                int iNextInt = this.o.nextInt(i5);
                iArr2[i4] = iArr2[iNextInt];
                iArr2[iNextInt] = i4 + i;
                i4 = i5;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.m.length + i2];
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.m;
                if (i3 < iArr4.length + i2) {
                    if (i6 < i2 && i7 == iArr[i6]) {
                        iArr3[i3] = iArr2[i6];
                        i6++;
                    } else {
                        int i8 = i7 + 1;
                        int i9 = iArr4[i7];
                        iArr3[i3] = i9;
                        if (i9 >= i) {
                            iArr3[i3] = i9 + i2;
                        }
                        i7 = i8;
                    }
                    i3++;
                } else {
                    return new o(iArr3, new Random(this.o.nextLong()));
                }
            }
        }

        private static int[] o(int i, Random random) {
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
    }

    int m();

    int m(int i);

    int n();

    omn n(int i);

    int o();

    int o(int i);

    omn o(int i, int i2);

    omn o0();
}
