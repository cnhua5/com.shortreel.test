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
public class hm extends hie {
    public hm(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public void fxn(Context context) {
        int iKg = wc.kg(context, 10.0f);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        rbVar.setLayoutParams(layoutParams);
        layoutParams.gravity = 17;
        rbVar.setOrientation(1);
        rbVar.setPadding(iKg, iKg, iKg, iKg);
        addView(rbVar);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 3.0f;
        gffVar.setLayoutParams(layoutParams2);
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
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        layoutParams3.leftMargin = iKg;
        layoutParams3.topMargin = iKg;
        layoutParams3.bottomMargin = iKg;
        pAGLogoViewTw.setLayoutParams(layoutParams3);
        gffVar.addView(pAGLogoViewTw);
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 1.0f;
        sgVar.setLayoutParams(layoutParams4);
        rbVar.addView(sgVar);
        rmu rmuVarSg = sg(context);
        this.gff = rmuVarSg;
        int i = xdg.oot;
        rmuVarSg.setId(i);
        int iKg2 = wc.kg(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iKg2, iKg2);
        layoutParams5.addRule(15);
        this.gff.setLayoutParams(layoutParams5);
        sgVar.addView(this.gff);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarKg = kg(context);
        this.hm = twVarKg;
        twVarKg.setId(xdg.hx);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(15);
        layoutParams6.leftMargin = iKg;
        layoutParams6.setMarginStart(iKg);
        layoutParams6.addRule(1, i);
        layoutParams6.addRule(17, i);
        this.hm.setLayoutParams(layoutParams6);
        sgVar.addView(this.hm);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarHm = hm(context);
        this.bh = twVarHm;
        twVarHm.setId(xdg.uz);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(wc.kg(context, 100.0f), wc.kg(context, 32.0f));
        layoutParams7.addRule(11);
        layoutParams7.addRule(21);
        layoutParams7.addRule(15);
        this.bh.setLayoutParams(layoutParams7);
        sgVar.addView(this.bh);
    }

    public hm(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public hm(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
