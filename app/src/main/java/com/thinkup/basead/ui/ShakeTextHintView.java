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

/* loaded from: classes7.dex */
public class ShakeTextHintView extends BaseShakeView {
    protected TextView n0;

    public ShakeTextHintView(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.BaseShakeView
    public void o() {
        setOrientation(0);
        setGravity(17);
        LayoutInflater.from(getContext()).inflate(o0(), (ViewGroup) this, true);
        int iO = o0o.o(getContext(), 4.0f);
        setPadding(iO, iO, iO, iO);
        int iO2 = o0o.o(o0n.m().on(), "myoffer_shake_text_hint_img", "id");
        int iO3 = o0o.o(o0n.m().on(), "myoffer_shake_text_hint_title", "id");
        this.o = (ImageView) findViewById(iO2);
        this.n0 = (TextView) findViewById(iO3);
    }

    public int o0() {
        return o0o.o(getContext(), "myoffer_shake_text_hint", "layout");
    }

    @Override // com.thinkup.basead.ui.BaseShakeView
    public void setShakeSetting(oon oonVar, int i) {
        super.setShakeSetting(oonVar, i);
        if (this.n0 != null) {
            if (TextUtils.isEmpty(this.om)) {
                this.n0.setText(oo.o(getContext(), i));
            } else {
                this.n0.setText(this.om);
            }
        }
    }

    public ShakeTextHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ShakeTextHintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public ShakeTextHintView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
