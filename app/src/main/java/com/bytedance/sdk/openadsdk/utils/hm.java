package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* loaded from: classes4.dex */
public class hm {

    public static class fxn implements View.OnLayoutChangeListener {
        private final Drawable fxn;
        private int gff;
        private int kg;

        public fxn(Drawable drawable) {
            this.fxn = drawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 == this.kg && i10 == this.gff) {
                return;
            }
            this.kg = i9;
            this.gff = i10;
            this.fxn.setBounds(0, 0, i9, i10);
        }
    }

    public static void fxn(ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (viewGroup == null || jzVar == null || TextUtils.isEmpty(jzVar.uhw())) {
            return;
        }
        try {
            int i = xdg.jf;
            if (viewGroup.getTag(i) != null) {
                return;
            }
            viewGroup.setTag(i, Integer.valueOf(i));
            Drawable drawableFxn = fxn(viewGroup.getResources(), jzVar);
            if (drawableFxn == null) {
                return;
            }
            viewGroup.setForeground(drawableFxn);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("add overlay fail", th.getMessage());
        }
    }

    public static void fxn(Activity activity, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (activity == null || jzVar == null || TextUtils.isEmpty(jzVar.uhw())) {
            return;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i = xdg.jf;
            if (decorView.getTag(i) != null) {
                return;
            }
            activity.getWindow().getDecorView().setTag(i, Integer.valueOf(i));
            Drawable drawableFxn = fxn(activity.getResources(), jzVar);
            if (drawableFxn == null) {
                return;
            }
            activity.getWindow().getDecorView().setForeground(drawableFxn);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("add overlay fail", th.getMessage());
        }
    }

    @Nullable
    private static Drawable fxn(Resources resources, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        try {
            String strUhw = jzVar.uhw();
            if (TextUtils.isEmpty(strUhw)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(strUhw, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }
}
