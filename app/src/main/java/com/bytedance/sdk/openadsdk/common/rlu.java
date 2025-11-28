package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.widget.fxn.bh;

/* loaded from: classes4.dex */
public class rlu {
    private final String bh;
    private final jz fxn;
    private final Context gff;
    private com.bytedance.sdk.component.jq.bh hm;
    private RelativeLayout kg;
    private ImageView rb;

    /* renamed from: sg, reason: collision with root package name */
    private je f20073sg;
    private xdg tw;

    public rlu(Context context, jz jzVar, String str) {
        this.gff = context;
        this.fxn = jzVar;
        this.bh = str;
        bh();
    }

    private void bh() {
        RelativeLayout relativeLayoutFxn = fxn(this.gff);
        this.kg = relativeLayoutFxn;
        this.hm = (com.bytedance.sdk.component.jq.bh) relativeLayoutFxn.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ps);
        je jeVar = new je(this.gff, (RelativeLayout) this.kg.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.qn), this.fxn);
        this.f20073sg = jeVar;
        this.rb = jeVar.gff();
        this.tw = new xdg(this.gff, (LinearLayout) this.kg.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ncz), this.hm, this.fxn, this.bh);
    }

    private static RelativeLayout fxn(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView(new jq(context));
        com.bytedance.sdk.component.jq.bh bhVar = new com.bytedance.sdk.component.jq.bh(context);
        bhVar.setId(com.bytedance.sdk.openadsdk.utils.xdg.ps);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, com.bytedance.sdk.openadsdk.utils.xdg.qn);
        relativeLayout.addView(bhVar, layoutParams);
        tw twVar = new tw(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(twVar.getLayoutParams());
        layoutParams2.addRule(12);
        relativeLayout.addView(twVar, layoutParams2);
        return relativeLayout;
    }

    public ImageView gff() {
        return this.rb;
    }

    public com.bytedance.sdk.component.jq.bh hm() {
        return this.hm;
    }

    public void kg() {
        je jeVar = this.f20073sg;
        if (jeVar != null) {
            jeVar.kg();
        }
        xdg xdgVar = this.tw;
        if (xdgVar != null) {
            xdgVar.kg();
        }
    }

    public View rb() {
        return this.kg;
    }

    public void fxn() {
        je jeVar = this.f20073sg;
        if (jeVar != null) {
            jeVar.fxn();
        }
        xdg xdgVar = this.tw;
        if (xdgVar != null) {
            xdgVar.fxn();
        }
    }

    public void fxn(WebView webView, int i, bh.fxn fxnVar) {
        je jeVar = this.f20073sg;
        if (jeVar != null) {
            jeVar.fxn(i);
        }
        xdg xdgVar = this.tw;
        if (xdgVar != null) {
            xdgVar.fxn(webView, fxnVar);
        }
    }
}
