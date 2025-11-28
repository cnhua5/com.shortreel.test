package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p215o0o0Oo0o0O.oOoOoOoO;

@oOoOoOoO
/* loaded from: classes4.dex */
public class Bitmaps {
    static {
        AbstractC4657oOooOoOooO.m7679oOooOoOooO();
    }

    @oOoOoOoO
    public static void copyBitmap(Bitmap bitmap, Bitmap bitmap2) {
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(bitmap2.getConfig() == bitmap.getConfig()));
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(bitmap.isMutable()));
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(bitmap.getWidth() == bitmap2.getWidth()));
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(bitmap.getHeight() == bitmap2.getHeight()));
        nativeCopyBitmap(bitmap, bitmap.getRowBytes(), bitmap2, bitmap2.getRowBytes(), bitmap.getHeight());
    }

    @oOoOoOoO
    private static native void nativeCopyBitmap(Bitmap bitmap, int i, Bitmap bitmap2, int i2, int i3);
}
