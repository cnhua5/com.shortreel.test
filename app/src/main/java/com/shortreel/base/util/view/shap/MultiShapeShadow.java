package com.shortreel.base.util.view.shap;

import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import com.shortreel.drama.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/shortreel/base/util/view/shap/MultiShapeShadow;", "", "Landroid/content/res/TypedArray;", "typedArray", "<init>", "(Landroid/content/res/TypedArray;)V", "", "oOooOęoOooOၑę", "()I", "", "oOoooĚoOoooюĚ", "()Z", "Landroid/graphics/Paint;", "oOoOŞoOoO๓Ş", "()Landroid/graphics/Paint;", "I", "mShadowSize", "shadowColor", "Landroid/graphics/BlurMaskFilter$Blur;", "Landroid/graphics/BlurMaskFilter$Blur;", "blurStyle", "oOOooşoOOooವş", "Landroid/graphics/Paint;", "mPaint", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MultiShapeShadow {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public Paint mPaint;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final BlurMaskFilter.Blur blurStyle;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public int mShadowSize;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public int shadowColor;

    public MultiShapeShadow(TypedArray typedArray) {
        Intrinsics.checkNotNullParameter(typedArray, "typedArray");
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.OUTER;
        this.blurStyle = blur;
        this.shadowColor = typedArray.getColor(R$styleable.DesertShapeText_view_shadow_color, this.shadowColor);
        this.mShadowSize = (int) typedArray.getDimension(R$styleable.DesertShapeText_view_shadow_size, this.mShadowSize);
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setColor(this.shadowColor);
        if (this.mShadowSize > 0) {
            this.mPaint.setMaskFilter(new BlurMaskFilter(this.mShadowSize, blur));
        }
        this.mPaint.setColor(this.shadowColor);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from getter */
    public final Paint getMPaint() {
        return this.mPaint;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from getter */
    public final int getMShadowSize() {
        return this.mShadowSize;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean m12446oOooooOooo() {
        return this.mShadowSize > 0;
    }
}
