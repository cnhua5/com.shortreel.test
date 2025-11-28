package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class ke extends sg implements com.bytedance.sdk.component.adexpress.dynamic.gff {
    private boolean dx;
    private boolean fxn;
    private boolean kg;

    public ke(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(twVar.hie().kg())) {
            dynamicRootView.setTimedown(this.tw);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public void bh() {
        if (!TextUtils.equals("skip-with-countdowns-video-countdown", this.rlu.hie().kg()) && !TextUtils.equals("skip-with-time-countdown", this.rlu.hie().kg())) {
            super.bh();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f19960sg, this.tw);
        layoutParams.gravity = 8388627;
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            layoutParams.leftMargin = this.jq;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff
    public void fxn(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (z2 || this.dx) {
            ((TextView) this.ckl).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z && this.zu.getRenderRequest().fxn() && com.bytedance.sdk.component.adexpress.hm.bh.kg(this.zu.getRenderRequest().hm())) {
            if (com.bytedance.sdk.component.adexpress.hm.kg()) {
                ((TextView) this.ckl).setText(i + "s");
            } else {
                ((TextView) this.ckl).setText(String.format(com.bytedance.sdk.component.utils.jz.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), "tt_reward_full_skip"), Integer.valueOf(i)));
            }
            this.fxn = true;
            return;
        }
        if (com.bytedance.sdk.component.adexpress.hm.kg() && !"open_ad".equals(this.zu.getRenderRequest().hm()) && this.zu.getRenderRequest().fxn()) {
            this.dx = true;
            setVisibility(8);
            return;
        }
        if ("timedown".equals(this.rlu.hie().kg())) {
            ((TextView) this.ckl).setText(charSequence);
            return;
        }
        ((TextView) this.ckl).setText(((Object) charSequence) + "s");
        this.kg = true;
        if (this.fxn) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (com.bytedance.sdk.component.adexpress.dynamic.rb.dgx.kg(((TextView) this.ckl).getText() != null ? r5.toString() : "", this.mvp.rb(), true)[0] + com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.gff() + this.mvp.hm())), this.tw);
            layoutParams.gravity = 8388629;
            this.ckl.setLayoutParams(layoutParams);
            this.fxn = false;
            requestLayout();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.sg, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        super.jq();
        if (com.bytedance.sdk.component.adexpress.hm.bh.kg(this.zu.getRenderRequest().hm())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.rlu.hie().kg())) {
            ((TextView) this.ckl).setText(String.valueOf((int) Double.parseDouble(this.mvp.hie())));
            return true;
        }
        ((TextView) this.ckl).setText(((int) Double.parseDouble(this.mvp.hie())) + "s");
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.ckl).getText())) {
            setMeasuredDimension(0, this.tw);
        }
    }
}
