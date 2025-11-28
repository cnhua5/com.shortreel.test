package com.thinkup.basead.ui.guidetoclickv2.picverify;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* loaded from: classes7.dex */
public abstract class o {
    protected Context o;

    public o(Context context) {
        this.o = context;
    }

    private Context n() {
        return this.o;
    }

    public abstract Paint m();

    public n m(int i, int i2, int i3) {
        return o(i, i2, i3);
    }

    public abstract Paint o();

    public abstract Path o(int i);

    public abstract n o(int i, int i2, int i3);

    public void o(Context context, Canvas canvas, Path path) {
    }
}
