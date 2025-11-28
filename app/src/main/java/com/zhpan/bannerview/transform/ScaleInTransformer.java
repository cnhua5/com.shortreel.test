package com.zhpan.bannerview.transform;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes8.dex */
public class ScaleInTransformer implements ViewPager2.PageTransformer {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final float f15367oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean f15368oOooooOooo;

    public ScaleInTransformer(float f, boolean z) {
        this.f15367oOooOoOooO = f;
        this.f15368oOooooOooo = z;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View view, float f) {
        if (this.f15368oOooooOooo) {
            f = -f;
        }
        int width = view.getWidth();
        view.setPivotY(view.getHeight() / 2.0f);
        float f2 = width;
        view.setPivotX(f2 / 2.0f);
        if (f < -1.0f) {
            view.setScaleX(this.f15367oOooOoOooO);
            view.setScaleY(this.f15367oOooOoOooO);
            view.setPivotX(f2);
            return;
        }
        if (f > 1.0f) {
            view.setPivotX(0.0f);
            view.setScaleX(this.f15367oOooOoOooO);
            view.setScaleY(this.f15367oOooOoOooO);
        } else {
            if (f < 0.0f) {
                float f3 = this.f15367oOooOoOooO;
                float f4 = ((f + 1.0f) * (1.0f - f3)) + f3;
                view.setScaleX(f4);
                view.setScaleY(f4);
                view.setPivotX(f2 * (((-f) * 0.5f) + 0.5f));
                return;
            }
            float f5 = 1.0f - f;
            float f6 = this.f15367oOooOoOooO;
            float f7 = ((1.0f - f6) * f5) + f6;
            view.setScaleX(f7);
            view.setScaleY(f7);
            view.setPivotX(f2 * f5 * 0.5f);
        }
    }
}
