package com.bytedance.sdk.openadsdk.zu;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class rb extends hie {

    /* renamed from: sg, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.bh.hm f20219sg;
    private com.bytedance.sdk.openadsdk.core.bh.tw tw;

    public rb(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.zu.hie
    public void fxn(Context context) {
        int iKg = wc.kg(context, 6.0f);
        setPadding(iKg, iKg, iKg, iKg);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVarRb = rb(context);
        this.fxn = gffVarRb;
        gffVarRb.setId(xdg.oox);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        int iKg2 = wc.kg(context, 26.0f);
        layoutParams.topMargin = iKg2;
        this.fxn.setLayoutParams(layoutParams);
        addView(this.fxn);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        this.f20219sg = hmVar;
        hmVar.setId(xdg.jt);
        this.f20219sg.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.topMargin = iKg2;
        this.f20219sg.setLayoutParams(layoutParams2);
        addView(this.f20219sg);
        PAGLogoView pAGLogoViewTw = tw(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        int iKg3 = wc.kg(context, 10.0f);
        layoutParams3.leftMargin = iKg3;
        layoutParams3.topMargin = iKg3;
        layoutParams3.bottomMargin = iKg3;
        pAGLogoViewTw.setLayoutParams(layoutParams3);
        addView(pAGLogoViewTw);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        rbVar.setOrientation(0);
        rbVar.setGravity(17);
        addView(rbVar);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.tw = twVar;
        twVar.setId(xdg.cj);
        this.tw.setEllipsize(TextUtils.TruncateAt.END);
        this.tw.setMaxLines(1);
        this.tw.setTextColor(-1);
        this.tw.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        this.tw.setLayoutParams(layoutParams4);
        rbVar.addView(this.tw);
    }

    public com.bytedance.sdk.openadsdk.core.bh.tw getTtBuDescTV() {
        return this.tw;
    }

    public com.bytedance.sdk.openadsdk.core.bh.hm getTtBuImg() {
        return this.f20219sg;
    }

    public rb(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public rb(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
