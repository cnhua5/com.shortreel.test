package p103Oo00Oo00;

import androidx.camera.video.AudioStats;
import java.math.BigDecimal;

/* renamed from: Oo00̥Oo00ழ̥.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class oOOoooOOoo {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static double m2193oOooOoOooO(double d, double d2, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("The scale must be a positive integer or zero");
        }
        if (d2 == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return 1.0d;
        }
        return new BigDecimal(Double.toString(d)).divide(new BigDecimal(Double.toString(d2)), i, 4).doubleValue();
    }
}
