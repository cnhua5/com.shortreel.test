package com.shortreel.base.util.view.shap;

import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/shortreel/base/util/view/shap/MultiShapeBorder;", "", "Landroid/content/res/TypedArray;", "typedArray", "<init>", "(Landroid/content/res/TypedArray;)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/RectF;", "rectF", "", "isShadow", "", "radiusArray", "", "oOooOęoOooOၑę", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Z[F)V", "", "borderColor", "oOoooĚoOoooюĚ", "(I)V", "", "borderSize", "oOoOŞoOoO๓Ş", "(F)V", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "borderPaint", "I", "F", "Landroid/graphics/Path;", "oOOooşoOOooವş", "Landroid/graphics/Path;", "mPath", "O000oŠO000o͗Š", "[F", "radArray", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MultiShapeBorder {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public float[] radArray;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final Path mPath;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public float borderSize;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final Paint borderPaint;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public int borderColor;

    public MultiShapeBorder(TypedArray typedArray) {
        Intrinsics.checkNotNullParameter(typedArray, "typedArray");
        Paint paint = new Paint();
        this.borderPaint = paint;
        this.mPath = new Path();
        this.borderColor = typedArray.getColor(R$styleable.DesertShapeText_view_border_color, 0);
        this.borderSize = typedArray.getDimension(R$styleable.DesertShapeText_view_border_size, 0.0f);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(this.borderColor);
        paint.setStrokeWidth(this.borderSize);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m12421oOoOoOoO(float borderSize) {
        if (borderSize <= 0.0f) {
            return;
        }
        this.borderSize = PhoneUtils.m12277oOooOoOooO(borderSize);
        this.borderPaint.setStrokeWidth(borderSize);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12422oOooOoOooO(android.graphics.Canvas r8, android.graphics.RectF r9, boolean r10, float[] r11) {
        /*
            r7 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "rectF"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "radiusArray"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            float r0 = r7.borderSize
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L17
            return
        L17:
            float[] r0 = r7.radArray
            if (r0 == 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.length
            int r2 = r11.length
            if (r0 == r2) goto L27
        L22:
            int r0 = r11.length
            float[] r0 = new float[r0]
            r7.radArray = r0
        L27:
            int r0 = r11.length
            r2 = 0
        L29:
            r3 = 2
            if (r2 >= r0) goto L43
            float[] r4 = r7.radArray
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r5 = r11[r2]
            int r6 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r6 <= 0) goto L3d
            float r6 = r7.borderSize
            float r3 = (float) r3
            float r6 = r6 / r3
            float r5 = r5 - r6
            goto L3e
        L3d:
            r5 = r1
        L3e:
            r4[r2] = r5
            int r2 = r2 + 1
            goto L29
        L43:
            android.graphics.Path r11 = r7.mPath
            r11.reset()
            if (r10 == 0) goto L57
            android.graphics.Path r10 = r7.mPath
            float[] r11 = r7.radArray
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            android.graphics.Path$Direction r0 = android.graphics.Path.Direction.CW
            r10.addRoundRect(r9, r11, r0)
            goto L78
        L57:
            android.graphics.Path r10 = r7.mPath
            android.graphics.RectF r11 = new android.graphics.RectF
            float r0 = r7.borderSize
            float r1 = (float) r3
            float r2 = r0 / r1
            float r3 = r0 / r1
            float r4 = r9.right
            float r5 = r0 / r1
            float r4 = r4 - r5
            float r9 = r9.bottom
            float r0 = r0 / r1
            float r9 = r9 - r0
            r11.<init>(r2, r3, r4, r9)
            float[] r9 = r7.radArray
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            android.graphics.Path$Direction r0 = android.graphics.Path.Direction.CW
            r10.addRoundRect(r11, r9, r0)
        L78:
            android.graphics.Path r9 = r7.mPath
            android.graphics.Paint r10 = r7.borderPaint
            r8.drawPath(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shortreel.base.util.view.shap.MultiShapeBorder.m12422oOooOoOooO(android.graphics.Canvas, android.graphics.RectF, boolean, float[]):void");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m12423oOooooOooo(int borderColor) {
        this.borderColor = borderColor;
        this.borderPaint.setColor(borderColor);
    }
}
