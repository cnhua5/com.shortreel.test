package com.bytedance.sdk.openadsdk.component.reward.kg;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.jq;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class gff extends kg {
    public gff(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        super(fxnVar);
    }

    private void kg(jq jqVar) {
        if (jqVar == null) {
            return;
        }
        Context context = jqVar.getContext();
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setOrientation(1);
        jqVar.addView(rbVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar.setId(xdg.rz);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 100.0f;
        rbVar.addView(gffVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar2 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar2.setId(xdg.hie);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        gffVar.addView(gffVar2, layoutParams2);
        gffVar2.addView(kg.fxn(context));
        if (this.kg.pfi() != 3 && this.kg.pfi() != 5) {
            com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
            hmVar.setId(xdg.xa);
            hmVar.setVisibility(8);
            hmVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.hm.fxn());
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(wc.kg(context, 28.0f), wc.kg(context, 28.0f));
            layoutParams3.gravity = 8388693;
            layoutParams3.rightMargin = wc.kg(context, 20.0f);
            layoutParams3.bottomMargin = wc.kg(context, 10.0f);
            gffVar.addView(hmVar, layoutParams3);
        }
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar3 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar3.setId(xdg.ud);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 0.0f;
        rbVar.addView(gffVar3, layoutParams4);
        gffVar3.addView(hm.fxn(context, this.fxn.kg));
        com.bytedance.sdk.openadsdk.component.reward.view.bh.fxn(gffVar3, this.kg);
        com.bytedance.sdk.openadsdk.component.reward.view.bh.fxn(gffVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public boolean bh() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void fxn(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public boolean rb() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void sg() {
    }

    public static boolean fxn(jz jzVar) {
        dx.gff(jzVar);
        return dx.gff(jzVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void fxn(jq jqVar) {
        kg(jqVar);
    }
}
