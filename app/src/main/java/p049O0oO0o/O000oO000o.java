package p049O0oO0o;

import androidx.camera.video.AudioStats;
import java.math.RoundingMode;

/* renamed from: O0oɣO0oѶɣ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class O000oO000o {
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m1071oOOoooOOoo(boolean z) {
        if (!z) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static long m1072oOoOoOoO(String str, long j) {
        if (j >= 0) {
            return j;
        }
        throw new IllegalArgumentException(str + " (" + j + ") must be >= 0");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m1073oOooOoOooO(boolean z, double d, RoundingMode roundingMode) {
        if (z) {
            return;
        }
        throw new ArithmeticException("rounded value is out of range for input " + d + " and rounding mode " + roundingMode);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static double m1074oOooooOooo(String str, double d) {
        if (d >= AudioStats.AUDIO_AMPLITUDE_NONE) {
            return d;
        }
        throw new IllegalArgumentException(str + " (" + d + ") must be >= 0");
    }
}
