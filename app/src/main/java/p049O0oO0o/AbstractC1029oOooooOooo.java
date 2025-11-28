package p049O0oO0o;

import com.google.common.base.AbstractC5159O0oOOO0oOO;

/* renamed from: O0oɣO0oѶɣ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC1029oOooooOooo {
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static double m1089oOOoooOOoo(double d) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(d) & 4503599627370495L) | 4607182418800017408L);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m1090oOoOoOoO(double d) {
        return Math.getExponent(d) >= -1022;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static long m1091oOooOoOooO(double d) {
        AbstractC5159O0oOOO0oOO.m10686O000oO000o(m1092oOooooOooo(d), "not a normal value");
        int exponent = Math.getExponent(d);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m1092oOooooOooo(double d) {
        return Math.getExponent(d) <= 1023;
    }
}
