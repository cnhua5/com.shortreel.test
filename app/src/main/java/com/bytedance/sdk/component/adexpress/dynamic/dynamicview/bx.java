package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.camera.video.AudioStats;

/* loaded from: classes3.dex */
public class bx extends bh {
    private int fxn;

    public bx(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        this.fxn = 0;
        com.bytedance.sdk.component.adexpress.bh.bx bxVar = new com.bytedance.sdk.component.adexpress.bh.bx(context, null);
        this.ckl = bxVar;
        bxVar.setTag(Integer.valueOf(getClickArea()));
        addView(this.ckl, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public void bh() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f19960sg, this.tw);
        layoutParams.topMargin = this.hie;
        int i = this.jq + this.fxn;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        int iFxn = (int) ((com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.rb()) * 5.0f) + com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.gff() + com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.hm())));
        if (this.f19960sg > iFxn && 4 == this.mvp.tw()) {
            this.fxn = (this.f19960sg - iFxn) / 2;
        }
        this.f19960sg = iFxn;
        return new FrameLayout.LayoutParams(this.f19960sg, this.tw);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() throws NumberFormatException {
        DynamicRootView dynamicRootView;
        super.jq();
        double dRlu = this.mvp.rlu();
        if (com.bytedance.sdk.component.adexpress.hm.kg() && (dRlu < AudioStats.AUDIO_AMPLITUDE_NONE || dRlu > 5.0d || ((dynamicRootView = this.zu) != null && dynamicRootView.getRenderRequest() != null && this.zu.getRenderRequest().hie() != 4))) {
            this.ckl.setVisibility(8);
            return true;
        }
        double d = (dRlu < AudioStats.AUDIO_AMPLITUDE_NONE || dRlu > 5.0d) ? 5.0d : dRlu;
        this.ckl.setVisibility(0);
        ((com.bytedance.sdk.component.adexpress.bh.bx) this.ckl).fxn(d, this.mvp.sg(), (int) this.mvp.rb(), ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.kg())) + ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.fxn())) + ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.rb())));
        return true;
    }
}
