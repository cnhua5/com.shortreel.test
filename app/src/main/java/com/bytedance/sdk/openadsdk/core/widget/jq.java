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
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class jq extends FrameLayout {
    private PAGLogoView bh;
    private com.bytedance.sdk.openadsdk.core.gff.fxn dgx;
    private boolean fxn;
    private TextView gff;
    private boolean hie;
    private xdg hm;
    private String jq;
    private rmu kg;
    private TextView rb;

    /* renamed from: sg */
    private com.bytedance.sdk.openadsdk.core.bh.tw f20173sg;
    private jz tw;

    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.jq$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                TTWebsiteActivity.fxn(jq.this.getContext(), jq.this.tw, jq.this.jq);
            } catch (Throwable unused) {
            }
        }
    }

    public jq(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.xdg.rrd);
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar) {
        this.dgx = fxnVar;
        TextView textView = this.rb;
        if (textView != null) {
            textView.setOnClickListener(fxnVar);
            this.rb.setOnTouchListener(this.dgx);
        }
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
        boolean z = this.tw.hyg() == 1;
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
        this.f20173sg = twVar2;
        twVar2.setEllipsize(truncateAt);
        this.f20173sg.setGravity(17);
        this.f20173sg.setMaxLines(2);
        this.f20173sg.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.f20173sg.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = wc.kg(context, 8.0f);
        rbVar.addView(this.f20173sg, layoutParams3);
        this.hm = new xdg(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, wc.kg(context, 16.0f));
        layoutParams4.topMargin = wc.kg(context, 12.0f);
        this.hm.setVisibility(8);
        rbVar.addView(this.hm, layoutParams4);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar3 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.rb = twVar3;
        twVar3.setId(520093707);
        this.rb.setGravity(17);
        this.rb.setText(com.bytedance.sdk.component.utils.jz.fxn(context, "tt_video_download_apk"));
        this.rb.setTextColor(-1);
        this.rb.setTextSize(2, 16.0f);
        this.rb.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, wc.kg(context, 44.0f));
        layoutParams5.topMargin = wc.kg(context, 54.0f);
        rbVar.addView(this.rb, layoutParams5);
        if (!this.hie && this.tw.itd() && ggo.gff(this.tw)) {
            this.rb.setVisibility(8);
        }
        this.bh = PAGLogoView.createPAGLogoViewByMaterial(context, this.tw);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, wc.kg(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = wc.kg(context, 18.0f);
        if (z) {
            layoutParams6.bottomMargin = wc.kg(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = wc.kg(context, 24.0f);
        }
        addView(this.bh, layoutParams6);
    }

    public void fxn(jz jzVar, String str, com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar, boolean z) {
        this.tw = jzVar;
        this.jq = str;
        this.hie = z;
        this.dgx = fxnVar;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void fxn() {
        if (this.fxn) {
            return;
        }
        this.fxn = true;
        kg();
        this.rb.setOnClickListener(this.dgx);
        this.rb.setOnTouchListener(this.dgx);
        String strRp = this.tw.rp();
        if (!TextUtils.isEmpty(strRp)) {
            this.rb.setText(strRp);
        }
        if (this.kg != null && this.tw.ib() != null && !TextUtils.isEmpty(this.tw.ib().fxn())) {
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.tw.ib(), this.kg, this.tw);
        }
        xdg xdgVar = this.hm;
        if (xdgVar != null) {
            wc.fxn((TextView) null, xdgVar, this.tw);
            if (this.tw.bz() != null) {
                this.hm.setVisibility(0);
            }
        }
        if (this.gff != null) {
            if (this.tw.bz() != null && !TextUtils.isEmpty(this.tw.bz().kg())) {
                this.gff.setText(this.tw.bz().kg());
            } else if (!TextUtils.isEmpty(this.tw.qx())) {
                this.gff.setText(this.tw.qx());
            } else {
                this.gff.setVisibility(8);
            }
        }
        if (this.f20173sg != null) {
            String strTa = this.tw.ta();
            if (!TextUtils.isEmpty(strTa)) {
                this.f20173sg.setText(strTa);
            } else {
                this.f20173sg.setVisibility(8);
            }
        }
        this.bh.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.jq.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.fxn(jq.this.getContext(), jq.this.tw, jq.this.jq);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
