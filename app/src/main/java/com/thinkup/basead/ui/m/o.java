package com.thinkup.basead.ui.m;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public final class o extends Drawable {
    Paint o = new Paint();

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        canvas.drawColor(-13750739);
        if (canvas.getHeight() <= 0 || canvas.getWidth() <= 0) {
            return;
        }
        float fMax = Math.max(canvas.getHeight(), canvas.getWidth()) / 2;
        this.o.setShader(new RadialGradient(canvas.getWidth() / 2, canvas.getHeight() / 2, fMax, -1, 0, Shader.TileMode.CLAMP));
        canvas.drawCircle(canvas.getWidth() / 2, canvas.getHeight() / 2, fMax, this.o);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
