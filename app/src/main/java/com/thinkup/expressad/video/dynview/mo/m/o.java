package com.thinkup.expressad.video.dynview.mo.m;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.thinkup.expressad.foundation.m0.oom;

/* loaded from: classes7.dex */
public final class o {
    private static void o(View view, String str, String str2) {
        if (view != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor(str2));
            gradientDrawable.setCornerRadius(oom.m(view.getContext(), 12.0f));
            gradientDrawable.setStroke(oom.m(view.getContext(), 1.0f), Color.parseColor(str));
            view.setBackgroundDrawable(gradientDrawable);
        }
    }

    public static void o(View view, float f, float f2, String str, String[] strArr, GradientDrawable.Orientation orientation) {
        if (view != null) {
            int[] iArr = new int[2];
            for (int i = 0; i < 2; i++) {
                iArr[i] = Color.parseColor(strArr[i]);
            }
            GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
            gradientDrawable.setCornerRadius(oom.m(view.getContext(), f2));
            gradientDrawable.setStroke(oom.m(view.getContext(), f), Color.parseColor(str));
            view.setBackgroundDrawable(gradientDrawable);
        }
    }
}
