package com.thinkup.basead.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.RequiresApi;
import com.thinkup.basead.m.oo;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class SplashBottomShakeTextHintView extends ShakeTextHintView {
    public SplashBottomShakeTextHintView(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.ShakeTextHintView, com.thinkup.basead.ui.BaseShakeView
    public final void o() {
        super.o();
        setOrientation(1);
        setGravity(1);
    }

    @Override // com.thinkup.basead.ui.ShakeTextHintView
    public final int o0() {
        return o0o.o(getContext(), "myoffer_shake_text_hint_splash_bottom", "layout");
    }

    @Override // com.thinkup.basead.ui.ShakeTextHintView, com.thinkup.basead.ui.BaseShakeView
    public void setShakeSetting(oon oonVar, int i) {
        super.setShakeSetting(oonVar, i);
        if (((ShakeTextHintView) this).n0 != null) {
            if (TextUtils.isEmpty(this.m0)) {
                ((ShakeTextHintView) this).n0.setText(oo.o(getContext(), i));
            } else {
                ((ShakeTextHintView) this).n0.setText(this.m0);
            }
        }
    }

    public SplashBottomShakeTextHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SplashBottomShakeTextHintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public SplashBottomShakeTextHintView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
