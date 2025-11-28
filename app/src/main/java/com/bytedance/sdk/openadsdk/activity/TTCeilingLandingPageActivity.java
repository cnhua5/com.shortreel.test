package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.ud;
import com.bytedance.sdk.openadsdk.core.widget.fxn.bh;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.hm.mvp;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.ums;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class TTCeilingLandingPageActivity extends TTBaseLandingPageActivity {
    private int bh;
    private com.bytedance.sdk.component.jq.bh dgx;
    fxn fxn;
    private ils gff;
    private com.bytedance.sdk.openadsdk.common.hm hie;
    private String hm;
    private mvp jq;
    private jz kg;
    private String rb;

    /* renamed from: sg, reason: collision with root package name */
    private String f20045sg;

    public interface fxn {
        void fxn();
    }

    private void gff() {
        ils ilsVar = new ils(this);
        this.gff = ilsVar;
        ilsVar.kg(this.dgx).gff(this.hm).hm(this.rb).fxn(this.kg).kg(this.bh).fxn(this.kg.fqm()).rb(this.kg.mvk()).fxn(this.dgx).kg("landingpage_split_ceiling");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!zu.rb()) {
            finish();
            return;
        }
        Intent intent = getIntent();
        this.bh = intent.getIntExtra("source", -1);
        jz jzVarFxn = zn.fxn().fxn(zn.fxn(intent));
        this.kg = jzVarFxn;
        if (jzVarFxn == null) {
            finish();
            return;
        }
        this.f20045sg = jzVarFxn.jq();
        this.hm = this.kg.gq();
        this.rb = this.kg.yup();
        this.bh = this.kg.rrd().getDurationSlotType() != 7 ? 5 : 7;
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(this);
        fxn(this, gffVar);
        setContentView(gffVar);
        gff();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        mvp mvpVar = this.jq;
        if (mvpVar != null) {
            mvpVar.tw();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void fxn(Context context, FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar;
        this.dgx = new com.bytedance.sdk.component.jq.bh(context);
        frameLayout.addView(this.dgx, new FrameLayout.LayoutParams(-1, -1));
        View viewKg = com.bytedance.sdk.openadsdk.core.widget.bh.kg(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = wc.kg(context, 18.0f);
        layoutParams.rightMargin = wc.kg(context, 18.0f);
        frameLayout.addView(viewKg, layoutParams);
        final int iSg = this.kg.iwp().sg();
        if (iSg != 3) {
            hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(wc.kg(context, 28.0f), wc.kg(context, 28.0f));
            layoutParams2.gravity = 8388659;
            layoutParams2.topMargin = wc.kg(context, 18.0f);
            layoutParams2.leftMargin = wc.kg(context, 18.0f);
            int iKg = wc.kg(context, 5.0f);
            hmVar.setPadding(iKg, iKg, iKg, iKg);
            hmVar.setScaleType(ImageView.ScaleType.FIT_XY);
            hmVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.hm.fxn());
            hmVar.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(context, "tt_white_lefterbackicon_titlebar"));
            frameLayout.addView(hmVar, layoutParams2);
        } else {
            hmVar = null;
        }
        ums.fxn(this.dgx, this.f20045sg);
        final WebView webView = this.dgx.getWebView();
        viewKg.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTCeilingLandingPageActivity.this.finish();
            }
        });
        mvp mvpVar = new mvp(this.kg, webView, true);
        this.jq = mvpVar;
        mvpVar.fxn("landingpage_split_ceiling");
        final bh.fxn fxnVar = this.jq.fxn;
        if (hmVar != null) {
            hmVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int i = iSg;
                    if (i == 1) {
                        TTCeilingLandingPageActivity.this.finish();
                    } else if (i != 2) {
                        return;
                    }
                    WebView webView2 = webView;
                    if (webView2 == null || !webView2.canGoBack()) {
                        TTCeilingLandingPageActivity.this.finish();
                        return;
                    }
                    webView.goBack();
                    bh.fxn fxnVar2 = fxnVar;
                    if (fxnVar2 != null) {
                        fxnVar2.fxn();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.common.hm hmVarFxn = qhf.fxn(this.kg, this.dgx, this, "landingpage_split_ceiling");
        this.hie = hmVarFxn;
        if (hmVarFxn != null) {
            hmVarFxn.fxn("landingpage_split_ceiling");
            this.hie.fxn();
        }
        qhf.fxn(this.kg, this.dgx, true);
        this.fxn = new fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.3
            @Override // com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.fxn
            public void fxn() {
                if (TTCeilingLandingPageActivity.this.kg.iwp().tw() == ud.kg) {
                    TTCeilingLandingPageActivity.this.finish();
                }
            }
        };
        com.bytedance.sdk.openadsdk.core.widget.fxn.rb rbVar = new com.bytedance.sdk.openadsdk.core.widget.fxn.rb(this, this.gff, this.hm, this.hie, this.jq, true, true, this.fxn) { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
            }
        };
        rbVar.fxn(this.kg);
        com.bytedance.sdk.openadsdk.core.widget.fxn.hm hmVar2 = new com.bytedance.sdk.openadsdk.core.widget.fxn.hm(this.gff, this.jq, this.hie) { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.hm, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i) {
                super.onProgressChanged(webView2, i);
            }
        };
        com.bytedance.sdk.component.jq.bh bhVar = this.dgx;
        if (bhVar != null) {
            bhVar.setWebViewClient(rbVar);
            this.dgx.setWebChromeClient(hmVar2);
        }
        if (webView != null) {
            webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.6
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (TTCeilingLandingPageActivity.this.jq == null) {
                        return false;
                    }
                    TTCeilingLandingPageActivity.this.jq.fxn(motionEvent);
                    return false;
                }
            });
            webView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.7
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    if (TTCeilingLandingPageActivity.this.jq != null) {
                        TTCeilingLandingPageActivity.this.jq.kg(i2);
                    }
                }
            });
        }
    }
}
