package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.jq.bh;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.rmu;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.qhf;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.utils.dgx;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes4.dex */
public class TTWebsiteActivity extends TTBaseActivity {
    private String fxn = null;
    private WebView gff;
    private rmu kg;

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TTWebsiteActivity.this.gff.canGoBack()) {
                TTWebsiteActivity.this.gff.goBack();
            } else {
                TTWebsiteActivity.this.finish();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TTWebsiteActivity.this.finish();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent("android.intent.action.VIEW");
            String url = TTWebsiteActivity.this.gff.getUrl();
            if (TextUtils.isEmpty(url)) {
                return;
            }
            intent.setData(Uri.parse(url));
            com.bytedance.sdk.component.utils.kg.fxn(TTWebsiteActivity.this, intent, null);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity$4 */
    public class AnonymousClass4 implements View.OnClickListener {
        final /* synthetic */ String fxn;
        final /* synthetic */ jz kg;

        public AnonymousClass4(String str, jz jzVar) {
            str = str;
            jzVar = jzVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TTWebsiteActivity.this.kg == null) {
                TTWebsiteActivity.this.kg = new rmu(TTWebsiteActivity.this);
                TTWebsiteActivity.this.kg.fxn(str, jzVar);
                TTWebsiteActivity.this.kg.setCanceledOnTouchOutside(false);
            }
            TTWebsiteActivity.this.kg.show();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity$5 */
    public class AnonymousClass5 extends WebChromeClient {
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.bh.bh fxn;
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.bh.hm kg;

        public AnonymousClass5(com.bytedance.sdk.openadsdk.core.bh.bh bhVar, com.bytedance.sdk.openadsdk.core.bh.hm hmVar) {
            bhVar = bhVar;
            hmVar = hmVar;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            if (bhVar == null || TTWebsiteActivity.this.isFinishing()) {
                return;
            }
            if (i != 100) {
                bhVar.setVisibility(0);
                bhVar.setProgress(i);
                return;
            }
            bhVar.setVisibility(8);
            if (webView.canGoBack()) {
                hmVar.setVisibility(0);
                hmVar.setClickable(true);
            } else {
                hmVar.setVisibility(4);
                hmVar.setClickable(false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        String strHm;
        String str;
        String str2;
        jz jzVar;
        String stringExtra;
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.rmu.kg(getApplicationContext());
        if (!zu.rb()) {
            finish();
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            stringExtra = getIntent().getStringExtra("_extra_meta");
            String stringExtra2 = getIntent().getStringExtra("_extra_glo_d");
            String stringExtra3 = getIntent().getStringExtra("_privacy_url");
            strHm = getIntent().getStringExtra("_privacy_title");
            str = stringExtra3;
            str2 = stringExtra2;
            jzVar = null;
        } else {
            jz jzVarFxn = zn.fxn().fxn(zn.fxn(getIntent()));
            if (jzVarFxn == null) {
                finish();
                return;
            }
            String strBx = jzVarFxn.bx();
            String strGff = jzVarFxn.zv().gff();
            strHm = jzVarFxn.zv().hm();
            str = strGff;
            str2 = strBx;
            jzVar = jzVarFxn;
            stringExtra = null;
        }
        if (TextUtils.isEmpty(str)) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(this);
        if (Build.VERSION.SDK_INT >= 35) {
            rbVar.setFitsSystemWindows(true);
        }
        rbVar.setBackgroundColor(-1);
        rbVar.setId(520093726);
        rbVar.setOrientation(1);
        rbVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(rbVar);
            int iKg = wc.kg(this, 5.0f);
            int iKg2 = wc.kg(this, 8.0f);
            int iKg3 = wc.kg(this, 10.0f);
            int iKg4 = wc.kg(this, 12.0f);
            int iKg5 = wc.kg(this, 14.0f);
            int iKg6 = wc.kg(this, 20.0f);
            int iKg7 = wc.kg(this, 24.0f);
            int iKg8 = wc.kg(this, 40.0f);
            int iKg9 = wc.kg(this, 44.0f);
            String str3 = str2;
            int iKg10 = wc.kg(this, 191.0f);
            String str4 = str;
            com.bytedance.sdk.openadsdk.core.bh.sg sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(this);
            String str5 = stringExtra;
            sgVar.setGravity(15);
            jz jzVar2 = jzVar;
            sgVar.setLayoutParams(new LinearLayout.LayoutParams(-1, iKg9));
            com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(this);
            hmVar.setId(520093720);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iKg8, iKg9);
            layoutParams.setMarginStart(iKg2);
            hmVar.setLayoutParams(layoutParams);
            hmVar.setClickable(true);
            hmVar.setFocusable(true);
            hmVar.setPadding(iKg5, iKg4, iKg5, iKg4);
            hmVar.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(this, "tt_ad_arrow_backward"));
            com.bytedance.sdk.openadsdk.core.bh.hm hmVar2 = new com.bytedance.sdk.openadsdk.core.bh.hm(this);
            String str6 = strHm;
            hmVar2.setId(520093716);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iKg8, iKg9);
            layoutParams2.addRule(17, 520093720);
            hmVar2.setLayoutParams(layoutParams2);
            hmVar2.setClickable(true);
            hmVar2.setFocusable(true);
            hmVar2.setPadding(iKg4, iKg5, iKg4, iKg5);
            hmVar2.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(this, "tt_ad_xmark"));
            com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(this);
            twVar.setId(xdg.ibh);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iKg10, iKg7);
            layoutParams3.setMarginStart(iKg);
            layoutParams3.addRule(15);
            layoutParams3.addRule(16, 520093741);
            layoutParams3.addRule(17, 520093716);
            twVar.setLayoutParams(layoutParams3);
            twVar.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            twVar.setGravity(17);
            twVar.setSingleLine(true);
            twVar.setTextColor(Color.parseColor("#222222"));
            twVar.setTextSize(17.0f);
            com.bytedance.sdk.openadsdk.core.bh.hm hmVar3 = new com.bytedance.sdk.openadsdk.core.bh.hm(this);
            hmVar3.setId(520093741);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iKg8, iKg9);
            layoutParams4.addRule(16, 520093742);
            hmVar3.setLayoutParams(layoutParams4);
            hmVar3.setPadding(iKg3, iKg4, iKg3, iKg4);
            hmVar3.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(this, "tt_ad_link"));
            com.bytedance.sdk.openadsdk.core.bh.hm hmVar4 = new com.bytedance.sdk.openadsdk.core.bh.hm(this);
            hmVar4.setId(520093742);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iKg8, iKg9);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(iKg2);
            hmVar4.setLayoutParams(layoutParams5);
            hmVar4.setPadding(iKg4, iKg6, iKg4, iKg6);
            hmVar4.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(this, "tt_ad_threedots"));
            com.bytedance.sdk.openadsdk.core.bh.bh bhVar = new com.bytedance.sdk.openadsdk.core.bh.bh(this, null, R.style.Widget.ProgressBar.Horizontal);
            bhVar.setId(520093743);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, wc.kg(this, 2.0f));
            layoutParams6.addRule(12);
            bhVar.setLayoutParams(layoutParams6);
            bhVar.setProgress(1);
            bhVar.setProgressDrawable(dgx.fxn(this, "tt_privacy_progress_style"));
            View view = new View(this);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, wc.kg(this, 1.0f));
            layoutParams7.addRule(12);
            view.setLayoutParams(layoutParams7);
            sgVar.addView(hmVar);
            sgVar.addView(hmVar2);
            sgVar.addView(twVar);
            sgVar.addView(hmVar3);
            sgVar.addView(hmVar4);
            sgVar.addView(bhVar);
            sgVar.addView(view);
            rbVar.addView(sgVar);
            try {
                WebView webView = new WebView(getApplicationContext());
                this.gff = webView;
                webView.setBackgroundColor(-1);
                rbVar.addView(this.gff, new ViewGroup.LayoutParams(-1, -1));
                hmVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.1
                    public AnonymousClass1() {
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.gff.canGoBack()) {
                            TTWebsiteActivity.this.gff.goBack();
                        } else {
                            TTWebsiteActivity.this.finish();
                        }
                    }
                });
                hmVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.2
                    public AnonymousClass2() {
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.this.finish();
                    }
                });
                hmVar2.setVisibility(4);
                hmVar2.setClickable(false);
                if (!TextUtils.isEmpty(str6)) {
                    twVar.setText(str6);
                }
                hmVar3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.3
                    public AnonymousClass3() {
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        String url = TTWebsiteActivity.this.gff.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            return;
                        }
                        intent.setData(Uri.parse(url));
                        com.bytedance.sdk.component.utils.kg.fxn(TTWebsiteActivity.this, intent, null);
                    }
                });
                hmVar4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.4
                    final /* synthetic */ String fxn;
                    final /* synthetic */ jz kg;

                    public AnonymousClass4(String str52, jz jzVar22) {
                        str = str52;
                        jzVar = jzVar22;
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.kg == null) {
                            TTWebsiteActivity.this.kg = new rmu(TTWebsiteActivity.this);
                            TTWebsiteActivity.this.kg.fxn(str, jzVar);
                            TTWebsiteActivity.this.kg.setCanceledOnTouchOutside(false);
                        }
                        TTWebsiteActivity.this.kg.show();
                    }
                });
                this.fxn = str4;
                if (!TextUtils.isEmpty(str3)) {
                    String strEncode = URLEncoder.encode(str3);
                    if (this.fxn.contains("?")) {
                        this.fxn += "&gdid_encrypted=" + strEncode;
                    } else {
                        this.fxn += "?gdid_encrypted=" + strEncode;
                    }
                }
                if (this.fxn == null) {
                    finish();
                    return;
                }
                WebSettings settings = this.gff.getSettings();
                settings.setMixedContentMode(0);
                try {
                    settings.setJavaScriptEnabled(true);
                    settings.setDomStorageEnabled(true);
                    settings.setSavePassword(false);
                    settings.setAllowFileAccess(false);
                } catch (Throwable unused) {
                }
                HashMap map = new HashMap();
                map.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
                try {
                    this.gff.loadUrl(this.fxn, map);
                } catch (Throwable unused2) {
                    this.gff.loadUrl(this.fxn);
                }
                this.gff.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.5
                    final /* synthetic */ com.bytedance.sdk.openadsdk.core.bh.bh fxn;
                    final /* synthetic */ com.bytedance.sdk.openadsdk.core.bh.hm kg;

                    public AnonymousClass5(com.bytedance.sdk.openadsdk.core.bh.bh bhVar2, com.bytedance.sdk.openadsdk.core.bh.hm hmVar22) {
                        bhVar = bhVar2;
                        hmVar = hmVar22;
                    }

                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView2, int i) {
                        super.onProgressChanged(webView2, i);
                        if (bhVar == null || TTWebsiteActivity.this.isFinishing()) {
                            return;
                        }
                        if (i != 100) {
                            bhVar.setVisibility(0);
                            bhVar.setProgress(i);
                            return;
                        }
                        bhVar.setVisibility(8);
                        if (webView2.canGoBack()) {
                            hmVar.setVisibility(0);
                            hmVar.setClickable(true);
                        } else {
                            hmVar.setVisibility(4);
                            hmVar.setClickable(false);
                        }
                    }
                });
                this.gff.setWebViewClient(new bh.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.6
                    public AnonymousClass6() {
                    }

                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView webView2, String str7) {
                        super.onPageFinished(webView2, str7);
                    }

                    @Override // android.webkit.WebViewClient
                    @RequiresApi(api = 23)
                    public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                        super.onReceivedError(webView2, webResourceRequest, webResourceError);
                        webResourceError.getErrorCode();
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                        super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                        Objects.toString(webResourceResponse);
                    }

                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView2, String str7) {
                        try {
                            Uri uri = Uri.parse(str7);
                            if (!je.fxn(str7)) {
                                try {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(uri);
                                    intent.addFlags(268435456);
                                    com.bytedance.sdk.component.utils.kg.fxn(TTWebsiteActivity.this, intent, null);
                                    return true;
                                } catch (Throwable unused3) {
                                    return true;
                                }
                            }
                        } catch (Throwable unused4) {
                        }
                        return super.shouldOverrideUrlLoading(webView2, str7);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedError(WebView webView2, int i, String str7, String str8) {
                        super.onReceivedError(webView2, i, str7, str8);
                    }
                });
                com.bytedance.sdk.openadsdk.core.widget.fxn.gff.kg(this.gff);
            } catch (Exception e) {
                dx.fxn("TTAD.TTWebsiteActivity", "onCreate: ", e);
                finish();
            }
        } catch (Throwable unused3) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        qhf.fxn(this.gff);
        super.onDestroy();
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity$6 */
    public class AnonymousClass6 extends bh.fxn {
        public AnonymousClass6() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView2, String str7) {
            super.onPageFinished(webView2, str7);
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(api = 23)
        public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView2, webResourceRequest, webResourceError);
            webResourceError.getErrorCode();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
            Objects.toString(webResourceResponse);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView2, String str7) {
            try {
                Uri uri = Uri.parse(str7);
                if (!je.fxn(str7)) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(uri);
                        intent.addFlags(268435456);
                        com.bytedance.sdk.component.utils.kg.fxn(TTWebsiteActivity.this, intent, null);
                        return true;
                    } catch (Throwable unused3) {
                        return true;
                    }
                }
            } catch (Throwable unused4) {
            }
            return super.shouldOverrideUrlLoading(webView2, str7);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView2, int i, String str7, String str8) {
            super.onReceivedError(webView2, i, str7, str8);
        }
    }

    public static void fxn(Context context, jz jzVar, String str) {
        if (context == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, str, "open_policy");
        if (TextUtils.isEmpty(jzVar.zv().gff())) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) TTWebsiteActivity.class);
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            intent.putExtra("_extra_meta", jzVar.pc().toString());
            intent.putExtra("_extra_glo_d", jzVar.bx());
            intent.putExtra("_privacy_url", jzVar.zv().gff());
            intent.putExtra("_privacy_title", jzVar.zv().hm());
        } else {
            intent.putExtra("meta_index", zn.fxn().fxn(jzVar));
        }
        com.bytedance.sdk.component.utils.kg.fxn(context, intent, null);
    }
}
