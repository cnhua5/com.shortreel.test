package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bh.iwp;

/* loaded from: classes3.dex */
public class hm extends rmu<com.bytedance.sdk.component.adexpress.bh.sg> {
    public hm(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        super(context, rbVar, sgVar);
        fxn(sgVar);
    }

    private void fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        this.fxn = new com.bytedance.sdk.component.adexpress.bh.sg(this.kg);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.kg, sgVar.np());
        this.fxn.setLayoutParams(layoutParams);
        this.fxn.setSlideText(this.hm.kwc());
        iwp iwpVar = this.fxn;
        if (iwpVar instanceof com.bytedance.sdk.component.adexpress.bh.sg) {
            ((com.bytedance.sdk.component.adexpress.bh.sg) iwpVar).setButtonText(this.hm.hie());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.rmu
    public void hm() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.rmu, com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void kg() {
        this.fxn.kg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.rmu, com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void fxn() {
        this.fxn.fxn();
    }
}
