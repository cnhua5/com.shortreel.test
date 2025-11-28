package com.bytedance.sdk.component.adexpress.rb;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.adexpress.kg.dgx;
import com.bytedance.sdk.component.adexpress.kg.rlu;
import com.bytedance.sdk.component.adexpress.kg.sg;
import com.bytedance.sdk.component.adexpress.kg.tw;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.jq.bh;
import com.bytedance.sdk.component.utils.zu;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class fxn implements com.bytedance.sdk.component.adexpress.fxn, dgx, com.bytedance.sdk.component.adexpress.kg.hm<bh>, com.bytedance.sdk.component.adexpress.theme.fxn {
    private tw dgx;
    protected JSONObject fxn;
    protected boolean gff;
    private volatile sg hie;
    protected bh hm;
    private String jq;
    protected boolean kg;
    private rlu mvp;
    private boolean rlu;

    /* renamed from: sg, reason: collision with root package name */
    private Context f19985sg;
    private String tw;
    private int zu;
    protected int rb = 8;
    protected AtomicBoolean bh = new AtomicBoolean(false);

    public fxn(Context context, rlu rluVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.kg = false;
        this.f19985sg = context;
        this.mvp = rluVar;
        this.tw = rluVar.hm();
        themeStatusBroadcastReceiver.fxn(this);
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            mvp();
            return;
        }
        bh bhVarRlu = rlu();
        this.hm = bhVarRlu;
        if (bhVarRlu != null) {
            this.kg = true;
            Log.d("WebViewRender", "initWebView: reuse WebView");
        } else {
            Log.d("WebViewRender", "initWebView: create WebView");
            if (com.bytedance.sdk.component.adexpress.hm.fxn() != null) {
                this.hm = new bh(com.bytedance.sdk.component.adexpress.hm.fxn());
            }
        }
    }

    private void mvp() {
        if (this.f19985sg == null && com.bytedance.sdk.component.adexpress.hm.fxn() != null) {
            this.f19985sg = com.bytedance.sdk.component.adexpress.hm.fxn();
        }
        if (this.f19985sg != null) {
            bh bhVarRlu = rlu();
            this.hm = bhVarRlu;
            if (bhVarRlu == null) {
                Log.d("WebViewRender", "initWebView: create WebView by act");
                this.hm = new bh(new MutableContextWrapper(this.f19985sg.getApplicationContext()));
            } else {
                this.kg = true;
                Log.d("WebViewRender", "initWebView: reuse WebView");
            }
        }
    }

    private bh rlu() {
        return this.mvp.jz() ? rb.fxn().fxn(this.f19985sg, this.tw) : rb.fxn().kg(this.f19985sg, this.tw);
    }

    private void zu() {
        if (this.mvp.jz()) {
            rb.fxn().kg(this.hm);
        } else {
            rb.fxn().gff(this.hm);
        }
    }

    public void bh() {
        if (fxn() == null) {
            return;
        }
        try {
            fxn().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    public rlu dgx() {
        return this.mvp;
    }

    public abstract void fxn(int i);

    @Override // com.bytedance.sdk.component.adexpress.kg.hm
    public int gff() {
        return 0;
    }

    public void hie() {
    }

    public void hm() {
        if (this.bh.get()) {
            return;
        }
        this.bh.set(true);
        sg();
        if (this.hm.getParent() != null) {
            ((ViewGroup) this.hm.getParent()).removeView(this.hm);
        }
        if (this.gff) {
            zu();
        } else {
            rb.fxn().rb(this.hm);
        }
    }

    public void jq() {
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hm
    /* renamed from: kg, reason: merged with bridge method [inline-methods] */
    public bh rb() {
        return fxn();
    }

    public abstract void sg();

    public void tw() {
        jq();
        Activity activityFxn = com.bytedance.sdk.component.utils.kg.fxn(this.hm);
        if (activityFxn != null) {
            this.zu = kg(activityFxn);
        }
    }

    private int kg(Activity activity) {
        return activity.hashCode();
    }

    public void fxn(String str) {
        this.jq = str;
    }

    public bh fxn() {
        return this.hm;
    }

    public void fxn(tw twVar) {
        this.dgx = twVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hm
    public void fxn(sg sgVar) {
        String str;
        this.hie = sgVar;
        if (fxn() != null && fxn().getWebView() != null) {
            if (TextUtils.isEmpty(this.jq)) {
                this.hie.fxn(102, "url is empty");
                return;
            }
            if (!this.mvp.jz()) {
                if (!com.bytedance.sdk.component.adexpress.fxn.kg.kg.fxn(this.fxn)) {
                    sg sgVar2 = this.hie;
                    StringBuilder sb = new StringBuilder("data null is ");
                    sb.append(this.fxn == null);
                    sgVar2.fxn(103, sb.toString());
                    return;
                }
            } else if (gff() == 9 && !com.bytedance.sdk.component.adexpress.fxn.kg.kg.kg(this.fxn)) {
                sg sgVar3 = this.hie;
                StringBuilder sb2 = new StringBuilder("data null is ");
                sb2.append(this.fxn == null);
                sgVar3.fxn(103, sb2.toString());
                return;
            }
            this.mvp.rb().fxn(this.kg);
            if (this.kg) {
                try {
                    int iUhw = this.mvp.uhw();
                    if (this.mvp.jz() && iUhw == 1) {
                        this.mvp.gff();
                        str = "javascript:window.SDK_RESET_RENDER();" + ("window.SDK_INJECT_DATA=" + this.mvp.gff() + ";") + "window.SDK_TRIGGER_RENDER();";
                    } else {
                        str = "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();";
                    }
                    this.hm.rmu();
                    this.mvp.rb();
                    zu.fxn(this.hm.getWebView(), str);
                    return;
                } catch (Exception e) {
                    rb.fxn().rb(this.hm);
                    this.hie.fxn(102, "load exception is " + e.getMessage());
                    return;
                }
            }
            bh bhVarFxn = fxn();
            bhVarFxn.rmu();
            this.mvp.rb();
            bhVarFxn.a_(this.jq);
            return;
        }
        sg sgVar4 = this.hie;
        StringBuilder sb3 = new StringBuilder("SSWebview null is ");
        sb3.append(fxn() == null);
        sb3.append(" or Webview is null");
        sgVar4.fxn(102, sb3.toString());
    }

    public void fxn(boolean z) {
        this.rlu = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.dgx
    public void fxn(final com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
        if (zuVar == null) {
            if (this.hie != null) {
                this.hie.fxn(105, "renderResult is null");
                return;
            }
            return;
        }
        boolean zKg = zuVar.kg();
        final float fGff = (float) zuVar.gff();
        final float fHm = (float) zuVar.hm();
        if (gff() == 0 && (fGff <= 0.0f || fHm <= 0.0f)) {
            if (this.hie != null) {
                this.hie.fxn(105, "width is " + fGff + "height is " + fHm);
                return;
            }
            return;
        }
        this.gff = zKg;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            fxn(zuVar, fGff, fHm);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.rb.fxn.1
                @Override // java.lang.Runnable
                public void run() {
                    fxn.this.fxn(zuVar, fGff, fHm);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(com.bytedance.sdk.component.adexpress.kg.zu zuVar, float f, float f2) {
        zuVar.hie();
        boolean z = this.gff;
        if (z && !this.rlu) {
            fxn(f, f2);
            fxn(this.rb);
            if (this.hie != null) {
                this.hie.fxn(fxn(), zuVar);
                return;
            }
            return;
        }
        if (!z) {
            rb.fxn().rb(this.hm);
        }
        fxn(zuVar.hie(), zuVar.jq());
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.dgx
    public void fxn(View view, int i, com.bytedance.sdk.component.adexpress.gff gffVar) {
        tw twVar = this.dgx;
        if (twVar != null) {
            twVar.fxn(view, i, gffVar);
        }
    }

    @UiThread
    private void fxn(float f, float f2) {
        this.mvp.rb().rb();
        if (gff() == 9) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fxn().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            fxn().setLayoutParams(layoutParams);
            return;
        }
        int iFxn = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.f19985sg, f);
        int iFxn2 = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.f19985sg, f2);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fxn().getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iFxn, iFxn2);
        }
        layoutParams2.width = iFxn;
        layoutParams2.height = iFxn2;
        fxn().setLayoutParams(layoutParams2);
    }

    private void fxn(int i, String str) {
        if (this.hie != null) {
            this.hie.fxn(i, str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.fxn
    public void fxn(Activity activity) {
        if (this.zu == 0 || activity == null || activity.hashCode() != this.zu) {
            return;
        }
        hm();
        hie();
    }

    public void fxn(JSONObject jSONObject) {
        this.fxn = jSONObject;
    }
}
