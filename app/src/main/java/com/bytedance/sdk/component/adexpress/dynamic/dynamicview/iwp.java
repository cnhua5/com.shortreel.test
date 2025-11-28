package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;

/* loaded from: classes3.dex */
public class iwp extends bh implements com.bytedance.sdk.component.adexpress.dynamic.gff {
    private int dx;
    private int fxn;
    private int kg;

    public iwp(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        fxn();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public void bh() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i = this.jq;
        layoutParams.leftMargin = i;
        layoutParams.topMargin = this.hie;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff
    public void fxn(CharSequence charSequence, boolean z, int i, boolean z2) {
        this.dx = i;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        setBackground(getBackgroundDrawable());
        setPadding((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.gff()), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.kg()), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.hm()), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.fxn()));
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.dx == 0) {
            setMeasuredDimension(this.kg, this.tw);
        } else {
            setMeasuredDimension(this.fxn, this.tw);
        }
    }

    private void fxn() {
        List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> listDgx = this.rlu.dgx();
        if (listDgx == null || listDgx.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar : listDgx) {
            if (twVar.hie().fxn() == 21) {
                this.fxn = (int) (this.f19960sg - com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, twVar.tw()));
            }
            if (twVar.hie().fxn() == 20) {
                this.kg = (int) (this.f19960sg - com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, twVar.tw()));
            }
        }
    }
}
