package p049O0oO0o;

import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.primitives.O00ooO00oo;
import com.ss.ttm.player.MediaPlayer;
import java.math.RoundingMode;

/* renamed from: O0oɣO0oѶɣ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final byte[] f1306oOooOoOooO = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int[] f1307oOooooOooo = {1, 10, 100, 1000, 10000, 100000, 1000000, DefaultEncoderProfilesProvider.DEFAULT_VIDEO_BITRATE_FHD, 100000000, 1000000000};

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int[] f1305oOoOoOoO = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final int[] f1304oOOoooOOoo = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final int[] f1303O000oO000o = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_COUNT, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    /* renamed from: O0oɣO0oѶɣ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f1308oOooOoOooO;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f1308oOooOoOooO = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1308oOooOoOooO[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1308oOooOoOooO[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1308oOooOoOooO[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1308oOooOoOooO[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1308oOooOoOooO[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1308oOooOoOooO[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1308oOooOoOooO[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static int m1079oOOoooOOoo(int i, int i2) {
        return O00ooO00oo.m11175O0o0OO0o0O(i * i2);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m1080oOoOoOoO(int i, int i2) {
        return O00ooO00oo.m11175O0o0OO0o0O(i + i2);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m1081oOooOoOooO(int i, int i2) {
        return Math.addExact(i, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m1082oOooooOooo(int i, int i2, RoundingMode roundingMode) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(roundingMode);
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 == 0) {
            return i3;
        }
        int i5 = ((i ^ i2) >> 31) | 1;
        switch (oOooOoOooO.f1308oOooOoOooO[roundingMode.ordinal()]) {
            case 1:
                O000oO000o.m1071oOOoooOOoo(i4 == 0);
                return i3;
            case 2:
                return i3;
            case 3:
                if (i5 >= 0) {
                    return i3;
                }
                return i3 + i5;
            case 4:
                return i3 + i5;
            case 5:
                if (i5 <= 0) {
                    return i3;
                }
                return i3 + i5;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i4);
                int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i3 & 1) != 0))) {
                            return i3;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i3;
                }
                return i3 + i5;
            default:
                throw new AssertionError();
        }
    }
}
