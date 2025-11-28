package com.bytedance.sdk.component.fxn;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.ss.texturerender.TextureRenderKeys;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class jq {
    boolean bh;
    WebView fxn;
    sg hm;
    mvp jq;
    fxn kg;
    Context rb;
    boolean rlu;

    /* renamed from: sg */
    boolean f20003sg;
    dgx tw;
    String gff = "IESJSBridge";
    String hie = TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST;
    final Set<String> dgx = new LinkedHashSet();
    final Set<String> mvp = new LinkedHashSet();

    public jq(WebView webView) {
        this.fxn = webView;
    }

    public jq fxn(fxn fxnVar) {
        this.kg = fxnVar;
        return this;
    }

    public jq kg(boolean z) {
        this.f20003sg = z;
        return this;
    }

    private void kg() {
        if ((this.fxn == null && !this.rlu && this.kg == null) || ((TextUtils.isEmpty(this.gff) && this.fxn != null) || this.hm == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }

    public jq fxn(String str) {
        this.gff = str;
        return this;
    }

    public jq fxn(hie hieVar) {
        this.hm = sg.fxn(hieVar);
        return this;
    }

    public jq fxn(boolean z) {
        this.bh = z;
        return this;
    }

    public ckl fxn() {
        kg();
        return new ckl(this);
    }

    public jq() {
    }
}
