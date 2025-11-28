package com.thinkup.basead.ui.animplayerview.redpacket;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.Random;

/* loaded from: classes7.dex */
public final class o {
    public float m;
    private Bitmap n;
    public float o;
    private int o0;
    private float om;
    private float on;
    private int oo;

    public o(Context context, Bitmap bitmap, double d, double d2, int i) {
        i = i == 0 ? Math.min(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels) : i;
        double dNextInt = (new Random().nextInt(6) + (d * 100.0d)) / 100.0d;
        if (dNextInt >= d && dNextInt <= d2) {
            d2 = dNextInt;
        }
        Log.d("RedPacketBean", "widthScale: ".concat(String.valueOf(d2)));
        int i2 = (int) (i * d2);
        this.o0 = i2;
        int height = (i2 * bitmap.getHeight()) / bitmap.getWidth();
        this.oo = height;
        try {
            this.n = Bitmap.createScaledBitmap(bitmap, this.o0, height, true);
        } catch (Exception e) {
            Log.e("RedPacketBean", "createScaledBitmap failed: " + e.getMessage());
        }
        this.om = 400.0f;
        this.on = (new Random().nextFloat() * 30.0f) - 15.0f;
    }

    private float om() {
        return this.om;
    }

    public final int m() {
        return this.o0;
    }

    public final Bitmap n() {
        return this.n;
    }

    public final int o() {
        return this.oo;
    }

    public final void o0() {
        Bitmap bitmap = this.n;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.n.recycle();
        this.n = null;
    }

    public final float oo() {
        return this.on;
    }
}
