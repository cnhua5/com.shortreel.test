package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class hie extends bh {
    public hie(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            ImageView imageView = new ImageView(context);
            this.ckl = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f19960sg = this.tw;
        } else {
            this.ckl = new TextView(context);
        }
        this.ckl.setTag(3);
        addView(this.ckl, getWidgetLayoutParams());
        if (dynamicRootView.getRenderRequest() != null) {
            if (dynamicRootView.getRenderRequest().tw() && dynamicRootView.getRenderRequest().ke()) {
                return;
            }
            this.ckl.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        super.jq();
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            Drawable drawableFxn = com.bytedance.sdk.component.adexpress.hm.gff.fxn(getContext(), this.mvp);
            if (drawableFxn != null) {
                ((ImageView) this.ckl).setBackground(drawableFxn);
            }
            ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int iHm = com.bytedance.sdk.component.utils.jz.hm(getContext(), "tt_reward_full_feedback");
            if (iHm > 0) {
                ((ImageView) this.ckl).setImageResource(iHm);
            }
        }
        return true;
    }
}
