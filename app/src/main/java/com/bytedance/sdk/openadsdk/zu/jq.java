package com.bytedance.sdk.openadsdk.zu;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class jq extends hie {
    public jq(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public void fxn(Context context) {
        int iKg = wc.kg(context, 10.0f);
        int iKg2 = wc.kg(context, 6.0f);
        int iKg3 = wc.kg(context, 16.0f);
        int iKg4 = wc.kg(context, 15.0f);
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
        layoutParams2.addRule(12);
        sgVar2.setLayoutParams(layoutParams2);
        sgVar2.setBackgroundColor(Color.parseColor("#26000000"));
        sgVar2.setGravity(16);
        sgVar2.setPadding(iKg4, 0, 0, 0);
        sgVar.addView(sgVar2);
        rmu rmuVarSg = sg(context);
        this.gff = rmuVarSg;
        int i2 = xdg.oot;
        rmuVarSg.setId(i2);
        int iKg5 = wc.kg(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iKg5, iKg5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        layoutParams3.leftMargin = iKg;
        layoutParams3.setMarginStart(iKg);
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
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(wc.kg(context, 130.0f), wc.kg(context, 20.0f));
        layoutParams5.leftMargin = iKg2;
        layoutParams5.setMarginStart(iKg2);
        this.hm.setLayoutParams(layoutParams5);
        rbVar.addView(this.hm);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarGff = gff(context);
        this.rb = twVarGff;
        twVarGff.setId(xdg.bmc);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = iKg2;
        layoutParams6.setMarginStart(iKg2);
        this.rb.setLayoutParams(layoutParams6);
        rbVar.addView(this.rb);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarHm = hm(context);
        this.bh = twVarHm;
        twVarHm.setId(xdg.uz);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(wc.kg(context, 80.0f), wc.kg(context, 30.0f));
        layoutParams7.addRule(21);
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        layoutParams7.rightMargin = iKg;
        layoutParams7.setMarginEnd(iKg);
        this.bh.setLayoutParams(layoutParams7);
        sgVar2.addView(this.bh);
        View viewTw = tw(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, i);
        layoutParams8.leftMargin = iKg3;
        layoutParams8.bottomMargin = iKg;
        viewTw.setLayoutParams(layoutParams8);
        sgVar.addView(viewTw);
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public com.bytedance.sdk.openadsdk.core.bh.tw gff(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVarGff = super.gff(context);
        twVarGff.setGravity(16);
        twVarGff.setMaxWidth(wc.kg(context, 153.0f));
        twVarGff.setTextColor(-1);
        twVarGff.setTextSize(2, 13.0f);
        return twVarGff;
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public com.bytedance.sdk.openadsdk.core.bh.tw hm(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVarHm = super.hm(context);
        twVarHm.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_download_corner_bg"));
        twVarHm.setTextSize(2, 14.0f);
        return twVarHm;
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public com.bytedance.sdk.openadsdk.core.bh.tw kg(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar.setEllipsize(TextUtils.TruncateAt.END);
        twVar.setGravity(16);
        twVar.setMaxWidth(wc.kg(context, 153.0f));
        twVar.setSingleLine();
        twVar.setText("Pangle");
        twVar.setTextColor(-1);
        twVar.setTextSize(2, 14.0f);
        return twVar;
    }

    public jq(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public jq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
