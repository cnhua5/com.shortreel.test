package com.thinkup.expressad.widget;

import android.view.View;
import java.util.Calendar;

/* loaded from: classes7.dex */
public abstract class o implements View.OnClickListener {
    public static final int o0 = 2000;
    private long o = 0;

    public abstract void o(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis - this.o > 2000) {
            this.o = timeInMillis;
            o(view);
        }
    }
}
