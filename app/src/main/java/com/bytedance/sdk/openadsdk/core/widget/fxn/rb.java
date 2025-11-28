package com.bytedance.sdk.openadsdk.core.widget.fxn;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.jq.bh;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.component.utils.kg;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.hm.kg;
import com.bytedance.sdk.openadsdk.hm.mvp;
import com.bytedance.sdk.openadsdk.utils.iwp;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.ud;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rb extends bh.fxn {
    private static final HashSet<String> ums;
    protected mvp bh;
    private final Stack<String> ckl;
    private Map<String, Object> dgx;
    private jz dx;
    private final boolean fxn;
    protected final ils gff;
    private com.bytedance.sdk.openadsdk.core.model.mvp hie;
    protected final Context hm;
    private com.bytedance.sdk.openadsdk.core.rlu.hm.kg je;
    protected boolean jq;
    private String kg;
    private boolean mvp;
    protected final String rb;
    private com.bytedance.sdk.openadsdk.common.hm rlu;
    private TTCeilingLandingPageActivity.fxn rmu;

    /* renamed from: sg */
    protected boolean f20171sg;
    protected boolean tw;
    private JSONObject ud;
    private boolean xdg;
    private String zu;

    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.fxn.rb$1 */
    public class AnonymousClass1 implements kg.InterfaceC0169kg {
        final /* synthetic */ String fxn;
        final /* synthetic */ String kg;

        public AnonymousClass1(String str, String str2) {
            str = str;
            str = str2;
        }

        @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
        public void fxn() {
            rb.this.fxn(str, true, 0, "", str);
        }

        @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
        public void fxn(Throwable th) {
            rb.this.fxn(str, false, 2, th.getMessage(), str);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.fxn.rb$2 */
    public class AnonymousClass2 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ String fxn;
        final /* synthetic */ boolean gff;
        final /* synthetic */ int hm;
        final /* synthetic */ String kg;
        final /* synthetic */ String rb;

        public AnonymousClass2(String str, String str2, boolean z, int i, String str3) {
            str = str;
            str = str2;
            z = z;
            i = i;
            str = str3;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("schema", str);
                jSONObject.put("jump_url", str);
                jSONObject.put("success", z);
                jSONObject.put("error_type", i);
                jSONObject.put("error_reason", str);
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        ums = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    public rb(Context context, ils ilsVar, String str, com.bytedance.sdk.openadsdk.common.hm hmVar, mvp mvpVar, boolean z, boolean z2, TTCeilingLandingPageActivity.fxn fxnVar) {
        this(context, ilsVar, str, hmVar, mvpVar, z);
        this.xdg = z2;
        this.rmu = fxnVar;
    }

    public static String hm(String str) {
        int iLastIndexOf;
        String strSubstring;
        if (str == null || (iLastIndexOf = str.lastIndexOf(46)) < 0 || iLastIndexOf == str.length() - 1 || (strSubstring = str.substring(iLastIndexOf)) == null || !ums.contains(strSubstring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/".concat(strSubstring);
    }

    private boolean rb(String str) {
        if (dx.hie(this.dx)) {
            return TextUtils.equals(this.dx.ii(), str);
        }
        return false;
    }

    public void gff() {
        if (TextUtils.isEmpty(this.kg) || !dx.jq(this.dx) || this.mvp) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.mvp mvpVar = this.hie;
        if (mvpVar != null) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn("click", this.dx, mvpVar, this.kg, true, this.dgx, 1);
            this.mvp = true;
            return;
        }
        JSONObject jSONObject = this.ud;
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(this.dx, this.kg, "click", jSONObject);
            this.mvp = true;
        }
    }

    public mvp kg() {
        return this.bh;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        mvp mvpVar = this.bh;
        if (mvpVar != null) {
            mvpVar.fxn(webView, str, this.fxn);
        }
        com.bytedance.sdk.openadsdk.common.hm hmVar = this.rlu;
        if (hmVar != null) {
            hmVar.kg(webView, str, this.fxn);
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        WebView webView2;
        String str2;
        jz jzVar;
        super.onPageStarted(webView, str, bitmap);
        jz jzVar2 = this.dx;
        int iFxn = (jzVar2 != null && jzVar2.on() && com.bytedance.sdk.openadsdk.ums.fxn.fxn("opt_web_index", false)) ? qhf.fxn(webView) : -1;
        mvp mvpVar = this.bh;
        if (mvpVar != null) {
            webView2 = webView;
            str2 = str;
            mvpVar.fxn(webView2, str2, bitmap, this.fxn, iFxn);
        } else {
            webView2 = webView;
            str2 = str;
        }
        com.bytedance.sdk.openadsdk.common.hm hmVar = this.rlu;
        if (hmVar != null) {
            hmVar.gff(webView2, str2, this.fxn);
        }
        if (this.fxn && (jzVar = this.dx) != null && jzVar.on() && this.dx.ums().kg() >= 2) {
            if (!TextUtils.isEmpty(str2) && !str2.equals(this.zu)) {
                if (this.ckl.contains(str2)) {
                    while (!str2.equals(this.ckl.peek())) {
                        this.ckl.pop();
                    }
                } else {
                    this.ckl.push(str2);
                }
            }
            this.zu = str2;
        }
        if (!this.tw || this.jq) {
            return;
        }
        this.jq = true;
        gff.fxn(this.hm).fxn(true).kg(webView2.getSettings().getBuiltInZoomControls()).fxn(webView2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.bh == null || webResourceResponse == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String str = requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "";
        this.bh.fxn(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), string, str, webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.bh != null) {
            int primaryError = 0;
            String strConcat = "SslError: unknown";
            String url = null;
            if (sslError != null) {
                try {
                    primaryError = sslError.getPrimaryError();
                    strConcat = "SslError: ".concat(String.valueOf(sslError));
                    url = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            String str = url;
            this.bh.fxn(webView, primaryError, strConcat, str, hm(str), true);
        }
    }

    @Override // com.bytedance.sdk.component.jq.bh.fxn, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.bytedance.sdk.component.adexpress.rb.rb.fxn().kg();
        } catch (Exception unused) {
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        rb rbVar;
        String str2;
        ils ilsVar;
        Uri uri;
        String lowerCase;
        Intent uri2;
        mvp mvpVar = this.bh;
        if (mvpVar != null) {
            mvpVar.fxn(str, this.fxn);
        }
        com.bytedance.sdk.openadsdk.common.hm hmVar = this.rlu;
        if (hmVar != null) {
            hmVar.fxn(webView, str, this.fxn);
        }
        if (fxn(webView, str)) {
            return true;
        }
        jz jzVar = this.dx;
        if (jzVar != null && jzVar.zu() == 1 && ((com.bytedance.sdk.openadsdk.ud.fxn.fxn.rb.fxn(str, this.dx) || com.bytedance.sdk.openadsdk.ud.fxn.fxn.rb.fxn(this.dx, str)) && com.bytedance.sdk.openadsdk.ud.fxn.fxn.rb.kg(this.dx, this.hm, true))) {
            return true;
        }
        try {
            uri = Uri.parse(str);
            lowerCase = uri.getScheme().toLowerCase();
        } catch (Throwable unused) {
            rbVar = this;
            str2 = str;
            ilsVar = rbVar.gff;
            if (ilsVar != null && ilsVar.rb()) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str2);
        }
        if ("bytedance".equals(lowerCase)) {
            ud.fxn(uri, this.gff);
            return true;
        }
        if (gff(str)) {
            return true;
        }
        if (je.fxn(str)) {
            str2 = str;
            return super.shouldOverrideUrlLoading(webView, str2);
        }
        if (dx.hie(this.dx)) {
            fxn(lowerCase, str);
            return true;
        }
        try {
            if (str.startsWith("intent:")) {
                uri2 = Intent.parseUri(str, 1);
            } else if (str.startsWith("android-app:")) {
                uri2 = Intent.parseUri(str, 2);
            } else {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                uri2 = intent;
            }
            uri2.addFlags(268435456);
            com.bytedance.sdk.component.utils.kg.fxn(this.hm, uri2, new kg.InterfaceC0169kg() { // from class: com.bytedance.sdk.openadsdk.core.widget.fxn.rb.1
                final /* synthetic */ String fxn;
                final /* synthetic */ String kg;

                public AnonymousClass1(String lowerCase2, String str3) {
                    str = lowerCase2;
                    str = str3;
                }

                @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
                public void fxn() {
                    rb.this.fxn(str, true, 0, "", str);
                }

                @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
                public void fxn(Throwable th) {
                    rb.this.fxn(str, false, 2, th.getMessage(), str);
                }
            });
            rbVar = this;
            str2 = str3;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.fxn("WebChromeClient", "parseUri", th);
            rbVar = this;
            str2 = str3;
            try {
                rbVar.fxn(lowerCase2, false, 1, th.getMessage(), str2);
            } catch (Throwable unused2) {
                ilsVar = rbVar.gff;
                if (ilsVar != null) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str2);
            }
        }
        com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar = rbVar.je;
        if (kgVar != null) {
            kgVar.rmu();
        }
        return true;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.mvp mvpVar) {
        this.hie = mvpVar;
    }

    public boolean kg(String str) {
        String strGff;
        String strFxn;
        if (this.hm == null) {
            return false;
        }
        jz jzVar = this.dx;
        if (jzVar == null || jzVar.bz() == null) {
            strGff = "";
            strFxn = "";
        } else {
            strGff = this.dx.bz().gff();
            strFxn = this.dx.bz().fxn();
        }
        if (!com.bytedance.sdk.openadsdk.ud.fxn.fxn.gff.fxn()) {
            return com.bytedance.sdk.openadsdk.ud.fxn.fxn.fxn.fxn(str, this.hm, this.kg, this.dx, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.ud.fxn.fxn.fxn.fxn(this.dx, strGff, this.hm, this.kg, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.ud.fxn.fxn.hm.fxn(this.hm, strFxn, strGff, this.kg, this.dx);
        }
        Context context = this.hm;
        jz jzVar2 = this.dx;
        return com.bytedance.sdk.openadsdk.ud.fxn.fxn.gff.fxn(context, str, jzVar2, qhf.kg(jzVar2), null, true) || com.bytedance.sdk.openadsdk.ud.fxn.fxn.rb.fxn(this.dx, strGff, this.hm, this.kg, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.ud.fxn.fxn.rb.fxn(this.hm, strFxn, strGff, this.kg, this.dx);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.bh == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String str = requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "";
        this.bh.fxn(webView, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), string, str, webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        mvp mvpVar = this.bh;
        if (mvpVar != null) {
            mvpVar.kg(webView, str, this.fxn);
        }
        com.bytedance.sdk.openadsdk.common.hm hmVar = this.rlu;
        if (hmVar != null) {
            hmVar.fxn(webView, str);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public void fxn(Map<String, Object> map) {
        this.dgx = map;
    }

    public rb(Context context, ils ilsVar, String str, com.bytedance.sdk.openadsdk.common.hm hmVar, mvp mvpVar, boolean z) {
        this(context, ilsVar, str, mvpVar, z);
        this.rlu = hmVar;
    }

    public void fxn(JSONObject jSONObject) {
        this.ud = jSONObject;
    }

    public void fxn(String str) {
        this.kg = str;
    }

    public rb(Context context, ils ilsVar, String str, mvp mvpVar, boolean z) {
        this.f20171sg = true;
        this.tw = true;
        this.jq = false;
        this.hm = context;
        this.gff = ilsVar;
        this.rb = str;
        this.bh = mvpVar;
        this.fxn = z;
        this.ckl = new Stack<>();
    }

    public void fxn(jz jzVar) {
        this.dx = jzVar;
    }

    private void fxn(String str, String str2) {
        if ((rb(str) || "market".equals(str)) && ((this.hie != null || this.ud != null) && kg(str2))) {
            gff();
        }
        this.hie = null;
        this.ud = null;
    }

    public boolean gff(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if ("play.google.com".equals(uri.getHost())) {
                if (dx.hie(this.dx) && this.ud == null && this.hie == null) {
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (!(this.hm instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.setData(uri);
                intent.setPackage("com.android.vending");
                this.hm.startActivity(intent);
                gff();
                this.ud = null;
                this.hie = null;
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private boolean fxn(WebView webView, String str) {
        if (!qhf.hm(this.dx) || this.dx.ums() == null || webView == null) {
            return false;
        }
        int iKg = this.dx.ums().kg();
        int size = this.ckl.size();
        if (this.xdg) {
            size++;
        }
        if (size + 1 != iKg) {
            return false;
        }
        iwp.fxn(this.hm, str, this.dx, kg.fxn.hm);
        TTCeilingLandingPageActivity.fxn fxnVar = this.rmu;
        if (fxnVar != null) {
            fxnVar.fxn();
        }
        return true;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
        this.je = kgVar;
    }

    public void fxn(String str, boolean z, int i, String str2, String str3) {
        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), this.dx, this.kg, "lp_not_http_open", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.core.widget.fxn.rb.2
            final /* synthetic */ String fxn;
            final /* synthetic */ boolean gff;
            final /* synthetic */ int hm;
            final /* synthetic */ String kg;
            final /* synthetic */ String rb;

            public AnonymousClass2(String str4, String str32, boolean z2, int i2, String str22) {
                str = str4;
                str = str32;
                z = z2;
                i = i2;
                str = str22;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("schema", str);
                    jSONObject.put("jump_url", str);
                    jSONObject.put("success", z);
                    jSONObject.put("error_type", i);
                    jSONObject.put("error_reason", str);
                    return jSONObject;
                } catch (Throwable unused) {
                    return null;
                }
            }
        });
    }
}
