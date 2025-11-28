package com.bytedance.sdk.openadsdk.zu;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class bh extends hie {
    public bh(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public void fxn(Context context) {
        int iKg = wc.kg(context, 10.0f);
        int iKg2 = wc.kg(context, 5.0f);
        int iKg3 = wc.kg(context, 6.0f);
        int iKg4 = wc.kg(context, 16.0f);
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
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, wc.kg(context, 48.0f));
        layoutParams2.setMargins(iKg2, iKg2, iKg2, iKg2);
        layoutParams2.addRule(12);
        sgVar2.setBackgroundColor(Color.parseColor("#26000000"));
        sgVar2.setGravity(16);
        sgVar2.setLayoutParams(layoutParams2);
        sgVar.addView(sgVar2);
        rmu rmuVarSg = sg(context);
        this.gff = rmuVarSg;
        int i2 = xdg.oot;
        rmuVarSg.setId(i2);
        int iKg5 = wc.kg(context, 25.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iKg5, iKg5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.gff.setLayoutParams(layoutParams3);
        sgVar2.addView(this.gff);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(17, i2);
        layoutParams4.addRule(1, i2);
        rbVar.setLayoutParams(layoutParams4);
        rbVar.setGravity(16);
        rbVar.setOrientation(1);
        sgVar2.addView(rbVar);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarKg = kg(context);
        this.hm = twVarKg;
        twVarKg.setId(xdg.hx);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = iKg3;
        layoutParams5.setMarginStart(iKg3);
        this.hm.setLayoutParams(layoutParams5);
        rbVar.addView(this.hm);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarGff = gff(context);
        this.rb = twVarGff;
        twVarGff.setId(xdg.bmc);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = iKg3;
        layoutParams6.setMarginStart(iKg3);
        this.rb.setLayoutParams(layoutParams6);
        rbVar.addView(this.rb);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarHm = hm(context);
        this.bh = twVarHm;
        twVarHm.setId(xdg.uz);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(21);
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        this.bh.setLayoutParams(layoutParams7);
        int iKg6 = wc.kg(context, 4.0f);
        this.bh.setPadding(iKg6, iKg6, iKg6, iKg6);
        sgVar2.addView(this.bh);
        View viewTw = tw(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, i);
        layoutParams8.leftMargin = iKg4;
        layoutParams8.bottomMargin = iKg;
        viewTw.setLayoutParams(layoutParams8);
        sgVar.addView(viewTw);
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public com.bytedance.sdk.openadsdk.core.bh.tw gff(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVarGff = super.gff(context);
        twVarGff.setGravity(16);
        twVarGff.setMaxWidth(wc.kg(context, 53.0f));
        twVarGff.setTextColor(-1);
        twVarGff.setTextSize(2, 8.0f);
        return twVarGff;
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public com.bytedance.sdk.openadsdk.core.bh.tw hm(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVarHm = super.hm(context);
        twVarHm.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_download_corner_bg"));
        twVarHm.setTextSize(2, 8.0f);
        return twVarHm;
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public com.bytedance.sdk.openadsdk.core.bh.tw kg(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVarKg = super.kg(context);
        twVarKg.setGravity(16);
        twVarKg.setMaxWidth(wc.kg(context, 53.0f));
        twVarKg.setTextColor(-1);
        twVarKg.setTextSize(2, 10.0f);
        return twVarKg;
    }

    public bh(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public bh(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
