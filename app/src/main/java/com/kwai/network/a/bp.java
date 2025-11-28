package com.kwai.network.a;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class bp {

    @NonNull
    public final q0 a;

    @NonNull
    public final View b;
    public final long c;

    @NonNull
    public final Context d;
    public boolean e = false;
    public boolean f = false;
    public float g = -1.0f;
    public float h = -1.0f;
    public float i = -1.0f;
    public float j = -1.0f;

    @Nullable
    public ValueAnimator k = null;

    public bp(@NonNull Context context, @NonNull q0 q0Var, @NonNull View view, long j) {
        this.d = context;
        this.a = q0Var;
        this.b = view;
        this.c = j;
    }

    public final void a() {
        q0 q0Var;
        c3 c3Var;
        TypeEvaluator cpVar;
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.e && this.f && (c3Var = (q0Var = this.a).c) != null) {
            c3 c3Var2 = q0Var.d;
            if (c3Var2 != null && q0Var.e != null) {
                PointF pointF = new PointF();
                float f = this.g;
                c3 c3Var3 = this.a.d;
                pointF.set(f + c3Var3.a, this.h + c3Var3.b);
                float f2 = this.i;
                q0 q0Var2 = this.a;
                c3 c3Var4 = q0Var2.e;
                float f3 = f2 + c3Var4.a;
                c3 c3Var5 = q0Var2.c;
                cpVar = new dp(pointF, new PointF(f3 + c3Var5.a, this.j + c3Var4.b + c3Var5.b));
            } else if (c3Var2 != null) {
                PointF pointF2 = new PointF();
                float f4 = this.g;
                c3 c3Var6 = this.a.d;
                pointF2.set(f4 + c3Var6.a, this.h + c3Var6.b);
                cpVar = new cp(pointF2);
            } else if (q0Var.e != null) {
                PointF pointF3 = new PointF();
                float f5 = this.i;
                q0 q0Var3 = this.a;
                c3 c3Var7 = q0Var3.e;
                float f6 = f5 + c3Var7.a;
                c3 c3Var8 = q0Var3.c;
                pointF3.set(f6 + c3Var8.a, this.j + c3Var7.b + c3Var8.b);
                cpVar = new cp(pointF3);
            } else {
                cpVar = null;
            }
            if (cpVar == null) {
                return;
            }
            PointF pointF4 = new PointF();
            pointF4.set(this.g, this.h);
            PointF pointF5 = new PointF();
            pointF5.set(this.i + aa.a(this.d, c3Var.a), this.j + aa.a(this.d, c3Var.b));
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(cpVar, pointF4, pointF5);
            this.k = valueAnimatorOfObject;
            valueAnimatorOfObject.setDuration(this.c);
            this.k.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.O0o00ŬO0o00̹Ŭ
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    this.f13146oOOoooOOoo.a(valueAnimator2);
                }
            });
            this.k.start();
        }
    }

    public void b(float f, float f2, float f3, float f4) {
        this.e = true;
        this.g = f;
        this.h = f2;
        a();
    }

    public void a(float f, float f2, float f3, float f4) {
        this.f = true;
        this.i = f;
        this.j = f2;
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        PointF pointF = (PointF) valueAnimator.getAnimatedValue();
        this.b.setX((int) pointF.x);
        this.b.setY((int) pointF.y);
    }
}
