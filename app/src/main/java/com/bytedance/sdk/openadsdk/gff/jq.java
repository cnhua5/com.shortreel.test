package com.bytedance.sdk.openadsdk.gff;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.settings.rlu;
import com.bytedance.sdk.openadsdk.gff.hie;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;
import java.util.List;

/* loaded from: classes4.dex */
public class jq extends com.bytedance.sdk.openadsdk.core.bh.gff implements hie.fxn, hie.gff, hie.hm, hie.kg {
    private TextView bh;
    private com.bytedance.sdk.openadsdk.core.bh.tw dgx;
    bh fxn;
    private int gff;
    private com.bytedance.sdk.openadsdk.core.bh.hm hie;
    private final hie hm;
    private View jq;
    private int kg;
    private int mvp;
    private com.bytedance.sdk.openadsdk.core.bh.tw rb;
    private int rlu;

    /* renamed from: sg, reason: collision with root package name */
    private dgx f20189sg;
    private View tw;
    private FilterWord zu;

    public jq(Context context, hie hieVar) {
        this(context, hieVar, null);
    }

    private void gff() {
        if (this.mvp > 0) {
            return;
        }
        this.mvp = wc.gff(getContext());
        int iRb = wc.rb(getContext());
        this.rlu = iRb;
        this.hm.fxn(this.mvp, iRb);
    }

    private boolean hm() {
        if (this.mvp == 0) {
            gff();
        }
        return this.mvp < this.rlu;
    }

    private com.bytedance.sdk.openadsdk.core.bh.tw kg(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = hm() ? this.kg : wc.kg(context, 12.0f);
        layoutParams.gravity = 80;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.gff);
        int iRgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(iRgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(this.gff);
        gradientDrawable2.setColor(iRgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        int i = this.gff;
        twVar.setPadding(0, i, 0, i);
        twVar.setGravity(17);
        twVar.setBackground(stateListDrawable);
        twVar.setTextColor(-1);
        twVar.setTextSize(16.0f);
        twVar.setText(jz.fxn(context, "tt_suggestion_commit"));
        twVar.setEnabled(false);
        twVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.gff.jq.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                jq.this.hm.hm();
            }
        });
        twVar.setLayoutParams(layoutParams);
        return twVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.bh.gff, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams != null) {
            if (this.mvp == 0) {
                gff();
            }
            layoutParams.width = Math.min(this.mvp, this.rlu) - (wc.kg(getContext(), 16.0f) * 2);
        }
    }

    public jq(Context context, hie hieVar, List<FilterWord> list) {
        super(context);
        this.hm = hieVar;
        hieVar.fxn((hie.gff) this);
        hieVar.fxn((hie.kg) this);
        hieVar.fxn((hie.hm) this);
        hieVar.fxn((hie.fxn) this);
        gff();
        fxn(context);
        if (list == null || list.isEmpty()) {
            return;
        }
        kg(list);
    }

    private void fxn(Context context) {
        this.gff = wc.kg(context, 8.0f);
        this.kg = wc.kg(context, 20.0f);
        int iKg = wc.kg(context, 56.0f);
        int iKg2 = wc.kg(context, 30.0f);
        int iKg3 = wc.kg(context, 12.0f);
        if (hm()) {
            iKg3 = this.kg;
        }
        if (!hm()) {
            iKg = iKg2;
        }
        View view = new View(getContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, wc.kg(getContext(), 98.0f));
        view.setBackground(jz.gff(context, "tt_ad_bg_header_gradient"));
        addView(view, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.gff);
        gradientDrawable.setColor(-1);
        setBackground(gradientDrawable);
        setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        int iKg4 = wc.kg(context, 24.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iKg4, iKg4);
        layoutParams3.setMargins(0, iKg3, iKg3, 0);
        layoutParams3.gravity = 8388661;
        hmVar.setImageDrawable(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_titlebar_close_seletor"));
        addView(hmVar, layoutParams3);
        hmVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.gff.jq.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                jq.this.hm.rb();
            }
        });
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar2 = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        this.hie = hmVar2;
        hmVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.gff.jq.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                jq.this.kg();
            }
        });
        this.hie.setVisibility(8);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iKg4, iKg4);
        layoutParams4.setMargins(iKg3, iKg3, 0, 0);
        layoutParams4.gravity = 8388659;
        Drawable drawableFxn = com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_leftbackicon_selector");
        drawableFxn.setAutoMirrored(true);
        this.hie.setImageDrawable(drawableFxn);
        addView(this.hie, layoutParams4);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams5.setMargins(iKg3, iKg, iKg3, iKg3);
        rbVar.setOrientation(1);
        addView(rbVar, layoutParams5);
        View viewGff = gff(context);
        this.tw = viewGff;
        rbVar.addView(viewGff);
        View viewHm = hm(context);
        this.jq = viewHm;
        rbVar.addView(viewHm);
        com.bytedance.sdk.openadsdk.core.bh.tw twVarKg = kg(context);
        this.rb = twVarKg;
        rbVar.addView(twVarKg);
    }

    private View hm(Context context) {
        int iKg;
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setOrientation(1);
        if (!hm()) {
            iKg = wc.kg(context, 200.0f);
        } else {
            iKg = wc.kg(context, 358.0f);
        }
        rbVar.setLayoutParams(new LinearLayout.LayoutParams(-1, iKg));
        TextView textView = new TextView(context);
        textView.setText(jz.fxn(context, "tt_select_reason"));
        textView.setTextSize(hm() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = wc.kg(context, hm() ? 24.0f : 4.0f);
        rbVar.addView(textView, layoutParams);
        bh bhVar = new bh(context, this.hm);
        this.fxn = bhVar;
        rbVar.addView(bhVar);
        if (rlu.jt().ei()) {
            com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
            this.dgx = twVar;
            twVar.setId(xdg.ync);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = hm() ? this.kg : wc.kg(context, 6.0f);
            layoutParams2.gravity = 17;
            this.dgx.setLayoutParams(layoutParams2);
            this.dgx.setFocusable(false);
            this.dgx.setHint(jz.fxn(context, "tt_add_bad_reason"));
            this.dgx.setHintTextColor(Color.parseColor("#57000000"));
            this.dgx.setTextColor(Color.rgb(22, 24, 35));
            this.dgx.setTextSize(15.0f);
            this.dgx.setGravity(GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK);
            this.dgx.setVisibility(0);
            this.dgx.setPadding(0, wc.kg(context, 15.0f), 0, wc.kg(context, 14.0f));
            this.dgx.setEllipsize(TextUtils.TruncateAt.END);
            this.dgx.setSingleLine();
            this.dgx.setMaxLines(1);
            this.dgx.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.gff.jq.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    jq.this.hm.bh();
                }
            });
            rbVar.addView(this.dgx, layoutParams2);
            rbVar.addView(new dgx(context, Color.argb(128, 0, 0, 0)));
        }
        rbVar.setVisibility(8);
        return rbVar;
    }

    private View gff(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        rbVar.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setText(jz.fxn(context, "tt_like_this_ad"));
        textView.setTextSize(hm() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        rbVar.addView(textView, layoutParams);
        TextView textView2 = new TextView(context);
        textView2.setText(jz.fxn(context, "tt_feel_hint"));
        textView2.setTextSize(hm() ? 14 : 10);
        textView2.setAlpha(0.5f);
        textView2.setTextColor(Color.parseColor("#161823"));
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        if (hm()) {
            layoutParams2.topMargin = wc.kg(context, 4.0f);
        }
        rbVar.addView(textView2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        int iKg = wc.kg(context, 16.0f);
        int iKg2 = wc.kg(context, 12.0f);
        int iKg3 = wc.kg(context, 8.0f);
        if (hm()) {
            layoutParams3.topMargin = iKg;
            layoutParams3.bottomMargin = iKg;
        } else {
            layoutParams3.topMargin = iKg2;
            layoutParams3.bottomMargin = iKg3;
        }
        rbVar.addView(rbVar2, layoutParams3);
        rbVar2.addView(new rb(context, 1, this.hm));
        rb rbVar3 = new rb(context, 2, this.hm);
        ViewGroup.LayoutParams layoutParams4 = rbVar3.getLayoutParams();
        boolean z = layoutParams4 instanceof LinearLayout.LayoutParams;
        ViewGroup.LayoutParams layoutParams5 = layoutParams4;
        if (!z) {
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2);
            layoutParams6.weight = 1.0f;
            layoutParams5 = layoutParams6;
        }
        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams7.leftMargin = iKg;
        layoutParams7.rightMargin = iKg;
        rbVar2.addView(rbVar3, layoutParams5);
        rbVar2.addView(new rb(context, 3, this.hm));
        dgx dgxVar = new dgx(context);
        this.f20189sg = dgxVar;
        rbVar.addView(dgxVar);
        this.bh = new TextView(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        if (!hm()) {
            iKg = iKg3;
        }
        layoutParams8.topMargin = iKg;
        this.bh.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.bh.setPadding(iKg2, iKg3, iKg2, iKg3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(iKg3);
        gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
        this.bh.setBackground(gradientDrawable);
        this.bh.setText(jz.fxn(context, "tt_report_this_ad"));
        this.bh.setTextSize(hm() ? 14 : 12);
        Drawable drawableGff = jz.gff(context, "tt_report_ad_arrow");
        drawableGff.setBounds(0, 0, iKg2, iKg2);
        this.bh.setCompoundDrawables(null, null, drawableGff, null);
        this.bh.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.gff.jq.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                jq.this.fxn();
            }
        });
        rbVar.addView(this.bh, layoutParams8);
        return rbVar;
    }

    private void kg(List<FilterWord> list) {
        this.fxn.fxn(list);
    }

    public void kg() {
        View view = this.jq;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.tw;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = this.hie;
        if (hmVar != null) {
            hmVar.setVisibility(8);
        }
        hie hieVar = this.hm;
        if (hieVar != null) {
            FilterWord filterWord = this.zu;
            if (filterWord != null) {
                hieVar.fxn(filterWord);
            } else {
                hieVar.fxn(hie.fxn);
            }
            this.hm.gff(null);
        }
    }

    public void fxn() {
        View view = this.jq;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.tw;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = this.hie;
        if (hmVar != null) {
            hmVar.setVisibility(0);
        }
        hie hieVar = this.hm;
        if (hieVar == null || !hieVar.gff()) {
            return;
        }
        this.zu = this.hm.kg();
    }

    @Override // com.bytedance.sdk.openadsdk.gff.hie.gff
    public void fxn(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.rb != null && TextUtils.isEmpty(this.hm.sg())) {
            this.rb.setEnabled(!hie.fxn.equals(filterWord));
        }
        if (rb.fxn.equals(filterWord) || rb.kg.equals(filterWord)) {
            this.bh.setVisibility(8);
            this.f20189sg.setVisibility(8);
        }
        if (rb.gff.equals(filterWord) || hie.fxn.equals(filterWord)) {
            this.bh.setVisibility(0);
            this.f20189sg.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gff.hie.kg
    public void fxn(int i) {
        if (hie.gff == i) {
            this.zu = null;
            kg();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gff.hie.hm
    public void fxn(String str) {
        com.bytedance.sdk.openadsdk.core.bh.tw twVar;
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = this.dgx;
        if (twVar2 != null) {
            twVar2.setText(str);
        }
        if (TextUtils.isEmpty(str)) {
            hie hieVar = this.hm;
            if (hieVar == null || (twVar = this.rb) == null) {
                return;
            }
            twVar.setEnabled(hieVar.gff());
            return;
        }
        com.bytedance.sdk.openadsdk.core.bh.tw twVar3 = this.rb;
        if (twVar3 != null) {
            twVar3.setEnabled(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gff.hie.fxn
    public void fxn(List<FilterWord> list) {
        kg(list);
    }
}
