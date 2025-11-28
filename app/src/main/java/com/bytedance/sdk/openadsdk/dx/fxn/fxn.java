package com.bytedance.sdk.openadsdk.dx.fxn;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.fxn.ckl;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.hie;
import com.bytedance.sdk.openadsdk.core.widget.jq;
import com.bytedance.sdk.openadsdk.dx.rb;
import com.bytedance.sdk.openadsdk.dx.sg;
import com.bytedance.sdk.openadsdk.dx.tw;
import com.bytedance.sdk.openadsdk.hm.je;
import com.bytedance.sdk.openadsdk.mvp.bh;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.ud;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {

    @Nullable
    private hie bh;
    private AtomicBoolean ckl;

    @Nullable
    private bh dgx;
    private boolean dx;
    protected com.bytedance.sdk.component.jq.bh fxn;
    private final jz gff;
    private tw hie;
    private final int hm;
    private int iwp;
    private com.bytedance.sdk.openadsdk.core.gff.fxn je;
    private final String jq;
    private final Context kg;
    private boolean mvp;
    private final FrameLayout rb;
    private volatile boolean rlu;
    private jq rmu;

    /* renamed from: sg, reason: collision with root package name */
    private ils f20181sg;
    private String tw;
    private InterfaceC0210fxn ud;
    private int ums;
    private AtomicBoolean xdg;
    private volatile boolean zu;

    /* renamed from: com.bytedance.sdk.openadsdk.dx.fxn.fxn$fxn, reason: collision with other inner class name */
    public interface InterfaceC0210fxn {
        void fxn();
    }

    public fxn(Context context, jz jzVar, int i, boolean z, FrameLayout frameLayout) {
        this(context, jzVar, i, z, frameLayout, false);
    }

    public fxn(Context context, jz jzVar, int i, boolean z, FrameLayout frameLayout, boolean z2) {
        this(context, jzVar, i, z, frameLayout, z2, 0);
    }

    private void gff(boolean z) {
        ckl cklVarKg;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", this.gff.gq());
            jSONObject.put("log_extra", this.gff.yup());
        } catch (Throwable unused) {
        }
        if (com.bytedance.sdk.openadsdk.core.jq.kg().rmu()) {
            sg.fxn(new sg.fxn() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.fxn.1
            });
        }
        tw twVarFxn = tw.fxn(rmu.fxn(), this.fxn.getWebView(), new com.bytedance.sdk.openadsdk.dx.gff() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.fxn.2
            @Override // com.bytedance.sdk.openadsdk.dx.gff
            public void fxn(String str, JSONObject jSONObject2) {
                if (fxn.this.f20181sg != null) {
                    fxn.this.f20181sg.fxn(str, jSONObject2);
                }
            }
        }, new com.bytedance.sdk.openadsdk.dx.fxn() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.fxn.3
            @Override // com.bytedance.sdk.openadsdk.dx.fxn
            public com.bytedance.sdk.openadsdk.dx.hm fxn() {
                String strBh = com.bytedance.sdk.openadsdk.common.kg.bh();
                strBh.getClass();
                switch (strBh) {
                    case "2g":
                        return com.bytedance.sdk.openadsdk.dx.hm.TYPE_2G;
                    case "3g":
                        return com.bytedance.sdk.openadsdk.dx.hm.TYPE_3G;
                    case "4g":
                        return com.bytedance.sdk.openadsdk.dx.hm.TYPE_4G;
                    case "5g":
                        return com.bytedance.sdk.openadsdk.dx.hm.TYPE_5G;
                    case "wifi":
                        return com.bytedance.sdk.openadsdk.dx.hm.TYPE_WIFI;
                    default:
                        return com.bytedance.sdk.openadsdk.dx.hm.TYPE_UNKNOWN;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.dx.fxn
            public void gff() {
                if (fxn.this.f20181sg.zu() != null) {
                    fxn.this.f20181sg.zu().fxn(true);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.dx.fxn
            public void kg() {
                fxn.this.f20181sg.kg(true);
                if (fxn.this.dgx != null) {
                    fxn.this.dgx.fxn();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.dx.fxn
            public void fxn(final JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), fxn.this.gff, fxn.this.tw, "playable_track", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.fxn.3.1
                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject fxn() throws JSONException {
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("is_new_playable", 1);
                            if (!fxn.this.gff.sr()) {
                                return jSONObject3;
                            }
                            jSONObject3.put("is_pre_render", 1);
                            return jSONObject3;
                        } catch (JSONException e) {
                            dx.gff("PlayableManager", e.getMessage());
                            return null;
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject gff() {
                        return jSONObject2;
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.dx.fxn
            public void fxn(int i, String str) throws JSONException {
                fxn.this.mvp = false;
                if (i == 2 || i == 3 || i == 4) {
                    fxn.this.fxn(2, i);
                } else if (i == 5) {
                    fxn.this.fxn(3, i);
                } else {
                    fxn.this.fxn(1, 0);
                }
            }
        });
        this.hie = twVarFxn;
        twVarFxn.sg(this.jq).rb(com.bytedance.sdk.openadsdk.common.kg.fxn(rmu.fxn())).kg(com.bytedance.sdk.openadsdk.common.kg.rb()).fxn(com.bytedance.sdk.openadsdk.common.kg.fxn()).hm(com.bytedance.sdk.openadsdk.common.kg.hm()).gff(jSONObject).gff(ggo.jq(this.gff)).hm(true).fxn(z).gff(false).fxn(ggo.xdg(this.gff)).kg(ggo.xdg(this.gff)).fxn("sdkEdition", com.bytedance.sdk.openadsdk.common.kg.gff()).rb(ggo.bh(this.gff)).bh(this.tw);
        this.hie.fxn(rb.kg(this.kg));
        Set<String> setDgx = this.hie.dgx();
        final WeakReference weakReference = new WeakReference(this.hie);
        for (String str : setDgx) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (cklVarKg = this.f20181sg.kg()) != null) {
                cklVarKg.fxn(str, new com.bytedance.sdk.component.fxn.hm<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.fxn.4
                    @Override // com.bytedance.sdk.component.fxn.hm
                    public JSONObject fxn(String str2, @NonNull JSONObject jSONObject2, @NonNull com.bytedance.sdk.component.fxn.rb rbVar) {
                        try {
                            tw twVar = (tw) weakReference.get();
                            if (twVar == null) {
                                return null;
                            }
                            return twVar.hm(fxn(), jSONObject2);
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                });
            }
        }
    }

    private void tw() {
        this.fxn.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.fxn.rb(rmu.fxn(), this.f20181sg, this.gff.gq(), null, true) { // from class: com.bytedance.sdk.openadsdk.dx.fxn.fxn.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) throws JSONException {
                super.onPageFinished(webView, str);
                if (fxn.this.hie != null) {
                    fxn.this.hie.jq(str);
                }
                if (fxn.this.mvp) {
                    fxn.this.fxn(0, 0);
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), fxn.this.gff, fxn.this.tw, "py_loading_success");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                fxn.this.mvp = false;
                if (fxn.this.hie != null) {
                    fxn.this.hie.bh(com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(fxn.this.gff));
                    fxn.this.hie.fxn(i, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    fxn.this.mvp = false;
                    if (fxn.this.hie != null) {
                        fxn.this.hie.bh(com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(fxn.this.gff));
                        fxn.this.hie.fxn(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (fxn.this.gff.zc() != null && !TextUtils.isEmpty(fxn.this.gff.zc().rlu())) {
                        if (fxn.this.hie != null) {
                            fxn.this.hie.hie(str);
                        }
                        String strDgx = ggo.dgx(fxn.this.gff);
                        WebResourceResponse webResourceResponseFxn = com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(fxn.this.gff.zc().rlu(), strDgx, str);
                        if (webResourceResponseFxn == null) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        if (fxn.this.hie != null) {
                            fxn.this.hie.dgx(str);
                        }
                        return webResourceResponseFxn;
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(webView, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            @RequiresApi(api = 23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    fxn.this.mvp = false;
                    if (fxn.this.hie == null || webResourceError == null) {
                        return;
                    }
                    fxn.this.hie.bh(com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(fxn.this.gff));
                    fxn.this.hie.fxn(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                }
            }
        });
        this.fxn.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.fxn.hm(this.f20181sg) { // from class: com.bytedance.sdk.openadsdk.dx.fxn.fxn.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.hm, android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return super.onConsoleMessage(consoleMessage);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.hm, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (fxn.this.bh == null || fxn.this.bh.getVisibility() != 0) {
                    return;
                }
                fxn.this.bh.setProgress(i);
            }
        });
        com.bytedance.sdk.openadsdk.core.widget.fxn.gff.fxn(this.kg).fxn(false).kg(false).fxn(this.fxn.getWebView());
        com.bytedance.sdk.component.jq.bh bhVar = this.fxn;
        bhVar.setUserAgentString(ud.fxn(bhVar.getWebView(), BuildConfig.VERSION_CODE));
        this.fxn.setMixedContentMode(0);
    }

    public boolean bh() {
        ils ilsVar = this.f20181sg;
        if (ilsVar != null) {
            return ilsVar.bh();
        }
        return false;
    }

    public void hm() {
        tw twVar = this.hie;
        if (twVar != null) {
            twVar.yws();
        }
        com.bytedance.sdk.component.jq.bh bhVar = this.fxn;
        if (bhVar != null) {
            bhVar.xdg();
        }
        ils ilsVar = this.f20181sg;
        if (ilsVar != null) {
            ilsVar.mvp();
        }
        this.fxn = null;
    }

    public void kg() throws JSONException {
        if (!this.ckl.get() || this.hie == null) {
            return;
        }
        dx.fxn("PlayableManager", "onResume() called");
        this.hie.gff(true);
    }

    public boolean rb() {
        return this.rlu;
    }

    public ils sg() {
        return this.f20181sg;
    }

    public fxn(Context context, jz jzVar, int i, boolean z, FrameLayout frameLayout, boolean z2, int i2) throws JSONException {
        this.mvp = true;
        this.ckl = new AtomicBoolean(false);
        this.xdg = new AtomicBoolean(false);
        this.iwp = 0;
        this.kg = context;
        this.gff = jzVar;
        this.ums = i2;
        if (jzVar != null && jzVar.hm() != null && jzVar.hm().hm() != null) {
            this.iwp = jzVar.hm().hm().size();
        }
        this.hm = i;
        String strGff = qhf.gff(jzVar.rrd().getDurationSlotType());
        this.tw = strGff;
        int iFxn = qhf.fxn(strGff);
        this.dx = z2;
        if (z2) {
            this.tw = qhf.kg(iFxn);
        }
        this.jq = ggo.dgx(jzVar);
        this.rb = frameLayout;
        fxn(frameLayout);
        fxn(iFxn);
        gff(z);
        tw();
    }

    private void fxn(FrameLayout frameLayout) {
        com.bytedance.sdk.component.jq.bh bhVar = new com.bytedance.sdk.component.jq.bh(this.kg);
        this.fxn = bhVar;
        bhVar.rb();
        this.fxn.setLayerType(2, null);
        this.fxn.setVisibility(4);
        this.fxn.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.fxn.setEnabled(true);
        this.fxn.setTag(this.tw);
        this.fxn.setMaterialMeta(this.gff.rvq());
        this.fxn.setLandingPage(true);
        frameLayout.addView(this.fxn, new FrameLayout.LayoutParams(-1, -1));
        jq jqVar = new jq(this.kg);
        this.rmu = jqVar;
        jqVar.fxn(this.gff, this.tw, this.je, this.dx);
        frameLayout.addView(this.rmu, new FrameLayout.LayoutParams(-1, -1));
        if (this.gff.ri()) {
            hie hieVar = new hie(this.kg);
            this.bh = hieVar;
            hieVar.kg();
            frameLayout.addView(this.bh, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void kg(boolean z) {
        tw twVar = this.hie;
        if (twVar != null) {
            twVar.rb(z);
        }
    }

    private void fxn(int i) throws JSONException {
        HashMap map = new HashMap();
        map.put("click_scence", 3);
        this.f20181sg = new ils(this.kg);
        String strMvk = this.gff.mvk();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isMultiAd", this.gff.wc());
            jSONObject.put("currentIndex", this.ums);
            jSONObject.put("totalAdCount", this.iwp);
        } catch (JSONException unused) {
        }
        this.f20181sg.kg(this.fxn).fxn(this.gff).fxn(com.bytedance.sdk.openadsdk.core.jq.fxn.kg.fxn(this.gff, true, jSONObject)).gff(this.gff.gq()).hm(this.gff.yup()).kg(i).rb(strMvk).fxn(this.fxn).kg(this.tw).fxn(map).fxn(new je(3, this.tw, this.gff));
    }

    public void gff() throws JSONException {
        if (!this.ckl.get() || this.hie == null) {
            return;
        }
        dx.fxn("PlayableManager", "onPause() called");
        this.hie.gff(false);
    }

    public void fxn(boolean z, bh bhVar) {
        this.dgx = bhVar;
        this.hie.kg(z);
        com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().kg(this.gff);
        this.fxn.a_(this.jq);
        tw twVar = this.hie;
        if (twVar != null) {
            twVar.bh(com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(this.gff));
            this.hie.tw(this.jq);
        }
    }

    public void fxn() throws JSONException {
        hie hieVar;
        final boolean z = true;
        if (this.ckl.getAndSet(true)) {
            return;
        }
        FrameLayout frameLayout = this.rb;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        dx.fxn("PlayableManager", "showPlayable() called with: hasLoading = [false], loadingViewIsHide = [" + this.zu + "]");
        if (!this.zu && (hieVar = this.bh) != null) {
            hieVar.kg(this.gff, this.hm);
            tw twVar = this.hie;
            if (twVar != null) {
                twVar.ax();
            }
        } else {
            this.hie.gff(true);
            ils ilsVar = this.f20181sg;
            if (ilsVar != null && ilsVar.zu() != null) {
                this.f20181sg.zu().bh();
            }
            z = false;
        }
        if (this.hie != null) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), this.gff, this.tw, "playable_track", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.fxn.7
                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject fxn() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("webview_state", fxn.this.hie.wc());
                        jSONObject.put("has_loading", z);
                        jSONObject.put("is_new_playable", 1);
                        return jSONObject;
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_event", "start_show_plb");
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
            this.hie.bh(com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(this.gff));
        }
        this.fxn.setVisibility(0);
    }

    public void fxn(final int i, final int i2) throws JSONException {
        tw twVar;
        InterfaceC0210fxn interfaceC0210fxn;
        if (this.zu) {
            return;
        }
        this.zu = true;
        dx.fxn("PlayableManager", "onHidePlayableLoading() called with: hideReason = [" + i + "], errorDetail = [" + i2 + "]");
        if (i == 2) {
            this.rlu = true;
            this.hie.fxn(3);
        } else if (i == 1) {
            this.rlu = true;
            this.hie.fxn(2);
        } else if (i == 3) {
            this.rlu = true;
            this.hie.fxn(4);
        } else if (i == 0) {
            this.hie.fxn(1);
        }
        if (this.rlu && (interfaceC0210fxn = this.ud) != null) {
            interfaceC0210fxn.fxn();
        }
        if (this.ckl.get() && (twVar = this.hie) != null) {
            twVar.gff(true);
        }
        ils ilsVar = this.f20181sg;
        if (ilsVar != null && ilsVar.zu() != null) {
            this.f20181sg.zu().bh();
        }
        hie hieVar = this.bh;
        if (hieVar != null) {
            hieVar.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.fxn.8
                @Override // java.lang.Runnable
                public void run() {
                    if (fxn.this.rlu) {
                        fxn.this.rmu.setVisibility(0);
                        fxn.this.fxn(true);
                    }
                    fxn.this.hie.sg(fxn.this.rlu);
                    fxn.this.bh.gff();
                    if (fxn.this.ckl.get()) {
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), fxn.this.gff, fxn.this.tw, "playable_track", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.fxn.8.1
                            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                            public JSONObject fxn() {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("remove_loading_page_type", i);
                                    jSONObject.put("remove_loading_page_reason", i2);
                                    jSONObject.put("playable_url", fxn.this.jq);
                                    jSONObject.put("duration", fxn.this.bh.getDisplayDuration());
                                    jSONObject.put("is_new_playable", 1);
                                    return jSONObject;
                                } catch (Throwable unused) {
                                    return null;
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                            public JSONObject gff() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("playable_event", "remove_loading_page");
                                } catch (Throwable unused) {
                                }
                                return jSONObject;
                            }
                        });
                    }
                }
            });
        }
    }

    public void fxn(boolean z) {
        tw twVar = this.hie;
        if (twVar != null) {
            twVar.fxn(z);
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar) {
        this.je = fxnVar;
        hie hieVar = this.bh;
        if (hieVar != null && hieVar.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.bh.tw downloadButton = this.bh.getDownloadButton();
            downloadButton.setOnClickListener(fxnVar);
            downloadButton.setOnTouchListener(fxnVar);
        }
        jq jqVar = this.rmu;
        if (jqVar != null) {
            jqVar.setClickListener(fxnVar);
        }
    }

    public void fxn(InterfaceC0210fxn interfaceC0210fxn) {
        this.ud = interfaceC0210fxn;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
        ils ilsVar = this.f20181sg;
        if (ilsVar != null) {
            ilsVar.fxn(kgVar);
        }
    }
}
