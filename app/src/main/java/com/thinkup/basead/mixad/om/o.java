package com.thinkup.basead.mixad.om;

import android.content.Context;
import android.widget.FrameLayout;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public final class o {
    private static FrameLayout.LayoutParams o(int i) {
        return o(i, 0, 0);
    }

    public static FrameLayout.LayoutParams o(int i, int i2, int i3) {
        Context contextOn = o0n.m().on();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (i == 1) {
            layoutParams.gravity = 83;
            layoutParams.leftMargin = o0o.o(contextOn, 2.0f);
            layoutParams.bottomMargin = o0o.o(contextOn, 2.0f);
            return layoutParams;
        }
        if (i2 > 0) {
            layoutParams.width = i2;
        }
        if (i3 > 0) {
            layoutParams.height = i3;
        }
        layoutParams.gravity = 85;
        layoutParams.bottomMargin = o0o.o(contextOn, 2.0f);
        layoutParams.rightMargin = o0o.o(contextOn, 2.0f);
        return layoutParams;
    }
}
