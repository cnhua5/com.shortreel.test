package com.shortreel.base.util.view.shap;

import android.content.res.TypedArray;
import com.shortreel.drama.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/shortreel/base/util/view/shap/MultiShapeRadius;", "", "Landroid/content/res/TypedArray;", "typedArray", "<init>", "(Landroid/content/res/TypedArray;)V", "", "leftTop", "rightTop", "rightBottom", "leftBottom", "", "oOoooĚoOoooюĚ", "(FFFF)V", "", "oOooOęoOooOၑę", "[F", "()[F", "radiusArray", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MultiShapeRadius {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final float[] radiusArray;

    public MultiShapeRadius(TypedArray typedArray) {
        Intrinsics.checkNotNullParameter(typedArray, "typedArray");
        this.radiusArray = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        int dimension = (int) typedArray.getDimension(R$styleable.DesertShapeText_view_radius, 0.0f);
        int dimension2 = (int) typedArray.getDimension(R$styleable.DesertShapeText_view_radius_LT, 0.0f);
        int dimension3 = (int) typedArray.getDimension(R$styleable.DesertShapeText_view_radius_LB, 0.0f);
        int dimension4 = (int) typedArray.getDimension(R$styleable.DesertShapeText_view_radius_RT, 0.0f);
        int dimension5 = (int) typedArray.getDimension(R$styleable.DesertShapeText_view_radius_RB, 0.0f);
        if (dimension <= 0) {
            m12442oOooooOooo(dimension2, dimension4, dimension5, dimension3);
        } else {
            float f = dimension;
            m12442oOooooOooo(f, f, f, f);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from getter */
    public final float[] getRadiusArray() {
        return this.radiusArray;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m12442oOooooOooo(float leftTop, float rightTop, float rightBottom, float leftBottom) {
        float[] fArr = this.radiusArray;
        fArr[0] = leftTop;
        fArr[1] = leftTop;
        fArr[2] = rightTop;
        fArr[3] = rightTop;
        fArr[4] = rightBottom;
        fArr[5] = rightBottom;
        fArr[6] = leftBottom;
        fArr[7] = leftBottom;
    }
}
