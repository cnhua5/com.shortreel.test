package p315ooOOooOO;

import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;

/* renamed from: ooOOˡooOOႋˡ.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC6666O0o0OO0o0O {

    /* renamed from: ooOOˡooOOႋˡ.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f19042oOooOoOooO;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f19042oOooOoOooO = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m18960oOOoooOOoo(ImageView.ScaleType scaleType) {
        return (scaleType == null || oOooOoOooO.f19042oOooOoOooO[scaleType.ordinal()] == 1) ? false : true;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m18961oOoOoOoO(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m18962oOooOoOooO(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        }
        if (f2 >= f3) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m18963oOooooOooo(int i) {
        return (i & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
    }
}
