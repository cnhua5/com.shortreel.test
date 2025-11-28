package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class ums extends sg implements com.bytedance.sdk.component.adexpress.dynamic.gff {
    private int dx;
    private int[] fxn;
    private int kg;

    public ums(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public void bh() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f19960sg, this.tw);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff
    @SuppressLint({"SetTextI18n"})
    public void fxn(CharSequence charSequence, boolean z, int i, boolean z2) {
        String strFxn = com.bytedance.sdk.component.utils.jz.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), "tt_reward_screen_skip_tx");
        if (i == 0) {
            this.ckl.setVisibility(0);
            ((TextView) this.ckl).setText("| ".concat(String.valueOf(strFxn)));
            this.ckl.measure(-2, -2);
            this.fxn = new int[]{this.ckl.getMeasuredWidth() + 1, this.ckl.getMeasuredHeight()};
            View view = this.ckl;
            int[] iArr = this.fxn;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) this.ckl).setGravity(17);
            ((TextView) this.ckl).setIncludeFontPadding(false);
            fxn();
            this.ckl.setPadding(this.mvp.gff(), this.kg, this.mvp.hm(), this.dx);
        }
        requestLayout();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.sg, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        super.jq();
        ((TextView) this.ckl).setText("");
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.ckl).getText())) {
            setMeasuredDimension(0, this.tw);
        } else {
            setMeasuredDimension(this.f19960sg, this.tw);
        }
    }

    private void fxn() {
        int iFxn = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.rb());
        this.kg = ((this.tw - iFxn) / 2) - this.mvp.fxn();
        this.dx = 0;
    }
}
