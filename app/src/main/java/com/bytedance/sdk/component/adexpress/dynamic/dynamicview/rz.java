package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class rz extends bh implements com.bytedance.sdk.component.adexpress.dynamic.rb {
    boolean dx;
    TextView fxn;
    FrameLayout kg;

    public rz(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        this.dx = false;
        View view = new View(context);
        this.ckl = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.fxn = new TextView(context);
        this.kg = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, 40.0f), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.fxn.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.fxn.setBackground(gradientDrawable);
        this.fxn.setTextSize(10.0f);
        this.fxn.setGravity(17);
        this.fxn.setTextColor(-1);
        this.fxn.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            addView(this.kg, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.fxn);
        addView(this.ckl, getWidgetLayoutParams());
        if (!com.bytedance.sdk.component.adexpress.hm.kg()) {
            addView(this.kg, getWidgetLayoutParams());
        }
        dynamicRootView.videoView = this.kg;
        dynamicRootView.setVideoListener(this);
    }

    private void gff(View view) {
        if (view == this.fxn || view == ((bh) this).ud) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.bytedance.sdk.component.adexpress.dynamic.fxn.bh)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            gff(viewGroup.getChildAt(i));
            i++;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.rb
    public void fxn() {
        this.fxn.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        super.jq();
        double dSg = 0.0d;
        double dBh = 0.0d;
        for (com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVarMvp = this.rlu; twVarMvp != null; twVarMvp = twVarMvp.mvp()) {
            dBh = (dBh + twVarMvp.bh()) - twVarMvp.hm();
            dSg = (dSg + twVarMvp.sg()) - twVarMvp.rb();
        }
        try {
            float f = (float) dBh;
            int iFxn = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), f);
            int iFxn2 = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), f + this.rb);
            if (com.bytedance.sdk.component.adexpress.hm.kg.fxn(getContext())) {
                int dynamicWidth = ((je) this.zu.getChildAt(0)).getDynamicWidth();
                int i = dynamicWidth - iFxn2;
                iFxn2 = dynamicWidth - iFxn;
                iFxn = i;
            }
            if ("open_ad".equals(this.zu.getRenderRequest().hm())) {
                this.zu.videoView = this.kg;
            } else {
                float f2 = (float) dSg;
                ((je) this.zu.getChildAt(0)).fxn.fxn(iFxn, (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), f2), iFxn2, (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), f2 + this.bh));
            }
        } catch (Exception unused) {
        }
        this.zu.updateRenderInfoForVideo(dBh, dSg, this.rb, this.bh, this.mvp.ckl());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public boolean rb() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.rb
    public void setTimeUpdate(int i) {
        if (!this.rlu.hie().rb().opx() || i <= 0 || this.dx) {
            this.dx = true;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                gff(getChildAt(i2));
            }
            this.fxn.setVisibility(8);
            return;
        }
        String str = (i >= 60 ? "0" + (i / 60) : "00") + ":";
        int i3 = i % 60;
        this.fxn.setText(i3 > 9 ? str + i3 : str + "0" + i3);
        this.fxn.setVisibility(0);
    }
}
