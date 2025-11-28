package com.kwai.network.a;

import android.animation.TypeEvaluator;
import android.graphics.PointF;
import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class dp implements TypeEvaluator<PointF> {

    @NonNull
    public final PointF a;

    @NonNull
    public final PointF b;

    @NonNull
    public final PointF c = new PointF();

    public dp(@NonNull PointF pointF, @NonNull PointF pointF2) {
        this.a = pointF;
        this.b = pointF2;
    }

    @Override // android.animation.TypeEvaluator
    public PointF evaluate(float f, PointF pointF, PointF pointF2) {
        PointF pointF3 = pointF;
        PointF pointF4 = pointF2;
        float f2 = 1.0f - f;
        PointF pointF5 = this.c;
        float f3 = f2 * f2 * f2;
        float f4 = pointF3.x * f3;
        float f5 = 3.0f * f2;
        float f6 = f2 * f5 * f;
        PointF pointF6 = this.a;
        float f7 = f4 + (pointF6.x * f6);
        float f8 = f5 * f * f;
        PointF pointF7 = this.b;
        float f9 = f * f * f;
        pointF5.x = f7 + (pointF7.x * f8) + (pointF4.x * f9);
        pointF5.y = (f3 * pointF3.y) + (f6 * pointF6.y) + (f8 * pointF7.y) + (f9 * pointF4.y);
        return pointF5;
    }
}
