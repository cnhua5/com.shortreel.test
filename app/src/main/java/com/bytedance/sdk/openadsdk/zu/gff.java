package com.bytedance.sdk.openadsdk.zu;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class gff extends hie {
    public gff(Context context) {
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
        layoutParams.weight = 337.0f;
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
        layoutParams3.weight = 263.0f;
        rbVar2.setLayoutParams(layoutParams3);
        rbVar2.setOrientation(1);
        rbVar2.setGravity(81);
        int iKg2 = wc.kg(context, 16.0f);
        rbVar2.setPadding(iKg2, iKg2, iKg2, iKg2);
        rbVar.addView(rbVar2);
        rmu rmuVarSg = sg(context);
        this.gff = rmuVarSg;
        rmuVarSg.setId(xdg.oot);
        int iKg3 = wc.kg(context, 45.0f);
        this.gff.setLayoutParams(new LinearLayout.LayoutParams(iKg3, iKg3));
        rbVar2.addView(this.gff);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarKg = kg(context);
        this.hm = twVarKg;
        twVarKg.setId(xdg.hx);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = wc.kg(context, 4.0f);
        this.hm.setLayoutParams(layoutParams4);
        rbVar2.addView(this.hm);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarGff = gff(context);
        this.rb = twVarGff;
        twVarGff.setId(xdg.bmc);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = iKg;
        layoutParams5.bottomMargin = wc.kg(context, 25.0f);
        this.rb.setLayoutParams(layoutParams5);
        rbVar2.addView(this.rb);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarHm = hm(context);
        this.bh = twVarHm;
        twVarHm.setId(xdg.uz);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, wc.kg(context, 32.0f));
        layoutParams6.topMargin = iKg2;
        this.bh.setLayoutParams(layoutParams6);
        rbVar2.addView(this.bh);
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public com.bytedance.sdk.openadsdk.core.bh.tw kg(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVarKg = super.kg(context);
        twVarKg.setTextColor(-1);
        return twVarKg;
    }

    public gff(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public gff(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
