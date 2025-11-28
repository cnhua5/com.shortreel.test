package p049O0oO0o;

import androidx.camera.video.AudioStats;
import java.math.RoundingMode;

/* renamed from: O0oɣO0oѶɣ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC1028oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final double f1309oOooOoOooO = Math.log(2.0d);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final double[] f1310oOooooOooo = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* renamed from: O0oɣO0oѶɣ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static /* synthetic */ class C0011oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f1311oOooOoOooO;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f1311oOooOoOooO = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1311oOooOoOooO[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1311oOooOoOooO[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1311oOooOoOooO[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1311oOooOoOooO[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1311oOooOoOooO[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1311oOooOoOooO[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1311oOooOoOooO[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static double m1083O000oO000o(double d, RoundingMode roundingMode) {
        if (!AbstractC1029oOooooOooo.m1092oOooooOooo(d)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (C0011oOooOoOooO.f1311oOooOoOooO[roundingMode.ordinal()]) {
            case 1:
                O000oO000o.m1071oOOoooOOoo(m1088oOooooOooo(d));
                return d;
            case 2:
                return (d >= AudioStats.AUDIO_AMPLITUDE_NONE || m1088oOooooOooo(d)) ? d : ((long) d) - 1;
            case 3:
                return (d <= AudioStats.AUDIO_AMPLITUDE_NONE || m1088oOooooOooo(d)) ? d : ((long) d) + 1;
            case 4:
                return d;
            case 5:
                if (m1088oOooooOooo(d)) {
                    return d;
                }
                return ((long) d) + (d > AudioStats.AUDIO_AMPLITUDE_NONE ? 1 : -1);
            case 6:
                return Math.rint(d);
            case 7:
                double dRint = Math.rint(d);
                return Math.abs(d - dRint) == 0.5d ? d + Math.copySign(0.5d, d) : dRint;
            case 8:
                double dRint2 = Math.rint(d);
                return Math.abs(d - dRint2) == 0.5d ? d : dRint2;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static long m1084O00ooO00oo(double d, RoundingMode roundingMode) {
        double dM1083O000oO000o = m1083O000oO000o(d, roundingMode);
        O000oO000o.m1073oOooOoOooO(((-9.223372036854776E18d) - dM1083O000oO000o < 1.0d) & (dM1083O000oO000o < 9.223372036854776E18d), d, roundingMode);
        return (long) dM1083O000oO000o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m1085oOOoooOOoo(double r5, java.math.RoundingMode r7) {
        /*
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L10
            boolean r0 = p049O0oO0o.AbstractC1029oOooooOooo.m1092oOooooOooo(r5)
            if (r0 == 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            java.lang.String r3 = "x must be positive and finite"
            com.google.common.base.AbstractC5159O0oOOO0oOO.m10686O000oO000o(r0, r3)
            int r0 = java.lang.Math.getExponent(r5)
            boolean r3 = p049O0oO0o.AbstractC1029oOooooOooo.m1090oOoOoOoO(r5)
            if (r3 != 0) goto L2a
            r0 = 4841369599423283200(0x4330000000000000, double:4.503599627370496E15)
            double r5 = r5 * r0
            int r5 = m1085oOOoooOOoo(r5, r7)
            int r5 = r5 + (-52)
            return r5
        L2a:
            int[] r3 = p049O0oO0o.AbstractC1028oOooOoOooO.C0011oOooOoOooO.f1311oOooOoOooO
            int r7 = r7.ordinal()
            r7 = r3[r7]
            switch(r7) {
                case 1: goto L61;
                case 2: goto L68;
                case 3: goto L5a;
                case 4: goto L52;
                case 5: goto L48;
                case 6: goto L3b;
                case 7: goto L3b;
                case 8: goto L3b;
                default: goto L35;
            }
        L35:
            java.lang.AssertionError r5 = new java.lang.AssertionError
            r5.<init>()
            throw r5
        L3b:
            double r5 = p049O0oO0o.AbstractC1029oOooooOooo.m1089oOOoooOOoo(r5)
            double r5 = r5 * r5
            r3 = 4611686018427387904(0x4000000000000000, double:2.0)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 <= 0) goto L68
            r1 = r2
            goto L68
        L48:
            if (r0 < 0) goto L4b
            r1 = r2
        L4b:
            boolean r5 = m1086oOoOoOoO(r5)
        L4f:
            r5 = r5 ^ r2
            r1 = r1 & r5
            goto L68
        L52:
            if (r0 >= 0) goto L55
            r1 = r2
        L55:
            boolean r5 = m1086oOoOoOoO(r5)
            goto L4f
        L5a:
            boolean r5 = m1086oOoOoOoO(r5)
            r1 = r5 ^ 1
            goto L68
        L61:
            boolean r5 = m1086oOoOoOoO(r5)
            p049O0oO0o.O000oO000o.m1071oOOoooOOoo(r5)
        L68:
            if (r1 == 0) goto L6b
            int r0 = r0 + r2
        L6b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p049O0oO0o.AbstractC1028oOooOoOooO.m1085oOOoooOOoo(double, java.math.RoundingMode):int");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m1086oOoOoOoO(double d) {
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE && AbstractC1029oOooooOooo.m1092oOooooOooo(d)) {
            long jM1091oOooOoOooO = AbstractC1029oOooooOooo.m1091oOooOoOooO(d);
            if ((jM1091oOooOoOooO & (jM1091oOooOoOooO - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m1087oOooOoOooO(double d, double d2, double d3) {
        O000oO000o.m1074oOooooOooo("tolerance", d3);
        if (Math.copySign(d - d2, 1.0d) <= d3 || d == d2) {
            return true;
        }
        return Double.isNaN(d) && Double.isNaN(d2);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m1088oOooooOooo(double d) {
        if (AbstractC1029oOooooOooo.m1092oOooooOooo(d)) {
            return d == AudioStats.AUDIO_AMPLITUDE_NONE || 52 - Long.numberOfTrailingZeros(AbstractC1029oOooooOooo.m1091oOooOoOooO(d)) <= Math.getExponent(d);
        }
        return false;
    }
}
