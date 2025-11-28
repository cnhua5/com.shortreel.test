package com.bytedance.sdk.openadsdk.zu;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class zu extends com.bytedance.sdk.openadsdk.core.bh.sg {
    public zu(Context context) {
        this(context, null);
    }

    private void fxn(Context context) {
        setBackgroundColor(Color.parseColor("#000000"));
        setId(520093726);
        int iKg = wc.kg(context, 60.0f);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar.setId(xdg.jch);
        gffVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        gffVar.setBackgroundColor(0);
        addView(gffVar);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        hmVar.setId(xdg.lu);
        hmVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        hmVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        gffVar.addView(hmVar);
        com.bytedance.sdk.openadsdk.core.bh.bh bhVar = new com.bytedance.sdk.openadsdk.core.bh.bh(context);
        bhVar.setId(xdg.opx);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iKg, iKg);
        layoutParams.gravity = 17;
        bhVar.setLayoutParams(layoutParams);
        bhVar.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_video_loading_progress_bar"));
        gffVar.addView(bhVar);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar2 = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        hmVar2.setId(xdg.jg);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        hmVar2.setLayoutParams(layoutParams2);
        hmVar2.setScaleType(ImageView.ScaleType.CENTER);
        hmVar2.setImageDrawable(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_play_movebar_textpage"));
        hmVar2.setVisibility(8);
        addView(hmVar2);
        View mvpVar = new mvp(context);
        mvpVar.setId(xdg.op);
        mvpVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(mvpVar);
    }

    public zu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public zu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        fxn(context);
    }
}
