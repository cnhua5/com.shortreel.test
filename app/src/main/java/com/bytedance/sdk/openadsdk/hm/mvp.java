package com.bytedance.sdk.openadsdk.hm;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.applog.util.WebViewJsUtil;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.ud;
import com.bytedance.sdk.openadsdk.core.widget.fxn.bh;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.thinkup.expressad.foundation.o0.on;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class mvp {
    private static final int[] gff = {10, 30, 50, 75, 100};
    private long ax;
    private int bh;
    private int bx;
    private long ci;
    private final Context ckl;
    private final AtomicBoolean deg;
    private int dgx;
    private boolean dx;
    private volatile long ei;
    private String fe;
    private final AtomicBoolean fqt;
    private volatile long fsb;
    public bh.fxn fxn;
    private long ggo;
    private String hb;
    private final AtomicBoolean hie;
    private int hm;
    private final AtomicInteger ij;
    private final boolean ils;
    private long iwp;
    private com.bytedance.sdk.openadsdk.dx.tw je;
    private final AtomicBoolean jq;
    private long jz;
    private String ke;
    private final AtomicInteger kee;
    AtomicBoolean kg;
    private volatile long kwc;
    private final AtomicBoolean kwn;
    private long ln;
    private long mve;
    private boolean mvp;
    private volatile int np;
    private int pjf;
    private final AtomicInteger ps;
    private com.bytedance.sdk.openadsdk.hm.hm.rb qhf;
    private long rb;
    private String rlu;
    private boolean rmu;
    private boolean rz;

    /* renamed from: sg */
    private final AtomicBoolean f20203sg;
    private boolean swx;
    private final AtomicBoolean tw;
    private jq ud;
    private final jz uhw;
    private int ums;
    private boolean wc;
    private com.bytedance.sdk.openadsdk.core.widget.fxn.bh xdg;
    private volatile long xtn;
    private WeakReference<WebView> yws;
    private dgx zk;
    private long zn;
    private String zu;

    /* renamed from: com.bytedance.sdk.openadsdk.hm.mvp$1 */
    public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ int hm;
        final /* synthetic */ JSONObject kg;

        public AnonymousClass1(long j, JSONObject jSONObject, String str, int i) {
            j = j;
            jSONObject = jSONObject;
            str = str;
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            if (!com.bytedance.sdk.openadsdk.rlu.fxn.gff(mvp.this.uhw)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_lp_pre_render", mvp.this.ums);
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            if (jSONObject != null) {
                try {
                    boolean zKg = ggo.kg(mvp.this.uhw);
                    jSONObject.put("is_playable", zKg ? 1 : 0);
                    jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(mvp.this.uhw) ? 1 : 0);
                    if (zKg && ("load_finish".equals(str) || "load_fail".equals(str))) {
                        jSONObject.put("playable_has_show", i);
                    }
                    if ("stay_page".equals(str)) {
                        jSONObject.put("first_page", mvp.this.bx > 1 ? 0 : 1);
                    }
                } catch (JSONException unused) {
                }
            }
            String unused2 = mvp.this.ke;
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                long j = j;
                if (j > 0) {
                    jSONObject.put("duration", j);
                }
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.mvp$2 */
    public class AnonymousClass2 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ String fxn;
        final /* synthetic */ int kg;

        /* renamed from: com.bytedance.sdk.openadsdk.hm.mvp$2$1 */
        public class AnonymousClass1 extends com.bytedance.sdk.component.sg.fxn.fxn {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                try {
                    com.bytedance.sdk.openadsdk.core.settings.sg.kg = kgVar.hm();
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    mvp.this.fxn(i, str);
                } catch (Exception e) {
                    dx.fxn("LandingPageLog", "TTWebViewClient : onPageFinished", e);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, int i) {
            super(str);
            str = str2;
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.bytedance.sdk.openadsdk.core.settings.sg sgVarIwp = com.bytedance.sdk.openadsdk.core.rmu.hm().iwp();
                boolean zFxn = mvp.this.fxn(sgVarIwp, str);
                if (zFxn) {
                    if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.sg.kg)) {
                        mvp.this.fxn(i, str);
                        return;
                    }
                    if (TextUtils.isEmpty(sgVarIwp.gff) || !zFxn) {
                        return;
                    }
                    String str = sgVarIwp.gff;
                    com.bytedance.sdk.component.sg.kg.kg kgVarGff = com.bytedance.sdk.openadsdk.je.kg.kg().gff().gff();
                    kgVarGff.kg(str);
                    HashMap map = new HashMap();
                    map.put("content-type", "application/json; charset=utf-8");
                    kgVarGff.hm(map);
                    kgVarGff.fxn(9);
                    kgVarGff.fxn("sendPrefLog");
                    kgVarGff.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.mvp.2.1
                        public AnonymousClass1() {
                        }

                        @Override // com.bytedance.sdk.component.sg.fxn.fxn
                        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                        }

                        @Override // com.bytedance.sdk.component.sg.fxn.fxn
                        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                            try {
                                com.bytedance.sdk.openadsdk.core.settings.sg.kg = kgVar.hm();
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                mvp.this.fxn(i, str);
                            } catch (Exception e) {
                                dx.fxn("LandingPageLog", "TTWebViewClient : onPageFinished", e);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                dx.gff(th.getMessage(), new Object[0]);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.mvp$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ WebView fxn;
        final /* synthetic */ String kg;

        public AnonymousClass3(WebView webView, String str) {
            webView = webView;
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.utils.zu.fxn(webView, str);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.mvp$4 */
    public static class AnonymousClass4 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ jz gff;
        final /* synthetic */ String hm;
        final /* synthetic */ int kg;

        public AnonymousClass4(long j, int i, jz jzVar, String str) {
            j = j;
            i = i;
            jzVar = jzVar;
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("is_lp_pre_render", i);
                jSONObject.put("meta_pre_render", jzVar.lte() ? 1 : 0);
                ud udVarIwp = jzVar.iwp();
                if (udVarIwp == null) {
                    udVarIwp = new ud();
                }
                jSONObject.put("pre_render_status", udVarIwp.gff());
                jSONObject.put("pre_render_use_gecko", udVarIwp.kg());
                jSONObject.put("pre_render_add_type", udVarIwp.fxn());
            } catch (Throwable unused) {
            }
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public class fxn {
        private fxn() {
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int i = 0;
            try {
                int iIntValue = Float.valueOf(str).intValue();
                if (iIntValue > 100) {
                    i = 100;
                } else if (iIntValue >= 0) {
                    i = iIntValue;
                }
            } catch (Throwable unused) {
            }
            mvp.this.ij.set(i);
        }

        public /* synthetic */ fxn(mvp mvpVar, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public mvp(jz jzVar, WebView webView, dgx dgxVar, int i) {
        this(jzVar, webView);
        this.zk = dgxVar;
        this.pjf = i;
    }

    private int hie() {
        WeakReference<WebView> weakReference = this.yws;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null) {
                    if (webBackForwardListCopyBackForwardList.getCurrentIndex() == 0) {
                        return 1;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    private boolean jq() {
        jz jzVar;
        return this.wc && (jzVar = this.uhw) != null && jzVar.zn();
    }

    public void bh() {
        if (jq() && this.fsb > 0 && this.kwc > 0 && !this.fqt.getAndSet(true)) {
            gff.kg(this.kwc - this.fsb, this.uhw, this.fe, (String) null);
        }
    }

    public void sg() {
        if (this.ci == 0) {
            this.ci = System.currentTimeMillis();
        }
        this.mve = System.currentTimeMillis();
        if ("landingpage".equals(this.ke) || "landingpage_endcard".equals(this.ke) || "landingpage_split_screen".equals(this.ke) || "landingpage_direct".equals(this.ke) || "aggregate_page".equals(this.ke)) {
            if (this.kwn.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn("landingStart", this.uhw, this.hb);
            } else {
                com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn("landingContinue", this.uhw, this.hb);
            }
        }
        if (com.bytedance.sdk.openadsdk.core.model.dx.tw(this.uhw) || com.bytedance.sdk.openadsdk.core.model.dx.kg(this.uhw)) {
            fxn(true, SystemClock.elapsedRealtime());
        }
    }

    public void tw() {
        if (("landingpage".equals(this.ke) || "landingpage_endcard".equals(this.ke) || "landingpage_split_screen".equals(this.ke) || "landingpage_direct".equals(this.ke) || "aggregate_page".equals(this.ke) || "landingpage_split_ceiling".equals(this.ke)) && this.bh == 2) {
            if (this.zn > 0 || !gff()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - Math.max(this.mve, this.zn);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("load_status", this.bh);
                    jSONObject.put("max_scroll_percent", this.ij.get());
                    jSONObject.put("jump_times", this.kee.getAndSet(0));
                    jSONObject.put("click_times", this.ps.getAndSet(0));
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                } catch (JSONException unused) {
                }
                this.hie.set(true);
                fxn("stay_page", jSONObject, Math.min(jCurrentTimeMillis, TTAdConstant.AD_MAX_EVENT_TIME));
                com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn("landingPause", this.uhw, this.hb);
            }
        }
    }

    public boolean gff() {
        return this.wc;
    }

    public void hm() {
        if (jq()) {
            this.xtn = SystemClock.elapsedRealtime();
            gff.fxn(this.uhw, this.fe);
        }
    }

    public com.bytedance.sdk.openadsdk.hm.hm.rb kg() {
        return this.qhf;
    }

    public void rb() {
        if (jq()) {
            this.fsb = SystemClock.elapsedRealtime();
            bh();
        }
    }

    public void gff(boolean z) {
        this.wc = z;
    }

    public mvp kg(boolean z) {
        this.swx = z;
        return this;
    }

    public mvp(jz jzVar, WebView webView) {
        this(jzVar, webView, false);
    }

    private String gff(String str) {
        return WebViewJsUtil.JS_URL_PREFIX.concat(String.valueOf(str));
    }

    public jz fxn() {
        return this.uhw;
    }

    public void kg(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.fe = str;
    }

    public mvp(jz jzVar, WebView webView, boolean z) {
        this.hm = 0;
        this.rb = -1L;
        this.bh = 1;
        this.f20203sg = new AtomicBoolean(false);
        this.tw = new AtomicBoolean(false);
        this.jq = new AtomicBoolean(false);
        this.hie = new AtomicBoolean(false);
        this.dgx = -1;
        this.dx = false;
        this.ums = 0;
        this.kg = new AtomicBoolean(false);
        this.ke = "landingpage";
        this.mve = 0L;
        this.zn = 0L;
        this.ggo = 0L;
        this.ax = 0L;
        this.ci = 0L;
        this.rz = false;
        this.ils = false;
        this.ij = new AtomicInteger(0);
        this.swx = false;
        this.wc = false;
        this.ei = 0L;
        this.kee = new AtomicInteger(0);
        this.ps = new AtomicInteger(0);
        this.deg = new AtomicBoolean(false);
        this.np = 0;
        this.pjf = -1;
        this.fqt = new AtomicBoolean(false);
        this.kwn = new AtomicBoolean(false);
        Context contextFxn = com.bytedance.sdk.openadsdk.core.rmu.fxn();
        this.ckl = contextFxn;
        this.uhw = jzVar;
        if (webView == null) {
            return;
        }
        this.dx = z;
        WeakReference<WebView> weakReference = new WeakReference<>(webView);
        this.yws = weakReference;
        WebView webView2 = weakReference.get();
        if (webView2 == null) {
            return;
        }
        if (jzVar != null && jzVar.opx()) {
            com.bytedance.sdk.openadsdk.core.widget.fxn.bh bhVar = new com.bytedance.sdk.openadsdk.core.widget.fxn.bh(webView2, jzVar, contextFxn, this.dx);
            this.xdg = bhVar;
            this.fxn = bhVar.gff();
        }
        if (jzVar != null && jzVar.on() && com.bytedance.sdk.openadsdk.core.settings.rlu.jt().fa()) {
            this.ud = new jq(jzVar, webView, this.dx);
        }
        if (webView instanceof com.bytedance.sdk.component.jq.rb) {
            this.ln = ((com.bytedance.sdk.component.jq.rb) webView2).fxn;
        } else {
            this.ln = System.currentTimeMillis();
        }
        try {
            webView2.addJavascriptInterface(new fxn(), "JS_LANDING_PAGE_LOG_OBJ");
        } catch (Exception e) {
            dx.fxn("LandingPageLog", "addJavascriptInterface exception", e);
        }
        if (jzVar != null && jzVar.wj() != null) {
            this.rb = jzVar.wj().optLong("page_id", -1L);
        }
        this.hb = String.valueOf(SystemClock.elapsedRealtime());
    }

    public void fxn(boolean z) {
        if (z) {
            this.ums = 1;
        }
    }

    public void hm(boolean z) {
        WeakReference<WebView> weakReference = this.yws;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            } catch (Exception e) {
                dx.fxn("LandingPageLog", "removeJavascriptInterface exception", e);
            }
        }
        if (this.tw.compareAndSet(false, true)) {
            fxn(z, "1");
            if (this.swx) {
                gff.fxn(this.uhw, this.ke, System.currentTimeMillis() - this.ci, this.pjf, hie());
            }
        } else if (this.bh == 2 && !this.hie.get()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.bh);
                jSONObject.put("max_scroll_percent", this.ij.get());
                jSONObject.put("jump_times", this.kee.getAndSet(0));
                jSONObject.put("click_times", this.ps.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException unused) {
            }
            fxn("stay_page", jSONObject, 0L);
        }
        if ("landingpage".equals(this.ke) || "landingpage_endcard".equals(this.ke) || "landingpage_split_screen".equals(this.ke) || "landingpage_direct".equals(this.ke) || "aggregate_page".equals(this.ke) || "landingpage_split_ceiling".equals(this.ke)) {
            com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn("landingFinish", this.uhw, this.hb);
        }
    }

    public void fxn(dgx dgxVar) {
        this.zk = dgxVar;
    }

    public void kg(WebView webView, String str, boolean z) {
        jq jqVar = this.ud;
        if (jqVar == null || !z) {
            return;
        }
        jqVar.fxn(webView, str);
    }

    public void fxn(long j) {
        this.zn = j;
    }

    public void fxn(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.fxn.bh bhVar = this.xdg;
        if (bhVar != null) {
            bhVar.fxn(str);
        }
        jq jqVar = this.ud;
        if (jqVar != null) {
            jqVar.gff(str);
        }
        this.ke = str;
    }

    public void kg(int i) {
        com.bytedance.sdk.openadsdk.core.widget.fxn.bh bhVar = this.xdg;
        if (bhVar == null || !this.rmu) {
            return;
        }
        bhVar.fxn(i);
    }

    public void fxn(int i) {
        this.pjf = i;
    }

    public void fxn(com.bytedance.sdk.openadsdk.hm.hm.rb rbVar) {
        this.qhf = rbVar;
    }

    public void fxn(com.bytedance.sdk.openadsdk.dx.tw twVar) {
        this.je = twVar;
    }

    public void fxn(WebView webView, int i) throws JSONException {
        if (webView == null) {
            return;
        }
        if (this.ei == 0) {
            this.ei = SystemClock.elapsedRealtime();
        }
        if (this.ggo == 0 && i > 0) {
            this.ggo = System.currentTimeMillis();
        } else if (this.ax == 0 && i == 100) {
            this.ax = System.currentTimeMillis();
        }
        if (this.hm != gff.length && ("landingpage".equals(this.ke) || "landingpage_endcard".equals(this.ke) || "landingpage_split_screen".equals(this.ke) || "landingpage_direct".equals(this.ke) || "aggregate_page".equals(this.ke))) {
            int i2 = this.hm;
            while (true) {
                int[] iArr = gff;
                if (i2 >= iArr.length || i < iArr[this.hm]) {
                    break;
                }
                int i3 = i2 + 1;
                this.hm = i3;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", webView.getUrl());
                    long j = this.rb;
                    if (j != -1) {
                        jSONObject.put("page_id", j);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("pct", iArr[i2]);
                } catch (Exception unused) {
                }
                fxn("progress_load_finish", jSONObject);
                i2 = i3;
            }
        }
        if (i == 100) {
            fxn(false, SystemClock.elapsedRealtime());
            fxn(webView.getUrl(), "progress", Math.min(this.ax - this.ggo, TTAdConstant.AD_MAX_EVENT_TIME));
        }
    }

    private void fxn(String str, String str2, long j) {
        if (this.jq.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (str.length() > 200) {
                    int iIndexOf = str.indexOf(38, 200);
                    int i = 300;
                    if (iIndexOf == -1 || iIndexOf > 300) {
                        iIndexOf = str.indexOf(63);
                    }
                    if (iIndexOf != -1 && iIndexOf <= 300) {
                        i = iIndexOf;
                    }
                    str = str.substring(0, i);
                }
                jSONObject.put("url", str);
                jSONObject.put("type", str2);
            } catch (Throwable unused) {
            }
            fxn("load_finish_progress", jSONObject, j);
        }
    }

    public void fxn(WebView webView, String str, Bitmap bitmap, boolean z, int i) throws JSONException {
        this.rmu = z;
        this.bx++;
        com.bytedance.sdk.openadsdk.core.widget.fxn.bh bhVar = this.xdg;
        if (bhVar != null && z) {
            bhVar.kg(str);
            this.xdg.kg();
        }
        jq jqVar = this.ud;
        if (jqVar != null && z) {
            jqVar.fxn(str, i);
        }
        WeakReference<WebView> weakReference = this.yws;
        WebView webView2 = weakReference != null ? weakReference.get() : null;
        if (webView2 != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView2.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getCurrentIndex() > this.np) {
                    this.kee.incrementAndGet();
                }
                this.np = webBackForwardListCopyBackForwardList.getCurrentIndex();
            } catch (Exception e) {
                dx.fxn("LandingPageLog", "copyBackForwardList exception", e);
            }
        }
        if (this.ei == 0) {
            this.ei = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.qhf;
        if (rbVar != null) {
            rbVar.rb();
        }
        if (this.f20203sg.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                int i2 = this.pjf;
                if (i2 >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i2));
                }
            } catch (Exception unused) {
            }
            fxn("load_start", jSONObject);
        }
    }

    public void fxn(WebView webView, String str, boolean z) throws JSONException {
        fxn(false, SystemClock.elapsedRealtime());
        com.bytedance.sdk.openadsdk.core.widget.fxn.bh bhVar = this.xdg;
        if (bhVar != null && z) {
            bhVar.fxn();
        }
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.qhf;
        if (rbVar != null) {
            rbVar.bh();
        }
        jq jqVar = this.ud;
        if (jqVar != null && z) {
            jqVar.fxn(str);
        }
        if (webView != null && !this.rz && this.swx) {
            this.rz = true;
            com.bytedance.sdk.component.utils.zu.fxn(webView, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
        }
        if (this.tw.compareAndSet(false, true)) {
            if (this.bh != 3) {
                this.bh = 2;
            }
            this.mve = System.currentTimeMillis();
            boolean z2 = this.bh == 2;
            int iHie = hie();
            if (z2) {
                long j = this.ax - this.ggo;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, this.dgx);
                    jSONObject.put("error_msg", this.rlu);
                    jSONObject.put("error_url", this.zu);
                    int i = this.pjf;
                    if (i >= 0) {
                        jSONObject.put("preload_status", i);
                    }
                    jSONObject.put("first_page", iHie);
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("url", this.uhw.rhk());
                    jSONObject.put("preload_h5_type", this.uhw.ci());
                } catch (Exception unused) {
                }
                fxn(z, "0");
                long jMin = Math.min(j, TTAdConstant.AD_MAX_EVENT_TIME);
                fxn("load_finish", jSONObject, jMin);
                if (jq()) {
                    this.kwc = SystemClock.elapsedRealtime();
                    bh();
                    gff.fxn(this.uhw, this.fe, this.kwc - this.xtn);
                }
                fxn(str, "load_finish", jMin);
                dgx dgxVar = this.zk;
                if (dgxVar != null) {
                    dgxVar.fxn(iHie);
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, this.dgx);
                jSONObject2.put("error_msg", this.rlu);
                jSONObject2.put("error_url", this.zu);
                jSONObject2.put("first_page", iHie);
                int i2 = this.pjf;
                if (i2 >= 0) {
                    jSONObject2.put("preload_status", i2);
                }
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                jSONObject2.put("url", this.uhw.rhk());
                jSONObject2.put("preload_h5_type", this.uhw.ci());
            } catch (Exception unused2) {
            }
            fxn(z, "2");
            fxn("load_fail", jSONObject2);
            if (jq()) {
                gff.fxn(this.uhw, this.fe, SystemClock.elapsedRealtime() - this.xtn, this.dgx, this.rlu, this.zu);
            }
            if (this.mvp) {
                jSONObject2.remove("render_type");
                jSONObject2.remove("render_type_2");
                fxn("load_fail_main", jSONObject2);
            }
        }
    }

    public void fxn(WebView webView, int i, String str, String str2, String str3, boolean z) {
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.qhf;
        if (rbVar != null) {
            rbVar.fxn((JSONObject) null);
        }
        if ((str3 == null || !str3.startsWith("image")) && this.bh != 2) {
            this.bh = 3;
        }
        this.dgx = i;
        this.rlu = str;
        this.zu = str2;
        this.mvp = z;
    }

    public void fxn(com.bytedance.sdk.component.jq.bh bhVar) {
        int iKwc;
        Bitmap bitmapFxn;
        jz jzVar;
        if ((!"landingpage".equals(this.ke) && !"landingpage_endcard".equals(this.ke) && !"landingpage_split_screen".equals(this.ke) && !"landingpage_direct".equals(this.ke) && !"aggregate_page".equals(this.ke)) || (iKwc = com.bytedance.sdk.openadsdk.core.rmu.hm().kwc()) == 0 || new Random().nextInt(100) + 1 > iKwc || bhVar == null || bhVar.getWebView() == null || bhVar.getVisibility() != 0 || (bitmapFxn = wc.fxn(bhVar)) == null || (jzVar = this.uhw) == null) {
            return;
        }
        wc.fxn(jzVar, this.ke, "landing_page_blank", bitmapFxn, bhVar.getUrl(), this.rb);
    }

    private void fxn(String str, JSONObject jSONObject) {
        fxn(str, jSONObject, -1L);
    }

    private void fxn(String str, JSONObject jSONObject, long j) {
        if (!this.swx || this.uhw == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.dx.tw twVar = this.je;
        gff.fxn(System.currentTimeMillis(), this.uhw, this.ke, str, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.mvp.1
            final /* synthetic */ long fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ int hm;
            final /* synthetic */ JSONObject kg;

            public AnonymousClass1(long j2, JSONObject jSONObject2, String str2, int i) {
                j = j2;
                jSONObject = jSONObject2;
                str = str2;
                i = i;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                if (!com.bytedance.sdk.openadsdk.rlu.fxn.gff(mvp.this.uhw)) {
                    return null;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("is_lp_pre_render", mvp.this.ums);
                    return jSONObject2;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                if (jSONObject != null) {
                    try {
                        boolean zKg = ggo.kg(mvp.this.uhw);
                        jSONObject.put("is_playable", zKg ? 1 : 0);
                        jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().fxn(mvp.this.uhw) ? 1 : 0);
                        if (zKg && ("load_finish".equals(str) || "load_fail".equals(str))) {
                            jSONObject.put("playable_has_show", i);
                        }
                        if ("stay_page".equals(str)) {
                            jSONObject.put("first_page", mvp.this.bx > 1 ? 0 : 1);
                        }
                    } catch (JSONException unused) {
                    }
                }
                String unused2 = mvp.this.ke;
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    long j2 = j;
                    if (j2 > 0) {
                        jSONObject2.put("duration", j2);
                    }
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public void fxn(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.widget.fxn.bh bhVar = this.xdg;
        if (bhVar != null && this.rmu) {
            bhVar.fxn(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.ei != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.ps.incrementAndGet();
                if (this.deg.getAndSet(true)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", this.uhw.rhk());
                } catch (JSONException unused) {
                }
                fxn(on.o0n, jSONObject, Math.max(SystemClock.elapsedRealtime() - this.ei, 0L));
            }
        }
    }

    public void fxn(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.widget.fxn.bh bhVar = this.xdg;
        if (bhVar != null && z) {
            bhVar.gff(str);
        }
        jq jqVar = this.ud;
        if (jqVar == null || !z) {
            return;
        }
        jqVar.kg(str);
    }

    private void fxn(boolean z, String str) {
        if (z) {
            gff.fxn(new com.bytedance.sdk.component.tw.tw("sendPrefLog") { // from class: com.bytedance.sdk.openadsdk.hm.mvp.2
                final /* synthetic */ String fxn;
                final /* synthetic */ int kg;

                /* renamed from: com.bytedance.sdk.openadsdk.hm.mvp$2$1 */
                public class AnonymousClass1 extends com.bytedance.sdk.component.sg.fxn.fxn {
                    public AnonymousClass1() {
                    }

                    @Override // com.bytedance.sdk.component.sg.fxn.fxn
                    public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                    }

                    @Override // com.bytedance.sdk.component.sg.fxn.fxn
                    public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                        try {
                            com.bytedance.sdk.openadsdk.core.settings.sg.kg = kgVar.hm();
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            mvp.this.fxn(i, str);
                        } catch (Exception e) {
                            dx.fxn("LandingPageLog", "TTWebViewClient : onPageFinished", e);
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(String str2, String str3, int i) {
                    super(str2);
                    str = str3;
                    i = i;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.bytedance.sdk.openadsdk.core.settings.sg sgVarIwp = com.bytedance.sdk.openadsdk.core.rmu.hm().iwp();
                        boolean zFxn = mvp.this.fxn(sgVarIwp, str);
                        if (zFxn) {
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.sg.kg)) {
                                mvp.this.fxn(i, str);
                                return;
                            }
                            if (TextUtils.isEmpty(sgVarIwp.gff) || !zFxn) {
                                return;
                            }
                            String str2 = sgVarIwp.gff;
                            com.bytedance.sdk.component.sg.kg.kg kgVarGff = com.bytedance.sdk.openadsdk.je.kg.kg().gff().gff();
                            kgVarGff.kg(str2);
                            HashMap map = new HashMap();
                            map.put("content-type", "application/json; charset=utf-8");
                            kgVarGff.hm(map);
                            kgVarGff.fxn(9);
                            kgVarGff.fxn("sendPrefLog");
                            kgVarGff.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.mvp.2.1
                                public AnonymousClass1() {
                                }

                                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                                }

                                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                                    try {
                                        com.bytedance.sdk.openadsdk.core.settings.sg.kg = kgVar.hm();
                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                        mvp.this.fxn(i, str);
                                    } catch (Exception e) {
                                        dx.fxn("LandingPageLog", "TTWebViewClient : onPageFinished", e);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        dx.gff(th.getMessage(), new Object[0]);
                    }
                }
            });
        }
    }

    public void fxn(int i, String str) {
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.sg.kg)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder(com.bytedance.sdk.openadsdk.core.settings.sg.kg);
            jSONObject.putOpt("cid", fxn().gq());
            jSONObject.putOpt("ad_id", fxn().gq());
            jSONObject.put("log_extra", fxn().yup());
            qhf.fxn(sb, "\"/** adInfo **/\"", jSONObject.toString());
            qhf.fxn(sb, "\"/** first_page **/\"", String.valueOf(i));
            qhf.fxn(sb, "\"/** ix_to_externalurl **/\"", this.rb != -1 ? "1" : "0");
            qhf.fxn(sb, "\"/** preload_status **/\"", this.pjf == 2 ? "2" : "0");
            qhf.fxn(sb, "\"/** scene_state **/\"", str);
            qhf.fxn(sb, "\"/** web_init_time **/\"", String.valueOf(this.ln));
            qhf.fxn(sb, "\"/** channel_name **/\"", "\"" + fxn().wh() + "\"");
            qhf.fxn(sb, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");
            qhf.fxn(sb, "\"/** web_url **/\"", "\"" + fxn().rhk() + "\"");
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String strGff = gff(string);
            WeakReference<WebView> weakReference = this.yws;
            WebView webView = weakReference != null ? weakReference.get() : null;
            if (TextUtils.isEmpty(strGff) || webView == null) {
                return;
            }
            yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.mvp.3
                final /* synthetic */ WebView fxn;
                final /* synthetic */ String kg;

                public AnonymousClass3(WebView webView2, String strGff2) {
                    webView = webView2;
                    str = strGff2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.utils.zu.fxn(webView, str);
                }
            });
        } catch (Throwable th) {
            dx.gff(th.getMessage(), new Object[0]);
        }
    }

    public boolean fxn(com.bytedance.sdk.openadsdk.core.settings.sg sgVar, String str) {
        str.getClass();
        switch (str) {
            case "0":
                return sgVar.hm;
            case "1":
                return sgVar.rb;
            case "2":
                return sgVar.bh;
            default:
                return false;
        }
    }

    public void fxn(boolean z, long j) {
        if (z) {
            this.iwp = j;
        } else {
            this.jz = j;
        }
        if (this.iwp <= 0 || this.jz <= 0 || !this.rmu || !this.kg.compareAndSet(false, true)) {
            return;
        }
        fxn(this.uhw, this.ke, this.jz - this.iwp, this.ums);
    }

    public static void fxn(jz jzVar, String str, long j, int i) {
        gff.fxn(System.currentTimeMillis(), jzVar, str, "lp_feeling_duration", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.mvp.4
            final /* synthetic */ long fxn;
            final /* synthetic */ jz gff;
            final /* synthetic */ String hm;
            final /* synthetic */ int kg;

            public AnonymousClass4(long j2, int i2, jz jzVar2, String str2) {
                j = j2;
                i = i2;
                jzVar = jzVar2;
                str = str2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_lp_pre_render", i);
                    jSONObject.put("meta_pre_render", jzVar.lte() ? 1 : 0);
                    ud udVarIwp = jzVar.iwp();
                    if (udVarIwp == null) {
                        udVarIwp = new ud();
                    }
                    jSONObject.put("pre_render_status", udVarIwp.gff());
                    jSONObject.put("pre_render_use_gecko", udVarIwp.kg());
                    jSONObject.put("pre_render_add_type", udVarIwp.fxn());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }
}
