package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class dgx extends FrameLayout {
    private com.bytedance.sdk.openadsdk.core.bh.tw bh;
    private boolean fxn;
    private TextView gff;
    private xdg hm;
    private com.bytedance.sdk.openadsdk.core.gff.fxn jq;
    private rmu kg;
    private PAGLogoView rb;

    /* renamed from: sg */
    private jz f20167sg;
    private String tw;

    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.dgx$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                TTWebsiteActivity.fxn(dgx.this.getContext(), dgx.this.f20167sg, dgx.this.tw);
            } catch (Throwable unused) {
            }
        }
    }

    public dgx(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.xdg.dpn);
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar) {
        this.jq = fxnVar;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            fxn();
        }
    }

    private void kg() {
        Context context = getContext();
        boolean z = this.f20167sg.hyg() == 1;
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setGravity(1);
        rbVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = z ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(wc.kg(context, 327.0f), -2);
        layoutParams.gravity = 17;
        int iKg = wc.kg(context, 24.0f);
        layoutParams.rightMargin = iKg;
        layoutParams.leftMargin = iKg;
        addView(rbVar, layoutParams);
        rmu rmuVar = new rmu(context);
        this.kg = rmuVar;
        rmuVar.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(wc.kg(context, 80.0f), wc.kg(context, 80.0f));
        layoutParams2.bottomMargin = wc.kg(context, 12.0f);
        rbVar.addView(this.kg, layoutParams2);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.gff = twVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar.setEllipsize(truncateAt);
        this.gff.setGravity(17);
        this.gff.setMaxLines(2);
        this.gff.setMaxWidth(wc.kg(context, 180.0f));
        this.gff.setTextColor(-1);
        this.gff.setTextSize(2, 24.0f);
        rbVar.addView(this.gff, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.bh = twVar2;
        twVar2.setEllipsize(truncateAt);
        this.bh.setGravity(17);
        this.bh.setMaxLines(2);
        this.bh.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.bh.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = wc.kg(context, 8.0f);
        rbVar.addView(this.bh, layoutParams3);
        this.hm = new xdg(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, wc.kg(context, 16.0f));
        layoutParams4.topMargin = wc.kg(context, 12.0f);
        this.hm.setVisibility(8);
        rbVar.addView(this.hm, layoutParams4);
        this.rb = PAGLogoView.createPAGLogoViewByMaterial(context, this.f20167sg);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, wc.kg(context, 14.0f));
        layoutParams5.gravity = 8388691;
        layoutParams5.leftMargin = wc.kg(context, 18.0f);
        if (z) {
            layoutParams5.bottomMargin = wc.kg(context, 61.0f);
        } else {
            layoutParams5.bottomMargin = wc.kg(context, 24.0f);
        }
        addView(this.rb, layoutParams5);
    }

    public void fxn(jz jzVar, String str, com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar) {
        this.f20167sg = jzVar;
        this.tw = str;
        this.jq = fxnVar;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void fxn() {
        if (this.fxn) {
            return;
        }
        this.fxn = true;
        kg();
        if (this.kg != null && this.f20167sg.ib() != null && !TextUtils.isEmpty(this.f20167sg.ib().fxn())) {
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.f20167sg.ib(), this.kg, this.f20167sg);
        }
        xdg xdgVar = this.hm;
        if (xdgVar != null) {
            wc.fxn((TextView) null, xdgVar, this.f20167sg);
            if (this.f20167sg.bz() != null) {
                this.hm.setVisibility(0);
            }
        }
        if (this.gff != null) {
            if (this.f20167sg.bz() != null && !TextUtils.isEmpty(this.f20167sg.bz().kg())) {
                this.gff.setText(this.f20167sg.bz().kg());
            } else if (!TextUtils.isEmpty(this.f20167sg.qx())) {
                this.gff.setText(this.f20167sg.qx());
            } else {
                this.gff.setVisibility(8);
            }
        }
        if (this.bh != null) {
            String strTa = this.f20167sg.ta();
            if (!TextUtils.isEmpty(strTa)) {
                this.bh.setText(strTa);
            } else {
                this.bh.setVisibility(8);
            }
        }
        this.rb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.dgx.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.fxn(dgx.this.getContext(), dgx.this.f20167sg, dgx.this.tw);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
