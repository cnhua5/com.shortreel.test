package com.bytedance.adsdk.kg.fxn;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.kg.bh.rb;

/* loaded from: classes3.dex */
public class fxn extends Paint {
    public fxn() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            super.setAlpha(rb.fxn(i, 0, 255));
        } else {
            setColor((rb.fxn(i, 0, 255) << 24) | (getColor() & ViewCompat.MEASURED_SIZE_MASK));
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }

    public fxn(int i) {
        super(i);
    }

    public fxn(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public fxn(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }
}
