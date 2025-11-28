package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.ckl;
import com.bytedance.sdk.openadsdk.common.mvp;
import com.bytedance.sdk.openadsdk.common.xdg;
import com.bytedance.sdk.openadsdk.common.zu;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.utils.dgx;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TTVideoLandingPageLink2Activity extends TTVideoLandingPageActivity implements com.bytedance.sdk.openadsdk.hie.hm {
    private com.bytedance.sdk.openadsdk.common.hm afz;
    private View fe;
    private View fqt;
    private xdg gaw;
    private TextView hb;
    private mvp kwc;
    private TextView kwn;
    private boolean ln;
    private com.bytedance.sdk.openadsdk.core.widget.fxn.rb ncz;
    ckl np;
    TTAdDislikeToast pjf;
    private boolean qn;
    private PAGLogoView rns;
    private LinearLayout vts;
    private long zz;
    private boolean uws = false;
    final AtomicBoolean xtn = new AtomicBoolean(false);
    final AtomicBoolean fsb = new AtomicBoolean(false);

    private void je() {
        try {
            if (this.np == null) {
                ckl cklVar = new ckl(this.rb, this.ckl);
                this.np = cklVar;
                cklVar.setDislikeSource("landing_page");
                this.np.setCallback(new ckl.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.6
                    @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                    public void fxn(View view) {
                        TTVideoLandingPageLink2Activity.this.xtn.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                    public void kg(View view) {
                        TTVideoLandingPageLink2Activity.this.xtn.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                    public void fxn(FilterWord filterWord) {
                        if (TTVideoLandingPageLink2Activity.this.fsb.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTVideoLandingPageLink2Activity.this.fsb.set(true);
                        TTVideoLandingPageLink2Activity.this.ud();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.np);
            if (this.pjf == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.rb);
                this.pjf = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTVideoLandingPageLink2Activity", th);
        }
    }

    private void rmu() {
        TTAdDislikeToast tTAdDislikeToast = this.pjf;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ud() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.pjf) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xdg() {
        mvp mvpVar = this.kwc;
        if (mvpVar != null) {
            mvpVar.kg();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        mvp mvpVar = this.kwc;
        if (mvpVar != null) {
            mvpVar.fxn();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        jz jzVar;
        com.bytedance.sdk.component.jq.bh bhVar;
        super.onCreate(bundle);
        if (!zu.rb() || (jzVar = this.ckl) == null || (bhVar = ((TTVideoLandingPageActivity) this).fxn) == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.common.hm hmVarFxn = qhf.fxn(jzVar, bhVar, this.rb, this.ax);
        this.afz = hmVarFxn;
        if (hmVarFxn != null) {
            hmVarFxn.fxn("landingpage_split_screen");
        }
        this.qn = rmu.hm().ud();
        if (((TTVideoLandingPageActivity) this).fxn.getWebView() != null) {
            ((TTVideoLandingPageActivity) this).fxn.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.1
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    com.bytedance.sdk.openadsdk.hm.mvp mvpVar = TTVideoLandingPageLink2Activity.this.qhf;
                    if (mvpVar != null) {
                        mvpVar.kg(i2);
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.widget.fxn.rb rbVar = new com.bytedance.sdk.openadsdk.core.widget.fxn.rb(this.rb, this.jq, this.bh, this.afz, this.qhf, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.7
            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTVideoLandingPageLink2Activity.this.fqt != null && !TTVideoLandingPageLink2Activity.this.ln) {
                        TTVideoLandingPageLink2Activity.this.fqt.setVisibility(8);
                    }
                    if (TTVideoLandingPageLink2Activity.this.vts != null) {
                        TTVideoLandingPageLink2Activity.this.vts.setVisibility(0);
                    }
                    TTVideoLandingPageLink2Activity.this.uws = true;
                    TTVideoLandingPageLink2Activity.this.xdg();
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(tTVideoLandingPageLink2Activity.ckl, tTVideoLandingPageLink2Activity.ax, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.zz, true);
                } catch (Throwable unused) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                TTVideoLandingPageLink2Activity.this.zz = System.currentTimeMillis();
            }
        };
        this.ncz = rbVar;
        rbVar.fxn(this.ckl);
        ((TTVideoLandingPageActivity) this).fxn.setWebViewClient(this.ncz);
        ((TTVideoLandingPageActivity) this).fxn.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.fxn.hm(this.jq, this.qhf, this.afz) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.8
            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.hm, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (TTVideoLandingPageLink2Activity.this.qn && TTVideoLandingPageLink2Activity.this.gaw != null && i == 100) {
                    TTVideoLandingPageLink2Activity.this.gaw.fxn(webView, TTVideoLandingPageLink2Activity.this.kee);
                }
                if (TTVideoLandingPageLink2Activity.this.kwc != null) {
                    TTVideoLandingPageLink2Activity.this.kwc.fxn(i);
                }
            }
        });
        TextView textView = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.xdg.de);
        if (textView != null && this.ckl.dx() != null) {
            textView.setText(this.ckl.dx().rb());
        }
        jz jzVar2 = this.ckl;
        zu.gff().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTVideoLandingPageLink2Activity.this.ln = true;
                    if (TTVideoLandingPageLink2Activity.this.kwc != null) {
                        TTVideoLandingPageLink2Activity.this.kwc.kg();
                    }
                    TTVideoLandingPageLink2Activity.this.fe.setVisibility(0);
                    if (TTVideoLandingPageLink2Activity.this.rns != null) {
                        TTVideoLandingPageLink2Activity.this.rns.setVisibility(0);
                    }
                    if (TTVideoLandingPageLink2Activity.this.uws) {
                        return;
                    }
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(tTVideoLandingPageLink2Activity.ckl, tTVideoLandingPageLink2Activity.ax, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.zz, false);
                } catch (Exception unused) {
                }
            }
        }, (jzVar2 == null || jzVar2.dx() == null) ? 10000L : this.ckl.dx().fxn() * 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        xdg();
        if (!this.ln && this.qhf != null && ((TTVideoLandingPageActivity) this).fxn != null && this.kwc.getVisibility() == 8) {
            this.qhf.fxn(((TTVideoLandingPageActivity) this).fxn);
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ckl() {
        com.bytedance.sdk.openadsdk.hm.gff.fxn(this.ckl, "landingpage_split_screen", "click_video", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void bh() {
        if (!sg()) {
            try {
                ImageView imageView = new ImageView(this);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.ckl.mq().get(0), imageView, this.ckl);
                this.dgx.setVisibility(0);
                this.dgx.removeAllViews();
                this.dgx.addView(imageView);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        com.bytedance.sdk.openadsdk.hm.gff.kg(TTVideoLandingPageLink2Activity.this.ckl, "landingpage_split_screen");
                    }
                });
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.bh();
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = this.rlu;
        if (bhVar != null) {
            if (bhVar.getNativeVideoController() != null) {
                this.rlu.getNativeVideoController().fxn(false);
                this.rlu.getNativeVideoController().bh(false);
                this.dgx.setClickable(true);
                this.dgx.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.3
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() != 0) {
                            return false;
                        }
                        TTVideoLandingPageLink2Activity.this.ckl();
                        return false;
                    }
                });
            }
            this.rlu.getNativeVideoController().fxn(new gff.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.4
                @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
                public void fxn() {
                }

                @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
                public void kg(long j, int i) {
                }

                @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
                public void fxn(long j, int i) {
                }

                @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
                public void fxn(long j, long j2) {
                    if (TTVideoLandingPageLink2Activity.this.kwn != null) {
                        int iMax = (int) Math.max(0L, (j2 - j) / 1000);
                        TTVideoLandingPageLink2Activity.this.kwn.setText(String.valueOf(iMax));
                        if (iMax <= 0) {
                            TTVideoLandingPageLink2Activity.this.kwn.setVisibility(8);
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void dgx() {
        super.dgx();
        jz jzVar = this.ckl;
        if (jzVar != null) {
            jzVar.hie(true);
        }
        TextView textView = this.hb;
        if (textView != null) {
            textView.setText(hm());
            this.hb.setClickable(true);
            this.hb.setOnClickListener(this.deg);
            this.hb.setOnTouchListener(this.deg);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public View gff() {
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(this);
        if (Build.VERSION.SDK_INT >= 35) {
            rbVar.setFitsSystemWindows(true);
        }
        rbVar.setOrientation(1);
        rbVar.setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(this);
        rbVar.addView(gffVar, new LinearLayout.LayoutParams(-1, wc.kg(this, 220.0f)));
        View gffVar2 = new com.bytedance.sdk.openadsdk.core.bh.gff(this);
        gffVar2.setId(com.bytedance.sdk.openadsdk.utils.xdg.yws);
        gffVar.addView(gffVar2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(this);
        rbVar2.setOrientation(0);
        rbVar2.setPadding(0, wc.kg(this, 20.0f), 0, 0);
        gffVar.addView(rbVar2, new FrameLayout.LayoutParams(-1, -2));
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        rbVar2.addView(view, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.ckl cklVar = new com.bytedance.sdk.openadsdk.core.widget.ckl(this);
        cklVar.setId(520093713);
        cklVar.setGravity(17);
        cklVar.setText(com.bytedance.sdk.component.utils.jz.fxn(this, "tt_reward_feedback"));
        cklVar.setTextColor(-1);
        cklVar.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, wc.kg(this, 28.0f));
        int iKg = wc.kg(this, 16.0f);
        layoutParams2.rightMargin = iKg;
        layoutParams2.leftMargin = iKg;
        rbVar2.addView(cklVar, layoutParams2);
        com.bytedance.sdk.openadsdk.core.widget.zu zuVar = new com.bytedance.sdk.openadsdk.core.widget.zu(this);
        zuVar.setId(com.bytedance.sdk.openadsdk.utils.xdg.swx);
        zuVar.setPadding(wc.kg(this, 7.0f), wc.kg(this, 7.0f), wc.kg(this, 7.0f), wc.kg(this, 7.0f));
        zuVar.setImageResource(com.bytedance.sdk.component.utils.jz.hm(this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(wc.kg(this, 28.0f), wc.kg(this, 28.0f));
        layoutParams3.rightMargin = wc.kg(this, 12.0f);
        rbVar2.addView(zuVar, layoutParams3);
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(this);
        sgVar.setVisibility(8);
        sgVar.setId(com.bytedance.sdk.openadsdk.utils.xdg.qhf);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = wc.kg(this, 10.0f);
        rbVar.addView(sgVar, layoutParams4);
        com.bytedance.sdk.openadsdk.core.widget.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.widget.fxn(this);
        fxnVar.setId(com.bytedance.sdk.openadsdk.utils.xdg.wc);
        fxnVar.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        fxnVar.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(wc.kg(this, 44.0f), wc.kg(this, 44.0f));
        layoutParams5.addRule(9);
        layoutParams5.leftMargin = wc.kg(this, 5.0f);
        sgVar.addView(fxnVar, layoutParams5);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(this);
        int i = com.bytedance.sdk.openadsdk.utils.xdg.zk;
        twVar.setId(i);
        twVar.setBackground(dgx.fxn(this, "tt_circle_solid_mian"));
        twVar.setGravity(17);
        twVar.setTextColor(-1);
        twVar.setTextSize(2, 19.0f);
        twVar.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(wc.kg(this, 44.0f), wc.kg(this, 44.0f));
        layoutParams6.addRule(9);
        layoutParams6.leftMargin = wc.kg(this, 5.0f);
        sgVar.addView(twVar, layoutParams6);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = new com.bytedance.sdk.openadsdk.core.bh.tw(this);
        twVar2.setId(com.bytedance.sdk.openadsdk.utils.xdg.ei);
        twVar2.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar2.setEllipsize(truncateAt);
        twVar2.setTextColor(Color.parseColor("#e5000000"));
        twVar2.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(15);
        layoutParams7.leftMargin = wc.kg(this, 5.0f);
        layoutParams7.rightMargin = wc.kg(this, 80.0f);
        layoutParams7.addRule(1, i);
        sgVar.addView(twVar2, layoutParams7);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar3 = new com.bytedance.sdk.openadsdk.core.bh.tw(this);
        twVar3.setId(com.bytedance.sdk.openadsdk.utils.xdg.kee);
        twVar3.setClickable(true);
        twVar3.setMaxLines(1);
        twVar3.setEllipsize(truncateAt);
        twVar3.setFocusable(true);
        twVar3.setGravity(17);
        twVar3.setText(com.bytedance.sdk.component.utils.jz.fxn(this, "tt_video_mobile_go_detail"));
        twVar3.setTextColor(-1);
        twVar3.setTextSize(2, 14.0f);
        twVar3.setPadding(wc.kg(this, 2.0f), wc.kg(this, 2.0f), wc.kg(this, 2.0f), wc.kg(this, 2.0f));
        twVar3.setBackground(dgx.fxn(this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(wc.kg(this, 90.0f), wc.kg(this, 36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = wc.kg(this, 5.0f);
        sgVar.addView(twVar3, layoutParams8);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar3 = new com.bytedance.sdk.openadsdk.core.bh.gff(this);
        rbVar.addView(gffVar3, new LinearLayout.LayoutParams(-1, -1));
        View bhVar = new com.bytedance.sdk.component.jq.bh(this);
        bhVar.setId(com.bytedance.sdk.openadsdk.utils.xdg.ps);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams9.topMargin = wc.kg(this, 2.0f);
        gffVar3.addView(bhVar, layoutParams9);
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar2 = new com.bytedance.sdk.openadsdk.core.bh.sg(this);
        sgVar2.setId(com.bytedance.sdk.openadsdk.utils.xdg.deg);
        sgVar2.setBackgroundColor(Color.parseColor("#F8F8F8"));
        gffVar3.addView(sgVar2, new FrameLayout.LayoutParams(-1, -1));
        View mvpVar = new mvp(this);
        mvpVar.setId(com.bytedance.sdk.openadsdk.utils.xdg.np);
        sgVar2.addView(mvpVar, new RelativeLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar3 = new com.bytedance.sdk.openadsdk.core.bh.rb(this);
        rbVar3.setId(com.bytedance.sdk.openadsdk.utils.xdg.ij);
        rbVar3.setOrientation(1);
        rbVar3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams10.addRule(13);
        sgVar2.addView(rbVar3, layoutParams10);
        com.bytedance.sdk.openadsdk.core.widget.rmu rmuVar = new com.bytedance.sdk.openadsdk.core.widget.rmu(this);
        rmuVar.setId(com.bytedance.sdk.openadsdk.utils.xdg.pjf);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(wc.kg(this, 80.0f), wc.kg(this, 80.0f));
        layoutParams11.gravity = 17;
        rbVar3.addView(rmuVar, layoutParams11);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar4 = new com.bytedance.sdk.openadsdk.core.bh.tw(this);
        twVar4.setId(com.bytedance.sdk.openadsdk.utils.xdg.xtn);
        twVar4.setTextColor(Color.parseColor("#161823"));
        twVar4.setTextSize(0, wc.kg(this, 24.0f));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.gravity = 17;
        layoutParams12.topMargin = wc.kg(this, 12.0f);
        rbVar3.addView(twVar4, layoutParams12);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar5 = new com.bytedance.sdk.openadsdk.core.bh.tw(this);
        twVar5.setId(com.bytedance.sdk.openadsdk.utils.xdg.fsb);
        twVar5.setTextColor(Color.parseColor("#80161823"));
        twVar5.setTextSize(0, wc.kg(this, 16.0f));
        twVar5.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams13.gravity = 17;
        int iKg2 = wc.kg(this, 60.0f);
        layoutParams13.rightMargin = iKg2;
        layoutParams13.leftMargin = iKg2;
        layoutParams13.topMargin = wc.kg(this, 8.0f);
        rbVar3.addView(twVar5, layoutParams13);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar6 = new com.bytedance.sdk.openadsdk.core.bh.tw(this);
        twVar6.setId(com.bytedance.sdk.openadsdk.utils.xdg.kwc);
        twVar6.setGravity(17);
        twVar6.setTextColor(-1);
        twVar6.setText(com.bytedance.sdk.component.utils.jz.fxn(this, "tt_video_mobile_go_detail"));
        twVar6.setBackground(dgx.fxn(this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(wc.kg(this, 255.0f), wc.kg(this, 44.0f));
        layoutParams14.gravity = 17;
        layoutParams14.topMargin = wc.kg(this, 32.0f);
        rbVar3.addView(twVar6, layoutParams14);
        PAGLogoView pAGLogoView = new PAGLogoView(this);
        this.rns = pAGLogoView;
        pAGLogoView.setId(com.bytedance.sdk.openadsdk.utils.xdg.fqt);
        this.rns.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, wc.kg(this, 14.0f));
        layoutParams15.addRule(12);
        layoutParams15.leftMargin = wc.kg(this, 18.0f);
        layoutParams15.bottomMargin = wc.kg(this, 61.0f);
        sgVar2.addView(this.rns, layoutParams15);
        View zuVar2 = new com.bytedance.sdk.openadsdk.common.zu(this, new zu.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.10
            @Override // com.bytedance.sdk.openadsdk.common.zu.fxn
            public View fxn(Context context) {
                return new com.bytedance.sdk.openadsdk.common.sg(context);
            }
        });
        zuVar2.setId(com.bytedance.sdk.openadsdk.utils.xdg.fe);
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(-1, wc.kg(this, 48.0f));
        layoutParams16.gravity = 81;
        gffVar3.addView(zuVar2, layoutParams16);
        View zuVar3 = new com.bytedance.sdk.openadsdk.common.zu(this, new zu.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.11
            @Override // com.bytedance.sdk.openadsdk.common.zu.fxn
            public View fxn(Context context) {
                return new com.bytedance.sdk.openadsdk.common.tw(context);
            }
        });
        zuVar3.setId(com.bytedance.sdk.openadsdk.utils.xdg.ln);
        FrameLayout.LayoutParams layoutParams17 = new FrameLayout.LayoutParams(-1, wc.kg(this, 44.0f));
        layoutParams17.gravity = 80;
        gffVar3.addView(zuVar3, layoutParams17);
        return rbVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void rb() {
        TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity;
        super.rb();
        TextView textView = (TextView) findViewById(520093713);
        if (textView != null) {
            textView.setText(com.bytedance.sdk.component.utils.jz.fxn(rmu.fxn(), "tt_reward_feedback"));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTVideoLandingPageLink2Activity.this.zu();
                }
            });
        }
        this.kwn = (TextView) findViewById(520093714);
        this.kwc = (mvp) findViewById(com.bytedance.sdk.openadsdk.utils.xdg.np);
        this.fqt = findViewById(com.bytedance.sdk.openadsdk.utils.xdg.deg);
        this.fe = findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ij);
        TextView textView2 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.xdg.xtn);
        TextView textView3 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.xdg.fsb);
        com.bytedance.sdk.openadsdk.core.widget.rmu rmuVar = (com.bytedance.sdk.openadsdk.core.widget.rmu) findViewById(com.bytedance.sdk.openadsdk.utils.xdg.pjf);
        this.hb = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.xdg.kwc);
        if (this.ckl.ib() != null && !TextUtils.isEmpty(this.ckl.ib().fxn())) {
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.ckl.ib(), rmuVar, this.ckl);
        }
        textView2.setText(this.ckl.qx());
        textView3.setText(this.ckl.ctw());
        View viewFindViewById = findViewById(com.bytedance.sdk.openadsdk.utils.xdg.fqt);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity2 = TTVideoLandingPageLink2Activity.this;
                TTWebsiteActivity.fxn(tTVideoLandingPageLink2Activity2.rb, tTVideoLandingPageLink2Activity2.ckl, tTVideoLandingPageLink2Activity2.ax);
            }
        });
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.ckl);
        }
        com.bytedance.sdk.component.jq.bh bhVar = ((TTVideoLandingPageActivity) this).fxn;
        if (bhVar != null && bhVar.getWebView() != null) {
            qhf.fxn(this.ckl, ((TTVideoLandingPageActivity) this).fxn);
        }
        boolean zUd = rmu.hm().ud();
        this.qn = zUd;
        if (zUd) {
            ((com.bytedance.sdk.openadsdk.common.zu) findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ln)).setVisibility(0);
            LinearLayout linearLayout = (LinearLayout) findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ncz);
            this.vts = linearLayout;
            linearLayout.setVisibility(8);
            tTVideoLandingPageLink2Activity = this;
            tTVideoLandingPageLink2Activity.gaw = new xdg(tTVideoLandingPageLink2Activity, this.vts, ((TTVideoLandingPageActivity) this).fxn, this.ckl, "landingpage_split_screen");
            if (((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).fxn.getWebView() != null) {
                ((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).fxn.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.14
                    float fxn = 0.0f;

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 0) {
                            this.fxn = motionEvent.getY();
                        }
                        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = TTVideoLandingPageLink2Activity.this.qhf;
                        if (mvpVar != null) {
                            mvpVar.fxn(motionEvent);
                        }
                        if (TTVideoLandingPageLink2Activity.this.afz != null) {
                            TTVideoLandingPageLink2Activity.this.afz.fxn(motionEvent);
                        }
                        if (motionEvent.getAction() == 2) {
                            float y = motionEvent.getY();
                            float f = this.fxn;
                            if (y - f > 8.0f) {
                                if (TTVideoLandingPageLink2Activity.this.gaw != null) {
                                    TTVideoLandingPageLink2Activity.this.gaw.fxn();
                                }
                                return false;
                            }
                            if (y - f < -8.0f && TTVideoLandingPageLink2Activity.this.gaw != null) {
                                TTVideoLandingPageLink2Activity.this.gaw.kg();
                            }
                        }
                        return false;
                    }
                });
            }
        } else {
            tTVideoLandingPageLink2Activity = this;
            if (((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).fxn.getWebView() != null) {
                ((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).fxn.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.2
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = TTVideoLandingPageLink2Activity.this.qhf;
                        if (mvpVar != null) {
                            mvpVar.fxn(motionEvent);
                        }
                        if (TTVideoLandingPageLink2Activity.this.afz == null) {
                            return false;
                        }
                        TTVideoLandingPageLink2Activity.this.afz.fxn(motionEvent);
                        return false;
                    }
                });
            }
        }
        mvp mvpVar = tTVideoLandingPageLink2Activity.kwc;
        if (mvpVar != null) {
            mvpVar.fxn(tTVideoLandingPageLink2Activity.ckl);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public boolean sg() {
        int i = this.mvp;
        return i == 5 || i == 15 || i == 50;
    }

    public void zu() {
        if (isFinishing()) {
            return;
        }
        if (this.fsb.get()) {
            rmu();
            return;
        }
        if (this.np == null) {
            je();
        }
        ckl cklVar = this.np;
        if (cklVar != null) {
            cklVar.fxn();
        }
    }
}
