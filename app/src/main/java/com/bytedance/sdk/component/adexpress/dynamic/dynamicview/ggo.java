package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class ggo extends bh implements com.bytedance.sdk.component.adexpress.dynamic.gff {
    private boolean fxn;

    public ggo(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        this.f19960sg = this.tw;
        ImageView imageView = new ImageView(context);
        this.ckl = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.ckl, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            if (!dynamicRootView.getRenderRequest().ke()) {
                this.ckl.setVisibility(8);
                setVisibility(8);
            }
            this.fxn = dynamicRootView.getRenderRequest().rlu();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff
    public void fxn(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        setVisibility(i2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        super.jq();
        View view = this.ckl;
        if (view != null) {
            ((ImageView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
            Drawable drawableFxn = com.bytedance.sdk.component.adexpress.hm.gff.fxn(getContext(), this.mvp);
            if (drawableFxn != null) {
                ((ImageView) this.ckl).setBackground(drawableFxn);
            }
            Drawable drawableGff = this.fxn ? com.bytedance.sdk.component.utils.jz.gff(getContext(), "tt_close_btn") : com.bytedance.sdk.component.utils.jz.gff(getContext(), "tt_skip_btn");
            if (drawableGff != null) {
                drawableGff.setAutoMirrored(true);
                ((ImageView) this.ckl).setImageDrawable(drawableGff);
            }
            int iFxn = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.dgx, this.mvp.kg());
            this.ckl.setPadding(iFxn, iFxn, iFxn, iFxn);
        }
        setVisibility(8);
        return true;
    }
}
