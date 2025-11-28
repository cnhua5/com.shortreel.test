package com.facebook.imagepipeline.bitmaps;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import com.facebook.imagepipeline.memory.BitmapPool;
import com.facebook.imageutils.BitmapUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;
import p258oOOO0oOOO0.oOooOoOooO;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001J-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/facebook/imagepipeline/bitmaps/ArtBitmapFactory;", "LoOOO0ǟoOOO0ࠡǟ/oOooOęoOooOၑę;", "", "width", "height", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Landroid/graphics/Bitmap;", "oOOooşoOOooವş", "(IILandroid/graphics/Bitmap$Config;)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Lcom/facebook/imagepipeline/memory/BitmapPool;", "oOooOęoOooOၑę", "Lcom/facebook/imagepipeline/memory/BitmapPool;", "bitmapPool", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@TargetApi(21)
/* loaded from: classes4.dex */
public final class ArtBitmapFactory extends oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final BitmapPool bitmapPool;

    @Override // p258oOOO0oOOO0.oOooOoOooO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public AbstractC6435oOooOoOooO mo7525oOOoooOOoo(int width, int height, Bitmap.Config bitmapConfig) {
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        Bitmap bitmap = (Bitmap) this.bitmapPool.get(BitmapUtil.m7858O0OOoO0OOo(width, height, bitmapConfig));
        if (bitmap.getAllocationByteCount() < width * height * BitmapUtil.m7857O0O0oO0O0o(bitmapConfig)) {
            throw new IllegalStateException("Check failed.");
        }
        bitmap.reconfigure(width, height, bitmapConfig);
        throw null;
    }
}
