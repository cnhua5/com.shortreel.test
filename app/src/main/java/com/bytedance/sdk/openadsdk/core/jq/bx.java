package com.bytedance.sdk.openadsdk.core.jq;

import android.R;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.ij;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.thinkup.expressad.foundation.on.o;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class bx extends com.bytedance.sdk.component.adexpress.rb.fxn {
    private final Map<String, com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh> ckl;
    private JSONObject dgx;
    private hie dx;
    private com.bytedance.sdk.openadsdk.core.model.jz hie;
    private final Runnable iwp;
    private jz.fxn je;
    private String jq;
    private com.bytedance.sdk.openadsdk.hm.hm.rb mvp;
    private String rlu;
    private com.bytedance.sdk.component.adexpress.kg.sg rmu;

    /* renamed from: sg */
    com.bytedance.sdk.openadsdk.utils.fxn f20120sg;
    private Context tw;
    private volatile int ud;
    private final com.bytedance.sdk.component.tw.tw ums;
    private ils xdg;
    private com.bytedance.sdk.openadsdk.hm.mvp zu;

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.bx$1 */
    public class AnonymousClass1 extends com.bytedance.sdk.component.tw.tw {
        public AnonymousClass1(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((com.bytedance.sdk.component.adexpress.rb.fxn) bx.this).bh.get()) {
                return;
            }
            bx bxVar = bx.this;
            bxVar.dgx = bxVar.dgx().gff();
            bx bxVar2 = bx.this;
            bxVar2.fxn(bxVar2.dgx);
            if (bx.this.ud == 0) {
                bx.this.rmu();
            }
            com.bytedance.sdk.openadsdk.core.zu.gff().post(bx.this.iwp);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.bx$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((com.bytedance.sdk.component.adexpress.rb.fxn) bx.this).bh.get() || bx.this.rmu == null) {
                return;
            }
            bx.this.mvp();
            bx bxVar = bx.this;
            bx.super.fxn(bxVar.rmu);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.bx$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bx.this.je();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.bx$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = ((com.bytedance.sdk.component.adexpress.rb.fxn) bx.this).hm.getWebView();
            if (webView != null) {
                webView.resumeTimers();
            }
        }
    }

    public bx(Context context, com.bytedance.sdk.component.adexpress.kg.rlu rluVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.openadsdk.hm.hm.rb rbVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        super(context, rluVar, themeStatusBroadcastReceiver);
        this.ckl = Collections.synchronizedMap(new HashMap());
        this.ud = 0;
        this.ums = new com.bytedance.sdk.component.tw.tw("webviewrender_template") { // from class: com.bytedance.sdk.openadsdk.core.jq.bx.1
            public AnonymousClass1(String str) {
                super(str);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.rb.fxn) bx.this).bh.get()) {
                    return;
                }
                bx bxVar = bx.this;
                bxVar.dgx = bxVar.dgx().gff();
                bx bxVar2 = bx.this;
                bxVar2.fxn(bxVar2.dgx);
                if (bx.this.ud == 0) {
                    bx.this.rmu();
                }
                com.bytedance.sdk.openadsdk.core.zu.gff().post(bx.this.iwp);
            }
        };
        this.iwp = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.bx.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.rb.fxn) bx.this).bh.get() || bx.this.rmu == null) {
                    return;
                }
                bx.this.mvp();
                bx bxVar = bx.this;
                bx.super.fxn(bxVar.rmu);
            }
        };
        if (this.hm == null) {
            return;
        }
        this.tw = context;
        this.jq = rluVar.hm();
        this.hie = jzVar;
        this.mvp = rbVar;
        themeStatusBroadcastReceiver.fxn(this);
        rmu();
    }

    public void je() {
        com.bytedance.sdk.component.jq.bh bhVar = this.hm;
        if (bhVar == null || bhVar.getWebView() == null || this.ud == 2) {
            return;
        }
        this.rlu = fxn(this.hie);
        this.hm.setDisplayZoomControls(false);
        fxn(ij.fxn(this.rlu));
        rlu();
        ils ilsVar = new ils(this.tw);
        this.xdg = ilsVar;
        ilsVar.gff(true);
        zu();
        this.ud = 2;
    }

    public void rmu() {
        if (this.hm.getWebView() == null || !yws.bh()) {
            this.ud = 1;
            yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.bx.3
                public AnonymousClass3() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    bx.this.je();
                }
            });
        } else {
            je();
        }
        if (!zu.kg(this.hie) || this.kg) {
            return;
        }
        zu.fxn(this.hie);
    }

    public hie ckl() {
        return this.dx;
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.fxn
    public void hie() {
        super.hie();
        com.bytedance.sdk.openadsdk.utils.fxn fxnVar = this.f20120sg;
        if (fxnVar != null) {
            fxnVar.kg(this);
        }
    }

    public void mvp() {
        ils ilsVar;
        com.bytedance.sdk.component.jq.bh bhVar = this.hm;
        if (bhVar == null || bhVar.getWebView() == null || (ilsVar = this.xdg) == null) {
            return;
        }
        ilsVar.kg(this.hm).fxn(this.hie).gff(this.hie.gq()).hm(this.hie.yup()).kg(qhf.fxn(this.jq)).rb(this.hie.mvk()).fxn(this).fxn(this.dgx).fxn(this.hm).fxn(this.mvp);
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.fxn
    public void onThemeChanged(int i) throws JSONException {
        if (this.xdg == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i);
        } catch (JSONException unused) {
        }
        this.xdg.fxn("themeChange", jSONObject);
    }

    public void rlu() {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.hie;
        if (jzVar == null || jzVar.hx() == null) {
            return;
        }
        this.je = this.hie.hx();
    }

    public ils xdg() {
        return this.xdg;
    }

    public void zu() {
        com.bytedance.sdk.component.jq.bh bhVar = this.hm;
        if (bhVar == null || bhVar.getWebView() == null) {
            return;
        }
        this.hm.setBackgroundColor(0);
        this.hm.setBackgroundResource(R.color.transparent);
        fxn(this.hm);
        if (fxn() != null) {
            this.zu = new com.bytedance.sdk.openadsdk.hm.mvp(this.hie, fxn().getWebView()).kg(false);
        }
        this.zu.fxn(this.mvp);
        hie hieVar = new hie(this.tw, this.xdg, this.hie, this.zu, dgx());
        this.dx = hieVar;
        this.hm.setWebViewClient(hieVar);
        this.hm.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.fxn.hm(this.xdg, this.zu));
        com.bytedance.sdk.component.adexpress.rb.rb.fxn().fxn(this.hm, this.xdg);
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.fxn
    public void bh() {
        if (fxn() == null) {
            return;
        }
        try {
            fxn().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.fxn, com.bytedance.sdk.component.adexpress.kg.hm
    public int gff() {
        return this.hie.bfa();
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.fxn
    public void hm() {
        if (this.bh.get()) {
            return;
        }
        super.hm();
        ils ilsVar = this.xdg;
        if (ilsVar != null) {
            ilsVar.gff();
            this.xdg.mvp();
            this.xdg = null;
        }
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.zu;
        if (mvpVar != null) {
            mvpVar.hm(false);
        }
        com.bytedance.sdk.openadsdk.core.zu.gff().removeCallbacks(this.iwp);
        this.ckl.clear();
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.fxn
    public void jq() {
        super.jq();
        com.bytedance.sdk.openadsdk.utils.fxn fxnVarRb = com.bytedance.sdk.openadsdk.core.ckl.fxn().rb();
        this.f20120sg = fxnVarRb;
        fxnVarRb.fxn(this);
    }

    public void kg(int i) {
        if (this.xdg == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("zoom_type", i);
            this.xdg.fxn("expressAdViewWillZoom", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.WebViewRender", e.getMessage());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.fxn
    public void sg() {
        ils ilsVar = this.xdg;
        if (ilsVar == null) {
            return;
        }
        ilsVar.fxn("expressWebviewRecycle", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.fxn
    public void tw() throws JSONException {
        super.tw();
        if (this.xdg == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.xdg.fxn("expressShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    public static String fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        return com.bytedance.sdk.component.adexpress.fxn.kg.kg.hm((jzVar == null || !jzVar.bmc()) ? null : o.mn);
    }

    private void kg(boolean z) throws JSONException {
        if (this.xdg == null || this.hm == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", z);
            this.xdg.fxn("expressAdShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.fxn, com.bytedance.sdk.component.adexpress.kg.hm
    public void fxn(com.bytedance.sdk.component.adexpress.kg.sg sgVar) {
        this.rmu = sgVar;
        yws.kg(this.ums);
    }

    private void fxn(com.bytedance.sdk.component.jq.bh bhVar) {
        if (bhVar == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.fxn.gff.fxn(this.tw).fxn(false).fxn(bhVar.getWebView());
            bhVar.setVerticalScrollBarEnabled(false);
            bhVar.setHorizontalScrollBarEnabled(false);
            com.bytedance.sdk.openadsdk.core.widget.fxn.gff.fxn(bhVar);
            bhVar.zu();
            bhVar.setUserAgentString(com.bytedance.sdk.openadsdk.utils.ud.fxn(bhVar.getWebView(), BuildConfig.VERSION_CODE));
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
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.WebViewRender", e.toString());
        }
    }

    public static boolean kg(String str) {
        return "banner_call".equals(str) || "banner_ad".equals(str) || "slide_banner_ad".equals(str) || "banner_ad_landingpage".equals(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.fxn
    public com.bytedance.sdk.component.jq.bh fxn() {
        return this.hm;
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.fxn
    public void fxn(int i) {
        if (i == this.rb) {
            return;
        }
        this.rb = i;
        kg(i == 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.fxn, com.bytedance.sdk.component.adexpress.kg.dgx
    public void fxn(com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
        super.fxn(zuVar);
        if (this.gff) {
            com.bytedance.sdk.component.utils.jq.kg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.bx.4
                public AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    WebView webView = ((com.bytedance.sdk.component.adexpress.rb.fxn) bx.this).hm.getWebView();
                    if (webView != null) {
                        webView.resumeTimers();
                    }
                }
            }, 2000L);
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
        ils ilsVar = this.xdg;
        if (ilsVar != null) {
            ilsVar.fxn(kgVar);
        }
    }
}
