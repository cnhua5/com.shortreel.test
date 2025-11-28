package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class zu extends bh {
    public zu(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        ImageView imageView = new ImageView(context);
        this.ckl = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            this.tw = Math.max(dynamicRootView.getLogoUnionHeight(), this.tw);
        }
        addView(this.ckl, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        super.jq();
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        DynamicRootView dynamicRootView = this.zu;
        if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || TextUtils.isEmpty(this.zu.getRenderRequest().mve())) {
            setVisibility(8);
        } else {
            String strMve = this.zu.getRenderRequest().mve();
            if (strMve.equals("logo")) {
                ((ImageView) this.ckl).setImageResource(com.bytedance.sdk.component.utils.jz.hm(getContext(), "tt_ad_logo"));
            } else {
                com.bytedance.sdk.component.rb.hie hieVarRb = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().rb().fxn(strMve).fxn(this.f19960sg).kg(this.tw).hm(this.f19960sg).rb(this.tw);
                String strZu = this.zu.getRenderRequest().zu();
                if (!TextUtils.isEmpty(strZu)) {
                    hieVarRb.kg(strZu);
                }
                hieVarRb.fxn((ImageView) this.ckl);
            }
        }
        ((ImageView) this.ckl).setColorFilter(this.mvp.sg(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}
