package com.facebook.imagepipeline.bitmaps;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;
import p258oOOO0oOOO0.C6520oOooooOooo;
import p258oOOO0oOOO0.oOooOoOooO;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010J-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/facebook/imagepipeline/bitmaps/HoneycombBitmapFactory;", "LoOOO0ǟoOOO0ࠡǟ/oOooOęoOooOၑę;", "", "width", "height", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Landroid/graphics/Bitmap;", "oOOooşoOOooವş", "(IILandroid/graphics/Bitmap$Config;)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "O000oŠO000o͗Š", "", "oOooOęoOooOၑę", "Z", "immutableBitmapFallback", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class HoneycombBitmapFactory extends oOooOoOooO {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final String f8978oOooooOooo = HoneycombBitmapFactory.class.getSimpleName();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public boolean immutableBitmapFallback;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AbstractC6435oOooOoOooO m7527O000oO000o(int width, int height, Bitmap.Config bitmapConfig) {
        Bitmap.createBitmap(width, height, bitmapConfig);
        C6520oOooooOooo.m18060oOooOoOooO();
        throw null;
    }

    @Override // p258oOOO0oOOO0.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public AbstractC6435oOooOoOooO mo7525oOOoooOOoo(int width, int height, Bitmap.Config bitmapConfig) {
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        if (this.immutableBitmapFallback) {
            return m7527O000oO000o(width, height, bitmapConfig);
        }
        throw null;
    }
}
