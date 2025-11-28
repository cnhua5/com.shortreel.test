package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p215o0o0Oo0o0O.oOoOoOoO;

@oOoOoOoO
/* loaded from: classes4.dex */
public class NativeRoundingFilter {
    static {
        AbstractC4658oOooooOooo.m7680oOooOoOooO();
    }

    @oOoOoOoO
    private static native void nativeAddRoundedCornersFilter(Bitmap bitmap, int i, int i2, int i3, int i4);

    @oOoOoOoO
    private static native void nativeToCircleFastFilter(Bitmap bitmap, boolean z);

    @oOoOoOoO
    private static native void nativeToCircleFilter(Bitmap bitmap, boolean z);

    @oOoOoOoO
    private static native void nativeToCircleWithBorderFilter(Bitmap bitmap, int i, int i2, boolean z);

    @oOoOoOoO
    public static void toCircle(Bitmap bitmap, boolean z) {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(bitmap);
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFilter(bitmap, z);
    }

    @oOoOoOoO
    public static void toCircleFast(Bitmap bitmap, boolean z) {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(bitmap);
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFastFilter(bitmap, z);
    }
}
