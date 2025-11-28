package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class rmu extends bh {
    private TextView dx;
    private TextView fxn;
    private TextView iwp;
    private LinearLayout jz;
    private TextView kg;
    private TextView ums;

    public rmu(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        this.fxn = new TextView(this.dgx);
        this.kg = new TextView(this.dgx);
        this.dx = new TextView(this.dgx);
        this.jz = new LinearLayout(this.dgx);
        this.ums = new TextView(this.dgx);
        this.iwp = new TextView(this.dgx);
        this.fxn.setTag(9);
        this.kg.setTag(10);
        this.dx.setTag(12);
        this.jz.addView(this.dx);
        this.jz.addView(this.iwp);
        this.jz.addView(this.kg);
        this.jz.addView(this.ums);
        this.jz.addView(this.fxn);
        addView(this.jz, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.f19960sg, this.tw);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public boolean hm() {
        this.fxn.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.fxn.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.kg.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.kg.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.dx.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.dx.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        this.dx.setText("Function");
        this.kg.setText("Permission list");
        this.ums.setText(" | ");
        this.iwp.setText(" | ");
        this.fxn.setText("Privacy policy");
        com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar = this.mvp;
        if (sgVar != null) {
            this.dx.setTextColor(sgVar.sg());
            this.dx.setTextSize(this.mvp.rb());
            this.kg.setTextColor(this.mvp.sg());
            this.kg.setTextSize(this.mvp.rb());
            this.ums.setTextColor(this.mvp.sg());
            this.iwp.setTextColor(this.mvp.sg());
            this.fxn.setTextColor(this.mvp.sg());
            this.fxn.setTextSize(this.mvp.rb());
            return false;
        }
        this.dx.setTextColor(-1);
        this.dx.setTextSize(12.0f);
        this.kg.setTextColor(-1);
        this.kg.setTextSize(12.0f);
        this.ums.setTextColor(-1);
        this.iwp.setTextColor(-1);
        this.fxn.setTextColor(-1);
        this.fxn.setTextSize(12.0f);
        return false;
    }
}
