package com.bytedance.sdk.openadsdk.hm;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class jq {
    private int bh;
    private final jz fxn;
    private long hie;
    private final boolean rb;

    /* renamed from: sg, reason: collision with root package name */
    private int f20201sg;
    private final WebView tw;
    private String jq = "landingpage";
    private final Map<Integer, Long> kg = new HashMap();
    private final List<Integer> gff = new ArrayList();
    private final Map<Integer, String> hm = new HashMap();

    public jq(jz jzVar, WebView webView, boolean z) {
        this.fxn = jzVar;
        this.tw = webView;
        this.rb = z;
    }

    public void fxn(String str, int i) {
        if (this.rb) {
            i++;
        }
        if (fxn(true)) {
            gff.fxn(this.fxn, this.jq, this.bh, str, i);
            this.hm.put(Integer.valueOf(this.bh), str);
            this.hie = SystemClock.elapsedRealtime();
        }
    }

    public void gff(String str) {
        this.jq = str;
    }

    public void kg(String str) {
        String str2 = this.hm.get(Integer.valueOf(this.bh));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        String str3 = str2;
        int i = this.bh;
        if (i > 0) {
            gff.fxn(this.fxn, this.jq, i, str3, str, 1);
        }
    }

    private void kg(boolean z) {
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = this.tw.copyBackForwardList();
            if (webBackForwardListCopyBackForwardList != null) {
                if (z) {
                    int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
                    this.bh = currentIndex + 1;
                    if (this.rb) {
                        this.bh = currentIndex + 2;
                        return;
                    }
                    return;
                }
                int currentIndex2 = webBackForwardListCopyBackForwardList.getCurrentIndex();
                this.f20201sg = currentIndex2 + 1;
                if (this.rb) {
                    this.f20201sg = currentIndex2 + 2;
                }
            }
        } catch (Throwable th) {
            dx.gff("ArbitrageLandingLog", th.toString());
        }
    }

    public void fxn(String str) {
        if (fxn(false)) {
            gff.fxn(this.fxn, this.jq, this.bh, str, SystemClock.elapsedRealtime() - this.hie);
        }
    }

    public void fxn(WebView webView, String str) {
        jz jzVar = this.fxn;
        if (jzVar == null || !com.bytedance.sdk.component.jq.kg.fxn(jzVar.ums().gff(), str)) {
            return;
        }
        String str2 = this.hm.get(Integer.valueOf(this.bh));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        gff.fxn(this.fxn, this.jq, this.bh, str2, str, 2);
    }

    private boolean fxn(boolean z) {
        int i = z ? this.bh : this.f20201sg;
        kg(z);
        int i2 = z ? this.bh : this.f20201sg;
        return i2 > 0 && i2 != i;
    }
}
