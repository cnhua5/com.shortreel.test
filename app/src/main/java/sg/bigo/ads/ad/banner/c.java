package sg.bigo.ads.ad.banner;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.camera.video.AudioStats;
import androidx.webkit.ProxyConfig;
import com.bytedance.applog.util.WebViewJsUtil;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.banner.b;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.AdSize;
import sg.bigo.ads.api.BannerAdRequest;
import sg.bigo.ads.api.b.a;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.c.c;
import sg.bigo.ads.core.h.b;
import sg.bigo.ads.core.mraid.e;
import sg.bigo.ads.core.mraid.n;

/* loaded from: classes8.dex */
public final class c<T extends Ad> implements b.InterfaceC0754b {
    WebView a;
    b c;
    Runnable g;
    sg.bigo.ads.core.c.b h;
    h i;
    final T j;
    final sg.bigo.ads.api.core.i k;
    final boolean l;
    public WeakReference<Activity> n;
    public a o;
    public g p;

    @Nullable
    AdOptionsView q;

    @Nullable
    View r;
    boolean s;
    private sg.bigo.ads.core.mraid.e t;
    private View u;

    @NonNull
    private final n v;
    private final Context x;
    private BannerAdRequest y;
    private AdSize z;
    public int b = 1;
    boolean d = false;
    boolean e = false;
    boolean f = false;
    private boolean w = false;
    private final View.OnAttachStateChangeListener A = new View.OnAttachStateChangeListener() { // from class: sg.bigo.ads.ad.banner.c.1
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            sg.bigo.ads.ad.banner.b.e(c.this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            sg.bigo.ads.ad.banner.b.f(c.this);
            view.removeOnAttachStateChangeListener(this);
        }
    };
    final AtomicBoolean m = new AtomicBoolean(false);

    /* renamed from: sg.bigo.ads.ad.banner.c$1 */
    public class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            sg.bigo.ads.ad.banner.b.e(c.this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            sg.bigo.ads.ad.banner.b.f(c.this);
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.c$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ WebView a;

        public AnonymousClass2(WebView webView) {
            webView = webView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.C0836b c0836b;
            long j;
            long jA;
            long j2;
            long jA2;
            long j3;
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Notify webView performance stat.");
            sg.bigo.ads.core.h.b bVar = (sg.bigo.ads.core.h.b) webView;
            if (sg.bigo.ads.api.a.i.a.n().a(0) || sg.bigo.ads.api.a.i.a.n().a(1)) {
                b.C0836b c0836b2 = bVar.h;
                sg.bigo.ads.core.h.b.a(c0836b2);
                if (sg.bigo.ads.api.a.i.a.n().a(1)) {
                    if (bVar.i == null) {
                        bVar.i = new b.c(bVar, (byte) 0);
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    c0836b2.d = bVar.i.a();
                    c0836b2.g = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    c0836b2.f = SystemClock.elapsedRealtime();
                }
                c0836b = c0836b2;
            } else {
                c0836b = null;
            }
            if (c0836b != null) {
                Boolean bool = c0836b.c;
                if (bool == null && c0836b.d == null) {
                    return;
                }
                Boolean bool2 = c0836b.d;
                if (bool != null) {
                    long j4 = bool.booleanValue() ? 1L : 0L;
                    jA = sg.bigo.ads.ad.banner.b.a(c.this, c0836b.e);
                    j = j4;
                } else {
                    j = -1;
                    jA = -1;
                }
                if (bool2 != null) {
                    long j5 = bool2.booleanValue() ? 1L : 0L;
                    long j6 = c0836b.g;
                    jA2 = sg.bigo.ads.ad.banner.b.a(c.this, c0836b.f);
                    j2 = j5;
                    j3 = j6;
                } else {
                    j2 = -1;
                    jA2 = -1;
                    j3 = -1;
                }
                sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Stat check blank resutl.");
                sg.bigo.ads.core.d.b.a(c.this.k, j, jA, j2, jA2, j3);
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.c$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ a.InterfaceC0795a a;

        public AnonymousClass3(a.InterfaceC0795a interfaceC0795a) {
            interfaceC0795a = interfaceC0795a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            if (cVar.b != 0) {
                if (cVar.b(interfaceC0795a)) {
                    return;
                }
                interfaceC0795a.a(new sg.bigo.ads.api.core.d(3001, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_DB_VALUE, "Adx media load error when preload"));
                return;
            }
            b bVar = cVar.c;
            if (bVar != null) {
                bVar.a();
            }
            c.this.c = new b(interfaceC0795a);
            b bVar2 = c.this.c;
            bVar2.a.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.banner.c.b.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b.this.b();
                }
            }, 15000L);
            c cVar2 = c.this;
            if (cVar2.b(cVar2.c)) {
                return;
            }
            c.this.c.a(new sg.bigo.ads.api.core.d(3001, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_DB_VALUE, "Adx media load error when preload"));
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.c$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.b();
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.c$5 */
    public class AnonymousClass5 implements e.a {
        final /* synthetic */ a.InterfaceC0795a a;

        public AnonymousClass5(a.InterfaceC0795a interfaceC0795a) {
            interfaceC0795a = interfaceC0795a;
        }

        @Override // sg.bigo.ads.core.mraid.e.b
        public final void a() {
            c cVar = c.this;
            cVar.e = true;
            cVar.f = false;
            Runnable runnable = cVar.g;
            if (runnable != null) {
                runnable.run();
            }
            a.InterfaceC0795a interfaceC0795a = interfaceC0795a;
            if (interfaceC0795a != null) {
                interfaceC0795a.b();
            }
            c cVar2 = c.this;
            WebView webView = cVar2.a;
            if (webView != null && cVar2.l) {
                webView.loadUrl(WebViewJsUtil.JS_URL_PREFIX + sg.bigo.ads.common.utils.i.a);
            }
            c cVar3 = c.this;
            sg.bigo.ads.core.c.c cVar4 = c.a.a;
            c cVar5 = c.this;
            cVar3.h = cVar4.a(cVar5.a, cVar5.q, cVar5.r);
            c cVar6 = c.this;
            if (cVar6.d) {
                cVar6.h();
                c.this.g();
                sg.bigo.ads.core.c.b bVar = c.this.h;
                if (bVar != null) {
                    bVar.a();
                }
            }
            sg.bigo.ads.ad.banner.b.b(c.this);
        }

        @Override // sg.bigo.ads.core.mraid.e.b
        public final void b() {
            c.this.f = false;
            a.InterfaceC0795a interfaceC0795a = interfaceC0795a;
            if (interfaceC0795a != null) {
                interfaceC0795a.a(new sg.bigo.ads.api.core.d(3001, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_DB_VALUE, "Adx media load error"));
            }
            sg.bigo.ads.ad.banner.b.c(c.this);
        }

        @Override // sg.bigo.ads.core.mraid.e.b
        public final void c() {
        }

        @Override // sg.bigo.ads.core.mraid.e.b
        public final void d() {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "onExpand");
        }

        @Override // sg.bigo.ads.core.mraid.e.b
        public final void e() {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "onResize");
        }

        @Override // sg.bigo.ads.core.mraid.e.b
        public final void f() {
        }

        @Override // sg.bigo.ads.core.mraid.e.b
        public final void g() {
            h hVar = c.this.i;
            if (hVar != null) {
                hVar.a();
            }
        }

        @Override // sg.bigo.ads.core.mraid.e.a
        public final void a(String str, String str2) {
            String str3;
            String strValueOf;
            String strConcat;
            StringBuilder sb;
            c cVar = c.this;
            try {
                if (!TextUtils.equals(str, "om_adEvent")) {
                    if (TextUtils.equals(str, "om_errorEvent") && TextUtils.equals(new JSONObject(str2).optString("type"), "om_adEvent")) {
                        sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "notifyCustomJsExecuteError.");
                        h hVar = cVar.i;
                        if (hVar != null) {
                            hVar.b();
                            return;
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = jSONObject.optString("adSessionId");
                String strOptString2 = jSONObject.optString("type");
                int iHashCode = strOptString2.hashCode();
                if (iHashCode != -1097519099) {
                    if (iHashCode != 10775234) {
                        if (iHashCode != 120623625) {
                            return;
                        }
                        strOptString2.equals("impression");
                        return;
                    }
                    if (strOptString2.equals("geometryChange")) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (cVar.m.get()) {
                            strConcat = "notifyCustomJsOmGeometryChange return, already called.";
                        } else {
                            if (cVar.i == null) {
                                sb = new StringBuilder("notifyCustomJsOmGeometryChange return, mListener is null, adSessionId=");
                                sb.append(strOptString);
                                sb.append(", dataJson=");
                                sb.append(jSONObjectOptJSONObject);
                            } else if (jSONObjectOptJSONObject == null) {
                                str3 = "notifyCustomJsOmGeometryChange return, dataJson is null, adSessionId=";
                                strValueOf = String.valueOf(strOptString);
                            } else {
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("adView");
                                if (jSONObjectOptJSONObject2 == null) {
                                    sb = new StringBuilder("notifyCustomJsOmGeometryChange return, adViewJson is null, adSessionId=");
                                    sb.append(strOptString);
                                    sb.append(", dataJson=");
                                    sb.append(jSONObjectOptJSONObject);
                                } else {
                                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("onScreenGeometry");
                                    if (jSONObjectOptJSONObject3 != null) {
                                        double dOptDouble = jSONObjectOptJSONObject3.optDouble("pixels", AudioStats.AUDIO_AMPLITUDE_NONE);
                                        sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "notifyCustomJsOmGeometryChange, adSessionId=" + strOptString + ", pixels=" + dOptDouble);
                                        if (dOptDouble > AudioStats.AUDIO_AMPLITUDE_NONE) {
                                            cVar.m.set(true);
                                            cVar.i.a(strOptString);
                                            return;
                                        }
                                        return;
                                    }
                                    sb = new StringBuilder("notifyCustomJsOmGeometryChange return, onScreenGeometryJson is null, adSessionId=");
                                    sb.append(strOptString);
                                    sb.append(", dataJson=");
                                    sb.append(jSONObjectOptJSONObject);
                                }
                            }
                            strConcat = sb.toString();
                        }
                        sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", strConcat);
                    }
                    return;
                }
                if (!strOptString2.equals("loaded")) {
                    return;
                }
                str3 = "notifyCustomJsOmLoadedEvent, adSessionId=";
                strValueOf = String.valueOf(strOptString);
                strConcat = str3.concat(strValueOf);
                sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", strConcat);
            } catch (JSONException unused) {
            }
        }

        @Override // sg.bigo.ads.core.mraid.e.b
        public final boolean b(Activity activity, int i) {
            return false;
        }

        @Override // sg.bigo.ads.core.mraid.e.b
        public final void a(@NonNull String str, @Nullable sg.bigo.ads.common.i iVar) {
            String str2;
            String str3;
            int i;
            sg.bigo.ads.api.core.e eVar = new sg.bigo.ads.api.core.e();
            if (c.this.k.f().c() != 0) {
                Context contextE = c.this.e();
                T t = c.this.j;
                sg.bigo.ads.controller.landing.d.a(contextE, (sg.bigo.ads.ad.c<?, ?>) (t instanceof sg.bigo.ads.ad.c ? (sg.bigo.ads.ad.c) t : null));
                i = 1;
            } else {
                c cVar = c.this;
                if (str.startsWith(ProxyConfig.MATCH_HTTP)) {
                    str3 = str;
                    str2 = "";
                } else {
                    str2 = str;
                    str3 = "";
                }
                c.b bVarN = cVar.k.N();
                T t2 = cVar.j;
                eVar = sg.bigo.ads.controller.landing.d.a(cVar.e(), str2, str3, bVarN.g(), cVar.k.a(2), bVarN.c(), bVarN.d(), (sg.bigo.ads.ad.c<?, ?>) (t2 instanceof sg.bigo.ads.ad.c ? (sg.bigo.ads.ad.c) t2 : null), cVar.k.ar());
                i = 0;
            }
            eVar.g = i;
            h hVar = c.this.i;
            if (hVar != null) {
                hVar.a(iVar, eVar);
            }
        }

        @Override // sg.bigo.ads.core.mraid.e.b
        public final boolean a(Activity activity, int i) {
            return false;
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.c$6 */
    public class AnonymousClass6 implements e.d {
        public AnonymousClass6() {
        }

        @Override // sg.bigo.ads.core.mraid.e.d
        public final void a() {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "onReady");
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.c$7 */
    public class AnonymousClass7 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ FrameLayout a;

        public AnonymousClass7(FrameLayout frameLayout) {
            frameLayout = frameLayout;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            c cVar = c.this;
            if (cVar.a == null) {
                return;
            }
            if (cVar.q != null && !q.a((CharSequence) cVar.k.l())) {
                c cVar2 = c.this;
                AdOptionsView adOptionsView = cVar2.q;
                sg.bigo.ads.api.core.i iVar = cVar2.k;
                adOptionsView.a(iVar, iVar.l());
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388661);
            layoutParams.topMargin = Math.max(c.this.a.getTop(), 0);
            layoutParams.rightMargin = Math.max(frameLayout.getRight() - c.this.a.getRight(), 0);
            layoutParams.setMarginEnd(Math.max(frameLayout.getRight() - c.this.a.getRight(), 0));
            u.a(c.this.r, frameLayout, layoutParams, -1);
            c cVar3 = c.this;
            u.a(cVar3.q, cVar3.a, null, -1);
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.c$8 */
    public class AnonymousClass8 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ FrameLayout a;

        public AnonymousClass8(FrameLayout frameLayout) {
            frameLayout = frameLayout;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (c.this.a == null) {
                return;
            }
            View viewA = c.a(c.this, c.a(frameLayout.getContext(), true));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = sg.bigo.ads.common.utils.e.a(frameLayout.getContext(), 16);
            layoutParams.setMarginStart(sg.bigo.ads.common.utils.e.a(frameLayout.getContext(), 16));
            layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(frameLayout.getContext(), 28);
            u.a(viewA, frameLayout, layoutParams, -1);
            TextView textViewA = c.a(frameLayout.getContext(), true, c.this.k.i());
            if (textViewA != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                textViewA.measure(-2, -2);
                layoutParams2.topMargin = Math.max((c.this.a.getBottom() - textViewA.getMeasuredHeight()) - 10, 0);
                layoutParams2.leftMargin = c.this.a.getLeft() + sg.bigo.ads.common.utils.e.a(c.this.a.getContext(), 10);
                layoutParams2.setMarginStart(c.this.a.getLeft() + sg.bigo.ads.common.utils.e.a(c.this.a.getContext(), 10));
                u.a(textViewA, frameLayout, layoutParams2, -1);
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.c$9 */
    public class AnonymousClass9 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ FrameLayout a;

        public AnonymousClass9(FrameLayout frameLayout) {
            frameLayout = frameLayout;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            c cVar = c.this;
            WebView webView = cVar.a;
            if (webView == null) {
                return;
            }
            a aVar = cVar.o;
            if (aVar != null) {
                webView.getLeft();
                int top2 = c.this.a.getTop();
                int right = c.this.a.getRight();
                c.this.a.getBottom();
                aVar.a(top2, right);
            }
            FrameLayout frameLayout = frameLayout;
            if (frameLayout == null) {
                return;
            }
            Context context = frameLayout.getContext();
            View viewA = c.a(c.this, c.a(context, true));
            viewA.measure(-2, -2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = Math.max(c.this.a.getTop() + sg.bigo.ads.common.utils.e.a(context, 10), 0);
            layoutParams.leftMargin = c.this.a.getLeft() + sg.bigo.ads.common.utils.e.a(context, 10);
            u.a(viewA, frameLayout, layoutParams, -1);
            TextView textViewA = c.a(context, true, c.this.k.i());
            if (textViewA != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                textViewA.measure(-2, -2);
                layoutParams2.topMargin = Math.max((c.this.a.getBottom() - textViewA.getMeasuredHeight()) - 10, 0);
                layoutParams2.leftMargin = c.this.a.getLeft() + sg.bigo.ads.common.utils.e.a(context, 10);
                layoutParams2.setMarginStart(c.this.a.getLeft() + sg.bigo.ads.common.utils.e.a(context, 10));
                u.a(textViewA, frameLayout, layoutParams2, -1);
            }
        }
    }

    public interface a {
        void a(int i, int i2);
    }

    public static class b implements a.InterfaceC0795a {
        private a.InterfaceC0795a c;
        private boolean b = false;
        Handler a = new Handler();

        /* renamed from: sg.bigo.ads.ad.banner.c$b$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.b();
            }
        }

        public b(a.InterfaceC0795a interfaceC0795a) {
            this.c = interfaceC0795a;
        }

        private boolean c() {
            if (this.b) {
                return true;
            }
            this.a.removeCallbacks(null);
            this.b = true;
            return false;
        }

        public final void a() {
            a(new sg.bigo.ads.api.core.d(3001, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_DB_VALUE, "Adx media load error because of destroying before loaded"));
        }

        @Override // sg.bigo.ads.api.b.a.InterfaceC0795a
        public final void b() {
            a.InterfaceC0795a interfaceC0795a;
            if (c() || (interfaceC0795a = this.c) == null) {
                return;
            }
            interfaceC0795a.b();
        }

        @Override // sg.bigo.ads.api.b.a.InterfaceC0795a
        public final void a(sg.bigo.ads.api.core.d dVar) {
            a.InterfaceC0795a interfaceC0795a;
            if (c() || (interfaceC0795a = this.c) == null) {
                return;
            }
            interfaceC0795a.a(dVar);
        }
    }

    public c(Context context, sg.bigo.ads.api.core.g gVar, T t, sg.bigo.ads.api.core.i iVar, @NonNull n nVar, h hVar, boolean z) {
        this.x = context;
        this.j = t;
        this.k = iVar;
        this.v = nVar;
        this.i = hVar;
        this.l = z;
        if (gVar != null) {
            sg.bigo.ads.api.b bVar = gVar.c;
            if (bVar instanceof BannerAdRequest) {
                this.y = (BannerAdRequest) bVar;
            }
        }
    }

    public static /* synthetic */ View a(c cVar, View view) {
        LinearLayout linearLayout = new LinearLayout(cVar.x);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        if (view != null) {
            linearLayout.addView(view);
        }
        if (!q.a((CharSequence) cVar.k.l())) {
            if (cVar.q == null) {
                cVar.q = new AdOptionsView(cVar.x);
            }
            AdOptionsView adOptionsView = cVar.q;
            sg.bigo.ads.api.core.i iVar = cVar.k;
            adOptionsView.a(iVar, iVar.l());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(cVar.x, 16), sg.bigo.ads.common.utils.e.a(cVar.x, 16), 8388659);
            layoutParams.leftMargin = sg.bigo.ads.common.utils.e.a(cVar.x, 10);
            cVar.q.setLayoutParams(layoutParams);
            linearLayout.addView(cVar.q);
        }
        return linearLayout;
    }

    public final void b() {
        try {
            sg.bigo.ads.ad.banner.b.h(this);
            sg.bigo.ads.core.c.b bVar = this.h;
            if (bVar != null) {
                bVar.b();
            }
            b bVar2 = this.c;
            if (bVar2 != null) {
                bVar2.a();
            }
            if (this.g != null) {
                this.g = null;
            }
            sg.bigo.ads.core.mraid.e eVar = this.t;
            if (eVar != null) {
                eVar.e();
                this.t = null;
            }
            View view = this.u;
            if (view != null) {
                view.removeOnAttachStateChangeListener(this.A);
                this.u = null;
            }
            WebView webView = this.a;
            if (webView != null) {
                u.b(webView);
                this.a = null;
            }
        } catch (Throwable unused) {
        }
    }

    @NonNull
    public final View c() {
        if (this.u == null) {
            sg.bigo.ads.common.t.a.a(2, "BannerAd", "The banner ad is not ready, an empty view will be retrieved.");
            this.u = new FrameLayout(this.x);
        }
        sg.bigo.ads.ad.banner.b.d(this);
        this.u.addOnAttachStateChangeListener(this.A);
        return this.u;
    }

    public final String d() {
        sg.bigo.ads.api.core.i iVar = this.k;
        return iVar != null ? iVar.z() : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0053 A[PHI: r0 r1
  0x0053: PHI (r0v11 android.app.Activity) = (r0v6 android.app.Activity), (r0v13 android.app.Activity) binds: [B:86:0x0094, B:70:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x0053: PHI (r1v3 T extends sg.bigo.ads.api.Ad) = (r1v1 T extends sg.bigo.ads.api.Ad), (r1v6 T extends sg.bigo.ads.api.Ad) binds: [B:86:0x0094, B:70:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.content.Context e() {
        /*
            r8 = this;
            java.lang.ref.WeakReference<android.app.Activity> r0 = r8.n
            r1 = 3
            r2 = 0
            java.lang.String r3 = "BannerAd"
            if (r0 == 0) goto L22
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 == 0) goto L22
            java.lang.String r4 = "Interstitial/Reward Video banner ad get activity context from show(Activity activity)."
            sg.bigo.ads.common.t.a.a(r2, r1, r3, r4)
            T extends sg.bigo.ads.api.Ad r4 = r8.j
            boolean r5 = r4 instanceof sg.bigo.ads.ad.c
            if (r5 == 0) goto L23
            sg.bigo.ads.ad.c r4 = (sg.bigo.ads.ad.c) r4
            r5 = 1
            r4.b(r5)
            goto L23
        L22:
            r0 = 0
        L23:
            if (r0 != 0) goto L97
            sg.bigo.ads.api.a.h r4 = sg.bigo.ads.api.a.i.a
            sg.bigo.ads.core.mraid.n r5 = r8.v
            sg.bigo.ads.core.mraid.n r6 = sg.bigo.ads.core.mraid.n.INTERSTITIAL
            r7 = 2
            if (r5 != r6) goto L59
            if (r4 == 0) goto L97
            sg.bigo.ads.api.a.j r4 = r4.n()
            r5 = 16
            boolean r4 = r4.a(r5)
            if (r4 == 0) goto L97
            android.app.Activity r0 = sg.bigo.ads.common.f.b.b()
            if (r0 != 0) goto L48
            java.lang.String r1 = "Interstitial/Reward Video banner ad failed to get activity context."
        L44:
            sg.bigo.ads.common.t.a.a(r2, r3, r1)
            goto L97
        L48:
            java.lang.String r4 = "Interstitial/Reward Video banner ad get activity context from current activity."
            sg.bigo.ads.common.t.a.a(r2, r1, r3, r4)
            T extends sg.bigo.ads.api.Ad r1 = r8.j
            boolean r2 = r1 instanceof sg.bigo.ads.ad.c
            if (r2 == 0) goto L97
        L53:
            sg.bigo.ads.ad.c r1 = (sg.bigo.ads.ad.c) r1
            r1.b(r7)
            goto L97
        L59:
            if (r4 == 0) goto L97
            sg.bigo.ads.api.a.j r4 = r4.n()
            r5 = 17
            boolean r4 = r4.a(r5)
            if (r4 == 0) goto L97
            android.view.View r4 = r8.u     // Catch: java.lang.Exception -> L80
            android.app.Activity r4 = sg.bigo.ads.common.utils.c.a(r4)     // Catch: java.lang.Exception -> L80
            if (r4 == 0) goto L80
            java.lang.String r0 = "Banner ad get activity context from view."
            sg.bigo.ads.common.t.a.a(r2, r1, r3, r0)     // Catch: java.lang.Exception -> L7f
            T extends sg.bigo.ads.api.Ad r0 = r8.j     // Catch: java.lang.Exception -> L7f
            boolean r5 = r0 instanceof sg.bigo.ads.ad.c     // Catch: java.lang.Exception -> L7f
            if (r5 == 0) goto L7f
            sg.bigo.ads.ad.c r0 = (sg.bigo.ads.ad.c) r0     // Catch: java.lang.Exception -> L7f
            r0.b(r1)     // Catch: java.lang.Exception -> L7f
        L7f:
            r0 = r4
        L80:
            if (r0 != 0) goto L97
            android.app.Activity r0 = sg.bigo.ads.common.f.b.b()
            if (r0 != 0) goto L8b
            java.lang.String r1 = "Banner ad failed to get activity context."
            goto L44
        L8b:
            java.lang.String r4 = "Banner ad get activity context from current activity."
            sg.bigo.ads.common.t.a.a(r2, r1, r3, r4)
            T extends sg.bigo.ads.api.Ad r1 = r8.j
            boolean r2 = r1 instanceof sg.bigo.ads.ad.c
            if (r2 == 0) goto L97
            goto L53
        L97:
            if (r0 != 0) goto L9b
            android.content.Context r0 = r8.x
        L9b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.banner.c.e():android.content.Context");
    }

    public final void f() {
        sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "performImpression");
        sg.bigo.ads.ad.banner.b.g(this);
        T t = this.j;
        if (t instanceof e) {
            ((e) t).a(sg.bigo.ads.ad.banner.b.i(this));
        }
        if (this.d) {
            return;
        }
        this.d = true;
        if (this.e) {
            h();
            g();
            sg.bigo.ads.core.c.b bVar = this.h;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public final void g() {
        if (this.a != null) {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "javascript:onViewImpression()");
            this.a.loadUrl("javascript:onViewImpression()");
        }
    }

    public final void h() {
        WebView webView = this.a;
        if (this.w || !(webView instanceof sg.bigo.ads.core.h.b)) {
            return;
        }
        this.w = true;
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.banner.c.2
            final /* synthetic */ WebView a;

            public AnonymousClass2(WebView webView2) {
                webView = webView2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.C0836b c0836b;
                long j;
                long jA;
                long j2;
                long jA2;
                long j3;
                sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Notify webView performance stat.");
                sg.bigo.ads.core.h.b bVar = (sg.bigo.ads.core.h.b) webView;
                if (sg.bigo.ads.api.a.i.a.n().a(0) || sg.bigo.ads.api.a.i.a.n().a(1)) {
                    b.C0836b c0836b2 = bVar.h;
                    sg.bigo.ads.core.h.b.a(c0836b2);
                    if (sg.bigo.ads.api.a.i.a.n().a(1)) {
                        if (bVar.i == null) {
                            bVar.i = new b.c(bVar, (byte) 0);
                        }
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        c0836b2.d = bVar.i.a();
                        c0836b2.g = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        c0836b2.f = SystemClock.elapsedRealtime();
                    }
                    c0836b = c0836b2;
                } else {
                    c0836b = null;
                }
                if (c0836b != null) {
                    Boolean bool = c0836b.c;
                    if (bool == null && c0836b.d == null) {
                        return;
                    }
                    Boolean bool2 = c0836b.d;
                    if (bool != null) {
                        long j4 = bool.booleanValue() ? 1L : 0L;
                        jA = sg.bigo.ads.ad.banner.b.a(c.this, c0836b.e);
                        j = j4;
                    } else {
                        j = -1;
                        jA = -1;
                    }
                    if (bool2 != null) {
                        long j5 = bool2.booleanValue() ? 1L : 0L;
                        long j6 = c0836b.g;
                        jA2 = sg.bigo.ads.ad.banner.b.a(c.this, c0836b.f);
                        j2 = j5;
                        j3 = j6;
                    } else {
                        j2 = -1;
                        jA2 = -1;
                        j3 = -1;
                    }
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Stat check blank resutl.");
                    sg.bigo.ads.core.d.b.a(c.this.k, j, jA, j2, jA2, j3);
                }
            }
        });
    }

    public final AdSize i() {
        List<AdSize> list;
        if (this.z == null) {
            BannerAdRequest bannerAdRequest = this.y;
            if (bannerAdRequest != null && (list = bannerAdRequest.h) != null) {
                Iterator<AdSize> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    AdSize next = it.next();
                    if (!next.a.equals(AdSize.ADAPTIVE)) {
                        this.z = next;
                        break;
                    }
                }
            }
            if (this.z == null) {
                Context context = this.x;
                this.z = sg.bigo.ads.common.utils.e.c(context, context.getResources().getDisplayMetrics().widthPixels) > 720 ? AdSize.LEADERBOARD : AdSize.BANNER;
            }
        }
        return this.z;
    }

    public static TextView a(Context context, boolean z) {
        if (!z) {
            return null;
        }
        TextView textView = new TextView(context);
        textView.setText(sg.bigo.ads.common.utils.a.a(context, R.string.bigo_ad_tag, new Object[0]));
        textView.setBackgroundResource(R.drawable.bigo_ad_bg_ad_tag_white_border);
        textView.setTextColor(q.b("#B2FFFFFF", -1));
        textView.setTextSize(9.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(sg.bigo.ads.common.utils.e.a(context, 3), sg.bigo.ads.common.utils.e.a(context, 1), sg.bigo.ads.common.utils.e.a(context, 3), sg.bigo.ads.common.utils.e.a(context, 1));
        return textView;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: sg.bigo.ads.core.h.a.1.<init>(sg.bigo.ads.core.h.a, android.content.Context):void, class status: NOT_LOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    /* JADX WARN: Removed duplicated region for block: B:274:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0246  */
    @androidx.annotation.UiThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean c(@androidx.annotation.Nullable sg.bigo.ads.api.b.a.InterfaceC0795a r13) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.banner.c.c(sg.bigo.ads.api.b.a$a):boolean");
    }

    @UiThread
    public final boolean b(@Nullable a.InterfaceC0795a interfaceC0795a) {
        if (this.s) {
            return true;
        }
        boolean zC = c(interfaceC0795a);
        this.s = zC;
        return zC;
    }

    public static TextView a(Context context, boolean z, String str) {
        if (!z || q.a((CharSequence) str)) {
            return null;
        }
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setBackgroundResource(R.drawable.bigo_ad_banner_advertiser_background);
        textView.setTextColor(-1);
        textView.setTextSize(9.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxWidth(sg.bigo.ads.common.utils.e.a(context, 240));
        textView.setBackgroundColor(q.b("#FFD6D9DB", -7829368));
        textView.setPadding(sg.bigo.ads.common.utils.e.a(context, 4), sg.bigo.ads.common.utils.e.a(context, 1), sg.bigo.ads.common.utils.e.a(context, 4), sg.bigo.ads.common.utils.e.a(context, 1));
        return textView;
    }

    public final void a() {
        if (sg.bigo.ads.common.n.d.b()) {
            b();
        } else {
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.banner.c.4
                public AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c.this.b();
                }
            });
        }
    }

    private void a(FrameLayout.LayoutParams layoutParams, int i, int i2) {
        layoutParams.width = i;
        layoutParams.height = i2;
        layoutParams.gravity = 17;
        this.u.setMinimumHeight(i2);
    }

    public final void a(a.InterfaceC0795a interfaceC0795a) {
        sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.banner.c.3
            final /* synthetic */ a.InterfaceC0795a a;

            public AnonymousClass3(a.InterfaceC0795a interfaceC0795a2) {
                interfaceC0795a = interfaceC0795a2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                c cVar = c.this;
                if (cVar.b != 0) {
                    if (cVar.b(interfaceC0795a)) {
                        return;
                    }
                    interfaceC0795a.a(new sg.bigo.ads.api.core.d(3001, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_DB_VALUE, "Adx media load error when preload"));
                    return;
                }
                b bVar = cVar.c;
                if (bVar != null) {
                    bVar.a();
                }
                c.this.c = new b(interfaceC0795a);
                b bVar2 = c.this.c;
                bVar2.a.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.banner.c.b.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.b();
                    }
                }, 15000L);
                c cVar2 = c.this;
                if (cVar2.b(cVar2.c)) {
                    return;
                }
                c.this.c.a(new sg.bigo.ads.api.core.d(3001, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_DB_VALUE, "Adx media load error when preload"));
            }
        });
    }
}
