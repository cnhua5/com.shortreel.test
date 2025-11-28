package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class mve extends bh implements com.bytedance.sdk.component.adexpress.dynamic.gff {
    private int dx;
    int fxn;
    private boolean iwp;
    boolean kg;
    private int ums;

    public mve(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        this.ums = 0;
        setTag(Integer.valueOf(getClickArea()));
        fxn();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().ke()) {
            return;
        }
        View view = this.ckl;
        if (view != null) {
            view.setVisibility(8);
        }
        setVisibility(8);
    }

    private void fxn() {
        List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> listDgx = this.rlu.dgx();
        if (listDgx == null || listDgx.size() <= 0) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> it = listDgx.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.hm.tw next = it.next();
            if (TextUtils.equals("skip-with-time-skip-btn", next.hie().kg())) {
                int iFxn = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, next.tw() + (com.bytedance.sdk.component.adexpress.hm.kg() ? next.rlu() : 0));
                this.dx = iFxn;
                this.fxn = this.f19960sg - iFxn;
            }
        }
        this.ums = this.f19960sg - this.fxn;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public void bh() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.kg) {
            layoutParams.leftMargin = this.jq;
        } else {
            layoutParams.leftMargin = this.jq + this.ums;
        }
        if (this.iwp && this.mvp != null) {
            layoutParams.leftMargin = ((this.jq + this.ums) - ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.gff()))) - ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.hm()));
        }
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            layoutParams.topMargin = this.hie - ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.kg()));
        } else {
            layoutParams.topMargin = this.hie;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        if (com.bytedance.sdk.component.adexpress.hm.bh.kg(this.zu.getRenderRequest().hm())) {
            return true;
        }
        super.jq();
        setPadding((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.gff()), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.kg()), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.hm()), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.fxn()));
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.iwp && this.mvp != null) {
            setMeasuredDimension(this.dx + ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.gff())) + ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.mvp.hm())), this.tw);
        } else if (this.kg) {
            setMeasuredDimension(this.f19960sg, this.tw);
        } else {
            setMeasuredDimension(this.fxn, this.tw);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff
    public void fxn(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (z2 && this.iwp != z2) {
            this.iwp = z2;
            bh();
            return;
        }
        if (z && this.kg != z) {
            this.kg = z;
            bh();
        }
        this.kg = z;
    }
}
