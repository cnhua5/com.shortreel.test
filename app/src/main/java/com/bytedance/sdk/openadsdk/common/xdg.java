package com.bytedance.sdk.openadsdk.common;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.widget.fxn.bh;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class xdg {
    private ImageView bh;
    private final LinearLayout fxn;
    private final jz gff;
    private final String hm;
    private final com.bytedance.sdk.component.jq.bh kg;
    private final Context rb;

    /* renamed from: sg, reason: collision with root package name */
    private ImageView f20074sg;
    private bh.fxn tw;

    public xdg(Context context, LinearLayout linearLayout, com.bytedance.sdk.component.jq.bh bhVar, jz jzVar, String str) {
        this.rb = context;
        this.fxn = linearLayout;
        this.kg = bhVar;
        this.gff = jzVar;
        this.hm = str;
        gff();
    }

    private void gff() {
        this.bh = (ImageView) this.fxn.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.bfa);
        this.f20074sg = (ImageView) this.fxn.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.bgy);
        ImageView imageView = (ImageView) this.fxn.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ig);
        ImageView imageView2 = (ImageView) this.fxn.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.mcr);
        this.bh.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.xdg.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws JSONException {
                if (xdg.this.kg == null || !xdg.this.kg.jq()) {
                    return;
                }
                if (xdg.this.tw != null) {
                    xdg.this.tw.fxn();
                }
                xdg.this.fxn("backward");
                xdg.this.kg.hie();
            }
        });
        this.f20074sg.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.xdg.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws JSONException {
                if (xdg.this.kg == null || !xdg.this.kg.dgx()) {
                    return;
                }
                xdg.this.fxn("forward");
                xdg.this.kg.mvp();
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.xdg.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws JSONException {
                if (xdg.this.kg != null) {
                    xdg.this.kg("refresh");
                    xdg.this.kg.tw();
                }
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.xdg.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws JSONException {
                if (xdg.this.kg != null) {
                    xdg.this.kg("external_btn_click");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    String url = xdg.this.kg.getUrl();
                    if (TextUtils.isEmpty(url)) {
                        return;
                    }
                    intent.setData(Uri.parse(url));
                    com.bytedance.sdk.component.utils.kg.fxn(xdg.this.rb, intent, null);
                }
            }
        });
        this.fxn.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.xdg.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.bh.setClickable(false);
        this.f20074sg.setClickable(false);
        ImageView imageView3 = this.bh;
        int color = Color.parseColor("#A8FFFFFF");
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        imageView3.setColorFilter(color, mode);
        this.f20074sg.setColorFilter(Color.parseColor("#A8FFFFFF"), mode);
    }

    public void fxn(WebView webView, bh.fxn fxnVar) {
        this.tw = fxnVar;
        try {
            if (this.bh != null) {
                if (webView.canGoBack()) {
                    this.bh.setClickable(true);
                    this.bh.clearColorFilter();
                } else {
                    this.bh.setClickable(false);
                    this.bh.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
            if (this.f20074sg != null) {
                if (webView.canGoForward()) {
                    this.f20074sg.setClickable(true);
                    this.f20074sg.clearColorFilter();
                } else {
                    this.f20074sg.setClickable(false);
                    this.f20074sg.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void kg() {
        if (this.fxn.getAlpha() == 1.0f) {
            ObjectAnimator.ofFloat(this.fxn, "alpha", 1.0f, 0.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(String str) throws JSONException {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.kg.getWebView() != null && (webBackForwardListCopyBackForwardList = this.kg.getWebView().copyBackForwardList()) != null) {
                String url = webBackForwardListCopyBackForwardList.getItemAtIndex(webBackForwardListCopyBackForwardList.getCurrentIndex()).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.kg.getUrl();
                }
                jSONObject.putOpt("url", url);
                jSONObject.putOpt("first_page", Integer.valueOf(webBackForwardListCopyBackForwardList.getCurrentIndex() == 0 ? 1 : 0));
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), this.gff, this.hm, str, jSONObject);
    }

    public void fxn() {
        if (this.fxn.getAlpha() == 0.0f) {
            ObjectAnimator.ofFloat(this.fxn, "alpha", 0.0f, 1.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(String str) throws JSONException {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.kg.getWebView() != null && (webBackForwardListCopyBackForwardList = this.kg.getWebView().copyBackForwardList()) != null) {
                int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
                String url = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.kg.getUrl();
                }
                String url2 = "";
                if (str.equals("backward")) {
                    url2 = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex - 1).getUrl();
                }
                int i = 1;
                if (str.equals("forward")) {
                    url2 = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex + 1).getUrl();
                }
                jSONObject.putOpt("url", url);
                jSONObject.putOpt("next_url", url2);
                if (webBackForwardListCopyBackForwardList.getCurrentIndex() != 0) {
                    i = 0;
                }
                jSONObject.putOpt("first_page", Integer.valueOf(i));
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), this.gff, this.hm, str, jSONObject);
    }
}
