package com.bytedance.sdk.openadsdk.component.reward.kg;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.jq;
import com.bytedance.sdk.openadsdk.component.reward.view.mvp;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;
import com.bytedance.sdk.openadsdk.utils.zu;

/* loaded from: classes4.dex */
public class hm extends kg {
    public hm(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        super(fxnVar);
    }

    public static boolean fxn(jz jzVar) {
        return dx.kg(jzVar) || dx.hm(jzVar) || dx.sg(jzVar);
    }

    private static ImageView gff(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        hmVar.setScaleType(ImageView.ScaleType.FIT_XY);
        hmVar.setImageResource(com.bytedance.sdk.component.utils.jz.hm(context, "tt_up_slide"));
        hmVar.setId(xdg.iwp);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(wc.kg(context, 18.0f), wc.kg(context, 16.0f));
        layoutParams.gravity = 17;
        layoutParams.topMargin = wc.kg(context, 45.0f);
        hmVar.setLayoutParams(layoutParams);
        return hmVar;
    }

    private static LinearLayout kg(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setId(xdg.ums);
        rbVar.setOrientation(1);
        rbVar.setVisibility(8);
        rbVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return rbVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public boolean bh() {
        if (dx.kg(this.fxn.kg)) {
            return true;
        }
        return (dx.hm(this.fxn.kg) || dx.sg(this.fxn.kg)) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public boolean rb() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void rlu() {
        mvp mvpVar;
        dx dxVar;
        if (dx.kg(this.fxn.kg) && (mvpVar = this.fxn.qhf) != null && (dxVar = mvpVar.ckl) != null) {
            if (dxVar.hm()) {
                this.fxn.qhf.kg(0);
                this.fxn.xdg.set(true);
            } else {
                this.fxn.rmu.set(true);
                fxn(true, false, true, 80);
            }
        }
        if (dx.hm(this.fxn.kg) || dx.sg(this.fxn.kg)) {
            fxn(true, false, true, 70);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void sg() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public RFEndCardBackUpLayout tw() {
        return null;
    }

    public static void fxn(jz jzVar, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        if (dx.kg(jzVar)) {
            fxn(frameLayout, jzVar);
        } else if (dx.hm(jzVar) || dx.sg(jzVar)) {
            kg(frameLayout, jzVar);
        } else {
            kg.fxn(frameLayout, fxnVar);
        }
    }

    public static void kg(FrameLayout frameLayout, jz jzVar) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar.setId(xdg.ud);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = wc.kg(rmu.fxn(), 58.0f);
        frameLayout.addView(gffVar, layoutParams);
        gffVar.addView(fxn(context, jzVar));
        LinearLayout linearLayoutKg = kg(context);
        linearLayoutKg.setBackgroundColor(Color.parseColor("#99161823"));
        gffVar.addView(linearLayoutKg);
        linearLayoutKg.addView(gff(context));
        com.bytedance.sdk.openadsdk.component.reward.view.bh.fxn(gffVar, jzVar);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar2 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar2.setId(xdg.rz);
        frameLayout.addView(gffVar2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar3 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar3.setId(xdg.hie);
        gffVar2.addView(gffVar3, new FrameLayout.LayoutParams(-1, -1));
        gffVar3.addView(kg.fxn(context));
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar4 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar4.setId(xdg.rmu);
        gffVar4.setVisibility(8);
        gffVar4.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        gffVar3.addView(gffVar4, layoutParams2);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        hmVar.setId(xdg.je);
        hmVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        gffVar4.addView(hmVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.bh.fxn(gffVar2);
    }

    public static void fxn(FrameLayout frameLayout, jz jzVar) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setOrientation(1);
        frameLayout.addView(rbVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar.setId(xdg.rz);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        rbVar.addView(gffVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar2 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar2.setId(xdg.hie);
        gffVar.addView(gffVar2, new FrameLayout.LayoutParams(-1, -1));
        gffVar2.addView(kg.fxn(context));
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar3 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar3.setId(xdg.rmu);
        gffVar3.setVisibility(8);
        gffVar3.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        gffVar2.addView(gffVar3, layoutParams2);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        hmVar.setId(xdg.je);
        hmVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        gffVar3.addView(hmVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.bh.fxn(gffVar);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar4 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar4.setId(xdg.ud);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.0f;
        rbVar.addView(gffVar4, layoutParams3);
        gffVar4.addView(fxn(context, jzVar));
        LinearLayout linearLayoutKg = kg(context);
        linearLayoutKg.setBackgroundColor(Color.parseColor("#70161823"));
        gffVar4.addView(linearLayoutKg);
        linearLayoutKg.addView(gff(context));
        com.bytedance.sdk.openadsdk.component.reward.view.bh.fxn(gffVar4, jzVar);
    }

    public static com.bytedance.sdk.component.jq.bh fxn(Context context, jz jzVar) {
        com.bytedance.sdk.component.jq.bh bhVarKg = com.bytedance.sdk.openadsdk.rlu.fxn.fxn().kg(jzVar);
        if (bhVarKg != null) {
            bhVarKg.setLpPreRender(true);
            ViewGroup viewGroup = (ViewGroup) bhVarKg.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(bhVarKg);
            }
        } else {
            bhVarKg = new com.bytedance.sdk.component.jq.bh(context, true);
            bhVarKg.setLayerType(2, null);
        }
        wc.fxn((View) bhVarKg, 0);
        bhVarKg.setId(xdg.dx);
        bhVarKg.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return bhVarKg;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void fxn(jq jqVar) {
        fxn(this.kg, jqVar, this.fxn);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void fxn(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar;
        zu zuVar;
        if (!dx.hm(this.fxn.kg) || this.fxn.kg.wc() || (zuVar = (fxnVar = this.fxn).ncz) == null) {
            return;
        }
        zuVar.fxn(fxnVar.kg.dx().kg() * 1000);
    }
}
