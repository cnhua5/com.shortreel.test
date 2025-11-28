package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public class jq extends bh {
    public jq(Context context, @NonNull DynamicRootView dynamicRootView, @NonNull com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            this.ckl = new ImageView(context);
        } else {
            this.ckl = new com.bytedance.sdk.component.adexpress.bh.jq(context);
        }
        this.ckl.setTag(3);
        addView(this.ckl, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        super.jq();
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            Drawable drawableFxn = com.bytedance.sdk.component.adexpress.hm.gff.fxn(getContext(), this.mvp);
            if (drawableFxn != null) {
                this.ckl.setBackground(drawableFxn);
            }
            int iHm = com.bytedance.sdk.component.utils.jz.hm(getContext(), "tt_close_btn");
            if (iHm > 0) {
                ((ImageView) this.ckl).setImageResource(iHm);
            }
            ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        int iFxn = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.rmu());
        View view = this.ckl;
        if (view instanceof com.bytedance.sdk.component.adexpress.bh.jq) {
            ((com.bytedance.sdk.component.adexpress.bh.jq) view).setRadius((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.ckl()));
            ((com.bytedance.sdk.component.adexpress.bh.jq) this.ckl).setStrokeWidth(iFxn);
            ((com.bytedance.sdk.component.adexpress.bh.jq) this.ckl).setStrokeColor(this.mvp.xdg());
            ((com.bytedance.sdk.component.adexpress.bh.jq) this.ckl).setBgColor(this.mvp.zn());
            ((com.bytedance.sdk.component.adexpress.bh.jq) this.ckl).setDislikeColor(this.mvp.sg());
            ((com.bytedance.sdk.component.adexpress.bh.jq) this.ckl).setDislikeWidth((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, 1.0f));
        }
        return true;
    }
}
