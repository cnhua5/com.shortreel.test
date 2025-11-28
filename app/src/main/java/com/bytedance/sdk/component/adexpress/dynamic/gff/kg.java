package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class kg implements sg {
    private com.bytedance.sdk.component.adexpress.bh.gff fxn;

    public kg(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        this.fxn = new com.bytedance.sdk.component.adexpress.bh.gff(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, 180.0f));
        layoutParams.gravity = 17;
        this.fxn.setLayoutParams(layoutParams);
        this.fxn.setGuideText(sgVar.kwc());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void fxn() {
        this.fxn.fxn();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    /* renamed from: hm, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.adexpress.bh.gff gff() {
        return this.fxn;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void kg() {
        this.fxn.kg();
    }
}
