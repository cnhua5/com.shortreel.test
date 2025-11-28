package com.bytedance.sdk.component.jq;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes3.dex */
public abstract class gff implements View.OnTouchListener {
    private ViewConfiguration fxn;
    private int kg = -1;

    public abstract void fxn(View.OnTouchListener onTouchListener);

    public boolean fxn(float f, float f2, float f3, float f4, Context context) {
        if (this.fxn == null) {
            this.fxn = ViewConfiguration.get(context);
        }
        if (this.kg == -1) {
            this.kg = this.fxn.getScaledTouchSlop();
        }
        return Math.abs(f - f3) <= ((float) this.kg) && Math.abs(f2 - f4) <= ((float) this.kg);
    }
}
