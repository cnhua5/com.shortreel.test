package com.kwai.network.a;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class qn extends View {
    public final Path a;
    public final Paint b;
    public boolean c;
    public boolean d;
    public sl e;

    public qn(Context context) {
        super(context);
        this.a = new Path();
        this.b = new Paint();
        this.c = false;
        this.d = true;
        this.e = new sl();
        a();
    }

    public static int a(@NonNull sl slVar) {
        return slVar.a + Math.abs(slVar.b);
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return 0;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return 0;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c) {
            this.c = false;
            a(i3 - i, i4 - i2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (getBackground() == null || this.d || this.c) {
            this.c = false;
            a(i, i2);
        }
    }

    public void setInvalidateShadowOnSizeChanged(boolean z) {
        this.d = z;
    }

    public void setShadow(@Nullable sl slVar) {
        if (slVar != null) {
            this.e = slVar;
            int iAbs = slVar.a + Math.abs(slVar.b);
            int iAbs2 = slVar.a + Math.abs(slVar.c);
            setPaddingRelative(iAbs, iAbs2, iAbs, iAbs2);
            this.c = true;
            requestLayout();
            invalidate();
        }
    }

    public final void a() {
        this.b.setAntiAlias(true);
        this.b.setStyle(Paint.Style.FILL);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r10, int r11) {
        /*
            Method dump skipped, instructions count: 191
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.qn.a(int, int):void");
    }
}
