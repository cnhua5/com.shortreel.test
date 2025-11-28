package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bh.iwp;

/* loaded from: classes3.dex */
public class rb extends rmu<com.bytedance.sdk.component.adexpress.bh.sg> {
    public rb(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        super(context, rbVar, sgVar);
        fxn(sgVar);
    }

    private void fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        this.fxn = new com.bytedance.sdk.component.adexpress.bh.tw(this.kg);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        this.fxn.setLayoutParams(layoutParams);
        iwp iwpVar = this.fxn;
        if (iwpVar instanceof com.bytedance.sdk.component.adexpress.bh.tw) {
            ((com.bytedance.sdk.component.adexpress.bh.tw) iwpVar).setButtonText(this.hm.kwc());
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
