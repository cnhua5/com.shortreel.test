package com.bytedance.sdk.openadsdk.zu;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class tw extends hie {
    public tw(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public void fxn(Context context) {
        int iKg = wc.kg(context, 10.0f);
        int iKg2 = wc.kg(context, 16.0f);
        int iKg3 = wc.kg(context, 15.0f);
        int iKg4 = wc.kg(context, 20.0f);
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        sgVar.setLayoutParams(layoutParams);
        addView(sgVar);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVarRb = rb(context);
        this.fxn = gffVarRb;
        gffVarRb.setId(xdg.oox);
        this.fxn.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        sgVar.addView(this.fxn);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVarBh = bh(context);
        this.kg = hmVarBh;
        hmVarBh.setId(xdg.vkm);
        this.kg.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        sgVar.addView(this.kg);
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar2 = new com.bytedance.sdk.openadsdk.core.bh.sg(context);
        int i = xdg.yx;
        sgVar2.setId(i);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, wc.kg(context, 60.0f));
        layoutParams2.addRule(12);
        layoutParams2.rightMargin = iKg3;
        layoutParams2.leftMargin = iKg3;
        layoutParams2.bottomMargin = iKg3;
        layoutParams2.setMarginEnd(iKg3);
        layoutParams2.setMarginStart(iKg3);
        sgVar2.setBackgroundColor(Color.parseColor("#26000000"));
        sgVar2.setLayoutParams(layoutParams2);
        sgVar.addView(sgVar2);
        rmu rmuVarSg = sg(context);
        this.gff = rmuVarSg;
        int i2 = xdg.oot;
        rmuVarSg.setId(i2);
        int iKg5 = wc.kg(context, 50.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iKg5, iKg5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.gff.setLayoutParams(layoutParams3);
        sgVar2.addView(this.gff);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarKg = kg(context);
        this.hm = twVarKg;
        twVarKg.setId(xdg.hx);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.leftMargin = iKg4;
        layoutParams4.setMarginStart(iKg4);
        layoutParams4.addRule(1, i2);
        layoutParams4.addRule(17, i2);
        this.hm.setLayoutParams(layoutParams4);
        sgVar2.addView(this.hm);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarHm = hm(context);
        this.bh = twVarHm;
        twVarHm.setId(xdg.uz);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(wc.kg(context, 100.0f), wc.kg(context, 30.0f));
        layoutParams5.addRule(21);
        layoutParams5.addRule(11);
        layoutParams5.addRule(15);
        layoutParams5.rightMargin = iKg;
        layoutParams5.setMarginEnd(iKg);
        this.bh.setLayoutParams(layoutParams5);
        sgVar2.addView(this.bh);
        View viewTw = tw(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(2, i);
        layoutParams6.leftMargin = iKg2;
        layoutParams6.bottomMargin = iKg;
        viewTw.setLayoutParams(layoutParams6);
        sgVar.addView(viewTw);
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public com.bytedance.sdk.openadsdk.core.bh.tw hm(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVarHm = super.hm(context);
        twVarHm.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_download_corner_bg"));
        twVarHm.setTextSize(2, 15.0f);
        return twVarHm;
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public com.bytedance.sdk.openadsdk.core.bh.tw kg(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVarKg = super.kg(context);
        twVarKg.setGravity(16);
        twVarKg.setMaxWidth(wc.kg(context, 250.0f));
        twVarKg.setTextColor(-1);
        twVarKg.setTextSize(2, 17.0f);
        twVarKg.setText("APP NAME");
        return twVarKg;
    }

    public tw(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public tw(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
