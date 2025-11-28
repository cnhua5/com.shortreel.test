package com.thinkup.basead.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class SplashShakeTextHintView extends ShakeTextHintView {
    public SplashShakeTextHintView(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.ShakeTextHintView
    public final int o0() {
        return o0o.o(getContext(), "myoffer_shake_text_hint_splash", "layout");
    }

    public void setTextSize(int i) {
        TextView textView = ((ShakeTextHintView) this).n0;
        if (textView != null) {
            textView.setTextSize(1, i);
        }
    }

    public SplashShakeTextHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SplashShakeTextHintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public SplashShakeTextHintView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
