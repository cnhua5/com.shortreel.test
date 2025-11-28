package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.memory.BitmapCounterProvider;
import com.facebook.imagepipeline.platform.PlatformDecoder;
import com.facebook.soloader.O00ooO00oo;
import p215o0o0Oo0o0O.oOoOoOoO;
import p278oOoOOoOoOO.C6537oOooooOooo;

@oOoOoOoO
/* loaded from: classes4.dex */
public abstract class DalvikPurgeableDecoder implements PlatformDecoder {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final byte[] f9115oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6537oOooooOooo f9116oOooOoOooO = BitmapCounterProvider.m7644oOooOoOooO();

    @O00ooO00oo
    public static class OreoUtils {
        private OreoUtils() {
        }
    }

    static {
        AbstractC4657oOooOoOooO.m7679oOooOoOooO();
        f9115oOooooOooo = new byte[]{-1, -39};
    }

    @oOoOoOoO
    private static native void nativePinBitmap(Bitmap bitmap);
}
