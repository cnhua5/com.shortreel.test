package com.bytedance.sdk.openadsdk.core.widget.fxn;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.ud;
import com.thinkup.expressad.foundation.on.o;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class kg implements fxn {
    ils fxn;
    private final AtomicInteger gff;
    private final MessageQueue hm;
    private com.bytedance.sdk.component.jq.bh kg;
    private final boolean rb;

    public kg(int i, boolean z, MessageQueue messageQueue) {
        this.gff = new AtomicInteger(i);
        this.rb = z;
        this.hm = messageQueue;
    }

    private void fxn(com.bytedance.sdk.component.jq.bh bhVar) {
        if (bhVar == null || bhVar.getWebView() == null) {
            return;
        }
        try {
            gff.fxn(rmu.fxn()).fxn(false).fxn(bhVar.getWebView());
            bhVar.setVerticalScrollBarEnabled(false);
            bhVar.setHorizontalScrollBarEnabled(false);
            gff.fxn(bhVar);
            bhVar.zu();
            bhVar.setUserAgentString(ud.fxn(bhVar.getWebView(), BuildConfig.VERSION_CODE));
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
        } catch (Throwable th) {
            dx.gff("WebViewPool", th.toString());
        }
    }

    public void kg() {
        if (this.gff.get() <= 0) {
            return;
        }
        Objects.toString(this.gff);
        String strHm = com.bytedance.sdk.component.adexpress.fxn.kg.kg.hm(null);
        if (this.rb) {
            String strHm2 = com.bytedance.sdk.component.adexpress.fxn.kg.kg.hm(o.mn);
            if (strHm != null && strHm.equals(strHm2)) {
                return;
            } else {
                strHm = strHm2;
            }
        }
        if (TextUtils.isEmpty(strHm)) {
            return;
        }
        try {
            com.bytedance.sdk.component.jq.bh bhVar = new com.bytedance.sdk.component.jq.bh(new MutableContextWrapper(rmu.fxn()));
            this.kg = bhVar;
            if (bhVar.getWebView() == null) {
                return;
            }
            this.kg.setWebViewClient(new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.core.widget.fxn.kg.1
                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return true;
                }
            });
            fxn(this.kg);
            Uri uriBuild = Uri.parse(strHm).buildUpon().appendQueryParameter("isPreLoad", "1").build();
            ils ilsVar = new ils(this.kg.getContext());
            this.fxn = ilsVar;
            ilsVar.kg(this.kg).fxn(this).fxn(this.kg);
            com.bytedance.sdk.component.adexpress.rb.rb.fxn().fxn(this.kg, this.fxn);
            this.kg.a_(uriBuild.toString());
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.fxn
    public void fxn() {
        MessageQueue messageQueue;
        if (this.rb) {
            com.bytedance.sdk.component.adexpress.rb.rb.fxn().kg(this.kg);
        } else {
            com.bytedance.sdk.component.adexpress.rb.rb.fxn().gff(this.kg);
        }
        try {
            this.gff.get();
            this.gff.decrementAndGet();
            if (this.gff.get() <= 0 || (messageQueue = this.hm) == null) {
                return;
            }
            messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.widget.fxn.kg.2
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    new kg(kg.this.gff.get(), kg.this.rb, kg.this.hm).kg();
                    return false;
                }
            });
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
