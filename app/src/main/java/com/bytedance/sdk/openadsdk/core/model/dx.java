package com.bytedance.sdk.openadsdk.core.model;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.hm.gff;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes4.dex */
public class dx implements Handler.Callback {
    RelativeLayout bh;
    private FrameLayout bx;
    private final Activity ci;
    private Handler ckl;
    private ILoader deg;
    ObjectAnimator dgx;
    private com.bytedance.sdk.openadsdk.core.widget.rmu dx;
    private boolean ei;
    private com.bytedance.sdk.openadsdk.core.bh.hm fe;
    private com.bytedance.sdk.openadsdk.common.hm fqt;
    private int fsb;
    ImageView fxn;
    private LinearLayout.LayoutParams gaw;
    TextView gff;
    private long ggo;
    ValueAnimator hie;
    FrameLayout hm;
    private final boolean ig;
    private final View ij;
    private final com.bytedance.sdk.openadsdk.core.rlu.hm.kg ils;
    private com.bytedance.sdk.openadsdk.core.ils iwp;
    private TextView je;
    ObjectAnimator jq;
    private com.bytedance.sdk.component.jq.bh jz;
    private View ke;
    private com.bytedance.sdk.openadsdk.core.widget.fxn.rb kee;
    FrameLayout kg;
    private int kwc;
    private FrameLayout kwn;
    private com.bytedance.sdk.openadsdk.core.jq.dx ln;
    private ImageView mve;
    gff.fxn mvp;
    private ValueAnimator ncz;
    private String ps;
    private com.bytedance.sdk.openadsdk.hm.mvp qhf;
    private com.bytedance.sdk.openadsdk.core.bh.tw qn;
    View rb;
    com.bytedance.sdk.openadsdk.core.gff.fxn rlu;
    private View rmu;
    private kg rns;
    private String rz;

    /* renamed from: sg */
    final jz f20133sg;
    private com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh swx;
    FrameLayout tw;
    private TextView ud;
    private com.bytedance.sdk.openadsdk.common.mvp uhw;
    private TextView ums;
    private com.bytedance.sdk.openadsdk.core.widget.rmu uws;
    private boolean wc;
    private View xdg;
    private int yws;
    private View zn;
    com.bytedance.sdk.openadsdk.core.gff.kg zu;
    private AtomicBoolean zz;
    private final AtomicBoolean ax = new AtomicBoolean(false);
    private final AtomicBoolean zk = new AtomicBoolean(false);
    private volatile int np = 0;
    private volatile int pjf = 0;
    private volatile int xtn = 0;
    private float hb = -1.0f;
    private final AtomicBoolean vts = new AtomicBoolean(false);
    private long afz = -1;
    private final AtomicBoolean bfa = new AtomicBoolean(false);
    private long bgy = 0;

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$1 */
    public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.core.gff.kg {
        final /* synthetic */ jz fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, jz jzVar, String str, int i, boolean z, jz jzVar2) {
            super(context, jzVar, str, i, z);
            jzVar = jzVar2;
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.kg
        public boolean fxn(mvp mvpVar, Map<String, Object> map) {
            if (dx.hie(jzVar) && dx.this.kee != null) {
                dx.this.kee.fxn(mvpVar);
                dx.this.kee.fxn(map);
                if (dx.jq(dx.this.f20133sg) || dx.this.ei) {
                    return true;
                }
            }
            return super.fxn(mvpVar, map);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$10 */
    public class AnonymousClass10 implements Runnable {

        /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$10$1 */
        public class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
            public AnonymousClass1() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (dx.this.zn != null) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dx.this.zn.getLayoutParams();
                    layoutParams.weight = fFloatValue;
                    dx.this.zn.setLayoutParams(layoutParams);
                }
            }
        }

        public AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dx.this.ncz = ValueAnimator.ofFloat(1.0f, 0.0f);
            dx.this.ncz.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.10.1
                public AnonymousClass1() {
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (dx.this.zn != null) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dx.this.zn.getLayoutParams();
                        layoutParams.weight = fFloatValue;
                        dx.this.zn.setLayoutParams(layoutParams);
                    }
                }
            });
            dx.this.ncz.setDuration(500L);
            dx.this.ncz.start();
            if (dx.this.ke != null) {
                dx.this.ke.setVisibility(8);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$11 */
    public class AnonymousClass11 implements Runnable {
        public AnonymousClass11() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (dx.this.ax.get()) {
                return;
            }
            dx dxVar = dx.this;
            com.bytedance.sdk.openadsdk.hm.gff.fxn(dxVar.f20133sg, dxVar.rz, System.currentTimeMillis() - dx.this.ggo, false);
            dx.this.ckl();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$12 */
    public class AnonymousClass12 extends com.bytedance.sdk.openadsdk.core.widget.fxn.rb {
        public AnonymousClass12(Context context, com.bytedance.sdk.openadsdk.core.ils ilsVar, String str, com.bytedance.sdk.openadsdk.common.hm hmVar, com.bytedance.sdk.openadsdk.hm.mvp mvpVar, boolean z) {
            super(context, ilsVar, str, hmVar, mvpVar, z);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            dx.this.rlu();
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            dx.this.ils.rmu();
            dx.this.ggo = System.currentTimeMillis();
            if (!dx.kg(dx.this.f20133sg) || dx.this.ckl == null || jz.rb(dx.this.f20133sg)) {
                return;
            }
            dx.this.ckl.sendEmptyMessageDelayed(101, 2000L);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            String strHm = com.bytedance.sdk.openadsdk.core.widget.fxn.rb.hm(str2);
            boolean z = false;
            if (this.bh != null) {
                this.bh.fxn(webView, i, str, str2, com.bytedance.sdk.openadsdk.core.widget.fxn.rb.hm(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
            }
            boolean z2 = strHm != null && strHm.startsWith("image");
            if (strHm != null && strHm.startsWith(TTVideoEngineInterface.FORMAT_TYPE_MP4)) {
                z = true;
            }
            if (z2 || z || dx.this.ax.get()) {
                return;
            }
            dx.this.ckl();
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (sslErrorHandler != null) {
                dx.this.ckl();
            }
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            try {
                if (TextUtils.isEmpty(dx.this.ps)) {
                    return super.shouldInterceptRequest(webView, str);
                }
                dx.mvp(dx.this);
                WebResourceResponseModel webResourceResponseModelFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(dx.this.deg, dx.this.ps, str);
                if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getWebResourceResponse() != null) {
                    dx.zu(dx.this);
                    return webResourceResponseModelFxn.getWebResourceResponse();
                }
                if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getMsg() == 2) {
                    dx.ckl(dx.this);
                }
                return super.shouldInterceptRequest(webView, str);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.fxn("LandingPageModel", "shouldInterceptRequest url error", th);
                return super.shouldInterceptRequest(webView, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!dx.gff(dx.this.f20133sg) || qhf.fxn(webView) != 1) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            Intent intent = new Intent(dx.this.ci, (Class<?>) TTCeilingLandingPageActivity.class);
            dx.this.f20133sg.rb(str);
            intent.putExtra("meta_index", com.bytedance.sdk.openadsdk.core.zn.fxn().fxn(dx.this.f20133sg));
            com.bytedance.sdk.component.utils.kg.fxn(this.hm, intent, null);
            return true;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$13 */
    public class AnonymousClass13 extends com.bytedance.sdk.openadsdk.core.widget.fxn.hm {
        public AnonymousClass13(com.bytedance.sdk.openadsdk.core.ils ilsVar, com.bytedance.sdk.openadsdk.hm.mvp mvpVar, com.bytedance.sdk.openadsdk.common.hm hmVar) {
            super(ilsVar, mvpVar, hmVar);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.hm, android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            if (dx.this.ci != null && !dx.this.ci.isFinishing() && i == 100) {
                dx.this.rlu();
            }
            if (dx.this.uhw != null) {
                dx.this.uhw.fxn(i);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$14 */
    public class AnonymousClass14 implements DownloadListener {
        public AnonymousClass14() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            if (dx.this.swx != null) {
                dx.this.swx.gff(dx.this.f20133sg);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$15 */
    public class AnonymousClass15 implements View.OnScrollChangeListener {
        public AnonymousClass15() {
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i, int i2, int i3, int i4) {
            if (dx.this.qhf != null) {
                dx.this.qhf.kg(i2);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$16 */
    public class AnonymousClass16 implements View.OnTouchListener {

        /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$16$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                dx.this.ils.hb();
            }
        }

        public AnonymousClass16() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (dx.this.jq()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    dx.this.hb = motionEvent.getY();
                } else if (action == 1) {
                    if (wc.fxn(dx.this.hb, motionEvent.getY(), dx.this.ci)) {
                        dx.this.kg(5);
                    }
                } else if (action == 2) {
                    motionEvent.setAction(3);
                }
            }
            if (dx.this.ig && motionEvent.getAction() == 1 && dx.this.ils != null) {
                dx.this.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.16.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        dx.this.ils.hb();
                    }
                });
            }
            if ((!dx.this.ei || dx.hie(dx.this.f20133sg)) && !dx.sg(dx.this.f20133sg)) {
                dx.this.zu.onTouch(view, motionEvent);
            }
            if ((!dx.this.ei || dx.hie(dx.this.f20133sg)) && !dx.sg(dx.this.f20133sg) && motionEvent.getAction() == 1 && dx.this.zu.bh()) {
                dx.this.jz.getWebView().performClick();
                dx.this.ei = true;
            }
            if (dx.this.qhf != null) {
                dx.this.qhf.fxn(motionEvent);
            }
            if (dx.this.fqt == null) {
                return false;
            }
            dx.this.fqt.fxn(motionEvent);
            return false;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$17 */
    public class AnonymousClass17 implements com.bytedance.sdk.openadsdk.core.widget.rb {
        public AnonymousClass17() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.rb
        public void fxn() {
            if (dx.sg(dx.this.f20133sg) && (dx.this.ci instanceof com.bytedance.sdk.openadsdk.core.rlu.hm.kg)) {
                ((com.bytedance.sdk.openadsdk.core.rlu.hm.kg) dx.this.ci).swx();
            } else if (dx.this.kee != null) {
                dx.this.kee.gff();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$18 */
    public class AnonymousClass18 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass18() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dx.this.bx.getLayoutParams();
            layoutParams.weight = (float) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.25d);
            dx.this.fxn((float) (1.0d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.2d)));
            dx.this.bx.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (dx.this.fe.getTag() != null) {
                if (dx.this.fe.getTag().equals(1)) {
                    dx.this.kg(3);
                } else if (dx.this.fe.getTag().equals(2)) {
                    dx.this.kg(4);
                }
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$4 */
    public class AnonymousClass4 implements com.bytedance.sdk.component.rb.xdg {
        public AnonymousClass4() {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
            try {
                Object objKg = dgxVar.kg();
                if (objKg != null && dgxVar.gff() != null) {
                    BitmapDrawable bitmapDrawable = objKg instanceof Bitmap ? new BitmapDrawable(com.bytedance.sdk.openadsdk.core.rmu.fxn().getResources(), (Bitmap) objKg) : null;
                    View viewXdg = dx.this.ils.xdg();
                    if (bitmapDrawable == null || viewXdg == null || !(viewXdg.getParent() instanceof View)) {
                        return;
                    }
                    ((View) viewXdg.getParent()).setBackground(bitmapDrawable);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff("LandingPageModel", th.getMessage());
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$5 */
    public class AnonymousClass5 implements View.OnTouchListener {

        /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$5$1 */
        public class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
            public AnonymousClass1() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dx.this.bx.getLayoutParams();
                layoutParams.weight = (float) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f) + 0.25d);
                dx.this.fxn((float) (0.800000011920929d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.5d)));
                dx.this.bx.setLayoutParams(layoutParams);
            }
        }

        public AnonymousClass5() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (!dx.this.ei) {
                dx.this.zu.onTouch(view, motionEvent);
            }
            if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                return false;
            }
            dx.this.hie = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
            dx.this.hie.setDuration(200L);
            dx.this.hie.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.5.1
                public AnonymousClass1() {
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dx.this.bx.getLayoutParams();
                    layoutParams.weight = (float) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f) + 0.25d);
                    dx.this.fxn((float) (0.800000011920929d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.5d)));
                    dx.this.bx.setLayoutParams(layoutParams);
                }
            });
            if (dx.this.zu.bh()) {
                dx.this.ke.performClick();
                dx.this.ei = true;
            }
            dx.this.hie.start();
            dx.this.ke.setVisibility(8);
            return true;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$6 */
    public class AnonymousClass6 implements View.OnClickListener {
        public AnonymousClass6() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dx dxVar = dx.this;
            com.bytedance.sdk.openadsdk.hm.gff.kg(dxVar.f20133sg, dxVar.rz);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$8 */
    public class AnonymousClass8 implements com.bytedance.sdk.component.rb.xdg {
        public AnonymousClass8() {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
            Drawable bitmapDrawable;
            try {
                Object objKg = dgxVar.kg();
                if (objKg != null && dgxVar.gff() != null) {
                    if (objKg instanceof Bitmap) {
                        bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.rmu.fxn().getResources(), (Bitmap) objKg);
                    } else if (objKg instanceof Drawable) {
                        if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(objKg)) {
                            C1419oOooooOooo.m3993oOooOoOooO(objKg).start();
                        }
                        bitmapDrawable = (Drawable) objKg;
                    } else {
                        bitmapDrawable = null;
                    }
                    if (!dx.this.ud()) {
                        dx.this.kg.setBackground(bitmapDrawable);
                        return;
                    }
                    dx.this.hm.setBackground(bitmapDrawable);
                    View viewXdg = dx.this.ils.xdg();
                    if (viewXdg == null || !(viewXdg.getParent() instanceof View)) {
                        return;
                    }
                    ((View) viewXdg.getParent()).setBackground(bitmapDrawable);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$9 */
    public class AnonymousClass9 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int bh;
        final /* synthetic */ int dgx;
        final /* synthetic */ LinearLayout.LayoutParams fxn;
        final /* synthetic */ float gff;
        final /* synthetic */ int hie;
        final /* synthetic */ FrameLayout.LayoutParams hm;
        final /* synthetic */ int jq;
        final /* synthetic */ float kg;
        final /* synthetic */ int mvp;
        final /* synthetic */ int rb;
        final /* synthetic */ int rlu;

        /* renamed from: sg */
        final /* synthetic */ int f20134sg;
        final /* synthetic */ int tw;

        public AnonymousClass9(LinearLayout.LayoutParams layoutParams, float f, float f2, FrameLayout.LayoutParams layoutParams2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            layoutParams = layoutParams;
            f = f;
            f = f2;
            layoutParams = layoutParams2;
            i = i;
            i = i2;
            i = i3;
            i = i4;
            i = i5;
            i = i6;
            i = i7;
            i = i8;
            i = i9;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            LinearLayout.LayoutParams layoutParams = layoutParams;
            float f = f;
            layoutParams.weight = f + ((f - f) * fFloatValue);
            dx.this.gaw.weight = 100.0f - layoutParams.weight;
            if (dx.this.zn != null) {
                dx.this.zn.setLayoutParams(layoutParams);
            }
            if (dx.this.bx != null) {
                dx.this.bx.setLayoutParams(dx.this.gaw);
            }
            if (dx.this.gaw.weight < 30.0f) {
                dx.this.hm(8);
            } else {
                dx.this.hm(0);
            }
            FrameLayout.LayoutParams layoutParams2 = layoutParams;
            layoutParams2.width = i + ((int) ((i - r2) * fFloatValue));
            layoutParams2.height = i + ((int) ((i - r2) * fFloatValue));
            layoutParams2.leftMargin = i + ((int) ((i - r2) * fFloatValue));
            layoutParams2.topMargin = i + ((int) ((i - r2) * fFloatValue));
            if (dx.this.kwn != null) {
                dx.this.kwn.setLayoutParams(layoutParams);
            }
            dx.this.fxn(0.0f);
            if (fFloatValue == 1.0f) {
                if (dx.this.fe != null) {
                    wc.fxn((View) dx.this.fe, 0);
                    if (dx.this.gff(i)) {
                        dx.this.fe.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(dx.this.ci, "tt_ad_zoom_down"));
                        dx.this.fe.setTag(1);
                    } else {
                        dx.this.fe.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(dx.this.ci, "tt_ad_zoom_up"));
                        dx.this.fe.setTag(2);
                    }
                }
                if (dx.this.zz == null) {
                    dx.this.zz = new AtomicBoolean();
                }
                dx.this.zz.set(dx.this.gff(i));
            }
        }
    }

    public static class fxn implements com.bytedance.sdk.component.rb.tw {
        @Override // com.bytedance.sdk.component.rb.tw
        public Bitmap fxn(Bitmap bitmap) {
            return com.bytedance.sdk.component.adexpress.hm.fxn.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), bitmap, 25);
        }
    }

    public static class kg implements com.bytedance.sdk.openadsdk.hm.dgx {
        private final int fxn;
        private final String gff;
        private final WeakReference<dx> hm;
        private final jz kg;

        public kg(int i, jz jzVar, String str, dx dxVar) {
            this.fxn = i;
            this.kg = jzVar;
            this.gff = str;
            this.hm = new WeakReference<>(dxVar);
        }

        @Override // com.bytedance.sdk.openadsdk.hm.dgx
        public void fxn(int i) {
            dx dxVar = this.hm.get();
            if (dxVar != null) {
                gff.fxn.fxn(this.fxn, dxVar.xtn, dxVar.pjf, dxVar.np - dxVar.pjf, this.kg, this.gff, i);
            }
        }
    }

    public dx(Activity activity, jz jzVar, String str, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar, View view) {
        this.ci = activity;
        this.f20133sg = jzVar;
        this.rz = str;
        this.ils = kgVar;
        this.ij = view;
        this.yws = qhf.fxn(str);
        if (jzVar != null) {
            this.ps = jzVar.wh();
        }
        this.ig = jzVar.wc() && rb(jzVar);
        if (!TextUtils.isEmpty(this.ps)) {
            this.deg = com.bytedance.sdk.openadsdk.sg.kg.fxn().kg();
            int iFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(this.deg, this.ps);
            this.fsb = iFxn;
            this.kwc = iFxn > 0 ? 2 : 0;
        }
        boolean zHm = hm(jzVar);
        boolean zSg = sg(jzVar);
        boolean zKg = kg(jzVar);
        if (zKg) {
            this.rz = "landingpage_split_screen";
        } else if (zHm) {
            this.rz = "landingpage_direct";
        } else if (zSg) {
            this.rz = "aggregate_page";
        } else if (gff(jzVar)) {
            this.rz = "landingpage_split_ceiling";
        }
        this.rlu = new com.bytedance.sdk.openadsdk.core.gff.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), jzVar, this.rz, qhf.fxn(str));
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        this.rlu.fxn(map);
        View viewFindViewById = activity.findViewById(R.id.content);
        this.rlu.fxn(viewFindViewById);
        AnonymousClass1 anonymousClass1 = new com.bytedance.sdk.openadsdk.core.gff.kg(activity, jzVar, this.rz, qhf.fxn(str), true) { // from class: com.bytedance.sdk.openadsdk.core.model.dx.1
            final /* synthetic */ jz fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Context activity2, jz jzVar2, String str2, int i, boolean z, jz jzVar22) {
                super(activity2, jzVar22, str2, i, z);
                jzVar = jzVar22;
            }

            @Override // com.bytedance.sdk.openadsdk.core.gff.kg
            public boolean fxn(mvp mvpVar, Map<String, Object> map2) {
                if (dx.hie(jzVar) && dx.this.kee != null) {
                    dx.this.kee.fxn(mvpVar);
                    dx.this.kee.fxn(map2);
                    if (dx.jq(dx.this.f20133sg) || dx.this.ei) {
                        return true;
                    }
                }
                return super.fxn(mvpVar, map2);
            }
        };
        this.zu = anonymousClass1;
        anonymousClass1.fxn(map);
        this.zu.fxn(viewFindViewById);
        this.tw = frameLayout;
        if (zKg || zHm || zSg) {
            try {
                this.ckl = new Handler(Looper.getMainLooper(), this);
            } catch (Exception e) {
                Log.e("LandingPageModel", "LandingPageModel: ", e);
                return;
            }
        }
        if (jzVar22.wc()) {
            return;
        }
        if (zHm || zSg) {
            Handler handler = this.ckl;
            handler.sendMessage(handler.obtainMessage(100, 0, 0));
        }
    }

    public static /* synthetic */ int ckl(dx dxVar) {
        int i = dxVar.xtn;
        dxVar.xtn = i + 1;
        return i;
    }

    public boolean gff(int i) {
        return i == 1 || i == 2 || i == 4 || i == 5;
    }

    public static /* synthetic */ int mvp(dx dxVar) {
        int i = dxVar.np;
        dxVar.np = i + 1;
        return i;
    }

    public static /* synthetic */ int zu(dx dxVar) {
        int i = dxVar.pjf;
        dxVar.pjf = i + 1;
        return i;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        jz jzVar;
        jz jzVar2;
        int i = message.what;
        if (i == 100) {
            int i2 = message.arg1;
            long jHm = (!hm(this.f20133sg) || (jzVar2 = this.f20133sg) == null || jzVar2.dx() == null) ? (!sg(this.f20133sg) || (jzVar = this.f20133sg) == null || jzVar.dx() == null) ? 20L : this.f20133sg.dx().hm() : this.f20133sg.dx().kg();
            gff.fxn fxnVar = this.mvp;
            if (fxnVar != null) {
                fxnVar.fxn(i2 * 1000, jHm * 1000);
            }
            long j = i2;
            if (j >= jHm) {
                gff.fxn fxnVar2 = this.mvp;
                if (fxnVar2 != null) {
                    fxnVar2.fxn(jHm * 1000, 100);
                }
            } else if (j < jHm && this.ckl != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i2 + 1;
                this.ckl.sendMessageDelayed(messageObtain, 1000L);
            }
        } else if (i == 101) {
            hie();
        }
        return true;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$7 */
    public class AnonymousClass7 implements com.bytedance.sdk.component.rb.xdg {
        public AnonymousClass7() {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
            if (dx.this.ckl != null) {
                dx.this.ckl.removeMessages(101);
            }
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, @Nullable Throwable th) {
            if (dx.this.ckl != null) {
                dx.this.ckl.removeMessages(101);
            }
            dx.this.hie();
        }
    }

    public static boolean bh(jz jzVar) {
        ke keVarUs;
        return (jzVar == null || (keVarUs = jzVar.us()) == null || keVarUs.fxn() != 2) ? false : true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void ckl() {
        LinearLayout.LayoutParams layoutParams;
        if (this.ax.get()) {
            return;
        }
        xdg();
        this.zk.set(true);
        fxn(-1);
        this.ils.mvp();
        com.bytedance.sdk.openadsdk.common.mvp mvpVar = this.uhw;
        if (mvpVar != null) {
            mvpVar.kg();
        }
        if (sg(this.f20133sg)) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), this.f20133sg, this.rz, "show_agg_backup");
            View view = this.rmu;
            if (view != null) {
                view.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.rmu.getLayoutParams();
                layoutParams2.addRule(13);
                layoutParams2.addRule(10, 0);
                this.rmu.setLayoutParams(layoutParams2);
                RelativeLayout relativeLayout = this.bh;
                if (relativeLayout != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.2
                        public AnonymousClass2() {
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        this.xdg.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.xdg.getLayoutParams();
        layoutParams3.addRule(13);
        layoutParams3.addRule(10, 0);
        this.xdg.setLayoutParams(layoutParams3);
        if (this.f20133sg.ib() != null && !TextUtils.isEmpty(this.f20133sg.ib().fxn())) {
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.f20133sg.ib().fxn(), this.f20133sg.ib().kg(), this.f20133sg.ib().gff(), this.dx, this.f20133sg);
        }
        this.je.setText(this.f20133sg.qx());
        this.ud.setText(this.f20133sg.ctw());
        if (this.ums != null) {
            kg();
            this.ums.setClickable(true);
            this.ums.setOnClickListener(this.rlu);
            this.ums.setOnTouchListener(this.rlu);
        }
        if (!gff(this.f20133sg) || (layoutParams = this.gaw) == null) {
            return;
        }
        if (layoutParams.weight < 30.0f) {
            hm(8);
        } else {
            hm(0);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void dgx() {
        dx dxVar;
        com.bytedance.sdk.component.jq.bh bhVar = this.jz;
        if (bhVar == null || bhVar.getWebView() == null) {
            dxVar = this;
        } else {
            com.bytedance.sdk.openadsdk.core.widget.fxn.gff.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn()).fxn(false).kg(false).fxn(this.jz.getWebView());
            com.bytedance.sdk.component.jq.bh bhVar2 = this.jz;
            if (bhVar2 != null && bhVar2.getWebView() != null) {
                this.rns = new kg(this.fsb, this.f20133sg, this.rz, this);
                if (this.jz.i_() && (this.jz.getWebViewClient() instanceof com.bytedance.sdk.openadsdk.core.widget.fxn.rb)) {
                    com.bytedance.sdk.openadsdk.hm.mvp mvpVarKg = ((com.bytedance.sdk.openadsdk.core.widget.fxn.rb) this.jz.getWebViewClient()).kg();
                    this.qhf = mvpVarKg;
                    if (mvpVarKg != null) {
                        mvpVarKg.fxn(this.rns);
                        this.qhf.kg(true);
                    }
                } else {
                    this.qhf = new com.bytedance.sdk.openadsdk.hm.mvp(this.f20133sg, this.jz.getWebView(), this.rns, this.kwc).kg(true);
                }
                this.qhf.fxn(this.rz);
                com.bytedance.sdk.openadsdk.common.hm hmVarFxn = qhf.fxn(this.f20133sg, this.jz, this.ci, this.rz);
                this.fqt = hmVarFxn;
                if (hmVarFxn != null) {
                    hmVarFxn.fxn(this.rz);
                }
                qhf.fxn(this.f20133sg, this.jz);
            }
            mvp();
            if (this.jz.i_()) {
                dx();
            }
            this.jz.setLandingPage(true);
            this.jz.setTag(this.rz);
            this.jz.setMaterialMeta(this.f20133sg.rvq());
            dxVar = this;
            AnonymousClass12 anonymousClass12 = new com.bytedance.sdk.openadsdk.core.widget.fxn.rb(com.bytedance.sdk.openadsdk.core.rmu.fxn(), this.iwp, this.f20133sg.gq(), this.fqt, this.qhf, true) { // from class: com.bytedance.sdk.openadsdk.core.model.dx.12
                public AnonymousClass12(Context context, com.bytedance.sdk.openadsdk.core.ils ilsVar, String str, com.bytedance.sdk.openadsdk.common.hm hmVar, com.bytedance.sdk.openadsdk.hm.mvp mvpVar, boolean z) {
                    super(context, ilsVar, str, hmVar, mvpVar, z);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    dx.this.rlu();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    dx.this.ils.rmu();
                    dx.this.ggo = System.currentTimeMillis();
                    if (!dx.kg(dx.this.f20133sg) || dx.this.ckl == null || jz.rb(dx.this.f20133sg)) {
                        return;
                    }
                    dx.this.ckl.sendEmptyMessageDelayed(101, 2000L);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    super.onReceivedError(webView, i, str, str2);
                    String strHm = com.bytedance.sdk.openadsdk.core.widget.fxn.rb.hm(str2);
                    boolean z = false;
                    if (this.bh != null) {
                        this.bh.fxn(webView, i, str, str2, com.bytedance.sdk.openadsdk.core.widget.fxn.rb.hm(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
                    }
                    boolean z2 = strHm != null && strHm.startsWith("image");
                    if (strHm != null && strHm.startsWith(TTVideoEngineInterface.FORMAT_TYPE_MP4)) {
                        z = true;
                    }
                    if (z2 || z || dx.this.ax.get()) {
                        return;
                    }
                    dx.this.ckl();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        dx.this.ckl();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(dx.this.ps)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        dx.mvp(dx.this);
                        WebResourceResponseModel webResourceResponseModelFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(dx.this.deg, dx.this.ps, str);
                        if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getWebResourceResponse() != null) {
                            dx.zu(dx.this);
                            return webResourceResponseModelFxn.getWebResourceResponse();
                        }
                        if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getMsg() == 2) {
                            dx.ckl(dx.this);
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.dx.fxn("LandingPageModel", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (!dx.gff(dx.this.f20133sg) || qhf.fxn(webView) != 1) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                    Intent intent = new Intent(dx.this.ci, (Class<?>) TTCeilingLandingPageActivity.class);
                    dx.this.f20133sg.rb(str);
                    intent.putExtra("meta_index", com.bytedance.sdk.openadsdk.core.zn.fxn().fxn(dx.this.f20133sg));
                    com.bytedance.sdk.component.utils.kg.fxn(this.hm, intent, null);
                    return true;
                }
            };
            dxVar.kee = anonymousClass12;
            dxVar.jz.setWebViewClient(anonymousClass12);
            dxVar.kee.fxn(dxVar.f20133sg);
            dxVar.kee.fxn(dxVar.rz);
            dxVar.kee.fxn(dxVar.ils);
            dxVar.jz.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.fxn.hm(dxVar.iwp, dxVar.qhf, dxVar.fqt) { // from class: com.bytedance.sdk.openadsdk.core.model.dx.13
                public AnonymousClass13(com.bytedance.sdk.openadsdk.core.ils ilsVar, com.bytedance.sdk.openadsdk.hm.mvp mvpVar, com.bytedance.sdk.openadsdk.common.hm hmVar) {
                    super(ilsVar, mvpVar, hmVar);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.hm, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                    if (dx.this.ci != null && !dx.this.ci.isFinishing() && i == 100) {
                        dx.this.rlu();
                    }
                    if (dx.this.uhw != null) {
                        dx.this.uhw.fxn(i);
                    }
                }
            });
            if (dxVar.swx == null) {
                dxVar.swx = com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), dxVar.rz);
            }
            dxVar.jz.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.14
                public AnonymousClass14() {
                }

                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    if (dx.this.swx != null) {
                        dx.this.swx.gff(dx.this.f20133sg);
                    }
                }
            });
            com.bytedance.sdk.component.jq.bh bhVar3 = dxVar.jz;
            bhVar3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.ud.fxn(bhVar3.getWebView(), BuildConfig.VERSION_CODE));
            dxVar.jz.setMixedContentMode(0);
            dxVar.jz.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.15
                public AnonymousClass15() {
                }

                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    if (dx.this.qhf != null) {
                        dx.this.qhf.kg(i2);
                    }
                }
            });
            dxVar.jz.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.16

                /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$16$1 */
                public class AnonymousClass1 implements Runnable {
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        dx.this.ils.hb();
                    }
                }

                public AnonymousClass16() {
                }

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (dx.this.jq()) {
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            dx.this.hb = motionEvent.getY();
                        } else if (action == 1) {
                            if (wc.fxn(dx.this.hb, motionEvent.getY(), dx.this.ci)) {
                                dx.this.kg(5);
                            }
                        } else if (action == 2) {
                            motionEvent.setAction(3);
                        }
                    }
                    if (dx.this.ig && motionEvent.getAction() == 1 && dx.this.ils != null) {
                        dx.this.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.16.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                dx.this.ils.hb();
                            }
                        });
                    }
                    if ((!dx.this.ei || dx.hie(dx.this.f20133sg)) && !dx.sg(dx.this.f20133sg)) {
                        dx.this.zu.onTouch(view, motionEvent);
                    }
                    if ((!dx.this.ei || dx.hie(dx.this.f20133sg)) && !dx.sg(dx.this.f20133sg) && motionEvent.getAction() == 1 && dx.this.zu.bh()) {
                        dx.this.jz.getWebView().performClick();
                        dx.this.ei = true;
                    }
                    if (dx.this.qhf != null) {
                        dx.this.qhf.fxn(motionEvent);
                    }
                    if (dx.this.fqt == null) {
                        return false;
                    }
                    dx.this.fqt.fxn(motionEvent);
                    return false;
                }
            });
            dxVar.jz.getWebView().setOnClickListener(dxVar.zu);
            com.bytedance.sdk.openadsdk.hm.gff.fxn(dxVar.f20133sg, dxVar.rz, dxVar.kwc);
            if (!dxVar.jz.i_()) {
                com.bytedance.sdk.component.utils.dx.fxn("LandingPageModel", "loadUrlWithRefer url  = " + dxVar.f20133sg.rhk());
                com.bytedance.sdk.openadsdk.utils.ums.fxn(dxVar.jz, dxVar.f20133sg.rhk());
            }
            dxVar.wc = true;
        }
        com.bytedance.sdk.component.jq.bh bhVar4 = dxVar.jz;
        if (bhVar4 == null || dxVar.uhw == null || bhVar4.gff()) {
            return;
        }
        dxVar.uhw.fxn();
    }

    private void dx() {
        com.bytedance.sdk.component.jq.bh bhVar = this.jz;
        if (bhVar == null || bhVar.getWebView() == null) {
            return;
        }
        this.np = this.jz.fxn;
        this.pjf = this.jz.kg;
        this.xtn = this.jz.gff;
        if (this.jz.kg()) {
            this.ils.rmu();
            this.ggo = System.currentTimeMillis();
        }
        if (this.jz.hm()) {
            rlu();
        }
        if (this.jz.gff()) {
            rlu();
            int iFxn = qhf.fxn(this.jz.getWebView());
            kg kgVar = this.rns;
            if (kgVar != null) {
                kgVar.fxn(iFxn != 1 ? 0 : 1);
            }
        }
    }

    public static boolean hie(jz jzVar) {
        if (jzVar != null) {
            return jzVar.fe() == 19 || jzVar.fe() == 20;
        }
        return false;
    }

    private void je() {
        if (hm()) {
            this.ke.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.mve, "translationY", 16.0f, 0.0f).setDuration(500L);
            this.jq = duration;
            duration.setRepeatMode(2);
            this.jq.setRepeatCount(-1);
            this.jq.start();
            this.ke.setClickable(true);
            this.ke.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.5

                /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$5$1 */
                public class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
                    public AnonymousClass1() {
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dx.this.bx.getLayoutParams();
                        layoutParams.weight = (float) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f) + 0.25d);
                        dx.this.fxn((float) (0.800000011920929d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.5d)));
                        dx.this.bx.setLayoutParams(layoutParams);
                    }
                }

                public AnonymousClass5() {
                }

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!dx.this.ei) {
                        dx.this.zu.onTouch(view, motionEvent);
                    }
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                        return false;
                    }
                    dx.this.hie = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
                    dx.this.hie.setDuration(200L);
                    dx.this.hie.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.5.1
                        public AnonymousClass1() {
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dx.this.bx.getLayoutParams();
                            layoutParams.weight = (float) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f) + 0.25d);
                            dx.this.fxn((float) (0.800000011920929d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.5d)));
                            dx.this.bx.setLayoutParams(layoutParams);
                        }
                    });
                    if (dx.this.zu.bh()) {
                        dx.this.ke.performClick();
                        dx.this.ei = true;
                    }
                    dx.this.hie.start();
                    dx.this.ke.setVisibility(8);
                    return true;
                }
            });
            this.ke.setOnClickListener(this.zu);
        }
        if (!ud()) {
            this.tw.setVisibility(8);
            this.kg.setVisibility(0);
            this.fxn.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.fxn.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.6
                public AnonymousClass6() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    dx dxVar = dx.this;
                    com.bytedance.sdk.openadsdk.hm.gff.kg(dxVar.f20133sg, dxVar.rz);
                }
            });
            jz jzVar = this.f20133sg;
            if (jzVar != null && jzVar.mq() != null && this.f20133sg.mq().size() > 0 && this.f20133sg.mq().get(0) != null && !TextUtils.isEmpty(this.f20133sg.mq().get(0).fxn())) {
                com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.f20133sg.mq().get(0), this.fxn, this.f20133sg, new com.bytedance.sdk.component.rb.xdg() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.7
                    public AnonymousClass7() {
                    }

                    @Override // com.bytedance.sdk.component.rb.xdg
                    public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
                        if (dx.this.ckl != null) {
                            dx.this.ckl.removeMessages(101);
                        }
                    }

                    @Override // com.bytedance.sdk.component.rb.xdg
                    public void fxn(int i, String str, @Nullable Throwable th) {
                        if (dx.this.ckl != null) {
                            dx.this.ckl.removeMessages(101);
                        }
                        dx.this.hie();
                    }
                });
            }
        }
        try {
            String strFxn = this.f20133sg.mq().get(0).fxn();
            com.bytedance.sdk.openadsdk.jq.hm.fxn().fxn(strFxn).fxn(this.f20133sg.mq().get(0).kg()).kg(this.f20133sg.mq().get(0).gff()).rb(wc.rb(com.bytedance.sdk.openadsdk.core.rmu.fxn())).hm(wc.gff(com.bytedance.sdk.openadsdk.core.rmu.fxn())).gff(1).fxn(new fxn()).fxn(new com.bytedance.sdk.openadsdk.jq.kg(this.f20133sg, strFxn, new com.bytedance.sdk.component.rb.xdg() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.8
                public AnonymousClass8() {
                }

                @Override // com.bytedance.sdk.component.rb.xdg
                public void fxn(int i, String str, @Nullable Throwable th) {
                }

                @Override // com.bytedance.sdk.component.rb.xdg
                public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
                    Drawable bitmapDrawable;
                    try {
                        Object objKg = dgxVar.kg();
                        if (objKg != null && dgxVar.gff() != null) {
                            if (objKg instanceof Bitmap) {
                                bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.rmu.fxn().getResources(), (Bitmap) objKg);
                            } else if (objKg instanceof Drawable) {
                                if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(objKg)) {
                                    C1419oOooooOooo.m3993oOooOoOooO(objKg).start();
                                }
                                bitmapDrawable = (Drawable) objKg;
                            } else {
                                bitmapDrawable = null;
                            }
                            if (!dx.this.ud()) {
                                dx.this.kg.setBackground(bitmapDrawable);
                                return;
                            }
                            dx.this.hm.setBackground(bitmapDrawable);
                            View viewXdg = dx.this.ils.xdg();
                            if (viewXdg == null || !(viewXdg.getParent() instanceof View)) {
                                return;
                            }
                            ((View) viewXdg.getParent()).setBackground(bitmapDrawable);
                        }
                    } catch (Exception unused) {
                    }
                }
            }));
        } catch (Exception unused) {
        }
    }

    public static boolean jq(jz jzVar) {
        return (jzVar == null || jzVar.yo() == 1 || !hie(jzVar)) ? false : true;
    }

    private void mvp() {
        com.bytedance.sdk.openadsdk.core.ils ilsVar = new com.bytedance.sdk.openadsdk.core.ils(this.ci);
        this.iwp = ilsVar;
        ilsVar.fxn(this.ils);
        this.iwp.kg(this.jz).fxn(com.bytedance.sdk.openadsdk.core.jq.fxn.kg.fxn(this.f20133sg)).gff(this.f20133sg.gq()).hm(this.f20133sg.yup()).fxn(this.f20133sg).kg(sg(this.f20133sg) ? this.yws : -1).fxn(this.f20133sg.fqm()).kg(this.rz).rb(this.f20133sg.mvk()).fxn(this.jz).fxn(new com.bytedance.sdk.openadsdk.core.widget.rb() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.17
            public AnonymousClass17() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.rb
            public void fxn() {
                if (dx.sg(dx.this.f20133sg) && (dx.this.ci instanceof com.bytedance.sdk.openadsdk.core.rlu.hm.kg)) {
                    ((com.bytedance.sdk.openadsdk.core.rlu.hm.kg) dx.this.ci).swx();
                } else if (dx.this.kee != null) {
                    dx.this.kee.gff();
                }
            }
        });
    }

    public static boolean rb(jz jzVar) {
        ke keVarUs;
        return jzVar != null && jzVar.lu() == 3 && !ggo.kg(jzVar) && (jzVar.tj() == 0.0f || jzVar.tj() == 100.0f) && (keVarUs = jzVar.us()) != null && keVarUs.fxn() == 1;
    }

    public void rlu() {
        this.ax.get();
        this.zk.get();
        if (this.ax.get() || this.zk.get()) {
            return;
        }
        this.ax.set(true);
        fxn(0);
        long jElapsedRealtime = this.afz == -1 ? 0L : SystemClock.elapsedRealtime() - this.afz;
        if (gff(this.f20133sg)) {
            com.bytedance.sdk.openadsdk.hm.gff.gff(this.f20133sg, this.rz, jElapsedRealtime);
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(this.f20133sg, this.rz, System.currentTimeMillis() - this.ggo, true);
        zu();
    }

    private void rmu() {
        com.bytedance.sdk.openadsdk.common.dgx loadingStyle;
        com.bytedance.sdk.openadsdk.common.mvp mvpVar = this.uhw;
        if (mvpVar != null && (loadingStyle = mvpVar.getLoadingStyle()) != null) {
            this.uws = loadingStyle.kg();
            this.qn = loadingStyle.gff();
        }
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = this.fe;
        if (hmVar != null) {
            hmVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.3
                public AnonymousClass3() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (dx.this.fe.getTag() != null) {
                        if (dx.this.fe.getTag().equals(1)) {
                            dx.this.kg(3);
                        } else if (dx.this.fe.getTag().equals(2)) {
                            dx.this.kg(4);
                        }
                    }
                }
            });
        }
    }

    public static boolean sg(jz jzVar) {
        return jzVar != null && jzVar.fe() == 33;
    }

    public static boolean tw(jz jzVar) {
        return hm(jzVar) && !dgx(jzVar);
    }

    public boolean ud() {
        return jz.rb(this.f20133sg);
    }

    private void xdg() {
        if ((hm(this.f20133sg) || sg(this.f20133sg)) && (this.ci instanceof com.bytedance.sdk.openadsdk.core.rlu.hm.kg)) {
            this.ils.rmu();
            this.ils.je();
        }
    }

    private void zu() {
        this.bh.setVisibility(8);
        if (hm(this.f20133sg) || sg(this.f20133sg) || !hm() || gff(this.f20133sg)) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "timeVisible", 0.0f, 1.0f);
        this.dgx = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(100L);
        this.dgx.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.18
            public AnonymousClass18() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dx.this.bx.getLayoutParams();
                layoutParams.weight = (float) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.25d);
                dx.this.fxn((float) (1.0d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.2d)));
                dx.this.bx.setLayoutParams(layoutParams);
            }
        });
        this.dgx.start();
    }

    public boolean hm() {
        return this.f20133sg.pfi() == 15 || this.f20133sg.pfi() == 16;
    }

    public void gff() {
        if (ud()) {
            try {
                String strHie = this.f20133sg.zc().hie();
                com.bytedance.sdk.openadsdk.jq.hm.fxn().fxn(strHie).fxn(this.f20133sg.zc().gff()).kg(this.f20133sg.zc().kg()).rb(wc.rb(com.bytedance.sdk.openadsdk.core.rmu.fxn())).hm(wc.gff(com.bytedance.sdk.openadsdk.core.rmu.fxn())).gff(2).fxn(new fxn()).fxn(new com.bytedance.sdk.openadsdk.jq.kg(this.f20133sg, strHie, new com.bytedance.sdk.component.rb.xdg() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.4
                    public AnonymousClass4() {
                    }

                    @Override // com.bytedance.sdk.component.rb.xdg
                    public void fxn(int i, String str, @Nullable Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.rb.xdg
                    public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
                        try {
                            Object objKg = dgxVar.kg();
                            if (objKg != null && dgxVar.gff() != null) {
                                BitmapDrawable bitmapDrawable = objKg instanceof Bitmap ? new BitmapDrawable(com.bytedance.sdk.openadsdk.core.rmu.fxn().getResources(), (Bitmap) objKg) : null;
                                View viewXdg = dx.this.ils.xdg();
                                if (bitmapDrawable == null || viewXdg == null || !(viewXdg.getParent() instanceof View)) {
                                    return;
                                }
                                ((View) viewXdg.getParent()).setBackground(bitmapDrawable);
                            }
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.dx.gff("LandingPageModel", th.getMessage());
                        }
                    }
                }));
            } catch (Exception unused) {
            }
        }
    }

    public void kg() {
        jz jzVar = this.f20133sg;
        if (jzVar == null || TextUtils.isEmpty(jzVar.rp())) {
            return;
        }
        this.ums.setText(this.f20133sg.rp());
    }

    public void sg() {
        com.bytedance.sdk.openadsdk.core.ils ilsVar = this.iwp;
        if (ilsVar != null) {
            ilsVar.dgx();
        }
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.qhf;
        if (mvpVar != null) {
            mvpVar.sg();
        }
    }

    public void tw() {
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.qhf;
        if (mvpVar != null) {
            mvpVar.tw();
        }
    }

    public static boolean hm(jz jzVar) {
        if (jzVar == null) {
            return false;
        }
        if (dgx(jzVar)) {
            return true;
        }
        return jzVar.lu() == 3 && (jzVar.fe() == 5 || rb(jzVar)) && !ggo.kg(jzVar) && (jzVar.tj() == 0.0f || jzVar.tj() == 100.0f);
    }

    public void bh() {
        com.bytedance.sdk.component.jq.bh bhVar;
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.qhf;
        if (mvpVar != null && (bhVar = this.jz) != null) {
            mvpVar.fxn(bhVar);
        }
        Handler handler = this.ckl;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ValueAnimator valueAnimator = this.ncz;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.ncz.cancel();
        }
        ValueAnimator valueAnimator2 = this.hie;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.hie.cancel();
        }
        ObjectAnimator objectAnimator = this.dgx;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.dgx.cancel();
        }
        com.bytedance.sdk.openadsdk.common.mvp mvpVar2 = this.uhw;
        if (mvpVar2 != null) {
            mvpVar2.kg();
        }
        ObjectAnimator objectAnimator2 = this.jq;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        com.bytedance.sdk.component.jq.bh bhVar2 = this.jz;
        if (bhVar2 != null) {
            com.bytedance.sdk.openadsdk.core.qhf.fxn(bhVar2.getWebView());
        }
        this.jz = null;
        com.bytedance.sdk.openadsdk.core.ils ilsVar = this.iwp;
        if (ilsVar != null) {
            ilsVar.mvp();
        }
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar3 = this.qhf;
        if (mvpVar3 != null) {
            mvpVar3.hm(true);
        }
        if (!TextUtils.isEmpty(this.ps) && this.wc) {
            gff.fxn.fxn(this.pjf, this.np, this.f20133sg);
        }
        com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(this.deg);
    }

    public void hie() {
        if ("landingpage_split_screen".equals(this.rz) && com.bytedance.sdk.openadsdk.ums.fxn.fxn("default_split_style", false) && this.bfa.compareAndSet(false, true)) {
            yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.10

                /* renamed from: com.bytedance.sdk.openadsdk.core.model.dx$10$1 */
                public class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
                    public AnonymousClass1() {
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (dx.this.zn != null) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dx.this.zn.getLayoutParams();
                            layoutParams.weight = fFloatValue;
                            dx.this.zn.setLayoutParams(layoutParams);
                        }
                    }
                }

                public AnonymousClass10() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    dx.this.ncz = ValueAnimator.ofFloat(1.0f, 0.0f);
                    dx.this.ncz.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.10.1
                        public AnonymousClass1() {
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            if (dx.this.zn != null) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dx.this.zn.getLayoutParams();
                                layoutParams.weight = fFloatValue;
                                dx.this.zn.setLayoutParams(layoutParams);
                            }
                        }
                    });
                    dx.this.ncz.setDuration(500L);
                    dx.this.ncz.start();
                    if (dx.this.ke != null) {
                        dx.this.ke.setVisibility(8);
                    }
                }
            });
        }
    }

    public boolean jq() {
        AtomicBoolean atomicBoolean;
        return (!gff(this.f20133sg) || (atomicBoolean = this.zz) == null || atomicBoolean.get()) ? false : true;
    }

    public static boolean kg(jz jzVar) {
        return jzVar != null && jzVar.lu() == 3 && jzVar.fe() == 6 && !ggo.kg(jzVar) && jzVar.hyg() == 1 && (jzVar.tj() == 0.0f || jzVar.tj() == 100.0f);
    }

    public void rb() {
        FrameLayout frameLayout = this.bx;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.zn;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public void hm(int i) {
        wc.fxn((View) this.uws, i);
        wc.fxn((View) this.qn, i);
        if (this.zk.get()) {
            wc.fxn((View) this.je, i);
            wc.fxn((View) this.ud, i);
            wc.fxn((View) this.dx, i);
            wc.fxn((View) this.ums, 0);
        }
    }

    public void fxn(gff.fxn fxnVar) {
        this.mvp = fxnVar;
    }

    public void fxn() {
        long jFxn;
        View view;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.jq.bh bhVar = (com.bytedance.sdk.component.jq.bh) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.dx);
        this.jz = bhVar;
        if (bhVar != null && !jz.fxn(this.f20133sg)) {
            if (!this.jz.i_()) {
                this.jz.rb();
            }
        } else {
            wc.fxn((View) this.jz, 8);
        }
        this.bx = (FrameLayout) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ud);
        this.uhw = (com.bytedance.sdk.openadsdk.common.mvp) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.bx);
        this.ke = this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ums);
        this.mve = (ImageView) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.iwp);
        this.zn = this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.rz);
        this.kg = (FrameLayout) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.rmu);
        this.fxn = (ImageView) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.je);
        this.bh = (RelativeLayout) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.jz);
        this.gff = (TextView) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.de);
        this.hm = (FrameLayout) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.hie);
        View viewFindViewById = this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.uhw);
        this.xdg = viewFindViewById;
        if (viewFindViewById == null) {
            this.xdg = this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ij);
        }
        this.rmu = this.ci.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ke);
        this.je = (TextView) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.zn);
        this.ud = (TextView) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ggo);
        this.dx = (com.bytedance.sdk.openadsdk.core.widget.rmu) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.mve);
        this.ums = (TextView) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ax);
        if (this.gff != null && this.f20133sg.dx() != null) {
            this.gff.setText(this.f20133sg.dx().rb());
        }
        this.rb = this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ci);
        this.fe = (com.bytedance.sdk.openadsdk.core.bh.hm) this.ij.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.xa);
        if ((hm(this.f20133sg) || kg(this.f20133sg) || sg(this.f20133sg) || gff(this.f20133sg)) && this.f20133sg.dx() != null) {
            View view2 = this.rb;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (sg(this.f20133sg)) {
                jFxn = this.f20133sg.dx().gff();
            } else {
                jFxn = this.f20133sg.dx().fxn();
            }
            com.bytedance.sdk.openadsdk.core.zu.gff().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.11
                public AnonymousClass11() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (dx.this.ax.get()) {
                        return;
                    }
                    dx dxVar = dx.this;
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(dxVar.f20133sg, dxVar.rz, System.currentTimeMillis() - dx.this.ggo, false);
                    dx.this.ckl();
                }
            }, jFxn * 1000);
        }
        dgx();
        if (kg(this.f20133sg)) {
            je();
            if (!hm()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.bx.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.bx.setLayoutParams(layoutParams);
            }
        }
        if ((hm(this.f20133sg) || sg(this.f20133sg)) && (view = this.zn) != null) {
            view.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.common.mvp mvpVar = this.uhw;
        if (mvpVar != null) {
            mvpVar.fxn(this.f20133sg);
        }
        if (gff(this.f20133sg)) {
            rmu();
        }
        gff.fxn.fxn(SystemClock.elapsedRealtime() - jElapsedRealtime, this.f20133sg, this.rz, this.deg, this.ps);
    }

    public void kg(int i) {
        com.bytedance.sdk.openadsdk.core.jq.dx dxVar = this.ln;
        if (dxVar != null) {
            dxVar.rb(i);
        }
    }

    public static boolean gff(jz jzVar) {
        return jzVar != null && jzVar.lu() == 3 && jzVar.ln() == 38 && jzVar.hyg() == 1;
    }

    public static boolean rlu(jz jzVar) {
        return (jzVar == null || !com.bytedance.sdk.openadsdk.core.rmu.hm().ud() || !jzVar.qu() || kg(jzVar) || hm(jzVar) || sg(jzVar)) ? false : true;
    }

    public static boolean mvp(jz jzVar) {
        if (jzVar != null) {
            return rb(jzVar) || bh(jzVar);
        }
        return false;
    }

    public static boolean dgx(jz jzVar) {
        return jzVar != null && jzVar.fe() == 19;
    }

    public static boolean fxn(jz jzVar) {
        if (jzVar == null || dgx(jzVar) || bh(jzVar) || rb(jzVar)) {
            return false;
        }
        return hm(jzVar) || kg(jzVar) || sg(jzVar);
    }

    public void fxn(int i) {
        com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar = this.ils;
        if (kgVar != null) {
            kgVar.bh();
        }
    }

    public void fxn(float f) {
        try {
            this.ils.ckl();
        } catch (Throwable unused) {
        }
    }

    public void fxn(@NonNull com.bytedance.sdk.openadsdk.core.jq.dx dxVar, FrameLayout frameLayout) {
        this.ln = dxVar;
        this.kwn = frameLayout;
    }

    public void fxn(int i, com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
        float f;
        int iBh;
        if ((i != 3 && !gff(i)) || this.kwn == null || zuVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = this.zz;
        if (atomicBoolean != null) {
            if (i == 1) {
                return;
            }
            if (i == 5 && atomicBoolean.get()) {
                return;
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.zn.getLayoutParams();
        this.gaw = (LinearLayout.LayoutParams) this.bx.getLayoutParams();
        float f2 = layoutParams.weight;
        ud udVarIwp = this.f20133sg.iwp();
        if (gff(i)) {
            if (udVarIwp != null) {
                iBh = udVarIwp.rb();
                f = iBh;
            } else {
                f = 30.0f;
            }
        } else if (udVarIwp != null) {
            iBh = udVarIwp.bh();
            f = iBh;
        } else {
            f = 70.0f;
        }
        float f3 = f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.kwn.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        }
        FrameLayout.LayoutParams layoutParams3 = layoutParams2;
        int i2 = layoutParams3.height;
        int i3 = layoutParams3.width;
        int i4 = layoutParams3.leftMargin;
        int i5 = layoutParams3.topMargin;
        int iKg = wc.kg(this.ci, (float) zuVar.sg());
        int iKg2 = wc.kg(this.ci, (float) zuVar.tw());
        int iKg3 = wc.kg(this.ci, (float) zuVar.rb());
        int iKg4 = wc.kg(this.ci, (float) zuVar.bh());
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.hie = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.hie.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.dx.9
            final /* synthetic */ int bh;
            final /* synthetic */ int dgx;
            final /* synthetic */ LinearLayout.LayoutParams fxn;
            final /* synthetic */ float gff;
            final /* synthetic */ int hie;
            final /* synthetic */ FrameLayout.LayoutParams hm;
            final /* synthetic */ int jq;
            final /* synthetic */ float kg;
            final /* synthetic */ int mvp;
            final /* synthetic */ int rb;
            final /* synthetic */ int rlu;

            /* renamed from: sg */
            final /* synthetic */ int f20134sg;
            final /* synthetic */ int tw;

            public AnonymousClass9(LinearLayout.LayoutParams layoutParams4, float f22, float f32, FrameLayout.LayoutParams layoutParams32, int i32, int iKg5, int i22, int iKg22, int i42, int iKg32, int i52, int iKg42, int i6) {
                layoutParams = layoutParams4;
                f = f22;
                f = f32;
                layoutParams = layoutParams32;
                i = i32;
                i = iKg5;
                i = i22;
                i = iKg22;
                i = i42;
                i = iKg32;
                i = i52;
                i = iKg42;
                i = i6;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                LinearLayout.LayoutParams layoutParams4 = layoutParams;
                float f4 = f;
                layoutParams4.weight = f4 + ((f - f4) * fFloatValue);
                dx.this.gaw.weight = 100.0f - layoutParams.weight;
                if (dx.this.zn != null) {
                    dx.this.zn.setLayoutParams(layoutParams);
                }
                if (dx.this.bx != null) {
                    dx.this.bx.setLayoutParams(dx.this.gaw);
                }
                if (dx.this.gaw.weight < 30.0f) {
                    dx.this.hm(8);
                } else {
                    dx.this.hm(0);
                }
                FrameLayout.LayoutParams layoutParams22 = layoutParams;
                layoutParams22.width = i + ((int) ((i - r2) * fFloatValue));
                layoutParams22.height = i + ((int) ((i - r2) * fFloatValue));
                layoutParams22.leftMargin = i + ((int) ((i - r2) * fFloatValue));
                layoutParams22.topMargin = i + ((int) ((i - r2) * fFloatValue));
                if (dx.this.kwn != null) {
                    dx.this.kwn.setLayoutParams(layoutParams);
                }
                dx.this.fxn(0.0f);
                if (fFloatValue == 1.0f) {
                    if (dx.this.fe != null) {
                        wc.fxn((View) dx.this.fe, 0);
                        if (dx.this.gff(i)) {
                            dx.this.fe.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(dx.this.ci, "tt_ad_zoom_down"));
                            dx.this.fe.setTag(1);
                        } else {
                            dx.this.fe.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(dx.this.ci, "tt_ad_zoom_up"));
                            dx.this.fe.setTag(2);
                        }
                    }
                    if (dx.this.zz == null) {
                        dx.this.zz = new AtomicBoolean();
                    }
                    dx.this.zz.set(dx.this.gff(i));
                }
            }
        });
        com.bytedance.sdk.openadsdk.hm.gff.hm(this.f20133sg, this.rz, i6);
        this.hie.start();
        if (this.vts.compareAndSet(false, true)) {
            this.afz = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.qhf;
        if (mvpVar != null) {
            mvpVar.fxn(true, SystemClock.elapsedRealtime());
        }
        wc.fxn((View) this.fe, 8);
    }

    public boolean fxn(Runnable runnable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.bgy < 100) {
            return false;
        }
        this.bgy = jCurrentTimeMillis;
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }
}
