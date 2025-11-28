package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm implements mve.fxn {
    private long ckl;
    private String dx;
    private final jz fxn;
    private WebView gff;
    private long hie;
    private final com.bytedance.sdk.component.jq.bh hm;
    private int jq;
    private final boolean kg;
    private gff rb;
    private int rlu;
    private float tw;
    private int ud;
    private boolean xdg;
    private boolean zu;
    private String bh = "landingpage";

    /* renamed from: sg, reason: collision with root package name */
    private final Handler f20070sg = new mve(com.bytedance.sdk.openadsdk.core.zu.kg().getLooper(), this);
    private final AtomicBoolean dgx = new AtomicBoolean(false);
    private Pattern mvp = null;
    private long je = -1;
    private final List<Integer> rmu = new ArrayList();

    public hm(jz jzVar, com.bytedance.sdk.component.jq.bh bhVar, String str, boolean z) {
        this.fxn = jzVar;
        this.hm = bhVar;
        this.kg = z;
        kg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bh() {
        return sg() > 0 && !this.dgx.get();
    }

    private void hm() {
        Handler handler = this.f20070sg;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    private void kg() {
        com.bytedance.sdk.component.jq.bh bhVar = this.hm;
        if (bhVar != null) {
            this.gff = bhVar.getWebView();
            View arbitrageLoadingView = this.hm.getArbitrageLoadingView();
            if (arbitrageLoadingView instanceof gff) {
                this.rb = (gff) arbitrageLoadingView;
            }
        }
        this.jq = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().ibh();
        this.tw = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().rrd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void rb() {
        this.zu = false;
        if (this.dgx.getAndSet(true)) {
            return;
        }
        this.hie = SystemClock.elapsedRealtime();
        this.ckl = System.currentTimeMillis();
        tw();
        if (this.rb == null) {
            return;
        }
        WebView webView = this.gff;
        if (webView != null) {
            this.dx = webView.getUrl();
        }
        this.rb.setVisibility(0);
        this.rb.fxn(this.fxn);
        this.rb.fxn();
        this.rb.setAlpha(this.tw);
        this.rb.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.common.hm.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        hm();
        gff();
    }

    private int sg() {
        try {
            return this.gff.copyBackForwardList().getCurrentIndex() + 1;
        } catch (Throwable unused) {
            return 0;
        }
    }

    private void tw() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loading_show_interval", SystemClock.elapsedRealtime() - this.je);
            jSONObject.put("loading_show_timestamp", this.ckl);
            WebView webView = this.gff;
            jSONObject.put("arbi_current_url", webView != null ? webView.getUrl() : "");
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(this.fxn, this.bh, jSONObject);
    }

    public void gff(WebView webView, String str, boolean z) {
        this.rmu.clear();
        this.xdg = z;
        if (z) {
            this.zu = true;
        }
        this.ud = sg();
    }

    public void fxn(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.bh = str;
    }

    public void fxn(WebView webView, String str, boolean z) {
        if (z && bh()) {
            fxn();
        }
    }

    private void gff() {
        Handler handler = this.f20070sg;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(1, this.jq);
        }
    }

    public void fxn(WebView webView, String str) {
        jz jzVar = this.fxn;
        if (jzVar == null || !com.bytedance.sdk.component.jq.kg.fxn(jzVar.ums().gff(), str)) {
            return;
        }
        this.rlu++;
        com.bytedance.sdk.component.utils.jq.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.hm.1
            @Override // java.lang.Runnable
            public void run() {
                if (hm.this.bh()) {
                    hm.this.fxn();
                }
            }
        });
    }

    public void kg(WebView webView, String str, boolean z) {
        if (!z || this.rb == null) {
            return;
        }
        fxn(1);
    }

    public void fxn(WebView webView, int i) {
        gff gffVar = this.rb;
        if (gffVar != null) {
            gffVar.fxn(i);
        }
        if (this.xdg) {
            if (fxn(i, 30)) {
                fxn(30, webView);
            }
            if (fxn(i, 50)) {
                fxn(50, webView);
            }
            if (fxn(i, 70)) {
                fxn(70, webView);
            }
        }
        if (this.rb == null || i != 100) {
            return;
        }
        fxn(1);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void fxn() {
        if (yws.bh()) {
            rb();
        } else {
            com.bytedance.sdk.component.utils.jq.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.hm.2
                @Override // java.lang.Runnable
                public void run() {
                    hm.this.rb();
                }
            });
        }
    }

    private void fxn(final int i) {
        WebView webView = this.gff;
        if (webView != null && i == 1) {
            String url = webView.getUrl();
            if (TextUtils.isEmpty(url) || url.equals(this.dx)) {
                return;
            }
        }
        com.bytedance.sdk.component.utils.jq.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.hm.4
            @Override // java.lang.Runnable
            public void run() {
                if (hm.this.rb != null) {
                    hm.this.dgx.set(false);
                    hm.this.rb.fxn(hm.this.fxn, hm.this.bh, i, hm.this.dx, hm.this.hie, hm.this.zu, hm.this.rlu, hm.this.ckl);
                    hm.this.rlu = 0;
                }
            }
        });
        hm();
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
        if (message.what == 1) {
            fxn(0);
        }
    }

    public void fxn(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.je = SystemClock.elapsedRealtime();
        }
    }

    private boolean fxn(int i, int i2) {
        if (i < i2 || this.rmu.contains(Integer.valueOf(i2)) || this.ud < 2) {
            return false;
        }
        this.rmu.add(Integer.valueOf(i2));
        return true;
    }

    private void fxn(int i, WebView webView) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_progress", i);
            jSONObject.put("progress_timestamp", System.currentTimeMillis());
            jSONObject.put("arbi_current_url", webView.getUrl());
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.fxn, this.bh, jSONObject);
    }
}
