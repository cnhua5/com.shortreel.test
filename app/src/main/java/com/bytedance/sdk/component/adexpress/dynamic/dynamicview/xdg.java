package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class xdg extends bh implements com.bytedance.sdk.component.adexpress.dynamic.kg {
    public xdg(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        ImageView imageView = new ImageView(context);
        this.ckl = imageView;
        imageView.setTag(5);
        addView(this.ckl, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().ke()) {
            return;
        }
        this.ckl.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        super.jq();
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) this.ckl).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.zu.mIsMute);
        if (!com.bytedance.sdk.component.adexpress.hm.kg()) {
            ((ImageView) this.ckl).setBackgroundDrawable(com.bytedance.sdk.component.adexpress.hm.tw.fxn(0, Integer.valueOf(this.mvp.zn()), new int[]{this.tw / 2}, null, null, null));
            return true;
        }
        Drawable drawableFxn = com.bytedance.sdk.component.adexpress.hm.gff.fxn(getContext(), this.mvp);
        if (drawableFxn == null) {
            return true;
        }
        ((ImageView) this.ckl).setBackground(drawableFxn);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public boolean rb() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.kg
    public void setSoundMute(boolean z) {
        ((ImageView) this.ckl).setImageResource(z ? com.bytedance.sdk.component.utils.jz.hm(getContext(), "tt_reward_full_mute") : com.bytedance.sdk.component.utils.jz.hm(getContext(), "tt_reward_full_unmute"));
        if (((ImageView) this.ckl).getDrawable() != null) {
            ((ImageView) this.ckl).getDrawable().setAutoMirrored(true);
        }
    }
}
