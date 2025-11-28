package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class mvp {
    private boolean bh;
    com.bytedance.sdk.openadsdk.component.reward.top.gff fxn;
    private final Activity gff;
    private final fxn hm;
    com.bytedance.sdk.component.adexpress.dynamic.hm kg;
    private boolean rb = false;

    public mvp(fxn fxnVar) {
        this.gff = fxnVar.zk;
        this.hm = fxnVar;
    }

    public void fxn() {
        if (this.rb) {
            return;
        }
        this.rb = true;
        fxn fxnVar = this.hm;
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = fxnVar.mcr;
        if (gffVar != null) {
            this.fxn = gffVar;
            this.bh = true;
        } else {
            this.fxn = (com.bytedance.sdk.openadsdk.component.reward.top.gff) fxnVar.wc.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.auv);
        }
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar2 = this.fxn;
        if (gffVar2 != null) {
            gffVar2.fxn(this.hm.kg);
            if (this.hm.kg.ew()) {
                fxn(false);
            } else {
                fxn(this.hm.kg.ly());
            }
        }
    }

    public void gff(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar;
        if (this.bh || (gffVar = this.fxn) == null) {
            return;
        }
        gffVar.setShowSound(z);
    }

    public void hm(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar;
        if (this.bh || (gffVar = this.fxn) == null) {
            return;
        }
        gffVar.setShowSkip(z);
    }

    public void kg(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = this.fxn;
        if (gffVar != null) {
            gffVar.setSoundMute(z);
        }
        com.bytedance.sdk.component.adexpress.dynamic.hm hmVar = this.kg;
        if (hmVar != null) {
            hmVar.setSoundMute(z);
        }
    }

    public void rb(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar;
        if (this.bh || (gffVar = this.fxn) == null) {
            return;
        }
        gffVar.setSkipEnable(z);
    }

    public void gff() {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar;
        if (this.bh || (gffVar = this.fxn) == null) {
            return;
        }
        gffVar.showSkipButton();
    }

    public void hm() {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = this.fxn;
        if (gffVar != null) {
            gffVar.clickSkip();
        }
    }

    public void rb() {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar;
        if (this.bh || (gffVar = this.fxn) == null) {
            return;
        }
        gffVar.setSkipInvisiable();
    }

    public void kg() {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar;
        if (this.bh || (gffVar = this.fxn) == null) {
            return;
        }
        gffVar.showCountDownText();
    }

    public void fxn(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar;
        if (this.bh || (gffVar = this.fxn) == null) {
            return;
        }
        gffVar.setShowDislike(z);
    }

    public void fxn(String str, CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar;
        if (this.bh || (gffVar = this.fxn) == null) {
            return;
        }
        gffVar.setTime(String.valueOf(str), charSequence);
    }

    public void fxn(CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar;
        if (this.bh || (gffVar = this.fxn) == null) {
            return;
        }
        gffVar.setSkipText(charSequence);
    }

    public void fxn(String str) {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = this.fxn;
        if (gffVar != null) {
            gffVar.clickSound(str);
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.component.reward.top.kg kgVar) {
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = this.fxn;
        if (gffVar != null) {
            gffVar.setListener(kgVar);
        }
    }

    public void fxn(com.bytedance.sdk.component.adexpress.dynamic.hm hmVar) {
        this.kg = hmVar;
    }

    public void fxn(int i) {
        View viewFindViewById;
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = this.fxn;
        if (gffVar == null || gffVar.getITopLayout() == null || i == 0 || (viewFindViewById = this.fxn.getITopLayout().findViewById(520093713)) == null || !(viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || viewFindViewById.getWidth() <= 0 || viewFindViewById.getVisibility() != 0) {
            return;
        }
        int[] iArr = new int[2];
        viewFindViewById.getLocationOnScreen(iArr);
        int width = i - (iArr[0] + viewFindViewById.getWidth());
        if (width < wc.kg(this.gff, 16.0f)) {
            ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).rightMargin += wc.kg(this.gff, 16.0f) - width;
            viewFindViewById.requestLayout();
        }
    }
}
