package com.bytedance.sdk.openadsdk.component.jq;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class sg extends com.bytedance.sdk.openadsdk.core.bh.sg {
    private final com.bytedance.sdk.openadsdk.core.bh.hm fxn;
    private final com.bytedance.sdk.openadsdk.core.bh.tw gff;
    private final com.bytedance.sdk.openadsdk.core.bh.hm kg;

    public sg(@NonNull Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        int iKg = wc.kg(context, 12.0f);
        int iKg2 = wc.kg(context, 16.0f);
        int iKg3 = wc.kg(context, 20.0f);
        int iKg4 = wc.kg(context, 24.0f);
        int iKg5 = wc.kg(context, 28.0f);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        this.fxn = hmVar;
        hmVar.setId(520093713);
        int iKg6 = wc.kg(getContext(), 5.0f);
        hmVar.setPadding(iKg6, iKg6, iKg6, iKg6);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        hmVar.setScaleType(scaleType);
        hmVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.hm.fxn());
        hmVar.setImageResource(jz.hm(rmu.fxn(), "tt_reward_full_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iKg5, iKg5);
        layoutParams.topMargin = iKg3;
        layoutParams.leftMargin = iKg2;
        layoutParams.setMarginStart(iKg2);
        hmVar.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar2 = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        this.kg = hmVar2;
        hmVar2.setId(520093714);
        hmVar2.setPadding(iKg6, iKg6, iKg6, iKg6);
        hmVar2.setScaleType(scaleType);
        hmVar2.setBackground(com.bytedance.sdk.openadsdk.core.widget.hm.fxn());
        hmVar2.setImageResource(jz.hm(rmu.fxn(), "tt_close_btn"));
        if (hmVar2.getDrawable() != null) {
            hmVar2.getDrawable().setAutoMirrored(true);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iKg5, iKg5);
        layoutParams2.topMargin = iKg3;
        layoutParams2.rightMargin = iKg2;
        layoutParams2.setMarginEnd(iKg2);
        layoutParams2.addRule(11);
        layoutParams2.addRule(21);
        hmVar2.setLayoutParams(layoutParams2);
        hmVar2.setVisibility(4);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.gff = twVar;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, iKg4);
        layoutParams3.topMargin = iKg3;
        layoutParams3.rightMargin = iKg2;
        layoutParams3.addRule(11);
        layoutParams3.setMarginEnd(iKg2);
        layoutParams3.addRule(21);
        twVar.setLayoutParams(layoutParams3);
        twVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.hm.kg());
        twVar.setGravity(17);
        twVar.setPadding(iKg, 0, iKg, 0);
        twVar.setTextColor(-1);
        twVar.setTextSize(1, 14.0f);
        twVar.setVisibility(4);
        addView(hmVar);
        addView(twVar);
        addView(hmVar2);
    }

    public com.bytedance.sdk.openadsdk.core.bh.tw getTopCountDown() {
        return this.gff;
    }

    public View getTopDislike() {
        return this.fxn;
    }

    public com.bytedance.sdk.openadsdk.core.bh.hm getTopSkip() {
        return this.kg;
    }
}
