package p092OOooOOoo;

import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: OOooȹOOooપȹ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOOoooOOoo {

    /* renamed from: OOooȹOOooપȹ.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1134oOooooOooo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final int[] f2587O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final long f2588O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final long[] f2589oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f2590oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final long[] f2591oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int[] f2592oOooooOooo;

        public C1134oOooooOooo(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
            this.f2591oOooOoOooO = jArr;
            this.f2592oOooooOooo = iArr;
            this.f2590oOoOoOoO = i;
            this.f2589oOOoooOOoo = jArr2;
            this.f2587O000oO000o = iArr2;
            this.f2588O00ooO00oo = j;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C1134oOooooOooo m2017oOooOoOooO(int i, long[] jArr, int[] iArr, long j) {
        int i2 = 8192 / i;
        int iM17591O0o0OO0o0O = 0;
        for (int i3 : iArr) {
            iM17591O0o0OO0o0O += AbstractC6462OooOoOooOo.m17591O0o0OO0o0O(i3, i2);
        }
        long[] jArr2 = new long[iM17591O0o0OO0o0O];
        int[] iArr2 = new int[iM17591O0o0OO0o0O];
        long[] jArr3 = new long[iM17591O0o0OO0o0O];
        int[] iArr3 = new int[iM17591O0o0OO0o0O];
        int i4 = 0;
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            long j2 = jArr[i6];
            while (i7 > 0) {
                int iMin = Math.min(i2, i7);
                jArr2[i5] = j2;
                int i8 = i * iMin;
                iArr2[i5] = i8;
                iMax = Math.max(iMax, i8);
                jArr3[i5] = i4 * j;
                iArr3[i5] = 1;
                j2 += iArr2[i5];
                i4 += iMin;
                i7 -= iMin;
                i5++;
            }
        }
        return new C1134oOooooOooo(jArr2, iArr2, iMax, jArr3, iArr3, j * i4);
    }
}
