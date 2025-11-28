package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.gff.kg;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.widget.fxn.bh;
import com.bytedance.sdk.openadsdk.hm.gff;
import com.bytedance.sdk.openadsdk.hm.je;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.ud;
import com.bytedance.sdk.openadsdk.utils.ums;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class xdg implements com.bytedance.sdk.openadsdk.mvp.tw {
    private boolean ax;
    private long bx;
    private final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn ci;
    private com.bytedance.sdk.component.jq.bh ckl;
    private int dgx;
    private View dx;
    private long ei;
    private bh.fxn fe;
    private boolean fqt;
    ils fxn;
    protected String gff;
    private com.bytedance.sdk.openadsdk.common.rlu ggo;
    private boolean hb;
    private final String hie;
    com.bytedance.sdk.openadsdk.hm.mvp hm;
    private com.bytedance.sdk.openadsdk.core.widget.fxn.rb ils;
    private float iwp;
    private boolean je;
    private float jz;
    private boolean kwn;
    private com.bytedance.sdk.openadsdk.common.hm ln;
    private final boolean mvp;
    private String np;
    private ILoader pjf;
    private int ps;
    private boolean qhf;
    private int rlu;

    /* renamed from: sg */
    protected com.bytedance.sdk.openadsdk.hm.hm.rb f20091sg;
    private boolean swx;
    private boolean ud;
    private View ums;
    private boolean wc;
    private boolean yws;
    private int zu;
    protected boolean kg = true;
    private boolean xdg = false;
    private final AtomicBoolean rmu = new AtomicBoolean(true);
    int rb = 0;
    String bh = "";
    boolean tw = false;
    private SparseArray<gff.fxn> uhw = new SparseArray<>();
    private boolean ke = true;
    private float mve = -1.0f;
    private float zn = -1.0f;
    private boolean rz = false;
    private long ij = 0;
    private long zk = -1;
    private volatile int kee = 0;
    private int deg = -1;
    private volatile int xtn = 0;
    private volatile int fsb = 0;
    private long kwc = 0;
    public boolean jq = false;
    private int zz = -1;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$1 */
    public class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        public AnonymousClass1() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() throws JSONException {
            if (xdg.this.ckl == null || xdg.this.ckl.getViewTreeObserver() == null) {
                return;
            }
            xdg.this.ckl.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            int measuredWidth = xdg.this.ckl.getMeasuredWidth();
            int measuredHeight = xdg.this.ckl.getMeasuredHeight();
            if (xdg.this.ckl.getVisibility() == 0) {
                xdg.this.fxn(measuredWidth, measuredHeight);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$10 */
    public class AnonymousClass10 implements Runnable {
        public AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xdg.this.ij();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$11 */
    public class AnonymousClass11 implements com.bytedance.sdk.openadsdk.hm.dgx {
        final /* synthetic */ jz fxn;

        public AnonymousClass11(jz jzVar) {
            jzVar = jzVar;
        }

        @Override // com.bytedance.sdk.openadsdk.hm.dgx
        public void fxn(int i) {
            if (TextUtils.isEmpty(xdg.this.np)) {
                return;
            }
            gff.fxn.fxn(xdg.this.ps, xdg.this.kee, xdg.this.fsb, xdg.this.xtn - xdg.this.fsb, jzVar, "landingpage_endcard", i);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$12 */
    public class AnonymousClass12 implements View.OnScrollChangeListener {
        public AnonymousClass12() {
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i, int i2, int i3, int i4) {
            com.bytedance.sdk.openadsdk.hm.mvp mvpVar = xdg.this.hm;
            if (mvpVar != null) {
                mvpVar.kg(i2);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$2 */
    public class AnonymousClass2 extends com.bytedance.sdk.openadsdk.core.widget.fxn.rb {
        final /* synthetic */ hm fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, ils ilsVar, String str, com.bytedance.sdk.openadsdk.common.hm hmVar, com.bytedance.sdk.openadsdk.hm.mvp mvpVar, boolean z, hm hmVar2) {
            super(context, ilsVar, str, hmVar, mvpVar, z);
            hmVar = hmVar2;
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            xdg.this.kwn = false;
            xdg.this.je = true;
            xdg xdgVar = xdg.this;
            xdgVar.fxn(100, xdgVar.ci.ei);
            if (xdg.this.ci.ils.dx()) {
                View viewHie = xdg.this.ci.qhf.hie();
                if (viewHie instanceof com.bytedance.sdk.openadsdk.core.bh.hm) {
                    ((com.bytedance.sdk.openadsdk.core.bh.hm) viewHie).setImageResource(com.bytedance.sdk.component.utils.jz.hm(xdg.this.ci.kee, "tt_skip_btn"));
                }
            }
            DeviceUtils.AudioInfoReceiver.fxn(xdg.this);
            xdg.this.zz = DeviceUtils.sg();
            com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = xdg.this.f20091sg;
            if (rbVar != null) {
                rbVar.bh();
            }
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn unused = xdg.this.ci;
            hm hmVar = hmVar;
            if (hmVar != null) {
                hmVar.fxn(webView, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = xdg.this.f20091sg;
            if (rbVar != null) {
                rbVar.rb();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        @TargetApi(21)
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn unused = xdg.this.ci;
            webResourceRequest.isForMainFrame();
            webResourceRequest.getUrl();
            webResourceResponse.getStatusCode();
            if (webResourceRequest.getUrl() != null) {
                Log.i("TTAD.RFWVM", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
            }
            if (webResourceRequest.isForMainFrame()) {
                xdg.this.rmu.set(false);
                xdg.this.kwn = false;
                xdg.this.rb = webResourceResponse.getStatusCode();
                xdg xdgVar = xdg.this;
                xdgVar.bh = "onReceivedHttpError";
                xdgVar.fxn(xdgVar.rb, xdgVar.ci.ei);
            }
            if (xdg.this.f20091sg != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", webResourceResponse.getStatusCode());
                    jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                    xdg.this.f20091sg.fxn(jSONObject);
                } catch (JSONException unused2) {
                }
            }
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            try {
                if (TextUtils.isEmpty(xdg.this.np)) {
                    return super.shouldInterceptRequest(webView, str);
                }
                xdg.mvp(xdg.this);
                WebResourceResponseModel webResourceResponseModelFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(xdg.this.pjf, xdg.this.np, str);
                if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getWebResourceResponse() != null) {
                    xdg.zu(xdg.this);
                    return webResourceResponseModelFxn.getWebResourceResponse();
                }
                if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getMsg() == 2) {
                    xdg.ckl(xdg.this);
                }
                return super.shouldInterceptRequest(webView, str);
            } catch (Throwable th) {
                dx.fxn("TTAD.RFWVM", "shouldInterceptRequest url error", th);
                return super.shouldInterceptRequest(webView, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) throws JSONException {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceError != null && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                Log.i("TTAD.RFWVM", "onReceivedError WebResourceError : description=" + ((Object) webResourceError.getDescription()) + "  url =" + webResourceRequest.getUrl().toString());
            }
            if (webResourceRequest == null || webResourceRequest.getUrl() == null || !xdg.this.fxn(webResourceRequest.getUrl().toString())) {
                if (webResourceError != null && webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn unused = xdg.this.ci;
                    webResourceError.getErrorCode();
                    String.valueOf(webResourceError.getDescription());
                    String.valueOf(webResourceRequest.getUrl());
                }
                if (webResourceRequest == null || webResourceRequest.isForMainFrame()) {
                    xdg.this.rmu.set(false);
                    xdg.this.kwn = false;
                    xdg.this.fxn(webResourceError != null ? webResourceError.getErrorCode() : -1, xdg.this.ci.ei);
                }
                if (xdg.this.f20091sg != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (webResourceError != null) {
                            jSONObject.put("code", webResourceError.getErrorCode());
                            jSONObject.put("msg", webResourceError.getDescription());
                        }
                        xdg.this.f20091sg.fxn(jSONObject);
                    } catch (JSONException unused2) {
                    }
                }
                if (webResourceError != null) {
                    xdg.this.rb = webResourceError.getErrorCode();
                    xdg.this.bh = String.valueOf(webResourceError.getDescription());
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        @TargetApi(21)
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
            } catch (Throwable th) {
                dx.fxn("TTAD.RFWVM", "shouldInterceptRequest error1", th);
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$3 */
    public class AnonymousClass3 implements View.OnTouchListener {
        final /* synthetic */ jz fxn;
        private final int gff = com.bytedance.sdk.openadsdk.core.rmu.kg();

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$3$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                xdg.this.ci.ei.hb();
            }
        }

        public AnonymousClass3(jz jzVar) {
            jzVar = jzVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked;
            int i;
            com.bytedance.sdk.openadsdk.hm.mvp mvpVar = xdg.this.hm;
            if (mvpVar != null) {
                mvpVar.fxn(motionEvent);
            }
            if (xdg.this.ln != null) {
                xdg.this.ln.fxn(motionEvent);
            }
            try {
                actionMasked = motionEvent.getActionMasked();
            } catch (Throwable th) {
                Log.e("TTAD.RFWVM", "TouchRecordTool onTouch error", th);
            }
            if (actionMasked != 0) {
                int i2 = 3;
                if (actionMasked == 1) {
                    i = i2;
                } else if (actionMasked != 2) {
                    i2 = actionMasked != 3 ? -1 : 4;
                    i = i2;
                } else {
                    float rawX = motionEvent.getRawX();
                    float rawY = motionEvent.getRawY();
                    if (Math.abs(rawX - xdg.this.iwp) >= this.gff || Math.abs(rawY - xdg.this.jz) >= this.gff) {
                        xdg.this.ke = false;
                    }
                    xdg.this.mve += Math.abs(motionEvent.getX() - xdg.this.iwp);
                    xdg.this.zn += Math.abs(motionEvent.getY() - xdg.this.jz);
                    int i3 = (System.currentTimeMillis() - xdg.this.bx <= 200 || (xdg.this.mve <= 8.0f && xdg.this.zn <= 8.0f)) ? 2 : 1;
                    if (xdg.this.ax) {
                        if (rawY - xdg.this.jz > 8.0f) {
                            xdg.this.ggo.fxn();
                        }
                        if (rawY - xdg.this.jz < -8.0f) {
                            xdg.this.ggo.kg();
                        }
                    }
                    i = i3;
                }
                return false;
            }
            xdg.this.ke = true;
            xdg.this.uhw = new SparseArray();
            xdg.this.iwp = motionEvent.getRawX();
            xdg.this.jz = motionEvent.getRawY();
            xdg.this.bx = System.currentTimeMillis();
            try {
                long landingPageClickBegin = xdg.this.ckl.getLandingPageClickBegin();
                if (landingPageClickBegin > 0 && landingPageClickBegin < xdg.this.bx) {
                    xdg.this.bx = landingPageClickBegin;
                    xdg.this.ckl.setLandingPageClickBegin(-1L);
                }
            } catch (Exception unused) {
            }
            xdg.this.mve = -1.0f;
            xdg.this.zn = -1.0f;
            i = 0;
            xdg.this.uhw.put(motionEvent.getActionMasked(), new gff.fxn(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
            if (motionEvent.getAction() == 1 && com.bytedance.sdk.openadsdk.core.model.dx.bh(xdg.this.ci.kg) && xdg.this.ci.ei != null) {
                xdg.this.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.3.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        xdg.this.ci.ei.hb();
                    }
                });
            }
            if (motionEvent.getAction() == 1 && view.getVisibility() == 0 && Float.valueOf(view.getAlpha()).intValue() == 1 && ((!xdg.this.xdg || com.bytedance.sdk.openadsdk.core.model.dx.hie(jzVar)) && xdg.this.ke)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("down_x", xdg.this.iwp);
                jSONObject.put("down_y", xdg.this.jz);
                jSONObject.put("down_time", xdg.this.bx);
                jSONObject.put("up_x", motionEvent.getRawX());
                jSONObject.put("up_y", motionEvent.getRawY());
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    long landingPageClickEnd = xdg.this.ckl.getLandingPageClickEnd();
                    if (landingPageClickEnd > 0 && landingPageClickEnd < jCurrentTimeMillis) {
                        try {
                            xdg.this.ckl.setLandingPageClickEnd(-1L);
                        } catch (Exception unused2) {
                        }
                        jCurrentTimeMillis = landingPageClickEnd;
                    }
                } catch (Exception unused3) {
                }
                jSONObject.put("up_time", jCurrentTimeMillis);
                int[] iArr = new int[2];
                if (xdg.this.ax) {
                    xdg xdgVar = xdg.this;
                    xdgVar.ums = xdgVar.ci.wc.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.afz);
                } else {
                    xdg xdgVar2 = xdg.this;
                    xdgVar2.ums = xdgVar2.ci.wc.findViewById(520093713);
                }
                if (xdg.this.ums != null) {
                    xdg.this.ums.getLocationOnScreen(iArr);
                    jSONObject.put("button_x", iArr[0]);
                    jSONObject.put("button_y", iArr[1]);
                    jSONObject.put("button_width", xdg.this.ums.getWidth());
                    jSONObject.put("button_height", xdg.this.ums.getHeight());
                }
                if (xdg.this.dx != null) {
                    int[] iArr2 = new int[2];
                    xdg.this.dx.getLocationOnScreen(iArr2);
                    jSONObject.put("ad_x", iArr2[0]);
                    jSONObject.put("ad_y", iArr2[1]);
                    jSONObject.put("width", xdg.this.dx.getWidth());
                    jSONObject.put("height", xdg.this.dx.getHeight());
                }
                jSONObject.put("toolType", motionEvent.getToolType(0));
                jSONObject.put("deviceId", motionEvent.getDeviceId());
                jSONObject.put("source", motionEvent.getSource());
                jSONObject.put("ft", com.bytedance.sdk.openadsdk.core.model.mvp.fxn(xdg.this.uhw, com.bytedance.sdk.openadsdk.core.jq.kg().fxn() ? 1 : 2));
                jSONObject.put("user_behavior_type", xdg.this.ke ? 1 : 2);
                jSONObject.put("click_scence", 2);
                if (xdg.this.ils != null) {
                    xdg.this.ils.fxn(jSONObject);
                }
                if (!xdg.this.xdg && !com.bytedance.sdk.openadsdk.core.model.dx.jq(jzVar)) {
                    if (xdg.this.mvp) {
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "rewarded_video", "click", jSONObject);
                    } else {
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "fullscreen_interstitial_ad", "click", jSONObject);
                    }
                    xdg.this.xdg = true;
                }
                return false;
            }
            return false;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$4 */
    public class AnonymousClass4 extends com.bytedance.sdk.openadsdk.core.widget.fxn.hm {
        final /* synthetic */ hm fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(ils ilsVar, com.bytedance.sdk.openadsdk.hm.mvp mvpVar, com.bytedance.sdk.openadsdk.common.hm hmVar, hm hmVar2) {
            super(ilsVar, mvpVar, hmVar);
            hmVar = hmVar2;
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.hm, android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            hm hmVar = hmVar;
            if (hmVar != null) {
                hmVar.fxn(webView, i);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$6 */
    public class AnonymousClass6 implements DownloadListener {
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.rlu.hm.kg fxn;

        public AnonymousClass6(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
            kgVar = kgVar;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            xdg.this.ci.uhw.kg();
            com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar = kgVar;
            if (kgVar != null) {
                kgVar.zz();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$7 */
    public class AnonymousClass7 implements ils.fxn {
        public AnonymousClass7() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.ils.fxn
        public void fxn() {
            xdg.this.ij();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$8 */
    public class AnonymousClass8 implements com.bytedance.sdk.openadsdk.core.widget.rb {
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.rlu.hm.kg fxn;

        public AnonymousClass8(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
            kgVar = kgVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.rb
        public void fxn() {
            if (xdg.this.ils != null) {
                xdg.this.ils.gff();
            }
            com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar = kgVar;
            if (kgVar != null) {
                kgVar.zz();
            }
        }
    }

    public static class gff implements com.bytedance.sdk.openadsdk.mvp.hie {
        private final com.bytedance.sdk.component.jq.bh fxn;

        public /* synthetic */ gff(com.bytedance.sdk.component.jq.bh bhVar, AnonymousClass1 anonymousClass1) {
            this(bhVar);
        }

        @Override // com.bytedance.sdk.openadsdk.mvp.hie
        public void fxn() {
            com.bytedance.sdk.component.jq.bh bhVar = this.fxn;
            if (bhVar == null) {
                return;
            }
            bhVar.ckl();
        }

        @Override // com.bytedance.sdk.openadsdk.mvp.hie
        public void kg() {
            com.bytedance.sdk.component.jq.bh bhVar = this.fxn;
            if (bhVar == null) {
                return;
            }
            bhVar.je();
        }

        private gff(com.bytedance.sdk.component.jq.bh bhVar) {
            this.fxn = bhVar;
        }
    }

    public interface hm {
        void fxn(WebView webView, int i);

        void fxn(WebView webView, String str);
    }

    public static class kg implements com.bytedance.sdk.openadsdk.mvp.fxn {
        private final View fxn;

        public kg(View view) {
            this.fxn = view;
        }

        @Override // com.bytedance.sdk.openadsdk.mvp.fxn
        public int fxn() {
            View view = this.fxn;
            int measuredHeight = view != null ? view.getMeasuredHeight() : -1;
            return measuredHeight <= 0 ? wc.rb(com.bytedance.sdk.openadsdk.core.rmu.fxn()) : measuredHeight;
        }

        @Override // com.bytedance.sdk.openadsdk.mvp.fxn
        public int kg() {
            View view = this.fxn;
            int measuredWidth = view != null ? view.getMeasuredWidth() : -1;
            return measuredWidth <= 0 ? wc.gff(com.bytedance.sdk.openadsdk.core.rmu.fxn()) : measuredWidth;
        }
    }

    public xdg(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.ci = fxnVar;
        this.hie = fxnVar.rb;
        this.mvp = fxnVar.hm;
    }

    public static /* synthetic */ int ckl(xdg xdgVar) {
        int i = xdgVar.kee;
        xdgVar.kee = i + 1;
        return i;
    }

    public void ij() {
        this.yws = true;
        this.hb = false;
        this.ci.ps.removeMessages(600);
        this.ci.ps.removeMessages(700);
        this.ci.ps.removeMessages(900);
        this.ci.yws.hm(false);
        this.ci.ud.set(true);
        this.ci.afz.ckl();
        jz jzVar = this.ci.kg;
        jzVar.mr();
        if (jzVar.mr() || !qhf.tw(ggo.fxn(jzVar))) {
            return;
        }
        View viewHie = this.ci.qhf.hie();
        View.OnClickListener onClickListener = (View.OnClickListener) viewHie.getTag(viewHie.getId());
        if (onClickListener != null) {
            fxn fxnVar = new fxn(this.ci, viewHie, onClickListener);
            viewHie.setOnClickListener(fxnVar);
            viewHie.setOnTouchListener(fxnVar);
        }
    }

    public static /* synthetic */ int mvp(xdg xdgVar) {
        int i = xdgVar.xtn;
        xdgVar.xtn = i + 1;
        return i;
    }

    private com.bytedance.sdk.openadsdk.hm.hm.rb yws() {
        return new je(2, this.mvp ? "rewarded_video" : "fullscreen_interstitial_ad", this.ci.kg);
    }

    public static /* synthetic */ int zu(xdg xdgVar) {
        int i = xdgVar.fsb;
        xdgVar.fsb = i + 1;
        return i;
    }

    public void ci() {
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.hm;
        if (mvpVar != null) {
            mvpVar.rb();
        }
    }

    public boolean ils() {
        return this.jq;
    }

    public boolean rz() {
        return this.yws;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$5 */
    public class AnonymousClass5 implements hm {
        public AnonymousClass5() {
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.hm
        public void fxn(WebView webView, String str) {
            if (xdg.this.ci.zk.isFinishing()) {
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn unused = xdg.this.ci;
            xdg.this.rlu();
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.hm
        public void fxn(WebView webView, int i) {
            try {
                if (!xdg.this.ci.f20087sg || xdg.this.ci.gaw == null) {
                    return;
                }
                xdg.this.ci.gaw.fxn(webView, i, xdg.this.fe);
            } catch (Exception unused) {
            }
        }
    }

    public boolean ax() {
        com.bytedance.sdk.component.jq.bh bhVar = this.ckl;
        return bhVar == null || bhVar.getWebView() == null;
    }

    public boolean bx() {
        return this.tw;
    }

    public void ckl() {
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.f20091sg;
        if (rbVar != null) {
            rbVar.jq();
        }
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.hm;
        if (mvpVar != null) {
            mvpVar.tw();
        }
    }

    public void dgx() {
        com.bytedance.sdk.component.jq.bh bhVar = this.ckl;
        if (bhVar != null) {
            com.bytedance.sdk.openadsdk.core.qhf.fxn(bhVar.getWebView());
        }
        jz jzVar = this.ci.kg;
        long j = this.ei;
        if (j > 0) {
            if (this.zk > 0) {
                this.ei = j + (SystemClock.elapsedRealtime() - this.zk);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("endcard_overlay_render_type", jz.gff(jzVar) ? 7 : 0);
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn(this.ci.kg, this.hie, "second_endcard_duration", jSONObject, this.ei);
        }
        this.ckl = null;
        if (this.f20091sg != null && !com.bytedance.sdk.openadsdk.core.model.dx.hm(jzVar) && !com.bytedance.sdk.openadsdk.core.model.dx.sg(jzVar) && !jz.gff(jzVar)) {
            this.f20091sg.fxn(true);
            this.f20091sg.mvp();
        }
        ils ilsVar = this.fxn;
        if (ilsVar != null) {
            ilsVar.mvp();
        }
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.hm;
        if (mvpVar != null) {
            mvpVar.hm(jzVar.qu());
        }
        DeviceUtils.AudioInfoReceiver.kg(this);
    }

    public boolean dx() {
        return jz.gff(this.ci.kg) ? this.swx && !this.qhf && this.ci.ij.mvp() : this.swx && !this.qhf && this.rmu.get() && this.je;
    }

    public boolean ggo() {
        return this.hb;
    }

    public void hie() {
        com.bytedance.sdk.openadsdk.activity.tw twVar;
        jz jzVar = this.ci.kg;
        String strSg = jzVar.sg();
        if (!TextUtils.isEmpty(strSg) && (twVar = this.ci.gs) != null && (twVar.zk() || this.ci.gs.ps().ums())) {
            this.gff = strSg;
        } else if (ggo.rb(jzVar)) {
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc = jzVar.zc();
            if (kgVarZc != null) {
                this.gff = kgVarZc.mvp();
            }
        } else {
            this.gff = ggo.dgx(jzVar);
        }
        String strFxn = fxn(this.gff, jzVar, this.dgx, this.zu, this.rlu);
        this.gff = strFxn;
        if (TextUtils.isEmpty(strFxn)) {
            return;
        }
        this.swx = this.gff.contains("use_second_endcard=1");
    }

    public void iwp() {
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.f20091sg;
        if (rbVar != null) {
            rbVar.sg();
        }
    }

    public int je() {
        return this.rb;
    }

    public ils jq() {
        return this.fxn;
    }

    public void jz() {
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.hm;
        if (mvpVar != null) {
            mvpVar.fxn(System.currentTimeMillis());
        }
    }

    public void ke() {
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.f20091sg;
        if (rbVar != null) {
            rbVar.hie();
        }
    }

    public boolean mve() {
        ils ilsVar = this.fxn;
        if (ilsVar == null) {
            return false;
        }
        return ilsVar.jq();
    }

    public boolean mvp() {
        String str = this.gff;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean rlu() {
        return this.rmu.get();
    }

    public void rmu() {
        com.bytedance.sdk.component.jq.bh bhVar = this.ckl;
        if (bhVar != null) {
            bhVar.rlu();
        }
        if (this.zk == 0) {
            this.zk = SystemClock.elapsedRealtime();
        }
        jz jzVar = this.ci.kg;
        ils ilsVar = this.fxn;
        if (ilsVar != null) {
            ilsVar.dgx();
            com.bytedance.sdk.component.jq.bh bhVar2 = this.ckl;
            if (bhVar2 != null) {
                if (bhVar2.getVisibility() == 0) {
                    this.fxn.fxn(true);
                    kg(this.fxn, true);
                    fxn(this.fxn, false, true);
                    if (ggo.tw(jzVar) && !this.yws && this.ci.kg.mr()) {
                        sg();
                    }
                } else {
                    this.fxn.fxn(false);
                    kg(this.fxn, false);
                    fxn(this.fxn, true, false);
                }
            }
        }
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.hm;
        if (mvpVar != null) {
            mvpVar.sg();
        }
    }

    public void sg() {
        this.fxn.fxn("showPlayableEndCardOverlay", (JSONObject) null);
        this.ci.ps.sendEmptyMessageDelayed(600, 1000L);
        this.ci.ps.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.10
            public AnonymousClass10() {
            }

            @Override // java.lang.Runnable
            public void run() {
                xdg.this.ij();
            }
        }, 1000L);
        com.bytedance.sdk.openadsdk.utils.zu zuVar = this.ci.ncz;
        if (zuVar != null) {
            zuVar.fxn(0L);
        }
    }

    public com.bytedance.sdk.component.jq.bh tw() {
        return this.ckl;
    }

    public String ud() {
        return this.bh;
    }

    public void uhw() {
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.f20091sg;
        if (rbVar != null) {
            rbVar.gff();
            this.f20091sg.hm();
        }
    }

    public void ums() {
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.f20091sg;
        if (rbVar != null) {
            rbVar.tw();
        }
    }

    public void xdg() throws JSONException {
        com.bytedance.sdk.component.jq.bh bhVar = this.ckl;
        if (bhVar != null) {
            bhVar.ckl();
        }
        if (this.zk > 0) {
            this.ei += SystemClock.elapsedRealtime() - this.zk;
            this.zk = 0L;
        }
        ils ilsVar = this.fxn;
        if (ilsVar != null) {
            ilsVar.fxn(false);
            kg(this.fxn, false);
            fxn(this.fxn, true, false);
        }
    }

    public boolean zn() {
        return this.je && this.rmu.get();
    }

    public boolean zu() {
        return this.je;
    }

    public void bh() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.ci;
        jz jzVar = fxnVar.kg;
        if (TextUtils.isEmpty(jz.fxn(fxnVar.kee, jzVar))) {
            if (jzVar != null && !jzVar.zn() && this.pjf == null && mvp()) {
                this.np = jzVar.wh();
                this.pjf = com.bytedance.sdk.openadsdk.sg.kg.fxn().kg();
                int iFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(this.pjf, this.np);
                this.ps = iFxn;
                this.deg = iFxn > 0 ? 2 : 0;
                if (!TextUtils.isEmpty(this.np)) {
                    com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.hm;
                    if (mvpVar != null) {
                        mvpVar.fxn(this.deg);
                    }
                    gff.fxn.fxn(this.kwc, jzVar, "landingpage_endcard", this.pjf, this.np);
                }
            }
            if ((!TextUtils.isEmpty(this.gff) && this.gff.contains("play.google.com/store")) || ((jzVar != null && !jzVar.wc() && com.bytedance.sdk.openadsdk.core.model.dx.tw(jzVar)) || com.bytedance.sdk.openadsdk.core.model.dx.sg(jzVar))) {
                this.tw = true;
                return;
            }
            Log.d("TTAD.RFWVM", "preLoadEndCardForce: return mShouldPreloadEndCard " + this.kg + ",webViewIsLoading " + this.kwn);
            if (this.kg) {
                boolean z = this.ci.ig;
                if (this.ckl != null && ((z || !TextUtils.isEmpty(this.gff)) && jz.kg(jzVar))) {
                    if (this.kwn) {
                        return;
                    }
                    String str = this.gff + "&is_pre_render=1";
                    com.bytedance.sdk.openadsdk.hm.mvp mvpVar2 = this.hm;
                    if (mvpVar2 != null) {
                        mvpVar2.hm();
                    }
                    ums.fxn(this.ckl, str);
                    this.kwn = true;
                    return;
                }
                if (jz.gff(jzVar)) {
                    this.ci.ij.gff();
                }
            }
        }
    }

    public void rb() {
        if (ggo.rb(this.ci.kg) && this.ci.ibh) {
            return;
        }
        bh();
    }

    public boolean gff() {
        return this.wc;
    }

    public boolean hm() {
        return this.qhf;
    }

    public void kg() {
        com.bytedance.sdk.openadsdk.common.rlu rluVar;
        this.dx = this.ci.zk.findViewById(R.id.content);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.ci;
        boolean z = fxnVar.f20087sg;
        this.ax = z;
        if (z && (rluVar = this.ggo) != null) {
            this.ckl = rluVar.hm();
        } else {
            com.bytedance.sdk.component.jq.bh bhVar = (com.bytedance.sdk.component.jq.bh) fxnVar.wc.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.zu);
            this.ckl = bhVar;
            if (bhVar != null && jz.kg(this.ci.kg)) {
                this.ckl.rb();
            } else {
                wc.fxn((View) this.ckl, 8);
            }
        }
        com.bytedance.sdk.component.jq.bh bhVar2 = this.ckl;
        if (bhVar2 != null) {
            bhVar2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.1
                public AnonymousClass1() {
                }

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() throws JSONException {
                    if (xdg.this.ckl == null || xdg.this.ckl.getViewTreeObserver() == null) {
                        return;
                    }
                    xdg.this.ckl.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth = xdg.this.ckl.getMeasuredWidth();
                    int measuredHeight = xdg.this.ckl.getMeasuredHeight();
                    if (xdg.this.ckl.getVisibility() == 0) {
                        xdg.this.fxn(measuredWidth, measuredHeight);
                    }
                }
            });
        }
    }

    public void gff(boolean z) {
        kg(this.fxn, z);
    }

    public void hm(boolean z) {
        if (ggo.kg(this.ci.kg)) {
            return;
        }
        rb(z);
    }

    public void rb(boolean z) {
        if (this.fxn == null || this.ci.zk.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            this.fxn.fxn("volumeChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$9 */
    public class AnonymousClass9 implements com.bytedance.sdk.openadsdk.mvp.gff {
        final /* synthetic */ jz fxn;

        public AnonymousClass9(jz jzVar) {
            jzVar = jzVar;
        }

        @Override // com.bytedance.sdk.openadsdk.mvp.gff
        public void fxn(boolean z, int i, String str) {
            if (z) {
                xdg xdgVar = xdg.this;
                xdgVar.jq = true;
                if (xdgVar.fqt) {
                    xdg.this.fqt = false;
                    xdg xdgVar2 = xdg.this;
                    xdgVar2.fxn(xdgVar2.ci.pjf, true);
                }
            }
            if (jz.hm(jzVar)) {
                xdg.this.fxn(z, i, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.mvp.gff
        public void fxn() {
            xdg.this.wc = true;
            xdg.this.ci.qhf.hie().performClick();
        }
    }

    public static class fxn extends com.bytedance.sdk.openadsdk.core.gff.fxn implements kg.fxn {
        private final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxn;
        private final View.OnClickListener gff;
        private final View kg;

        public fxn(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar, View view, View.OnClickListener onClickListener) {
            super(fxnVar.zk, fxnVar.kg, fxnVar.rb, fxnVar.hm ? 7 : 5);
            this.fxn = fxnVar;
            this.kg = view;
            this.gff = onClickListener;
            HashMap map = new HashMap();
            map.put("close_auto_click", Boolean.TRUE);
            map.put("click_scence", 2);
            fxn(map);
            fxn(fxnVar.uhw.gff());
            fxn(this);
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.fxn, com.bytedance.sdk.openadsdk.core.gff.kg, com.bytedance.sdk.openadsdk.core.gff.gff
        public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
            if (!this.fxn.kg.mr()) {
                super.fxn(view, f, f2, f3, f4, sparseArray, z);
                this.fxn.ei.swx();
            } else {
                this.gff.onClick(view);
                this.kg.setOnTouchListener(null);
                this.kg.setOnClickListener(this.gff);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
        public void fxn(View view, int i) {
            this.kg.setOnTouchListener(null);
            this.kg.setOnClickListener(this.gff);
        }
    }

    public void sg(boolean z) {
        this.hb = z;
    }

    public void fxn() {
        if (this.ud) {
            return;
        }
        this.ud = true;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.ci;
        this.dgx = fxnVar.fqt;
        this.rlu = fxnVar.ln;
        this.zu = fxnVar.kwn;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        kg();
        this.kwc = SystemClock.elapsedRealtime() - jElapsedRealtime;
    }

    public void kg(boolean z) {
        fxn(this.fxn, z);
    }

    public void kg(ils ilsVar, boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            ilsVar.fxn("viewableChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void fxn(String str, com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
        fxn(str, new hm() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.5
            public AnonymousClass5() {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.hm
            public void fxn(WebView webView, String str2) {
                if (xdg.this.ci.zk.isFinishing()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn unused = xdg.this.ci;
                xdg.this.rlu();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.hm
            public void fxn(WebView webView, int i) {
                try {
                    if (!xdg.this.ci.f20087sg || xdg.this.ci.gaw == null) {
                        return;
                    }
                    xdg.this.ci.gaw.fxn(webView, i, xdg.this.fe);
                } catch (Exception unused) {
                }
            }
        });
        fxn(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.6
            final /* synthetic */ com.bytedance.sdk.openadsdk.core.rlu.hm.kg fxn;

            public AnonymousClass6(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar2) {
                kgVar = kgVar2;
            }

            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str22, String str3, String str4, long j) {
                xdg.this.ci.uhw.kg();
                com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar2 = kgVar;
                if (kgVar2 != null) {
                    kgVar2.zz();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mvp.tw
    public void kg(int i) {
        int i2 = this.zz;
        if (i2 <= 0 && i > 0) {
            hm(false);
        } else if (i2 > 0 && i == 0) {
            hm(true);
        }
        this.zz = i;
    }

    public void fxn(int i, com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
        this.ci.jz.get();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.ci;
        com.bytedance.sdk.openadsdk.activity.tw twVar = fxnVar.gs;
        if (twVar == null || !twVar.mvp || fxnVar.jz.get()) {
            return;
        }
        this.ci.jz.set(true);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.ci;
        if (fxnVar2.bfa && com.bytedance.sdk.openadsdk.core.model.dx.mvp(fxnVar2.kg) && kgVar != null) {
            kgVar.bh();
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.mvp.bh bhVar, String str, com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
        if (this.ckl == null) {
            return;
        }
        HashMap map = new HashMap();
        jz jzVar = this.ci.kg;
        map.put("click_scence", 2);
        this.f20091sg = yws();
        ils ilsVar = new ils(this.ci.zk);
        this.fxn = ilsVar;
        ilsVar.fxn(this.ci.ei);
        ils ilsVarFxn = this.fxn.kg(this.ckl).fxn(jzVar).fxn(com.bytedance.sdk.openadsdk.core.jq.fxn.kg.fxn(jzVar)).gff(jzVar.gq()).hm(jzVar.yup()).kg(jzVar.xap() ? 7 : 5).fxn(new kg(this.ckl)).rb(jzVar.mvk()).fxn(this.ckl);
        if (mvp()) {
            str = "landingpage_endcard";
        }
        ilsVarFxn.kg(str).fxn(map).fxn(this.f20091sg).fxn(new com.bytedance.sdk.openadsdk.core.widget.rb() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.8
            final /* synthetic */ com.bytedance.sdk.openadsdk.core.rlu.hm.kg fxn;

            public AnonymousClass8(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar2) {
                kgVar = kgVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.rb
            public void fxn() {
                if (xdg.this.ils != null) {
                    xdg.this.ils.gff();
                }
                com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar2 = kgVar;
                if (kgVar2 != null) {
                    kgVar2.zz();
                }
            }
        }).fxn(new ils.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.7
            public AnonymousClass7() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ils.fxn
            public void fxn() {
                xdg.this.ij();
            }
        });
        this.fxn.fxn(new gff(this.ckl));
        this.fxn.fxn(this.ci.qhf.hie()).fxn(this.ci.ke.gff()).fxn(new com.bytedance.sdk.openadsdk.mvp.gff() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.9
            final /* synthetic */ jz fxn;

            public AnonymousClass9(jz jzVar2) {
                jzVar = jzVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.mvp.gff
            public void fxn(boolean z, int i, String str2) {
                if (z) {
                    xdg xdgVar = xdg.this;
                    xdgVar.jq = true;
                    if (xdgVar.fqt) {
                        xdg.this.fqt = false;
                        xdg xdgVar2 = xdg.this;
                        xdgVar2.fxn(xdgVar2.ci.pjf, true);
                    }
                }
                if (jz.hm(jzVar)) {
                    xdg.this.fxn(z, i, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mvp.gff
            public void fxn() {
                xdg.this.wc = true;
                xdg.this.ci.qhf.hie().performClick();
            }
        });
        this.fxn.hm(this.swx);
    }

    public void bh(boolean z) {
        this.qhf = true;
        JSONObject jSONObject = new JSONObject();
        jz jzVar = this.ci.kg;
        try {
            jSONObject.put("endcard_overlay_render_type", jz.gff(jzVar) ? 7 : 0);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, this.hie, "use_second_endcard", jSONObject);
        this.zk = SystemClock.elapsedRealtime();
        try {
            if (!jz.gff(jzVar)) {
                this.fxn.fxn("click_endcard_close", (JSONObject) null);
            } else if (z) {
                this.ci.ij.tw();
                com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, this.hie, "endcard_close_skip", jSONObject);
            }
        } catch (Exception unused2) {
        }
        this.ci.ncz.fxn(r5.tw);
    }

    public void fxn(int i, int i2) throws JSONException {
        if (this.fxn == null || this.ci.zk.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i);
            jSONObject.put("height", i2);
            this.fxn.fxn("resize", jSONObject);
        } catch (Exception e) {
            Log.e("TTAD.RFWVM", "", e);
        }
    }

    public void fxn(boolean z) {
        this.kg = z;
    }

    private static String fxn(String str, jz jzVar, int i, int i2, int i3) {
        String str2;
        String str3;
        float fTj = jzVar.tj();
        if (!TextUtils.isEmpty(str)) {
            if (i == 1) {
                if (str.contains("?")) {
                    str3 = str + "&";
                } else {
                    str3 = str + "?";
                }
                str = str3 + "orientation=portrait";
            }
            if (str.contains("?")) {
                str2 = str + "&";
            } else {
                str2 = str + "?";
            }
            str = str2 + "height=" + i2 + "&width=" + i3 + "&aspect_ratio=" + fTj;
        }
        return !ggo.kg(jzVar) ? com.bytedance.sdk.openadsdk.utils.bh.fxn(str) : str;
    }

    public void fxn(int i) {
        if (this.je || !this.rmu.get()) {
            fxn(0, this.ci.ei);
        }
        wc.fxn((View) this.ckl, i);
        com.bytedance.sdk.component.jq.bh bhVar = this.ckl;
        if (bhVar != null) {
            wc.fxn((View) bhVar.getWebView(), i);
        }
        jz jzVar = this.ci.kg;
        if (this.ckl == null || !jzVar.qu()) {
            return;
        }
        this.ckl.setLandingPage(true);
        this.ckl.setTag("landingpage_endcard");
        this.ckl.setMaterialMeta(jzVar.rvq());
    }

    public void fxn(com.bytedance.sdk.openadsdk.common.rlu rluVar) {
        this.ggo = rluVar;
    }

    public void fxn(float f) {
        wc.fxn(this.ckl, f);
    }

    public void fxn(ils ilsVar, boolean z) {
        if (this.fxn == null || this.ci.zk.isFinishing()) {
            return;
        }
        ilsVar.fxn(z);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void fxn(String str, hm hmVar) {
        com.bytedance.sdk.component.jq.bh bhVar;
        jz jzVar = this.ci.kg;
        com.bytedance.sdk.component.jq.bh bhVar2 = this.ckl;
        if (bhVar2 == null || bhVar2.getWebView() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.mvp mvpVarKg = new com.bytedance.sdk.openadsdk.hm.mvp(jzVar, this.ckl.getWebView(), new com.bytedance.sdk.openadsdk.hm.dgx() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.11
            final /* synthetic */ jz fxn;

            public AnonymousClass11(jz jzVar2) {
                jzVar = jzVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.hm.dgx
            public void fxn(int i) {
                if (TextUtils.isEmpty(xdg.this.np)) {
                    return;
                }
                gff.fxn.fxn(xdg.this.ps, xdg.this.kee, xdg.this.fsb, xdg.this.xtn - xdg.this.fsb, jzVar, "landingpage_endcard", i);
            }
        }, this.deg).kg(true);
        this.hm = mvpVarKg;
        this.fe = mvpVarKg.fxn;
        mvpVarKg.fxn(mvp() ? "landingpage_endcard" : str);
        this.hm.kg(this.hie);
        this.hm.gff(true);
        this.ckl.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.12
            public AnonymousClass12() {
            }

            @Override // android.view.View.OnScrollChangeListener
            public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                com.bytedance.sdk.openadsdk.hm.mvp mvpVar = xdg.this.hm;
                if (mvpVar != null) {
                    mvpVar.kg(i2);
                }
            }
        });
        tw twVar = this.ci.ke;
        if (twVar != null) {
            this.hm.fxn(twVar.fxn());
        }
        com.bytedance.sdk.openadsdk.common.hm hmVarFxn = qhf.fxn(jzVar2, this.ckl, this.ci.zk, this.hie);
        this.ln = hmVarFxn;
        if (hmVarFxn != null) {
            hmVarFxn.fxn(mvp() ? "landingpage_endcard" : str);
        }
        if (mvp()) {
            qhf.fxn(jzVar2, this.ckl);
        }
        AnonymousClass2 anonymousClass2 = new com.bytedance.sdk.openadsdk.core.widget.fxn.rb(com.bytedance.sdk.openadsdk.core.rmu.fxn(), this.fxn, jzVar2.gq(), this.ln, this.hm, jzVar2.qu()) { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.2
            final /* synthetic */ hm fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Context context, ils ilsVar, String str2, com.bytedance.sdk.openadsdk.common.hm hmVar2, com.bytedance.sdk.openadsdk.hm.mvp mvpVar, boolean z, hm hmVar3) {
                super(context, ilsVar, str2, hmVar2, mvpVar, z);
                hmVar = hmVar3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                xdg.this.kwn = false;
                xdg.this.je = true;
                xdg xdgVar = xdg.this;
                xdgVar.fxn(100, xdgVar.ci.ei);
                if (xdg.this.ci.ils.dx()) {
                    View viewHie = xdg.this.ci.qhf.hie();
                    if (viewHie instanceof com.bytedance.sdk.openadsdk.core.bh.hm) {
                        ((com.bytedance.sdk.openadsdk.core.bh.hm) viewHie).setImageResource(com.bytedance.sdk.component.utils.jz.hm(xdg.this.ci.kee, "tt_skip_btn"));
                    }
                }
                DeviceUtils.AudioInfoReceiver.fxn(xdg.this);
                xdg.this.zz = DeviceUtils.sg();
                com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = xdg.this.f20091sg;
                if (rbVar != null) {
                    rbVar.bh();
                }
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn unused = xdg.this.ci;
                hm hmVar2 = hmVar;
                if (hmVar2 != null) {
                    hmVar2.fxn(webView, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
                com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = xdg.this.f20091sg;
                if (rbVar != null) {
                    rbVar.rb();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str22) {
                super.onReceivedError(webView, i, str2, str22);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn unused = xdg.this.ci;
                webResourceRequest.isForMainFrame();
                webResourceRequest.getUrl();
                webResourceResponse.getStatusCode();
                if (webResourceRequest.getUrl() != null) {
                    Log.i("TTAD.RFWVM", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
                }
                if (webResourceRequest.isForMainFrame()) {
                    xdg.this.rmu.set(false);
                    xdg.this.kwn = false;
                    xdg.this.rb = webResourceResponse.getStatusCode();
                    xdg xdgVar = xdg.this;
                    xdgVar.bh = "onReceivedHttpError";
                    xdgVar.fxn(xdgVar.rb, xdgVar.ci.ei);
                }
                if (xdg.this.f20091sg != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceResponse.getStatusCode());
                        jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        xdg.this.f20091sg.fxn(jSONObject);
                    } catch (JSONException unused2) {
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                try {
                    if (TextUtils.isEmpty(xdg.this.np)) {
                        return super.shouldInterceptRequest(webView, str2);
                    }
                    xdg.mvp(xdg.this);
                    WebResourceResponseModel webResourceResponseModelFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(xdg.this.pjf, xdg.this.np, str2);
                    if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getWebResourceResponse() != null) {
                        xdg.zu(xdg.this);
                        return webResourceResponseModelFxn.getWebResourceResponse();
                    }
                    if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getMsg() == 2) {
                        xdg.ckl(xdg.this);
                    }
                    return super.shouldInterceptRequest(webView, str2);
                } catch (Throwable th) {
                    dx.fxn("TTAD.RFWVM", "shouldInterceptRequest url error", th);
                    return super.shouldInterceptRequest(webView, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) throws JSONException {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceError != null && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    Log.i("TTAD.RFWVM", "onReceivedError WebResourceError : description=" + ((Object) webResourceError.getDescription()) + "  url =" + webResourceRequest.getUrl().toString());
                }
                if (webResourceRequest == null || webResourceRequest.getUrl() == null || !xdg.this.fxn(webResourceRequest.getUrl().toString())) {
                    if (webResourceError != null && webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn unused = xdg.this.ci;
                        webResourceError.getErrorCode();
                        String.valueOf(webResourceError.getDescription());
                        String.valueOf(webResourceRequest.getUrl());
                    }
                    if (webResourceRequest == null || webResourceRequest.isForMainFrame()) {
                        xdg.this.rmu.set(false);
                        xdg.this.kwn = false;
                        xdg.this.fxn(webResourceError != null ? webResourceError.getErrorCode() : -1, xdg.this.ci.ei);
                    }
                    if (xdg.this.f20091sg != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (webResourceError != null) {
                                jSONObject.put("code", webResourceError.getErrorCode());
                                jSONObject.put("msg", webResourceError.getDescription());
                            }
                            xdg.this.f20091sg.fxn(jSONObject);
                        } catch (JSONException unused2) {
                        }
                    }
                    if (webResourceError != null) {
                        xdg.this.rb = webResourceError.getErrorCode();
                        xdg.this.bh = String.valueOf(webResourceError.getDescription());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
            @TargetApi(21)
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                } catch (Throwable th) {
                    dx.fxn("TTAD.RFWVM", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }
        };
        this.ils = anonymousClass2;
        this.ckl.setWebViewClient(anonymousClass2);
        this.ils.fxn(jzVar2);
        this.ils.fxn(this.mvp ? "rewarded_video" : "fullscreen_interstitial_ad");
        if (jzVar2.qu() && (bhVar = this.ckl) != null && bhVar.getWebView() != null) {
            this.ckl.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.3
                final /* synthetic */ jz fxn;
                private final int gff = com.bytedance.sdk.openadsdk.core.rmu.kg();

                /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg$3$1 */
                public class AnonymousClass1 implements Runnable {
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        xdg.this.ci.ei.hb();
                    }
                }

                public AnonymousClass3(jz jzVar2) {
                    jzVar = jzVar2;
                }

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    int actionMasked;
                    int i;
                    com.bytedance.sdk.openadsdk.hm.mvp mvpVar = xdg.this.hm;
                    if (mvpVar != null) {
                        mvpVar.fxn(motionEvent);
                    }
                    if (xdg.this.ln != null) {
                        xdg.this.ln.fxn(motionEvent);
                    }
                    try {
                        actionMasked = motionEvent.getActionMasked();
                    } catch (Throwable th) {
                        Log.e("TTAD.RFWVM", "TouchRecordTool onTouch error", th);
                    }
                    if (actionMasked != 0) {
                        int i2 = 3;
                        if (actionMasked == 1) {
                            i = i2;
                        } else if (actionMasked != 2) {
                            i2 = actionMasked != 3 ? -1 : 4;
                            i = i2;
                        } else {
                            float rawX = motionEvent.getRawX();
                            float rawY = motionEvent.getRawY();
                            if (Math.abs(rawX - xdg.this.iwp) >= this.gff || Math.abs(rawY - xdg.this.jz) >= this.gff) {
                                xdg.this.ke = false;
                            }
                            xdg.this.mve += Math.abs(motionEvent.getX() - xdg.this.iwp);
                            xdg.this.zn += Math.abs(motionEvent.getY() - xdg.this.jz);
                            int i3 = (System.currentTimeMillis() - xdg.this.bx <= 200 || (xdg.this.mve <= 8.0f && xdg.this.zn <= 8.0f)) ? 2 : 1;
                            if (xdg.this.ax) {
                                if (rawY - xdg.this.jz > 8.0f) {
                                    xdg.this.ggo.fxn();
                                }
                                if (rawY - xdg.this.jz < -8.0f) {
                                    xdg.this.ggo.kg();
                                }
                            }
                            i = i3;
                        }
                        return false;
                    }
                    xdg.this.ke = true;
                    xdg.this.uhw = new SparseArray();
                    xdg.this.iwp = motionEvent.getRawX();
                    xdg.this.jz = motionEvent.getRawY();
                    xdg.this.bx = System.currentTimeMillis();
                    try {
                        long landingPageClickBegin = xdg.this.ckl.getLandingPageClickBegin();
                        if (landingPageClickBegin > 0 && landingPageClickBegin < xdg.this.bx) {
                            xdg.this.bx = landingPageClickBegin;
                            xdg.this.ckl.setLandingPageClickBegin(-1L);
                        }
                    } catch (Exception unused) {
                    }
                    xdg.this.mve = -1.0f;
                    xdg.this.zn = -1.0f;
                    i = 0;
                    xdg.this.uhw.put(motionEvent.getActionMasked(), new gff.fxn(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
                    if (motionEvent.getAction() == 1 && com.bytedance.sdk.openadsdk.core.model.dx.bh(xdg.this.ci.kg) && xdg.this.ci.ei != null) {
                        xdg.this.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.3.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                xdg.this.ci.ei.hb();
                            }
                        });
                    }
                    if (motionEvent.getAction() == 1 && view.getVisibility() == 0 && Float.valueOf(view.getAlpha()).intValue() == 1 && ((!xdg.this.xdg || com.bytedance.sdk.openadsdk.core.model.dx.hie(jzVar)) && xdg.this.ke)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("down_x", xdg.this.iwp);
                        jSONObject.put("down_y", xdg.this.jz);
                        jSONObject.put("down_time", xdg.this.bx);
                        jSONObject.put("up_x", motionEvent.getRawX());
                        jSONObject.put("up_y", motionEvent.getRawY());
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            long landingPageClickEnd = xdg.this.ckl.getLandingPageClickEnd();
                            if (landingPageClickEnd > 0 && landingPageClickEnd < jCurrentTimeMillis) {
                                try {
                                    xdg.this.ckl.setLandingPageClickEnd(-1L);
                                } catch (Exception unused2) {
                                }
                                jCurrentTimeMillis = landingPageClickEnd;
                            }
                        } catch (Exception unused3) {
                        }
                        jSONObject.put("up_time", jCurrentTimeMillis);
                        int[] iArr = new int[2];
                        if (xdg.this.ax) {
                            xdg xdgVar = xdg.this;
                            xdgVar.ums = xdgVar.ci.wc.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.afz);
                        } else {
                            xdg xdgVar2 = xdg.this;
                            xdgVar2.ums = xdgVar2.ci.wc.findViewById(520093713);
                        }
                        if (xdg.this.ums != null) {
                            xdg.this.ums.getLocationOnScreen(iArr);
                            jSONObject.put("button_x", iArr[0]);
                            jSONObject.put("button_y", iArr[1]);
                            jSONObject.put("button_width", xdg.this.ums.getWidth());
                            jSONObject.put("button_height", xdg.this.ums.getHeight());
                        }
                        if (xdg.this.dx != null) {
                            int[] iArr2 = new int[2];
                            xdg.this.dx.getLocationOnScreen(iArr2);
                            jSONObject.put("ad_x", iArr2[0]);
                            jSONObject.put("ad_y", iArr2[1]);
                            jSONObject.put("width", xdg.this.dx.getWidth());
                            jSONObject.put("height", xdg.this.dx.getHeight());
                        }
                        jSONObject.put("toolType", motionEvent.getToolType(0));
                        jSONObject.put("deviceId", motionEvent.getDeviceId());
                        jSONObject.put("source", motionEvent.getSource());
                        jSONObject.put("ft", com.bytedance.sdk.openadsdk.core.model.mvp.fxn(xdg.this.uhw, com.bytedance.sdk.openadsdk.core.jq.kg().fxn() ? 1 : 2));
                        jSONObject.put("user_behavior_type", xdg.this.ke ? 1 : 2);
                        jSONObject.put("click_scence", 2);
                        if (xdg.this.ils != null) {
                            xdg.this.ils.fxn(jSONObject);
                        }
                        if (!xdg.this.xdg && !com.bytedance.sdk.openadsdk.core.model.dx.jq(jzVar)) {
                            if (xdg.this.mvp) {
                                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "rewarded_video", "click", jSONObject);
                            } else {
                                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "fullscreen_interstitial_ad", "click", jSONObject);
                            }
                            xdg.this.xdg = true;
                        }
                        return false;
                    }
                    return false;
                }
            });
        }
        com.bytedance.sdk.component.jq.bh bhVar3 = this.ckl;
        if (bhVar3 != null) {
            bhVar3.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.fxn.hm(this.fxn, this.hm, this.ln) { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.xdg.4
                final /* synthetic */ hm fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(ils ilsVar, com.bytedance.sdk.openadsdk.hm.mvp mvpVar, com.bytedance.sdk.openadsdk.common.hm hmVar2, hm hmVar3) {
                    super(ilsVar, mvpVar, hmVar2);
                    hmVar = hmVar3;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.hm, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                    hm hmVar2 = hmVar;
                    if (hmVar2 != null) {
                        hmVar2.fxn(webView, i);
                    }
                }
            });
        }
        fxn(this.ckl);
        this.ckl.setLayerType(1, null);
        this.ckl.setBackgroundColor(-1);
        this.ckl.setDisplayZoomControls(false);
    }

    public boolean fxn(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.ci.kg.qu() && str.endsWith(".mp4");
    }

    public void fxn(DownloadListener downloadListener) {
        com.bytedance.sdk.component.jq.bh bhVar = this.ckl;
        if (bhVar == null || downloadListener == null) {
            return;
        }
        bhVar.setDownloadListener(downloadListener);
    }

    public void fxn(com.bytedance.sdk.component.jq.bh bhVar) {
        if (bhVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.fxn.gff.fxn(this.ci.zk).fxn(false).kg(false).fxn(bhVar.getWebView());
        bhVar.setUserAgentString(ud.fxn(bhVar.getWebView(), BuildConfig.VERSION_CODE));
        bhVar.setMixedContentMode(0);
    }

    public void fxn(boolean z, boolean z2) {
        fxn(this.fxn, z, z2);
    }

    public void fxn(ils ilsVar, boolean z, boolean z2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put("endcard_show", z2);
            com.bytedance.sdk.openadsdk.activity.tw twVar = this.ci.gs;
            String str = "end";
            if (twVar != null) {
                jSONObject.put("multi_ads_show", twVar.ps().sg());
                if (!twVar.rmu) {
                    str = "mid";
                }
                jSONObject.put("endcard_type", str);
            } else {
                jSONObject.put("endcard_type", "end");
            }
            ilsVar.fxn("endcard_control_event", jSONObject);
            if (z2) {
                if (this.je) {
                    return;
                }
                this.fqt = true;
                return;
            }
            this.fqt = false;
        } catch (Exception unused) {
        }
    }

    public void fxn(boolean z, int i, String str) {
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.f20091sg;
        if (rbVar == null) {
            return;
        }
        if (z) {
            rbVar.kg();
        } else {
            rbVar.fxn(i, str);
        }
    }

    public boolean fxn(Runnable runnable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.ij < 100) {
            return false;
        }
        this.ij = jCurrentTimeMillis;
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }
}
