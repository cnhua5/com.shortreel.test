package com.bytedance.sdk.openadsdk.component.jq;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.core.widget.xdg;
import com.bytedance.sdk.openadsdk.utils.dgx;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class bh extends gff {
    private final com.bytedance.sdk.openadsdk.core.bh.rb rlu;
    private final xdg zu;

    public bh(Context context, jz jzVar) {
        super(context);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#EDFCFF"), Color.parseColor("#FFF6FD")}));
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        this.rlu = rbVar;
        rbVar.setId(520093758);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = wc.kg(context, 24.0f);
        layoutParams.topMargin = wc.kg(context, 56.0f);
        rbVar.setLayoutParams(layoutParams);
        rbVar.setClickable(false);
        rbVar.setGravity(16);
        rbVar.setOrientation(0);
        rmu rmuVar = new rmu(context);
        this.bh = rmuVar;
        rmuVar.setId(520093759);
        this.bh.setLayoutParams(new LinearLayout.LayoutParams(wc.kg(context, 24.0f), wc.kg(context, 24.0f)));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.f20081sg = twVar;
        twVar.setId(520093761);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = wc.kg(context, 8.0f);
        this.f20081sg.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = this.f20081sg;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar2.setEllipsize(truncateAt);
        this.f20081sg.setMaxLines(2);
        this.f20081sg.setTextColor(Color.parseColor("#161823"));
        this.f20081sg.setTextSize(12.0f);
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(wc.kg(context, 327.0f), -2);
        layoutParams3.addRule(13);
        layoutParams3.leftMargin = wc.kg(context, 24.0f);
        layoutParams3.rightMargin = wc.kg(context, 24.0f);
        sgVar.setLayoutParams(layoutParams3);
        rmu rmuVar2 = new rmu(context);
        this.jq = rmuVar2;
        int i = com.bytedance.sdk.openadsdk.utils.xdg.pc;
        rmuVar2.setId(i);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(wc.kg(context, 80.0f), wc.kg(context, 80.0f));
        layoutParams4.addRule(14);
        this.jq.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar3 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.hie = twVar3;
        int i2 = com.bytedance.sdk.openadsdk.utils.xdg.wb;
        twVar3.setId(i2);
        this.hie.setTextSize(24.0f);
        this.hie.setTextColor(Color.parseColor("#161823"));
        this.hie.setGravity(17);
        this.hie.setMaxLines(1);
        this.hie.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, i);
        layoutParams5.topMargin = wc.kg(context, 12.0f);
        layoutParams5.addRule(14);
        this.hie.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar4 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.dgx = twVar4;
        int i3 = com.bytedance.sdk.openadsdk.utils.xdg.vrf;
        twVar4.setId(i3);
        this.dgx.setTextSize(16.0f);
        this.dgx.setTextColor(Color.parseColor("#80161823"));
        this.dgx.setGravity(17);
        this.dgx.setMaxLines(2);
        this.dgx.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, i2);
        layoutParams6.topMargin = wc.kg(context, 4.0f);
        layoutParams6.addRule(14);
        this.dgx.setLayoutParams(layoutParams6);
        xdg xdgVar = new xdg(context);
        this.zu = xdgVar;
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(14);
        layoutParams7.topMargin = wc.kg(context, 12.0f);
        xdgVar.setLayoutParams(layoutParams7);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar5 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.rb = twVar5;
        twVar5.setId(520093717);
        this.rb.setBackground(dgx.fxn(context, "tt_reward_full_video_backup_btn_bg"));
        this.rb.setEllipsize(truncateAt);
        this.rb.setLines(1);
        this.rb.setGravity(17);
        this.rb.setTextColor(-1);
        this.rb.setTextSize(16.0f);
        this.rb.setTag("open_ad_click_button_tag");
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, wc.kg(context, 44.0f));
        layoutParams8.addRule(3, i3);
        layoutParams8.topMargin = wc.kg(context, 54.0f);
        layoutParams8.addRule(14);
        this.rb.setLayoutParams(layoutParams8);
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, jzVar);
        this.hm = pAGLogoViewCreatePAGLogoViewByMaterial;
        pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093757);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, wc.kg(context, 14.0f));
        layoutParams9.leftMargin = wc.kg(context, 16.0f);
        layoutParams9.bottomMargin = wc.kg(context, 24.0f);
        layoutParams9.addRule(12);
        this.hm.setLayoutParams(layoutParams9);
        addView(this.tw);
        rbVar.addView(this.bh);
        rbVar.addView(this.f20081sg);
        addView(rbVar);
        sgVar.addView(this.jq);
        sgVar.addView(this.hie);
        sgVar.addView(this.dgx);
        sgVar.addView(xdgVar);
        sgVar.addView(this.rb);
        addView(sgVar);
        addView(this.hm);
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public com.bytedance.sdk.openadsdk.core.bh.hm getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public com.bytedance.sdk.openadsdk.core.bh.tw getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public xdg getScoreBar() {
        return this.zu;
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public View getUserInfo() {
        return this.rlu;
    }
}
