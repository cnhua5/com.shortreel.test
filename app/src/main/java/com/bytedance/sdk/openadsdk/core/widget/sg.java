package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.zn;

/* loaded from: classes4.dex */
public class sg extends com.bytedance.sdk.openadsdk.core.bh.sg {
    private boolean bh;
    private rmu fxn;
    private tw gff;
    private com.bytedance.sdk.openadsdk.core.bh.tw hm;
    private com.bytedance.sdk.openadsdk.core.bh.tw kg;
    private boolean rb;

    public sg(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (fxn()) {
            kg();
        }
    }

    public boolean fxn() {
        return true;
    }

    @Nullable
    public com.bytedance.sdk.openadsdk.core.bh.tw getDownloadButton() {
        return this.hm;
    }

    @Nullable
    public tw getLoadingProgressBar() {
        return this.gff;
    }

    public void kg() {
        if (this.rb) {
            return;
        }
        this.rb = true;
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        rmu rmuVar = new rmu(context);
        this.fxn = rmuVar;
        rmuVar.setId(520093745);
        int iKg = wc.kg(context, 64.0f);
        this.fxn.setLayoutParams(new RelativeLayout.LayoutParams(iKg, iKg));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.kg = twVar;
        twVar.setId(520093746);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(wc.kg(context, 219.0f), -2);
        layoutParams2.topMargin = wc.kg(context, 16.0f);
        this.kg.setLayoutParams(layoutParams2);
        this.kg.setEllipsize(TextUtils.TruncateAt.END);
        this.kg.setGravity(17);
        this.kg.setMaxWidth(wc.kg(context, 150.0f));
        this.kg.setMaxLines(2);
        this.kg.setTextColor(-1);
        this.kg.setTextSize(1, 16.0f);
        tw twVar2 = new tw(context);
        this.gff = twVar2;
        twVar2.setId(520093748);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(wc.kg(context, 219.0f), wc.kg(context, 6.0f));
        layoutParams3.topMargin = wc.kg(context, 24.0f);
        this.gff.setLayoutParams(layoutParams3);
        this.hm = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(wc.kg(context, 138.0f), wc.kg(context, 42.0f));
        layoutParams4.topMargin = wc.kg(context, 48.0f);
        this.hm.setLayoutParams(layoutParams4);
        this.hm.setTextColor(-1);
        this.hm.setTextSize(16.0f);
        this.hm.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(2, -1);
        gradientDrawable.setCornerRadius(layoutParams4.height / 2);
        this.hm.setBackground(gradientDrawable);
        linearLayout.addView(this.fxn);
        linearLayout.addView(this.kg);
        linearLayout.addView(this.gff);
        linearLayout.addView(this.hm);
        addView(linearLayout);
    }

    public void setProgress(int i) {
        tw twVar = this.gff;
        if (twVar != null) {
            twVar.setProgress(i);
        }
    }

    public void fxn(jz jzVar, int i) {
        if (!this.rb || jzVar == null || this.bh) {
            return;
        }
        this.bh = true;
        boolean zOn = jzVar.on();
        if (zOn || jzVar.ib() == null || TextUtils.isEmpty(jzVar.ib().fxn())) {
            this.fxn.setVisibility(8);
        } else {
            try {
                com.bytedance.sdk.openadsdk.jq.hm.fxn(jzVar.ib()).gff(1).fxn(new com.bytedance.sdk.openadsdk.jq.kg(jzVar, jzVar.ib().fxn(), new zn(this.fxn)));
            } catch (Throwable unused) {
            }
        }
        if (zOn) {
            this.kg.setText("Loading");
        } else if (TextUtils.isEmpty(jzVar.ta())) {
            this.kg.setVisibility(8);
        } else {
            this.kg.setText(jzVar.ta());
        }
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = this.hm;
        if (twVar != null) {
            twVar.setText(jzVar.rp());
        }
    }
}
