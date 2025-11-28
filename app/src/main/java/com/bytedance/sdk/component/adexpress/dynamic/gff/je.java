package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class je implements sg<com.bytedance.sdk.component.adexpress.bh.dgx> {
    private final com.bytedance.sdk.component.adexpress.bh.dgx fxn;

    public je(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        com.bytedance.sdk.component.adexpress.bh.dgx dgxVar = new com.bytedance.sdk.component.adexpress.bh.dgx(context);
        this.fxn = dgxVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, sgVar.np() > 0 ? sgVar.np() : com.bytedance.sdk.component.adexpress.hm.kg() ? 0 : 120);
        dgxVar.setLayoutParams(layoutParams);
        dgxVar.setClipChildren(false);
        dgxVar.setText(sgVar.kwc());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void fxn() {
        com.bytedance.sdk.component.adexpress.bh.dgx dgxVar = this.fxn;
        if (dgxVar != null) {
            dgxVar.fxn();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    /* renamed from: hm, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.adexpress.bh.dgx gff() {
        return this.fxn;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void kg() {
        com.bytedance.sdk.component.adexpress.bh.dgx dgxVar = this.fxn;
        if (dgxVar != null) {
            dgxVar.kg();
        }
    }
}
