package com.thinkup.expressad.video.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdError;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.atsignalcommon.mraid.IMraidJSBridge;
import com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.video.signal.m0;
import com.thinkup.expressad.videocommon.m.on;
import com.thinkup.expressad.widget.FeedBackButton;
import java.io.File;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TUH5EndCardView extends TUBaseView implements IMraidJSBridge, m0, com.thinkup.expressad.video.signal.om {
    private static final int m00 = 20;
    private static final int m0o = 15;
    private static final int mmn = 100;
    protected static final String nm = "orientation";
    protected static final String nn = "webviewshow";
    private static final String omn = "thinkup_reward_endcard_h5";
    private static final String on0 = "portrait";
    private static final int onm = 1;
    private static final int onn = 2;
    private static final String ono = "landscape";
    private FeedBackButton m0m;
    private boolean m0n;
    private boolean mm0;
    private long mmm;
    private int mmo;
    private boolean mn0;
    private boolean mnm;
    private boolean mnn;
    private boolean mno;
    private boolean mo0;
    private int mom;
    private boolean mon;
    private int moo;
    private boolean n00;
    private boolean n0m;
    private boolean n0n;
    private boolean n0o;
    private String no0;
    private boolean nom;
    private boolean non;
    private com.thinkup.expressad.video.signal.factory.m noo;
    protected View o00;
    protected ImageView o0m;
    protected WindVaneWebView o0n;
    protected RelativeLayout o0o;
    protected String om0;
    boolean omm;
    Handler omo;
    protected Handler oo0;
    protected boolean oom;
    protected boolean oon;
    protected String ooo;

    /* renamed from: com.thinkup.expressad.video.module.TUH5EndCardView$1 */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 100) {
                return;
            }
            if (TUH5EndCardView.this.mn0) {
                TUH5EndCardView.this.oo.o(122, "");
            }
            TUH5EndCardView.this.oo.o(103, "");
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUH5EndCardView$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TUH5EndCardView.this.onCloseViewClick();
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUH5EndCardView$3 */
    public class AnonymousClass3 extends com.thinkup.expressad.atsignalcommon.m.m {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void loadingResourceStatus(WebView webView, int i) {
            super.loadingResourceStatus(webView, i);
            TUH5EndCardView.this.mmo = i;
            if (TUH5EndCardView.this.mm0) {
                return;
            }
            TUH5EndCardView.o0(TUH5EndCardView.this);
            if (i == 1) {
                TUH5EndCardView.this.reportRenderResult("success", 4);
            } else {
                TUH5EndCardView.this.oo.o(127, "");
                TUH5EndCardView.this.reportRenderResult("failed", 6);
            }
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (TUH5EndCardView.this.oon) {
                return;
            }
            TUH5EndCardView tUH5EndCardView = TUH5EndCardView.this;
            boolean z = tUH5EndCardView.oom;
            tUH5EndCardView.oom = true;
            tUH5EndCardView.oo.o(100, "");
            TUH5EndCardView.this.oo.o(120, "");
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            TUH5EndCardView tUH5EndCardView = TUH5EndCardView.this;
            if (tUH5EndCardView.oon) {
                return;
            }
            tUH5EndCardView.oo.o(118, "onReceivedError " + i + str);
            TUH5EndCardView.this.reportRenderResult(str, 3);
            TUH5EndCardView.this.oo.o(127, "");
            TUH5EndCardView.this.oo.o(129, "");
            TUH5EndCardView.this.oon = true;
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onRenderProcessGone(WebView webView) {
            super.onRenderProcessGone(webView);
            TUH5EndCardView.this.setCloseVisible(0);
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void readyState(WebView webView, int i) {
            super.readyState(webView, i);
            TUH5EndCardView tUH5EndCardView = TUH5EndCardView.this;
            boolean z = tUH5EndCardView.oon;
            tUH5EndCardView.mmo = i;
            if (TUH5EndCardView.this.oon) {
                return;
            }
            TUH5EndCardView.o(TUH5EndCardView.this, System.currentTimeMillis() - TUH5EndCardView.this.mmm);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUH5EndCardView$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            String string;
            try {
                try {
                    TUH5EndCardView.this.o0n.getLocationOnScreen(new int[2]);
                    JSONObject jSONObject = new JSONObject();
                    Context contextOn = o0n.m().on();
                    if (contextOn != null) {
                        jSONObject.put("startX", oom.o(contextOn, r3[0]));
                        jSONObject.put("startY", oom.o(contextOn, r3[1]));
                        jSONObject.put(com.thinkup.expressad.foundation.on.o.mmm0, oom.n(contextOn));
                    }
                    string = jSONObject.toString();
                } catch (Throwable th) {
                    th.getMessage();
                    string = "";
                }
                String strEncodeToString = Base64.encodeToString(string.toString().getBytes(), 2);
                com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                com.thinkup.core.express.o0.o.o((WebView) TUH5EndCardView.this.o0n, TUH5EndCardView.nn, strEncodeToString);
                TUH5EndCardView.this.oo.o(109, "");
                TUH5EndCardView.on(TUH5EndCardView.this);
                TUH5EndCardView.this.startCounterEndCardShowTimer();
                if (!TextUtils.isEmpty(TUH5EndCardView.this.no0)) {
                    com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                    TUH5EndCardView tUH5EndCardView = TUH5EndCardView.this;
                    com.thinkup.core.express.o0.o.o((WebView) tUH5EndCardView.o0n, "oncutoutfetched", Base64.encodeToString(tUH5EndCardView.no0.getBytes(), 0));
                }
                TUH5EndCardView.mo(TUH5EndCardView.this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUH5EndCardView$5 */
    public class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUH5EndCardView.this.m0m.setVisibility(0);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUH5EndCardView$6 */
    public class AnonymousClass6 implements com.thinkup.expressad.foundation.om.o {
        public AnonymousClass6() {
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void m() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o((WebView) TUH5EndCardView.this.o0n, BaseAbsFeedBackForH5.m, strEncodeToString);
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void n() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o((WebView) TUH5EndCardView.this.o0n, BaseAbsFeedBackForH5.m, strEncodeToString);
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void o() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o((WebView) TUH5EndCardView.this.o0n, BaseAbsFeedBackForH5.m, strEncodeToString);
        }
    }

    public class m implements Runnable {
        private TUH5EndCardView m;

        public m(TUH5EndCardView tUH5EndCardView) {
            this.m = tUH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUH5EndCardView tUH5EndCardView = this.m;
            if (tUH5EndCardView == null || tUH5EndCardView.mm0) {
                return;
            }
            TUH5EndCardView.o0(this.m);
            this.m.oom = false;
            TUH5EndCardView.this.reportRenderResult("timeout", 5);
            this.m.oo.o(127, "");
        }
    }

    public static class n implements Runnable {
        private int m;
        private TUH5EndCardView o;

        public n(TUH5EndCardView tUH5EndCardView, int i) {
            this.o = tUH5EndCardView;
            this.m = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUH5EndCardView tUH5EndCardView = this.o;
            if (tUH5EndCardView == null || tUH5EndCardView.m == null) {
                return;
            }
            try {
                if (tUH5EndCardView.mon) {
                    return;
                }
                TUH5EndCardView.nm(this.o);
                if (omo.m(this.o.m.mo0())) {
                    this.o.m.mo0().contains(".zip");
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public class o implements Runnable {
        private TUH5EndCardView m;

        public o(TUH5EndCardView tUH5EndCardView) {
            this.m = tUH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() throws InterruptedException {
            Handler handler;
            try {
                Thread.sleep(300L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            TUH5EndCardView tUH5EndCardView = this.m;
            if (tUH5EndCardView == null || (handler = tUH5EndCardView.omo) == null) {
                return;
            }
            handler.sendEmptyMessage(100);
        }
    }

    public class o0 implements Runnable {
        private TUH5EndCardView m;

        public o0(TUH5EndCardView tUH5EndCardView) {
            this.m = tUH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUH5EndCardView tUH5EndCardView = this.m;
            if (tUH5EndCardView != null) {
                TUH5EndCardView.oo(tUH5EndCardView);
            }
        }
    }

    public class om implements Runnable {
        private TUH5EndCardView m;

        public om(TUH5EndCardView tUH5EndCardView) {
            this.m = tUH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUH5EndCardView tUH5EndCardView = this.m;
            if (tUH5EndCardView != null) {
                if (!tUH5EndCardView.n0m) {
                    TUH5EndCardView.this.setCloseVisible(0);
                }
                TUH5EndCardView.n0(this.m);
            }
        }
    }

    public class oo implements Runnable {
        private TUH5EndCardView m;

        public oo(TUH5EndCardView tUH5EndCardView) {
            this.m = tUH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUH5EndCardView tUH5EndCardView = this.m;
            if (tUH5EndCardView != null) {
                TUH5EndCardView.om(tUH5EndCardView);
            }
        }
    }

    public TUH5EndCardView(Context context) {
        super(context);
        this.m0n = false;
        this.oo0 = new Handler();
        this.oom = false;
        this.oon = false;
        this.mo0 = false;
        this.moo = 1;
        this.mom = 1;
        this.mon = false;
        this.mm0 = false;
        this.mmo = 1;
        this.mmm = 0L;
        this.mn0 = false;
        this.mno = false;
        this.mnm = false;
        this.mnn = false;
        this.n00 = false;
        this.n0o = false;
        this.n0m = false;
        this.n0n = false;
        this.no0 = "";
        this.omo = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.expressad.video.module.TUH5EndCardView.1
            public AnonymousClass1(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what != 100) {
                    return;
                }
                if (TUH5EndCardView.this.mn0) {
                    TUH5EndCardView.this.oo.o(122, "");
                }
                TUH5EndCardView.this.oo.o(103, "");
            }
        };
        this.nom = false;
        this.non = false;
        this.omm = false;
    }

    private static void mn() {
    }

    private void mo() {
        try {
            if (com.thinkup.expressad.foundation.om.m.o().m()) {
                com.thinkup.expressad.foundation.om.m.o().n(this.om0 + "_1");
                FeedBackButton feedBackButtonM = com.thinkup.expressad.foundation.om.m.o().m(this.om0 + "_2");
                this.m0m = feedBackButtonM;
                if (feedBackButtonM != null) {
                    ViewGroup viewGroup = (ViewGroup) feedBackButtonM.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(this.m0m);
                    }
                    this.o0o.addView(this.m0m);
                    this.o0o.postDelayed(new AnonymousClass5(), 200L);
                }
                this.m.n0(this.om0);
                com.thinkup.expressad.foundation.om.m.o().o(this.om0 + "_2", this.m);
                com.thinkup.expressad.foundation.om.m.o().o(this.om0 + "_2", new AnonymousClass6());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ boolean n0(TUH5EndCardView tUH5EndCardView) {
        tUH5EndCardView.mno = true;
        return true;
    }

    public static /* synthetic */ boolean nm(TUH5EndCardView tUH5EndCardView) {
        tUH5EndCardView.mon = true;
        return true;
    }

    public static /* synthetic */ boolean o0(TUH5EndCardView tUH5EndCardView) {
        tUH5EndCardView.mm0 = true;
        return true;
    }

    public static /* synthetic */ boolean om(TUH5EndCardView tUH5EndCardView) {
        tUH5EndCardView.n0o = true;
        return true;
    }

    private void on() {
        if (this.nom || this.mnm) {
            return;
        }
        this.nom = true;
        int i = this.moo;
        if (i == 0) {
            this.n00 = true;
            return;
        }
        this.n00 = false;
        if (i >= 0) {
            this.oo0.postDelayed(new o0(this), this.moo * 1000);
        }
    }

    public static /* synthetic */ boolean oo(TUH5EndCardView tUH5EndCardView) {
        tUH5EndCardView.n00 = true;
        return true;
    }

    public boolean canBackPress() {
        ImageView imageView = this.o0m;
        return imageView != null && imageView.getVisibility() == 0;
    }

    @Override // com.thinkup.core.express.m.m
    public void close() {
        try {
            onCloseViewClick();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void defaultShow() {
        super.defaultShow();
    }

    public void excuteEndCardShowTask(int i) {
        this.oo0.postDelayed(new n(this, i), i * 1000);
    }

    public void excuteTask() {
        if (this.mo0 || this.moo < 0) {
            return;
        }
        this.oo0.postDelayed(new om(this), this.moo * 1000);
    }

    public void executeEndCardShow(int i) {
        this.oo0.postDelayed(new m(this), i * 1000);
    }

    @Override // com.thinkup.core.express.m.m
    public void expand(String str, boolean z) {
    }

    @Override // com.thinkup.expressad.atsignalcommon.mraid.IMraidJSBridge
    public com.thinkup.expressad.foundation.o0.o0 getMraidCampaign() {
        return this.m;
    }

    @Override // com.thinkup.expressad.video.signal.m0, com.thinkup.expressad.video.signal.oo
    public void handlerPlayableException(String str) {
        if (this.oon) {
            return;
        }
        this.oon = true;
        this.oom = false;
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void init(Context context) {
        int iFindLayout = findLayout(omn);
        if (iFindLayout >= 0) {
            View viewInflate = this.n.inflate(iFindLayout, (ViewGroup) null);
            this.o00 = viewInflate;
            try {
                this.o0m = (ImageView) viewInflate.findViewById(findID("thinkup_windwv_close"));
                this.o0o = (RelativeLayout) viewInflate.findViewById(findID("thinkup_windwv_content_rl"));
                this.o0n = new WindVaneWebView(getContext());
                this.o0n.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                this.o0o.addView(this.o0n);
                this.om = isNotNULL(this.o0m, this.o0n);
            } catch (Exception unused) {
                this.om = false;
            }
            addView(this.o00, m());
            n();
            oo();
        }
    }

    @Override // com.thinkup.expressad.video.signal.m0
    public void install(com.thinkup.expressad.foundation.o0.o0 o0Var) {
    }

    public boolean isLoadSuccess() {
        return this.oom;
    }

    public boolean isPlayable() {
        return this.mo0;
    }

    @Override // com.thinkup.expressad.video.signal.m0
    public void notifyCloseBtn(int i) {
        if (i == 0) {
            this.mnm = true;
        } else {
            if (i != 1) {
                return;
            }
            this.mnn = true;
        }
    }

    public void onBackPress() {
        boolean z;
        if (this.mno || (((z = this.mnm) && this.mnn) || (!(z || !this.n00 || this.omm) || (!z && this.n0o && this.omm)))) {
            onCloseViewClick();
        }
    }

    public void onCloseViewClick() {
        try {
            if (this.o0n != null) {
                com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                com.thinkup.core.express.o0.o.o((WebView) this.o0n, "onSystemDestory", "");
                new Thread(new o(this)).start();
            } else {
                com.thinkup.expressad.video.module.o.o oVar = this.oo;
                if (oVar != null) {
                    oVar.o(103, "");
                    this.oo.o(119, "webview is null when closing webview");
                }
            }
        } catch (Exception e) {
            com.thinkup.expressad.video.module.o.o oVar2 = this.oo;
            if (oVar2 != null) {
                oVar2.o(103, "");
                this.oo.o(119, "close webview exception" + e.getMessage());
            }
            e.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void onSelfConfigurationChanged(Configuration configuration) throws JSONException {
        super.onSelfConfigurationChanged(configuration);
        orientation(configuration);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0 || this.n0n) {
            return;
        }
        this.n0n = true;
        setFocusableInTouchMode(true);
        requestFocus();
        requestFocusFromTouch();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.m;
        if (o0Var == null || !o0Var.m0n()) {
            return;
        }
        if (z) {
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(this.o0n, "true");
        } else {
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(this.o0n, "false");
        }
    }

    @Override // com.thinkup.core.express.m.m
    public void open(String str) {
        try {
            String strNmm = this.m.nmm();
            if (!TextUtils.isEmpty(str)) {
                this.m.o00(str);
            }
            new com.thinkup.expressad.m.o(getContext(), this.om0);
            this.m.o00(strNmm);
            this.oo.o(126, "");
        } catch (Exception e) {
            try {
                e.getMessage();
            } catch (Exception e2) {
                e2.getMessage();
            }
        }
    }

    @Override // com.thinkup.expressad.video.signal.m0
    public void orientation(Configuration configuration) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put("orientation", ono);
            } else {
                jSONObject.put("orientation", on0);
            }
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o((WebView) this.o0n, "orientation", strEncodeToString);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0102 A[Catch: all -> 0x00ac, TryCatch #0 {all -> 0x00ac, blocks: (B:86:0x0075, B:88:0x0097, B:90:0x009d, B:93:0x00a5, B:98:0x00af, B:100:0x00b7, B:102:0x00bf, B:104:0x00c2, B:106:0x00c6, B:108:0x00ce, B:110:0x00d6, B:112:0x00dc, B:114:0x00e3, B:122:0x0102, B:123:0x0106, B:115:0x00ef, B:117:0x00f4, B:119:0x00fa), top: B:133:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0106 A[Catch: all -> 0x00ac, TRY_LEAVE, TryCatch #0 {all -> 0x00ac, blocks: (B:86:0x0075, B:88:0x0097, B:90:0x009d, B:93:0x00a5, B:98:0x00af, B:100:0x00b7, B:102:0x00bf, B:104:0x00c2, B:106:0x00c6, B:108:0x00ce, B:110:0x00d6, B:112:0x00dc, B:114:0x00e3, B:122:0x0102, B:123:0x0106, B:115:0x00ef, B:117:0x00f4, B:119:0x00fa), top: B:133:0x0075 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void preLoadData(com.thinkup.expressad.video.signal.factory.m r10) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.module.TUH5EndCardView.preLoadData(com.thinkup.expressad.video.signal.factory.m):void");
    }

    @Override // com.thinkup.expressad.video.signal.m0, com.thinkup.expressad.video.signal.oo
    public void readyStatus(int i) {
    }

    public void release() {
        Handler handler = this.oo0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.oo0 = null;
        }
        Handler handler2 = this.omo;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.omo = null;
        }
        this.o0o.removeAllViews();
        this.o0n.release();
        this.o0n = null;
    }

    public void reportRenderResult(String str, int i) {
    }

    public void setCloseDelayShowTime(int i) {
        this.moo = i;
    }

    public void setCloseVisible(int i) {
        if (this.om) {
            this.o0m.setVisibility(i);
        }
    }

    public void setCloseVisibleForMraid(int i) {
        if (this.om) {
            this.n0m = true;
            if (i == 4) {
                this.o0m.setImageDrawable(new ColorDrawable(16711680));
            } else {
                this.o0m.setImageResource(findDrawable("thinkup_reward_close"));
            }
            this.o0m.setVisibility(0);
        }
    }

    public void setError(boolean z) {
        this.oon = z;
    }

    public void setHtmlSource(String str) {
        this.ooo = str;
    }

    public void setLoadPlayable(boolean z) {
        this.omm = z;
    }

    public void setNotchValue(String str, int i, int i2, int i3, int i4) {
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.m;
        if (o0Var == null || o0Var.oo() == 2) {
            return;
        }
        this.no0 = str;
        String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o0m.getLayoutParams();
        int iM = oom.m(getContext(), 20.0f);
        layoutParams.setMargins(i + iM, i3 + iM, i2 + iM, i4 + iM);
        this.o0m.setLayoutParams(layoutParams);
    }

    public void setPlayCloseBtnTm(int i) {
        this.mom = i;
    }

    public void setUnitId(String str) {
        this.om0 = str;
    }

    public void startCounterEndCardShowTimer() {
        try {
            String strMo0 = this.m.mo0();
            if (omo.m(strMo0) && strMo0.contains("wfl=1")) {
                String[] strArrSplit = strMo0.split("&");
                int iO = 15;
                if (strArrSplit != null && strArrSplit.length > 0) {
                    for (String str : strArrSplit) {
                        if (omo.m(str) && str.contains("timeout") && str.split("=") != null && str.split("=").length > 0) {
                            iO = oom.o((Object) str.split("=")[1]);
                        }
                    }
                }
                executeEndCardShow(iO);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.m0
    public void toggleCloseBtn(int i) {
        int visibility = this.o0m.getVisibility();
        if (i == 1) {
            this.mno = true;
            visibility = 0;
        } else if (i == 2) {
            this.mno = false;
            if (this.omm) {
                if (!this.non && !this.mnm) {
                    this.non = true;
                    int i2 = this.mom;
                    if (i2 == 0) {
                        this.n0o = true;
                    } else {
                        this.n0o = false;
                        if (i2 >= 0) {
                            this.oo0.postDelayed(new oo(this), this.mom * 1000);
                        }
                    }
                }
            } else if (!this.nom && !this.mnm) {
                this.nom = true;
                int i3 = this.moo;
                if (i3 == 0) {
                    this.n00 = true;
                } else {
                    this.n00 = false;
                    if (i3 >= 0) {
                        this.oo0.postDelayed(new o0(this), this.moo * 1000);
                    }
                }
            }
            visibility = 8;
        }
        setCloseVisible(visibility);
    }

    @Override // com.thinkup.core.express.m.m
    public void unload() {
        close();
    }

    @Override // com.thinkup.core.express.m.m
    public void useCustomClose(boolean z) {
        try {
            setCloseVisibleForMraid(z ? 4 : 0);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void volumeChange(double d) {
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(this.o0n, d);
    }

    public void webviewshow() {
        WindVaneWebView windVaneWebView = this.o0n;
        if (windVaneWebView != null) {
            windVaneWebView.post(new Runnable() { // from class: com.thinkup.expressad.video.module.TUH5EndCardView.4
                public AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    try {
                        try {
                            TUH5EndCardView.this.o0n.getLocationOnScreen(new int[2]);
                            JSONObject jSONObject = new JSONObject();
                            Context contextOn = o0n.m().on();
                            if (contextOn != null) {
                                jSONObject.put("startX", oom.o(contextOn, r3[0]));
                                jSONObject.put("startY", oom.o(contextOn, r3[1]));
                                jSONObject.put(com.thinkup.expressad.foundation.on.o.mmm0, oom.n(contextOn));
                            }
                            string = jSONObject.toString();
                        } catch (Throwable th) {
                            th.getMessage();
                            string = "";
                        }
                        String strEncodeToString = Base64.encodeToString(string.toString().getBytes(), 2);
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUH5EndCardView.this.o0n, TUH5EndCardView.nn, strEncodeToString);
                        TUH5EndCardView.this.oo.o(109, "");
                        TUH5EndCardView.on(TUH5EndCardView.this);
                        TUH5EndCardView.this.startCounterEndCardShowTimer();
                        if (!TextUtils.isEmpty(TUH5EndCardView.this.no0)) {
                            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                            TUH5EndCardView tUH5EndCardView = TUH5EndCardView.this;
                            com.thinkup.core.express.o0.o.o((WebView) tUH5EndCardView.o0n, "oncutoutfetched", Base64.encodeToString(tUH5EndCardView.no0.getBytes(), 0));
                        }
                        TUH5EndCardView.mo(TUH5EndCardView.this);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    private void m0() {
        if (this.non || this.mnm) {
            return;
        }
        this.non = true;
        int i = this.mom;
        if (i == 0) {
            this.n0o = true;
            return;
        }
        this.n0o = false;
        if (i >= 0) {
            this.oo0.postDelayed(new oo(this), this.mom * 1000);
        }
    }

    private void mm() throws JSONException {
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.m;
        if (o0Var == null || !o0Var.m0n()) {
            return;
        }
        int i = getResources().getConfiguration().orientation;
        String str = AdError.UNDEFINED_DOMAIN;
        if (i != 0) {
            if (i == 1) {
                str = on0;
            } else if (i == 2) {
                str = ono;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("orientation", str);
            jSONObject.put("locked", "true");
        } catch (Exception e) {
            e.printStackTrace();
        }
        HashMap map = new HashMap();
        map.put(com.thinkup.core.express.m.o.o, "Interstitial");
        map.put("state", "default");
        map.put(com.thinkup.core.express.m.o.n, "true");
        map.put(com.thinkup.core.express.m.o.o0, jSONObject);
        if (getContext() instanceof Activity) {
            float fOm = nm.om(getContext());
            float fOn = nm.on(getContext());
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            float f = displayMetrics.widthPixels;
            float f2 = displayMetrics.heightPixels;
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(this.o0n, fOm, fOn);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.n(this.o0n, f, f2);
        }
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(this.o0n, r0.getLeft(), this.o0n.getTop(), this.o0n.getWidth(), this.o0n.getHeight());
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.m(this.o0n, r0.getLeft(), this.o0n.getTop(), this.o0n.getWidth(), this.o0n.getHeight());
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(this.o0n, map);
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(this.o0n, com.thinkup.core.express.m.n.o);
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(this.o0n);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void om() {
        /*
            r7 = this;
            java.lang.String r0 = "wfr=1"
            java.lang.String r1 = "="
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L3b
            r7.mmm = r2     // Catch: java.lang.Throwable -> L3b
            com.thinkup.expressad.foundation.o0.o0 r2 = r7.m     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = r2.mo0()     // Catch: java.lang.Throwable -> L3b
            com.thinkup.expressad.videocommon.oo.n r3 = com.thinkup.expressad.videocommon.oo.n.o()     // Catch: java.lang.Throwable -> L3b
            com.thinkup.expressad.foundation.m.m r4 = com.thinkup.expressad.foundation.m.m.n()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r4 = r4.om()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r5 = r7.om0     // Catch: java.lang.Throwable -> L3b
            com.thinkup.expressad.videocommon.oo.o0 r3 = r3.o(r4, r5)     // Catch: java.lang.Throwable -> L3b
            boolean r4 = r7.mo0     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L97
            boolean r4 = com.thinkup.expressad.foundation.m0.omo.m(r2)     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L97
            boolean r4 = r2.contains(r0)     // Catch: java.lang.Throwable -> L3b
            if (r4 != 0) goto L3d
            if (r3 == 0) goto L97
            int r4 = r3.nn()     // Catch: java.lang.Throwable -> L3b
            if (r4 <= 0) goto L97
            goto L3d
        L3b:
            r0 = move-exception
            goto L98
        L3d:
            boolean r0 = r2.contains(r0)     // Catch: java.lang.Throwable -> L3b
            r4 = 20
            if (r0 == 0) goto L80
            java.lang.String r0 = "&"
            java.lang.String[] r0 = r2.split(r0)     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L8d
            int r2 = r0.length     // Catch: java.lang.Throwable -> L3b
            if (r2 <= 0) goto L8d
            int r2 = r0.length     // Catch: java.lang.Throwable -> L3b
            r3 = 0
        L52:
            if (r3 >= r2) goto L8d
            r5 = r0[r3]     // Catch: java.lang.Throwable -> L3b
            boolean r6 = com.thinkup.expressad.foundation.m0.omo.m(r5)     // Catch: java.lang.Throwable -> L3b
            if (r6 == 0) goto L7d
            java.lang.String r6 = "to"
            boolean r6 = r5.contains(r6)     // Catch: java.lang.Throwable -> L3b
            if (r6 == 0) goto L7d
            java.lang.String[] r6 = r5.split(r1)     // Catch: java.lang.Throwable -> L3b
            if (r6 == 0) goto L7d
            java.lang.String[] r6 = r5.split(r1)     // Catch: java.lang.Throwable -> L3b
            int r6 = r6.length     // Catch: java.lang.Throwable -> L3b
            if (r6 <= 0) goto L7d
            java.lang.String[] r0 = r5.split(r1)     // Catch: java.lang.Throwable -> L3b
            r1 = 1
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L3b
            int r0 = com.thinkup.expressad.foundation.m0.oom.o(r0)     // Catch: java.lang.Throwable -> L3b
            goto L8e
        L7d:
            int r3 = r3 + 1
            goto L52
        L80:
            if (r3 == 0) goto L8d
            int r0 = r3.nn()     // Catch: java.lang.Throwable -> L3b
            if (r0 <= 0) goto L8d
            int r0 = r3.nn()     // Catch: java.lang.Throwable -> L3b
            goto L8e
        L8d:
            r0 = r4
        L8e:
            if (r0 < 0) goto L94
            r7.excuteEndCardShowTask(r0)     // Catch: java.lang.Throwable -> L3b
            return
        L94:
            r7.excuteEndCardShowTask(r4)     // Catch: java.lang.Throwable -> L3b
        L97:
            return
        L98:
            r0.getMessage()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.module.TUH5EndCardView.om():void");
    }

    public RelativeLayout.LayoutParams m() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public final void n() {
        super.n();
        if (this.om) {
            this.o0m.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUH5EndCardView.2
                public AnonymousClass2() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TUH5EndCardView.this.onCloseViewClick();
                }
            });
        }
    }

    public void oo() {
        if (this.om) {
            setMatchParent();
        }
    }

    public String o() {
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.m;
        if (o0Var != null) {
            this.mn0 = true;
            if (o0Var.m0n()) {
                this.mo0 = false;
                String strM0m = this.m.m0m();
                if (!TextUtils.isEmpty(strM0m)) {
                    File file = new File(strM0m);
                    try {
                        if (file.exists() && file.isFile() && file.canRead()) {
                            return "file:////".concat(String.valueOf(strM0m));
                        }
                        return this.m.mmn();
                    } catch (Throwable th) {
                        if (com.thinkup.expressad.m.o) {
                            th.printStackTrace();
                        }
                        return strM0m;
                    }
                }
                return this.m.mmn();
            }
            String strMo0 = this.m.mo0();
            if (!omo.o(strMo0)) {
                this.mo0 = true;
                String strM = on.o().m(strMo0);
                if (TextUtils.isEmpty(strM)) {
                    try {
                        String path = Uri.parse(strMo0).getPath();
                        if (!TextUtils.isEmpty(path) && path.toLowerCase().endsWith(".zip")) {
                            String strMmn = this.m.mmn();
                            if (TextUtils.isEmpty(strMmn)) {
                                return null;
                            }
                            this.mo0 = false;
                            excuteTask();
                            return strMmn;
                        }
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                    return strMo0 + "&native_adtype=" + this.m.om0();
                }
                return strM + "&native_adtype=" + this.m.om0();
            }
            this.mo0 = false;
            return this.m.mmn();
        }
        this.mn0 = false;
        return null;
    }

    public static /* synthetic */ void on(TUH5EndCardView tUH5EndCardView) throws JSONException {
        com.thinkup.expressad.foundation.o0.o0 o0Var = tUH5EndCardView.m;
        if (o0Var == null || !o0Var.m0n()) {
            return;
        }
        int i = tUH5EndCardView.getResources().getConfiguration().orientation;
        String str = AdError.UNDEFINED_DOMAIN;
        if (i != 0) {
            if (i == 1) {
                str = on0;
            } else if (i == 2) {
                str = ono;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("orientation", str);
            jSONObject.put("locked", "true");
        } catch (Exception e) {
            e.printStackTrace();
        }
        HashMap map = new HashMap();
        map.put(com.thinkup.core.express.m.o.o, "Interstitial");
        map.put("state", "default");
        map.put(com.thinkup.core.express.m.o.n, "true");
        map.put(com.thinkup.core.express.m.o.o0, jSONObject);
        if (tUH5EndCardView.getContext() instanceof Activity) {
            float fOm = nm.om(tUH5EndCardView.getContext());
            float fOn = nm.on(tUH5EndCardView.getContext());
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) tUH5EndCardView.getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            float f = displayMetrics.widthPixels;
            float f2 = displayMetrics.heightPixels;
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(tUH5EndCardView.o0n, fOm, fOn);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.n(tUH5EndCardView.o0n, f, f2);
        }
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(tUH5EndCardView.o0n, r0.getLeft(), tUH5EndCardView.o0n.getTop(), tUH5EndCardView.o0n.getWidth(), tUH5EndCardView.o0n.getHeight());
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.m(tUH5EndCardView.o0n, r0.getLeft(), tUH5EndCardView.o0n.getTop(), tUH5EndCardView.o0n.getWidth(), tUH5EndCardView.o0n.getHeight());
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(tUH5EndCardView.o0n, map);
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(tUH5EndCardView.o0n, com.thinkup.core.express.m.n.o);
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(tUH5EndCardView.o0n);
    }

    public static /* synthetic */ void mo(TUH5EndCardView tUH5EndCardView) {
        try {
            if (com.thinkup.expressad.foundation.om.m.o().m()) {
                com.thinkup.expressad.foundation.om.m.o().n(tUH5EndCardView.om0 + "_1");
                FeedBackButton feedBackButtonM = com.thinkup.expressad.foundation.om.m.o().m(tUH5EndCardView.om0 + "_2");
                tUH5EndCardView.m0m = feedBackButtonM;
                if (feedBackButtonM != null) {
                    ViewGroup viewGroup = (ViewGroup) feedBackButtonM.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(tUH5EndCardView.m0m);
                    }
                    tUH5EndCardView.o0o.addView(tUH5EndCardView.m0m);
                    tUH5EndCardView.o0o.postDelayed(tUH5EndCardView.new AnonymousClass5(), 200L);
                }
                tUH5EndCardView.m.n0(tUH5EndCardView.om0);
                com.thinkup.expressad.foundation.om.m.o().o(tUH5EndCardView.om0 + "_2", tUH5EndCardView.m);
                com.thinkup.expressad.foundation.om.m.o().o(tUH5EndCardView.om0 + "_2", tUH5EndCardView.new AnonymousClass6());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TUH5EndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m0n = false;
        this.oo0 = new Handler();
        this.oom = false;
        this.oon = false;
        this.mo0 = false;
        this.moo = 1;
        this.mom = 1;
        this.mon = false;
        this.mm0 = false;
        this.mmo = 1;
        this.mmm = 0L;
        this.mn0 = false;
        this.mno = false;
        this.mnm = false;
        this.mnn = false;
        this.n00 = false;
        this.n0o = false;
        this.n0m = false;
        this.n0n = false;
        this.no0 = "";
        this.omo = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.expressad.video.module.TUH5EndCardView.1
            public AnonymousClass1(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what != 100) {
                    return;
                }
                if (TUH5EndCardView.this.mn0) {
                    TUH5EndCardView.this.oo.o(122, "");
                }
                TUH5EndCardView.this.oo.o(103, "");
            }
        };
        this.nom = false;
        this.non = false;
        this.omm = false;
    }

    private boolean o(View view) {
        this.o0m = (ImageView) view.findViewById(findID("thinkup_windwv_close"));
        this.o0o = (RelativeLayout) view.findViewById(findID("thinkup_windwv_content_rl"));
        this.o0n = new WindVaneWebView(getContext());
        this.o0n.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.o0o.addView(this.o0n);
        return isNotNULL(this.o0m, this.o0n);
    }

    private void o(long j, boolean z) {
        try {
            if (this.mon) {
                return;
            }
            this.mon = true;
            if (omo.m(this.m.mo0())) {
                this.m.mo0().contains(".zip");
            }
            this.m.mo0();
            this.m.on00();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void o(String str) {
        try {
            String strNmm = this.m.nmm();
            if (!TextUtils.isEmpty(str)) {
                this.m.o00(str);
            }
            new com.thinkup.expressad.m.o(getContext(), this.om0);
            this.m.o00(strNmm);
            this.oo.o(126, "");
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static /* synthetic */ void o(TUH5EndCardView tUH5EndCardView, long j) {
        try {
            if (tUH5EndCardView.mon) {
                return;
            }
            tUH5EndCardView.mon = true;
            if (omo.m(tUH5EndCardView.m.mo0())) {
                tUH5EndCardView.m.mo0().contains(".zip");
            }
            tUH5EndCardView.m.mo0();
            tUH5EndCardView.m.on00();
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
