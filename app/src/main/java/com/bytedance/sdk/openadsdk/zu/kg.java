package com.bytedance.sdk.openadsdk.zu;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class kg extends hie {
    public kg(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public void fxn(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        rbVar.setOrientation(1);
        addView(rbVar);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 2.0f;
        gffVar.setLayoutParams(layoutParams);
        rbVar.addView(gffVar);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVarRb = rb(context);
        this.fxn = gffVarRb;
        gffVarRb.setId(xdg.oox);
        this.fxn.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        gffVar.addView(this.fxn);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVarBh = bh(context);
        this.kg = hmVarBh;
        hmVarBh.setId(xdg.vkm);
        this.kg.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        gffVar.addView(this.kg);
        PAGLogoView pAGLogoViewTw = tw(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 80;
        int iKg = wc.kg(context, 10.0f);
        layoutParams2.leftMargin = iKg;
        layoutParams2.topMargin = iKg;
        layoutParams2.bottomMargin = iKg;
        pAGLogoViewTw.setLayoutParams(layoutParams2);
        gffVar.addView(pAGLogoViewTw);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 1.0f;
        rbVar2.setLayoutParams(layoutParams3);
        rbVar2.setOrientation(1);
        rbVar2.setGravity(81);
        int iKg2 = wc.kg(context, 16.0f);
        rbVar2.setPadding(iKg2, iKg2, iKg2, iKg2);
        rbVar.addView(rbVar2);
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(context);
        sgVar.setId(xdg.qu);
        sgVar.setLayoutParams(new LinearLayout.LayoutParams(-2, wc.kg(context, 40.0f)));
        sgVar.setGravity(17);
        rbVar2.addView(sgVar);
        rmu rmuVarSg = sg(context);
        this.gff = rmuVarSg;
        rmuVarSg.setId(xdg.oot);
        int iKg3 = wc.kg(context, 35.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iKg3, iKg3);
        layoutParams4.addRule(20);
        layoutParams4.addRule(9);
        layoutParams4.addRule(15);
        this.gff.setLayoutParams(layoutParams4);
        sgVar.addView(this.gff);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarKg = kg(context);
        this.hm = twVarKg;
        twVarKg.setId(xdg.hx);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, iKg * 2);
        int iKg4 = wc.kg(context, 6.0f);
        layoutParams5.leftMargin = iKg4;
        layoutParams5.setMarginStart(iKg4);
        layoutParams5.addRule(1, this.gff.getId());
        layoutParams5.addRule(17, this.gff.getId());
        this.hm.setLayoutParams(layoutParams5);
        sgVar.addView(this.hm);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarGff = gff(context);
        this.rb = twVarGff;
        twVarGff.setId(xdg.bmc);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, wc.kg(context, 20.0f));
        layoutParams6.addRule(3, this.hm.getId());
        layoutParams6.addRule(8, this.gff.getId());
        layoutParams6.addRule(17, this.gff.getId());
        layoutParams6.addRule(1, this.gff.getId());
        layoutParams6.leftMargin = iKg4;
        layoutParams6.setMarginStart(iKg4);
        this.rb.setLayoutParams(layoutParams6);
        sgVar.addView(this.rb);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarHm = hm(context);
        this.bh = twVarHm;
        twVarHm.setId(xdg.uz);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, wc.kg(context, 22.0f));
        layoutParams7.topMargin = iKg2;
        this.bh.setLayoutParams(layoutParams7);
        rbVar2.addView(this.bh);
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public com.bytedance.sdk.openadsdk.core.bh.tw gff(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVarGff = super.gff(context);
        twVarGff.setTextColor(-1);
        return twVarGff;
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public com.bytedance.sdk.openadsdk.core.bh.tw kg(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVarKg = super.kg(context);
        twVarKg.setTextColor(-1);
        twVarKg.setTextSize(2, 13.0f);
        twVarKg.setText("Pangle");
        return twVarKg;
    }

    public kg(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public kg(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
