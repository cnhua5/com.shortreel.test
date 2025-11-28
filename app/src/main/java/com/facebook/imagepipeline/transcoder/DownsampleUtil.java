package com.facebook.imagepipeline.transcoder;

import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p222o0oO0o0oO0.oOooOoOooO;
import p273oOo00oOo00.O0OOoO0OOo;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/facebook/imagepipeline/transcoder/DownsampleUtil;", "", "<init>", "()V", "Lcom/facebook/imagepipeline/common/RotationOptions;", "rotationOptions", "Lcom/facebook/imagepipeline/common/ResizeOptions;", "resizeOptions", "LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "encodedImage", "", "maxBitmapDimension", "oOoooĚoOoooюĚ", "(Lcom/facebook/imagepipeline/common/RotationOptions;Lcom/facebook/imagepipeline/common/ResizeOptions;LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;I)I", "pixelSize", "maxBitmapSizeInBytes", "oOoOŞoOoO๓Ş", "(LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;II)I", "", "oOooOęoOooOၑę", "(Lcom/facebook/imagepipeline/common/RotationOptions;Lcom/facebook/imagepipeline/common/ResizeOptions;LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;)F", "ratio", "O000oŠO000o͗Š", "(F)I", "O00ooťO00ooӂť", "oOOooşoOOooವş", "(Lcom/facebook/imagepipeline/common/RotationOptions;LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;)I", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DownsampleUtil {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final DownsampleUtil f9300oOooOoOooO = new DownsampleUtil();

    private DownsampleUtil() {
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final int m7849O000oO000o(float ratio) {
        if (ratio > 0.6666667f) {
            return 1;
        }
        int i = 2;
        while (true) {
            double d = i;
            if ((1.0d / d) + ((1.0d / (Math.pow(d, 2.0d) - d)) * 0.33333334f) <= ratio) {
                return i - 1;
            }
            i++;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final int m7850O00ooO00oo(float ratio) {
        if (ratio > 0.6666667f) {
            return 1;
        }
        int i = 2;
        while (true) {
            int i2 = i * 2;
            double d = 1.0d / i2;
            if (d + (0.33333334f * d) <= ratio) {
                return i;
            }
            i = i2;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int m7851oOoOoOoO(O0OOoO0OOo encodedImage, int pixelSize, int maxBitmapSizeInBytes) {
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        int iM18135OoOO0OoOO0 = encodedImage.m18135OoOO0OoOO0();
        while ((((encodedImage.getWidth() * encodedImage.getHeight()) * pixelSize) / iM18135OoOO0OoOO0) / iM18135OoOO0OoOO0 > maxBitmapSizeInBytes) {
            iM18135OoOO0OoOO0 *= 2;
        }
        return iM18135OoOO0OoOO0;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final float m7852oOooOoOooO(RotationOptions rotationOptions, ResizeOptions resizeOptions, O0OOoO0OOo encodedImage) {
        Intrinsics.checkNotNullParameter(rotationOptions, "rotationOptions");
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        if (!O0OOoO0OOo.m18122OooOoOooOo(encodedImage)) {
            throw new IllegalStateException("Check failed.");
        }
        if (resizeOptions == null || resizeOptions.height <= 0 || resizeOptions.width <= 0 || encodedImage.getWidth() == 0 || encodedImage.getHeight() == 0) {
            return 1.0f;
        }
        int iM7854oOOoooOOoo = f9300oOooOoOooO.m7854oOOoooOOoo(rotationOptions, encodedImage);
        boolean z = iM7854oOOoooOOoo == 90 || iM7854oOOoooOOoo == 270;
        int height = z ? encodedImage.getHeight() : encodedImage.getWidth();
        int width = z ? encodedImage.getWidth() : encodedImage.getHeight();
        float f = resizeOptions.width / height;
        float f2 = resizeOptions.height / width;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f, f2);
        oOooOoOooO.m17239O0oOoO0oOo("DownsampleUtil", "Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f", Integer.valueOf(resizeOptions.width), Integer.valueOf(resizeOptions.height), Integer.valueOf(height), Integer.valueOf(width), Float.valueOf(f), Float.valueOf(f2), Float.valueOf(fCoerceAtLeast));
        return fCoerceAtLeast;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int m7853oOooooOooo(RotationOptions rotationOptions, ResizeOptions resizeOptions, O0OOoO0OOo encodedImage, int maxBitmapDimension) {
        Intrinsics.checkNotNullParameter(rotationOptions, "rotationOptions");
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        if (!O0OOoO0OOo.m18122OooOoOooOo(encodedImage)) {
            return 1;
        }
        float fM7852oOooOoOooO = m7852oOooOoOooO(rotationOptions, resizeOptions, encodedImage);
        int iM7850O00ooO00oo = encodedImage.m18131Oo0OOOo0OO() == DefaultImageFormats.JPEG ? m7850O00ooO00oo(fM7852oOooOoOooO) : m7849O000oO000o(fM7852oOooOoOooO);
        int iMax = Math.max(encodedImage.getHeight(), encodedImage.getWidth());
        float f = resizeOptions != null ? resizeOptions.maxBitmapDimension : maxBitmapDimension;
        while (iMax / iM7850O00ooO00oo > f) {
            iM7850O00ooO00oo = encodedImage.m18131Oo0OOOo0OO() == DefaultImageFormats.JPEG ? iM7850O00ooO00oo * 2 : iM7850O00ooO00oo + 1;
        }
        return iM7850O00ooO00oo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int m7854oOOoooOOoo(RotationOptions rotationOptions, O0OOoO0OOo encodedImage) {
        if (!rotationOptions.m7535oOoOoOoO()) {
            return 0;
        }
        int iM18134OoO0OOoO0O = encodedImage.m18134OoO0OOoO0O();
        if (iM18134OoO0OOoO0O == 0 || iM18134OoO0OOoO0O == 90 || iM18134OoO0OOoO0O == 180 || iM18134OoO0OOoO0O == 270) {
            return iM18134OoO0OOoO0O;
        }
        throw new IllegalStateException("Check failed.");
    }
}
