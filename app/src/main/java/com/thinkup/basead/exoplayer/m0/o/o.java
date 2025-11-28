package com.thinkup.basead.exoplayer.m0.o;

import android.net.Uri;
import androidx.annotation.CheckResult;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class o {
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 0;
    public static final int o0 = 3;
    public static final o om = new o(new long[0]);
    public static final int oo = 4;
    public final long[] m0;
    public final long mm;
    public final long mn;
    public final C0465o[] mo;
    public final int on;

    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    /* renamed from: com.thinkup.basead.exoplayer.m0.o.o$o */
    public static final class C0465o {
        public final Uri[] m;
        public final int[] n;
        public final int o;
        public final long[] o0;

        public C0465o() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        private int n() {
            return o(-1);
        }

        @CheckResult
        public final C0465o m(int i) {
            com.thinkup.basead.exoplayer.mn.o.o(this.o == -1 && this.n.length <= i);
            return new C0465o(i, o(this.n, i), (Uri[]) Arrays.copyOf(this.m, i), o(this.o0, i));
        }

        public final int o(int i) {
            int i2;
            int i3 = i + 1;
            while (true) {
                int[] iArr = this.n;
                if (i3 >= iArr.length || (i2 = iArr[i3]) == 0 || i2 == 1) {
                    break;
                }
                i3++;
            }
            return i3;
        }

        private C0465o(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            com.thinkup.basead.exoplayer.mn.o.o(iArr.length == uriArr.length);
            this.o = i;
            this.n = iArr;
            this.m = uriArr;
            this.o0 = jArr;
        }

        public final boolean o() {
            return this.o == -1 || o(-1) < this.o;
        }

        @CheckResult
        public final C0465o m() {
            if (this.o == -1) {
                return new C0465o(0, new int[0], new Uri[0], new long[0]);
            }
            int[] iArr = this.n;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i = 0; i < length; i++) {
                int i2 = iArrCopyOf[i];
                if (i2 == 1 || i2 == 0) {
                    iArrCopyOf[i] = 2;
                }
            }
            return new C0465o(length, iArrCopyOf, this.m, this.o0);
        }

        @CheckResult
        public final C0465o o(Uri uri, int i) {
            int i2 = this.o;
            com.thinkup.basead.exoplayer.mn.o.o(i2 == -1 || i < i2);
            int[] iArrO = o(this.n, i + 1);
            com.thinkup.basead.exoplayer.mn.o.o(iArrO[i] == 0);
            long[] jArrO = this.o0;
            if (jArrO.length != iArrO.length) {
                jArrO = o(jArrO, iArrO.length);
            }
            Uri[] uriArr = (Uri[]) Arrays.copyOf(this.m, iArrO.length);
            uriArr[i] = uri;
            iArrO[i] = 1;
            return new C0465o(this.o, iArrO, uriArr, jArrO);
        }

        @CheckResult
        public final C0465o o(int i, int i2) {
            int i3 = this.o;
            com.thinkup.basead.exoplayer.mn.o.o(i3 == -1 || i2 < i3);
            int[] iArrO = o(this.n, i2 + 1);
            int i4 = iArrO[i2];
            com.thinkup.basead.exoplayer.mn.o.o(i4 == 0 || i4 == 1 || i4 == i);
            long[] jArrO = this.o0;
            if (jArrO.length != iArrO.length) {
                jArrO = o(jArrO, iArrO.length);
            }
            Uri[] uriArr = this.m;
            if (uriArr.length != iArrO.length) {
                uriArr = (Uri[]) Arrays.copyOf(uriArr, iArrO.length);
            }
            iArrO[i2] = i;
            return new C0465o(this.o, iArrO, uriArr, jArrO);
        }

        @CheckResult
        public final C0465o o(long[] jArr) {
            com.thinkup.basead.exoplayer.mn.o.o(this.o == -1 || jArr.length <= this.m.length);
            int length = jArr.length;
            Uri[] uriArr = this.m;
            if (length < uriArr.length) {
                jArr = o(jArr, uriArr.length);
            }
            return new C0465o(this.o, this.n, this.m, jArr);
        }

        @CheckResult
        private static int[] o(int[] iArr, int i) {
            int length = iArr.length;
            int iMax = Math.max(i, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        @CheckResult
        private static long[] o(long[] jArr, int i) {
            int length = jArr.length;
            int iMax = Math.max(i, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }
    }

    private o(long... jArr) {
        this.on = 0;
        this.m0 = Arrays.copyOf(jArr, 0);
        this.mo = new C0465o[0];
        this.mm = 0L;
        this.mn = -9223372036854775807L;
    }

    private int m(long j) {
        int i = 0;
        while (true) {
            long[] jArr = this.m0;
            if (i >= jArr.length) {
                break;
            }
            long j2 = jArr[i];
            if (j2 == Long.MIN_VALUE || (j < j2 && this.mo[i].o())) {
                break;
            }
            i++;
        }
        if (i < this.m0.length) {
            return i;
        }
        return -1;
    }

    @CheckResult
    private o n(int i, int i2) {
        C0465o[] c0465oArr = this.mo;
        C0465o[] c0465oArr2 = (C0465o[]) Arrays.copyOf(c0465oArr, c0465oArr.length);
        c0465oArr2[i] = c0465oArr2[i].o(2, i2);
        return new o(this.m0, c0465oArr2, this.mm, this.mn);
    }

    private int o(long j) {
        int length = this.m0.length - 1;
        while (length >= 0) {
            long j2 = this.m0[length];
            if (j2 != Long.MIN_VALUE && j2 <= j) {
                break;
            }
            length--;
        }
        if (length < 0 || !this.mo[length].o()) {
            return -1;
        }
        return length;
    }

    @CheckResult
    private o o0(int i, int i2) {
        C0465o[] c0465oArr = this.mo;
        C0465o[] c0465oArr2 = (C0465o[]) Arrays.copyOf(c0465oArr, c0465oArr.length);
        c0465oArr2[i] = c0465oArr2[i].o(4, i2);
        return new o(this.m0, c0465oArr2, this.mm, this.mn);
    }

    @CheckResult
    private o m(int i, int i2) {
        C0465o[] c0465oArr = this.mo;
        C0465o[] c0465oArr2 = (C0465o[]) Arrays.copyOf(c0465oArr, c0465oArr.length);
        c0465oArr2[i] = c0465oArr2[i].o(3, i2);
        return new o(this.m0, c0465oArr2, this.mm, this.mn);
    }

    @CheckResult
    private o n(long j) {
        return this.mm == j ? this : new o(this.m0, this.mo, j, this.mn);
    }

    @CheckResult
    private o o(int i, int i2) {
        com.thinkup.basead.exoplayer.mn.o.o(i2 > 0);
        C0465o[] c0465oArr = this.mo;
        if (c0465oArr[i].o == i2) {
            return this;
        }
        C0465o[] c0465oArr2 = (C0465o[]) Arrays.copyOf(c0465oArr, c0465oArr.length);
        c0465oArr2[i] = this.mo[i].m(i2);
        return new o(this.m0, c0465oArr2, this.mm, this.mn);
    }

    @CheckResult
    private o o0(long j) {
        return this.mn == j ? this : new o(this.m0, this.mo, this.mm, j);
    }

    private o(long[] jArr, C0465o[] c0465oArr, long j, long j2) {
        this.on = c0465oArr.length;
        this.m0 = jArr;
        this.mo = c0465oArr;
        this.mm = j;
        this.mn = j2;
    }

    @CheckResult
    private o o(int i, int i2, Uri uri) {
        C0465o[] c0465oArr = this.mo;
        C0465o[] c0465oArr2 = (C0465o[]) Arrays.copyOf(c0465oArr, c0465oArr.length);
        c0465oArr2[i] = c0465oArr2[i].o(uri, i2);
        return new o(this.m0, c0465oArr2, this.mm, this.mn);
    }

    @CheckResult
    private o o(int i) {
        C0465o[] c0465oArr = this.mo;
        C0465o[] c0465oArr2 = (C0465o[]) Arrays.copyOf(c0465oArr, c0465oArr.length);
        c0465oArr2[i] = c0465oArr2[i].m();
        return new o(this.m0, c0465oArr2, this.mm, this.mn);
    }

    @CheckResult
    public final o o(long[][] jArr) {
        C0465o[] c0465oArr = this.mo;
        C0465o[] c0465oArr2 = (C0465o[]) Arrays.copyOf(c0465oArr, c0465oArr.length);
        for (int i = 0; i < this.on; i++) {
            c0465oArr2[i] = c0465oArr2[i].o(jArr[i]);
        }
        return new o(this.m0, c0465oArr2, this.mm, this.mn);
    }
}
