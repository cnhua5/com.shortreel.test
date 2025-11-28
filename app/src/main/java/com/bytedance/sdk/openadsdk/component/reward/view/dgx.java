package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class dgx extends mvp {
    public dgx(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        super(fxnVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.mvp
    public boolean fxn() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.mvp
    public void fxn(int i, int i2) {
        super.fxn(i, i2);
        if (jz.rb(this.hm) && this.hm.mcr() == 3 && this.hm.fa() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.gff.wc.findViewById(xdg.hie);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.hm.hyg() == 1) {
                    int iKg = wc.kg(rmu.fxn(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = iKg;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
