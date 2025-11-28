package com.bytedance.sdk.openadsdk.core.jq.fxn;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class fxn {
    @NonNull
    public static Pair<Float, Float> fxn(Window window, int i) {
        View decorView = window.getDecorView();
        float[] fArrFxn = {decorView.getWidth() - (decorView.getPaddingLeft() * 2), decorView.getHeight() - (decorView.getPaddingTop() * 2)};
        fArrFxn[0] = wc.gff(window.getContext(), fArrFxn[0]);
        float fGff = wc.gff(window.getContext(), fArrFxn[1]);
        fArrFxn[1] = fGff;
        if (fArrFxn[0] < 10.0f || fGff < 10.0f) {
            fArrFxn = fxn(window.getContext(), wc.gff(window.getContext(), wc.fxn()), i);
        }
        float fMax = Math.max(fArrFxn[0], fArrFxn[1]);
        float fMin = Math.min(fArrFxn[0], fArrFxn[1]);
        if (i == 1) {
            fArrFxn[0] = fMin;
            fArrFxn[1] = fMax;
        } else {
            fArrFxn[0] = fMax;
            fArrFxn[1] = fMin;
        }
        return new Pair<>(Float.valueOf(fArrFxn[0]), Float.valueOf(fArrFxn[1]));
    }

    public static float kg(Context context) {
        return wc.gff(context, wc.rlu(context));
    }

    private static float[] fxn(Context context, int i, int i2) {
        float fFxn = fxn(context);
        float fKg = kg(context);
        if ((i2 == 1) != (fFxn > fKg)) {
            float f = fFxn + fKg;
            fKg = f - fKg;
            fFxn = f - fKg;
        }
        if (i2 == 1) {
            fFxn -= i;
        } else {
            fKg -= i;
        }
        return new float[]{fKg, fFxn};
    }

    public static float fxn(Context context) {
        return wc.gff(context, wc.mvp(context));
    }
}
