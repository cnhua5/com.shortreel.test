package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class zn extends bh implements com.bytedance.sdk.component.adexpress.dynamic.gff {
    private boolean fxn;

    public zn(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        if (dynamicRootView.getRenderRequest() != null) {
            this.fxn = dynamicRootView.getRenderRequest().rlu();
        }
        this.f19960sg = this.tw;
        ImageView imageView = new ImageView(context);
        this.ckl = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.ckl, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().ke()) {
            return;
        }
        this.ckl.setVisibility(8);
        setVisibility(8);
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
        Drawable drawableGff;
        super.jq();
        ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable drawableFxn = com.bytedance.sdk.component.adexpress.hm.gff.fxn(getContext(), this.mvp);
        if (drawableFxn != null) {
            ((ImageView) this.ckl).setBackground(drawableFxn);
        }
        if (this.fxn) {
            drawableGff = com.bytedance.sdk.component.utils.jz.gff(getContext(), "tt_close_btn");
        } else {
            drawableGff = com.bytedance.sdk.component.utils.jz.gff(getContext(), "tt_skip_btn");
            if (drawableGff != null) {
                drawableGff.setAutoMirrored(true);
            }
        }
        if (drawableGff != null) {
            ((ImageView) this.ckl).setImageDrawable(drawableGff);
        }
        setVisibility(8);
        return true;
    }
}
