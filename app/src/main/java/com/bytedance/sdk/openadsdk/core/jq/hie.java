package com.bytedance.sdk.openadsdk.core.jq;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.ProxyConfig;
import com.bytedance.sdk.component.adexpress.hm.jq;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.rz;
import com.luck.picture.lib.config.SelectMimeType;
import com.thinkup.expressad.foundation.on.o;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public class hie extends com.bytedance.sdk.openadsdk.core.widget.fxn.rb {
    private boolean dgx;
    public ArrayList<Integer> fxn;
    private com.bytedance.sdk.component.adexpress.kg.rlu hie;
    private final com.bytedance.sdk.openadsdk.core.model.jz kg;

    public hie(Context context, ils ilsVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar, com.bytedance.sdk.openadsdk.hm.mvp mvpVar, com.bytedance.sdk.component.adexpress.kg.rlu rluVar) {
        super(context, ilsVar, jzVar.gq(), mvpVar, false);
        this.dgx = false;
        this.fxn = new ArrayList<>();
        this.kg = jzVar;
        this.hie = rluVar;
        this.dgx = com.bytedance.sdk.openadsdk.ums.fxn.fxn("inject_data_normal_open", 0) == 1;
    }

    private com.bytedance.sdk.component.adexpress.fxn.kg.fxn gff(String str, jq.fxn fxnVar) {
        rz.fxn fxnVarBh;
        JSONArray jSONArrayGff;
        rz rzVarJt = this.kg.jt();
        if (rzVarJt == null || (fxnVarBh = rzVarJt.bh()) == null || (jSONArrayGff = fxnVarBh.gff()) == null || jSONArrayGff.length() <= 0) {
            return null;
        }
        return fxn(jSONArrayGff, str, fxnVar);
    }

    private WebResourceResponse hm(String str, jq.fxn fxnVar) {
        InputStream inputStreamKg;
        if (TextUtils.isEmpty(str) || (inputStreamKg = zu.kg(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(fxnVar.fxn(), "UTF-8", inputStreamKg);
        fxn(webResourceResponse);
        return webResourceResponse;
    }

    private com.bytedance.sdk.component.adexpress.fxn.kg.fxn kg(String str, jq.fxn fxnVar) {
        rz.fxn fxnVarBh;
        JSONArray jSONArrayKg;
        rz rzVarJt = this.kg.jt();
        if (rzVarJt == null || (fxnVarBh = rzVarJt.bh()) == null || (jSONArrayKg = fxnVarBh.kg()) == null || jSONArrayKg.length() <= 0) {
            return null;
        }
        return fxn(jSONArrayKg, str, fxnVar);
    }

    private WebResourceResponse rb() throws Resources.NotFoundException {
        InputStream inputStreamOpenRawResource;
        int iJq = com.bytedance.sdk.openadsdk.core.jq.kg().jq();
        if (iJq == 0) {
            return null;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.rmu.fxn().getResources();
        if (resources != null) {
            try {
                inputStreamOpenRawResource = resources.openRawResource(iJq);
            } catch (Resources.NotFoundException e) {
                com.bytedance.sdk.component.utils.dx.gff("ExpressClient", e.toString());
            }
        } else {
            inputStreamOpenRawResource = null;
        }
        if (inputStreamOpenRawResource != null) {
            return new WebResourceResponse(jq.fxn.IMAGE.fxn(), "UTF-8", inputStreamOpenRawResource);
        }
        return null;
    }

    public int fxn() {
        Iterator<Integer> it = this.fxn.iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            if (next.intValue() == 3 || next.intValue() == 2 || next.intValue() == -1) {
                return next.intValue();
            }
        }
        return TextUtils.isEmpty(hm()) ? -1 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.f20171sg = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.tw = false;
        super.onPageStarted(webView, str, bitmap);
        com.bytedance.sdk.component.adexpress.kg.rlu rluVar = this.hie;
        if (rluVar != null && rluVar.jz() && this.dgx) {
            this.hie.gff();
            com.bytedance.sdk.component.utils.zu.fxn(webView, "javascript:window.SDK_INJECT_DATA=" + this.hie.gff());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.fxn("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView r9, java.lang.String r10) {
        /*
            r8 = this;
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L19
            com.bytedance.sdk.component.adexpress.fxn.kg.fxn r0 = r8.fxn(r9, r10)     // Catch: java.lang.Throwable -> L19
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L1d
            android.webkit.WebResourceResponse r1 = r0.fxn()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L1d
            r1 = 1
        L15:
            r6 = r10
            r7 = r1
            r1 = r8
            goto L1f
        L19:
            r0 = move-exception
            r1 = r8
            r6 = r10
            goto L4b
        L1d:
            r1 = 2
            goto L15
        L1f:
            r1.fxn(r2, r4, r6, r7)     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L3e
            int r10 = r0.kg()     // Catch: java.lang.Throwable -> L3c
            r2 = 5
            if (r10 == r2) goto L3e
            r0.kg()     // Catch: java.lang.Throwable -> L3c
            java.util.ArrayList<java.lang.Integer> r10 = r1.fxn     // Catch: java.lang.Throwable -> L3c
            int r2 = r0.kg()     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L3c
            r10.add(r2)     // Catch: java.lang.Throwable -> L3c
            goto L3e
        L3c:
            r0 = move-exception
            goto L4b
        L3e:
            if (r0 == 0) goto L52
            android.webkit.WebResourceResponse r10 = r0.fxn()     // Catch: java.lang.Throwable -> L3c
            if (r10 == 0) goto L52
            android.webkit.WebResourceResponse r9 = r0.fxn()     // Catch: java.lang.Throwable -> L3c
            return r9
        L4b:
            java.lang.String r10 = "ExpressClient"
            java.lang.String r2 = "shouldInterceptRequest error2"
            com.bytedance.sdk.component.utils.dx.fxn(r10, r2, r0)
        L52:
            android.webkit.WebResourceResponse r9 = super.shouldInterceptRequest(r9, r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jq.hie.shouldInterceptRequest(android.webkit.WebView, java.lang.String):android.webkit.WebResourceResponse");
    }

    private String hm() {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.kg;
        if (jzVar == null) {
            return null;
        }
        if (jzVar.hx() != null) {
            return this.kg.hx().dgx();
        }
        if (this.kg.jt() != null) {
            return o.mn;
        }
        return null;
    }

    private WebResourceResponse rb(String str) {
        InputStream inputStreamFxn;
        if (TextUtils.isEmpty(str) || (inputStreamFxn = com.bytedance.sdk.openadsdk.core.rb.fxn.fxn().fxn(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(SelectMimeType.SYSTEM_AUDIO, "UTF-8", inputStreamFxn);
        fxn(webResourceResponse);
        return webResourceResponse;
    }

    private com.bytedance.sdk.component.adexpress.fxn.kg.fxn fxn(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.model.je jeVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.equals("local://pag_open_icon_id") && !str.equals(com.bytedance.sdk.openadsdk.core.jq.fxn.kg.fxn)) {
            jz.fxn fxnVarHx = this.kg.hx();
            if (fxnVarHx != null && !TextUtils.isEmpty(str) && str.equals(fxnVarHx.kg())) {
                com.bytedance.sdk.component.adexpress.fxn.kg.fxn fxnVar = new com.bytedance.sdk.component.adexpress.fxn.kg.fxn();
                fxnVar.fxn(5);
                WebResourceResponse webResourceResponseRb = rb(str);
                fxnVar.fxn(webResourceResponseRb);
                com.bytedance.sdk.openadsdk.core.rb.fxn.fxn().fxn(webResourceResponseRb != null);
                return fxnVar;
            }
            jq.fxn fxnVarFxn = com.bytedance.sdk.component.adexpress.hm.jq.fxn(str);
            if (zu.kg(this.kg)) {
                com.bytedance.sdk.component.adexpress.fxn.kg.fxn fxnVarFxn2 = fxn(str, fxnVarFxn);
                if (fxnVarFxn2 != null) {
                    return fxnVarFxn2;
                }
                com.bytedance.sdk.component.adexpress.fxn.kg.fxn fxnVarKg = kg(str, fxnVarFxn);
                if (fxnVarKg != null) {
                    Log.d("ExpressClient", "interceptTemplate: Hit fetch file cache url=".concat(str));
                    return fxnVarKg;
                }
                com.bytedance.sdk.component.adexpress.fxn.kg.fxn fxnVarGff = gff(str, fxnVarFxn);
                if (fxnVarGff != null) {
                    return fxnVarGff;
                }
            }
            if (fxnVarFxn != jq.fxn.IMAGE) {
                Iterator<com.bytedance.sdk.openadsdk.core.model.je> it = this.kg.mq().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.bytedance.sdk.openadsdk.core.model.je next = it.next();
                    if (!TextUtils.isEmpty(next.fxn()) && !TextUtils.isEmpty(str)) {
                        String strFxn = next.fxn();
                        if (strFxn.startsWith("https")) {
                            strFxn = strFxn.replaceFirst("https", ProxyConfig.MATCH_HTTP);
                        }
                        if ((str.startsWith("https") ? str.replaceFirst("https", ProxyConfig.MATCH_HTTP) : str).equals(strFxn)) {
                            jeVar = next;
                            break;
                        }
                    }
                }
            }
            if (fxnVarFxn != jq.fxn.IMAGE && jeVar == null) {
                return com.bytedance.sdk.component.adexpress.fxn.kg.kg.fxn(str, fxnVarFxn, "", hm());
            }
            com.bytedance.sdk.component.adexpress.fxn.kg.fxn fxnVar2 = new com.bytedance.sdk.component.adexpress.fxn.kg.fxn();
            fxnVar2.fxn(5);
            fxnVar2.fxn(fxn(str, com.bytedance.sdk.openadsdk.core.jq.fxn.kg.fxn(this.kg, str)));
            return fxnVar2;
        }
        com.bytedance.sdk.component.adexpress.fxn.kg.fxn fxnVar3 = new com.bytedance.sdk.component.adexpress.fxn.kg.fxn();
        fxnVar3.fxn(5);
        fxnVar3.fxn(rb());
        return fxnVar3;
    }

    private com.bytedance.sdk.component.adexpress.fxn.kg.fxn fxn(String str, jq.fxn fxnVar) {
        rz.fxn fxnVarBh;
        JSONArray jSONArrayFxn;
        rz rzVarJt = this.kg.jt();
        if (rzVarJt != null && (fxnVarBh = rzVarJt.bh()) != null && (jSONArrayFxn = fxnVarBh.fxn()) != null && jSONArrayFxn.length() > 0) {
            for (int i = 0; i < jSONArrayFxn.length(); i++) {
                if (TextUtils.equals(com.bytedance.sdk.openadsdk.core.dgx.gff.fxn(jSONArrayFxn.optString(i), com.bytedance.sdk.openadsdk.core.settings.rlu.jt().afz()), str) && fxnVar == jq.fxn.IMAGE) {
                    com.bytedance.sdk.component.adexpress.fxn.kg.fxn fxnVar2 = new com.bytedance.sdk.component.adexpress.fxn.kg.fxn();
                    fxnVar2.fxn(5);
                    fxnVar2.fxn(fxn(str, com.bytedance.sdk.component.utils.rb.fxn(str)));
                    return fxnVar2;
                }
            }
        }
        return null;
    }

    private com.bytedance.sdk.component.adexpress.fxn.kg.fxn fxn(JSONArray jSONArray, String str, jq.fxn fxnVar) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                if (TextUtils.equals(com.bytedance.sdk.openadsdk.core.dgx.gff.fxn(jSONArray.optString(i), com.bytedance.sdk.openadsdk.core.settings.rlu.jt().afz()), str)) {
                    com.bytedance.sdk.component.adexpress.fxn.kg.fxn fxnVar2 = new com.bytedance.sdk.component.adexpress.fxn.kg.fxn();
                    fxnVar2.fxn(5);
                    fxnVar2.fxn(hm(str, fxnVar));
                    return fxnVar2;
                }
            }
        }
        return null;
    }

    private WebResourceResponse fxn(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream inputStreamFxn = com.bytedance.sdk.openadsdk.jq.hm.fxn(str, str2);
            if (inputStreamFxn == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(jq.fxn.IMAGE.fxn(), o.moo0, inputStreamFxn);
            try {
                fxn(webResourceResponse2);
                return webResourceResponse2;
            } catch (Throwable th) {
                th = th;
                webResourceResponse = webResourceResponse2;
                com.bytedance.sdk.component.utils.dx.fxn("ExpressClient", "get image WebResourceResponse error", th);
                return webResourceResponse;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void fxn(long j, long j2, String str, int i) {
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.bh;
        if (mvpVar == null || mvpVar.kg() == null) {
            return;
        }
        jq.fxn fxnVarFxn = com.bytedance.sdk.component.adexpress.hm.jq.fxn(str);
        if (fxnVarFxn == jq.fxn.HTML) {
            this.bh.kg().fxn(str, j, j2, i);
        } else if (fxnVarFxn == jq.fxn.JS) {
            this.bh.kg().kg(str, j, j2, i);
        }
    }

    private void fxn(WebResourceResponse webResourceResponse) {
        if (webResourceResponse == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("Access-Control-Allow-Origin", ProxyConfig.MATCH_ALL_SCHEMES);
        webResourceResponse.setResponseHeaders(map);
    }
}
