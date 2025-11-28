package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import com.bytedance.sdk.component.jq.bh;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.qhf;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes4.dex */
public class rmu implements com.bytedance.sdk.openadsdk.mvp.tw {
    private com.bytedance.sdk.openadsdk.core.gff.sg bh;
    private final Activity fxn;
    private com.bytedance.sdk.component.jq.bh gff;
    private int hie;
    private ImageView hm;
    private final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn jq;
    private final jz kg;
    private boolean rb;

    /* renamed from: sg, reason: collision with root package name */
    private final AtomicBoolean f20090sg = new AtomicBoolean(false);
    private volatile boolean tw;

    public rmu(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.jq = fxnVar;
        this.kg = fxnVar.kg;
        this.fxn = fxnVar.zk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff() {
        fxn(Integer.MAX_VALUE, (String) null);
    }

    private void hm() {
        this.gff.rb();
        fxn(this.gff);
        this.gff.setDisplayZoomControls(false);
        this.gff.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.rmu.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (i == 100) {
                    rmu.this.gff();
                }
            }
        });
        this.gff.setWebViewClient(new bh.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.rmu.4
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                rmu.this.gff();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    rmu.this.fxn(webResourceResponse.getStatusCode(), webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : null);
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (rmu.this.fxn(str)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
    }

    public void kg() {
        DeviceUtils.AudioInfoReceiver.kg(this);
        com.bytedance.sdk.component.jq.bh bhVar = this.gff;
        if (bhVar != null) {
            qhf.fxn(bhVar.getWebView());
        }
    }

    public void fxn() {
        DeviceUtils.AudioInfoReceiver.fxn(this);
        this.hie = DeviceUtils.sg();
        if (this.kg.jpi() != null) {
            this.bh = new com.bytedance.sdk.openadsdk.core.gff.sg("VAST_END_CARD", this.kg.jpi()) { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.rmu.1
            };
            com.bytedance.sdk.openadsdk.core.mvp.gff gffVarGff = this.kg.jpi().gff();
            if (gffVarGff != null) {
                String strRb = gffVarGff.rb();
                if (!TextUtils.isEmpty(strRb)) {
                    this.rb = true;
                    this.hm = (ImageView) this.jq.wc.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.tw);
                    fxn(gffVarGff.kg(), gffVarGff.gff());
                    com.bytedance.sdk.openadsdk.jq.hm.fxn(strRb).fxn(gffVarGff.kg()).kg(gffVarGff.gff()).rb(wc.rb(com.bytedance.sdk.openadsdk.core.rmu.fxn())).hm(wc.gff(com.bytedance.sdk.openadsdk.core.rmu.fxn())).gff(1).fxn(new com.bytedance.sdk.openadsdk.jq.kg(this.kg, strRb, new fxn(this.hm, strRb, this, this.f20090sg)));
                    return;
                }
                com.bytedance.sdk.component.jq.bh bhVar = (com.bytedance.sdk.component.jq.bh) this.jq.wc.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.jq);
                this.gff = bhVar;
                if (bhVar == null) {
                    return;
                }
                hm();
                String strHm = gffVarGff.hm();
                if (strHm != null) {
                    this.rb = true;
                    if (strHm.startsWith(ProxyConfig.MATCH_HTTP)) {
                        this.gff.a_(strHm);
                        return;
                    }
                    String strFxn = com.bytedance.sdk.openadsdk.core.mvp.rb.fxn(strHm);
                    String str = TextUtils.isEmpty(strFxn) ? strHm : strFxn;
                    this.gff.setDefaultTextEncodingName("UTF -8");
                    this.gff.fxn(null, str, "text/html", "UTF-8", null);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mvp.tw
    public void kg(int i) {
        int i2 = this.hie;
        if (i2 == 0 && i > 0) {
            this.kg.jpi().fxn().jq(this.jq.bx.mvp());
        } else if (i2 > 0 && i == 0) {
            this.kg.jpi().fxn().tw(this.jq.bx.mvp());
        }
        this.hie = i;
    }

    public static class fxn implements com.bytedance.sdk.component.rb.xdg {
        private final WeakReference<ImageView> fxn;
        private final WeakReference<rmu> gff;
        private final AtomicBoolean hm;
        private final String kg;

        public fxn(ImageView imageView, String str, rmu rmuVar, AtomicBoolean atomicBoolean) {
            this.fxn = new WeakReference<>(imageView);
            this.kg = str;
            this.gff = new WeakReference<>(rmuVar);
            this.hm = atomicBoolean;
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
            rmu rmuVar;
            ImageView imageView = this.fxn.get();
            if (imageView == null || (rmuVar = this.gff.get()) == null || dgxVar == null) {
                return;
            }
            Object objKg = dgxVar.kg();
            if (objKg == null) {
                rmuVar.fxn(-1, this.kg);
                return;
            }
            if (objKg instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) objKg);
            } else if (objKg instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(objKg)) {
                    C1419oOooooOooo.m3993oOooOoOooO(objKg).start();
                }
                imageView.setImageDrawable((Drawable) objKg);
            }
            this.hm.set(true);
            rmuVar.gff();
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, @Nullable Throwable th) {
            rmu rmuVar;
            ImageView imageView = this.fxn.get();
            if (imageView == null || (rmuVar = this.gff.get()) == null) {
                return;
            }
            imageView.setVisibility(8);
            rmuVar.fxn(-2, this.kg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(final int i, final String str) {
        if (this.tw) {
            return;
        }
        this.tw = true;
        if (i == Integer.MAX_VALUE) {
            jz jzVar = this.kg;
            com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, jzVar.rb(), "load_vast_endcard_success", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(new com.bytedance.sdk.component.tw.tw("load_vast_endcard_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.rmu.2
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", i);
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("url", str2);
                        }
                        com.bytedance.sdk.openadsdk.hm.gff.kg(rmu.this.kg, rmu.this.kg.rb(), "load_vast_endcard_fail", jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    private void fxn(com.bytedance.sdk.component.jq.bh bhVar) {
        bhVar.setVerticalScrollBarEnabled(false);
        bhVar.setHorizontalScrollBarEnabled(false);
        bhVar.setMixedContentMode(0);
        bhVar.setJavaScriptEnabled(true);
        bhVar.setJavaScriptCanOpenWindowsAutomatically(true);
        bhVar.setDomStorageEnabled(true);
        bhVar.setDatabaseEnabled(true);
        bhVar.setCacheMode(-1);
        bhVar.setAllowFileAccess(false);
        bhVar.setSupportZoom(true);
        bhVar.setBuiltInZoomControls(true);
        bhVar.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        bhVar.setUseWideViewPort(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fxn(String str) {
        jz jzVar;
        if (str == null || (jzVar = this.kg) == null || jzVar.jpi() == null || this.bh == null) {
            return false;
        }
        this.kg.jpi().bh(str);
        this.bh.onClick(this.gff);
        return true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void fxn(int i, int i2) {
        if (i == 0 || i2 == 0 || this.hm == null) {
            return;
        }
        int iGff = wc.gff((Context) this.fxn);
        int iRb = wc.rb(this.fxn);
        if (i / i2 <= iGff / iRb) {
            iGff = (int) Math.ceil(r5 * r4);
        } else {
            iRb = (int) Math.ceil(r5 / r4);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.hm.getLayoutParams();
        layoutParams.width = iGff;
        layoutParams.height = iRb;
        layoutParams.gravity = 17;
        this.hm.setLayoutParams(layoutParams);
        this.hm.setOnClickListener(this.bh);
        this.hm.setOnTouchListener(this.bh);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean fxn(ckl cklVar) {
        com.bytedance.sdk.openadsdk.core.mvp.gff gffVarGff;
        if (!this.rb) {
            return false;
        }
        if (this.hm != null && this.f20090sg.get()) {
            this.hm.setVisibility(0);
        } else {
            com.bytedance.sdk.component.jq.bh bhVar = this.gff;
            if (bhVar != null) {
                bhVar.setVisibility(0);
                if (this.gff.getWebView() != null) {
                    this.gff.getWebView().setOnTouchListener(this.bh);
                }
            }
        }
        jz jzVar = this.kg;
        if (jzVar == null || jzVar.jpi() == null || (gffVarGff = this.kg.jpi().gff()) == null) {
            return true;
        }
        gffVarGff.kg(cklVar != null ? cklVar.mvp() : -1L);
        return true;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.gff.rb rbVar) {
        com.bytedance.sdk.openadsdk.core.gff.sg sgVar = this.bh;
        if (sgVar != null) {
            sgVar.fxn(rbVar);
        }
    }
}
