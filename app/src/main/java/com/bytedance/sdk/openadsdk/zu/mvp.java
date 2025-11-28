package com.bytedance.sdk.openadsdk.zu;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class mvp extends com.bytedance.sdk.openadsdk.core.bh.sg {
    public mvp(Context context) {
        this(context, null);
    }

    private void fxn(Context context) {
        setId(xdg.op);
        setVisibility(8);
        setBackgroundColor(Color.parseColor("#7f000000"));
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(getContext());
        hmVar.setId(xdg.qx);
        hmVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        hmVar.setImageTintMode(PorterDuff.Mode.SRC_OVER);
        hmVar.setImageTintList(ColorStateList.valueOf(Color.parseColor("#7f000000")));
        hmVar.setBackgroundColor(Color.parseColor("#7f000000"));
        hmVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(hmVar);
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(context);
        sgVar.setId(xdg.zc);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        sgVar.setLayoutParams(layoutParams);
        addView(sgVar);
        int iKg = wc.kg(context, 44.0f);
        com.bytedance.sdk.openadsdk.core.widget.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.widget.fxn(context);
        int i = xdg.wc;
        fxnVar.setId(i);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iKg, iKg);
        layoutParams2.addRule(14);
        fxnVar.setLayoutParams(layoutParams2);
        fxnVar.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        sgVar.addView(fxnVar);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar.setId(xdg.zk);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iKg, iKg);
        layoutParams3.addRule(8, i);
        layoutParams3.addRule(19, i);
        layoutParams3.addRule(5, i);
        layoutParams3.addRule(7, i);
        layoutParams3.addRule(18, i);
        layoutParams3.addRule(6, i);
        layoutParams3.addRule(14);
        twVar.setLayoutParams(layoutParams3);
        twVar.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_circle_solid_mian"));
        twVar.setGravity(17);
        twVar.setTextColor(-1);
        twVar.setTextSize(2, 19.0f);
        twVar.setTypeface(Typeface.defaultFromStyle(1));
        twVar.setVisibility(8);
        sgVar.addView(twVar);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        int i2 = xdg.ei;
        twVar2.setId(i2);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(3, i);
        layoutParams4.addRule(14);
        layoutParams4.topMargin = wc.kg(context, 6.0f);
        twVar2.setLayoutParams(layoutParams4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar2.setEllipsize(truncateAt);
        twVar2.setMaxLines(1);
        twVar2.setTextColor(-1);
        twVar2.setTextSize(2, 12.0f);
        sgVar.addView(twVar2);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar3 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar3.setId(xdg.kee);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(wc.kg(context, 100.0f), wc.kg(context, 28.0f));
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, i2);
        layoutParams5.topMargin = wc.kg(context, 20.0f);
        twVar3.setLayoutParams(layoutParams5);
        twVar3.setMinWidth(wc.kg(context, 72.0f));
        twVar3.setMaxLines(1);
        twVar3.setEllipsize(truncateAt);
        twVar3.setTextColor(-1);
        twVar3.setTextSize(2, 14.0f);
        twVar3.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_ad_cover_btn_begin_bg"));
        twVar3.setGravity(17);
        int iKg2 = wc.kg(context, 10.0f);
        int iKg3 = wc.kg(context, 2.0f);
        twVar3.setPadding(iKg2, iKg3, iKg2, iKg3);
        twVar3.setVisibility(8);
        sgVar.addView(twVar3);
    }

    public mvp(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public mvp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        fxn(context);
    }
}
