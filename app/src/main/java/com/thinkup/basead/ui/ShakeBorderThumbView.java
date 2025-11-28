package com.thinkup.basead.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import com.thinkup.basead.m.oo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public class ShakeBorderThumbView extends BaseShakeView {
    TextView n0;

    public ShakeBorderThumbView(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.BaseShakeView
    public void o() {
        setOrientation(0);
        setGravity(17);
        setClipToPadding(false);
        setBackgroundResource(o0o.o(o0n.m().on(), "myoffer_bg_shake_border_thumb", mn.n));
        LayoutInflater.from(getContext()).inflate(o0(), (ViewGroup) this, true);
        int iO = o0o.o(getContext(), 10.0f);
        int iO2 = o0o.o(getContext(), 10.0f);
        int iO3 = o0o.o(getContext(), 6.0f);
        setPadding(iO, iO3, iO2, iO3);
        this.o = (ImageView) findViewById(o0o.o(o0n.m().on(), "myoffer_splash_shake_border_img", "id"));
        this.n0 = (TextView) findViewById(o0o.o(o0n.m().on(), "myoffer_splash_shake_hint_text", "id"));
    }

    public int o0() {
        return o0o.o(getContext(), "myoffer_shake_border_thumb", "layout");
    }

    @Override // com.thinkup.basead.ui.BaseShakeView
    public void setShakeSetting(oon oonVar, int i) {
        super.setShakeSetting(oonVar, i);
        if (this.n0 != null) {
            if (TextUtils.isEmpty(this.m0)) {
                this.n0.setText(oo.o(getContext(), i));
            } else {
                this.n0.setText(this.m0);
            }
        }
    }

    public ShakeBorderThumbView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ShakeBorderThumbView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public ShakeBorderThumbView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
