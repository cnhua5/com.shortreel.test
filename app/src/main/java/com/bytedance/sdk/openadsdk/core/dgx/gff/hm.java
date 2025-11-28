package com.bytedance.sdk.openadsdk.core.dgx.gff;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.kg.dgx;
import com.bytedance.sdk.component.adexpress.kg.zu;
import com.bytedance.sdk.component.jq.bh;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.jq.ckl;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.rmu;
import com.bytedance.sdk.openadsdk.core.widget.fxn.rb;
import com.bytedance.sdk.openadsdk.utils.ud;
import com.bytedance.sdk.openadsdk.utils.zk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm implements dgx, gff<bh> {
    private com.bytedance.sdk.openadsdk.core.dgx.gff.fxn bh;
    private Context fxn;
    private bh gff;
    private fxn hie;
    private ils hm;
    private boolean jq = false;
    private jz kg;
    private String rb;

    /* renamed from: sg, reason: collision with root package name */
    private int f20106sg;
    private final boolean tw;

    public interface fxn {
        void sg();

        void tw();
    }

    public hm(Context context, jz jzVar, boolean z) {
        this.f20106sg = 1;
        this.fxn = context;
        this.kg = jzVar;
        this.f20106sg = jzVar.hyg();
        this.tw = z;
        if (z) {
            this.rb = rmu.kg(this.kg).fxn(this.f20106sg == 1);
        } else {
            this.rb = rmu.gff(this.kg).fxn(this.f20106sg == 1);
        }
    }

    private void sg() {
        hm hmVar;
        this.gff.setBackgroundColor(0);
        this.gff.setBackgroundResource(R.color.transparent);
        this.gff.setVisibility(8);
        fxn(this.gff);
        if (this.kg != null) {
            hmVar = this;
            this.gff.setWebViewClient(new rb(this.fxn, this.hm, this.kg.gq(), null, false) { // from class: com.bytedance.sdk.openadsdk.core.dgx.gff.hm.2
                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    if (hm.this.hie != null) {
                        hm.this.hie.sg();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    if (hm.this.hie != null) {
                        hm.this.hie.tw();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    super.onReceivedError(webView, i, str, str2);
                    if (hm.this.hie != null) {
                        hm.this.hie.tw();
                    }
                }
            });
        } else {
            hmVar = this;
        }
        com.bytedance.sdk.component.adexpress.rb.rb.fxn().fxn(hmVar.gff, hmVar.hm);
        hmVar.gff.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.fxn.hm(hmVar.hm));
    }

    private void tw() {
        ils ilsVar = new ils(this.fxn);
        this.hm = ilsVar;
        ilsVar.kg(this.gff).fxn(this.kg).gff(this.kg.gq()).hm(this.kg.yup()).rb(this.kg.mvk()).fxn(com.bytedance.sdk.openadsdk.core.jq.fxn.kg.fxn(0.0f, 0.0f, false, this.kg, null, null)).fxn(this).fxn(this.gff);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.gff.gff
    /* renamed from: bh, reason: merged with bridge method [inline-methods] */
    public bh hm() {
        return this.gff;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.dgx
    public void fxn(zu zuVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.gff.gff
    public void gff() {
        ils ilsVar = this.hm;
        if (ilsVar != null) {
            ilsVar.gff();
        }
        this.hm = null;
        try {
            bh bhVar = this.gff;
            if (bhVar != null) {
                ViewGroup viewGroup = (ViewGroup) bhVar.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.gff);
                }
                this.gff.xdg();
            }
        } catch (Throwable unused) {
        }
        if (this.hie != null) {
            this.hie = null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.gff.gff
    public void kg() {
        if (TextUtils.isEmpty(this.rb)) {
            this.gff.setVisibility(8);
        } else {
            this.gff.a_(this.rb);
        }
    }

    public ils rb() {
        return this.hm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.gff.gff
    public void fxn() {
        this.gff = new bh(this.fxn);
        sg();
        tw();
        if (this.tw) {
            return;
        }
        zk.fxn(this.gff, false, this.kg.va(), false, new zk.kg() { // from class: com.bytedance.sdk.openadsdk.core.dgx.gff.hm.1
            @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
            public void fxn(View view, boolean z) {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
            public void kg() throws JSONException {
                hm.this.fxn(false);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
            public void fxn(boolean z) throws JSONException {
                hm.this.fxn(z);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
            public void fxn() throws JSONException {
                hm.this.fxn(true);
            }
        }, null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.gff.gff
    public void fxn(com.bytedance.sdk.openadsdk.core.dgx.gff.fxn fxnVar) {
        this.bh = fxnVar;
    }

    private void fxn(bh bhVar) {
        if (bhVar == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.fxn.gff.fxn(this.fxn).fxn(false).fxn(bhVar.getWebView());
            bhVar.setVerticalScrollBarEnabled(false);
            bhVar.setHorizontalScrollBarEnabled(false);
            com.bytedance.sdk.openadsdk.core.widget.fxn.gff.fxn(bhVar);
            bhVar.zu();
            bhVar.setUserAgentString(ud.fxn(bhVar.getWebView(), BuildConfig.VERSION_CODE));
            bhVar.setMixedContentMode(0);
            bhVar.setJavaScriptEnabled(true);
            bhVar.setJavaScriptCanOpenWindowsAutomatically(true);
            bhVar.setDomStorageEnabled(true);
            bhVar.setDatabaseEnabled(true);
            bhVar.setAllowFileAccess(false);
            bhVar.setSupportZoom(true);
            bhVar.setBuiltInZoomControls(true);
            bhVar.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            bhVar.setUseWideViewPort(true);
            bhVar.setCacheMode(-1);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgx.gff.gff
    public void fxn(ckl cklVar) {
        ils ilsVar = this.hm;
        if (ilsVar != null) {
            ilsVar.fxn(cklVar);
        }
    }

    public void fxn(boolean z) throws JSONException {
        if (z == this.jq) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visibleState", !z ? 1 : 0);
        } catch (Exception e) {
            e.getMessage();
        }
        this.hm.fxn("visibleStateChange", jSONObject);
        this.jq = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.dgx
    public void fxn(View view, int i, com.bytedance.sdk.component.adexpress.gff gffVar) {
        com.bytedance.sdk.openadsdk.core.dgx.gff.fxn fxnVar = this.bh;
        if (fxnVar != null) {
            fxnVar.fxn(view, i, gffVar);
        }
    }

    public void fxn(fxn fxnVar) {
        this.hie = fxnVar;
    }
}
