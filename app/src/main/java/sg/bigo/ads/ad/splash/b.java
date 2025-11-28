package sg.bigo.ads.ad.splash;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.w;
import sg.bigo.ads.ad.interstitial.x;
import sg.bigo.ads.ad.splash.a.c;
import sg.bigo.ads.ad.splash.a.e;
import sg.bigo.ads.ad.splash.a.f;
import sg.bigo.ads.ad.splash.a.h;
import sg.bigo.ads.ad.splash.a.j;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.SplashAd;
import sg.bigo.ads.api.SplashAdInteractionListener;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.api.b.d;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.p;
import sg.bigo.ads.common.i;
import sg.bigo.ads.common.n.d;
import sg.bigo.ads.common.utils.n;
import sg.bigo.ads.common.utils.u;

/* loaded from: classes8.dex */
public final class b extends sg.bigo.ads.ad.c<SplashAd, sg.bigo.ads.core.a.a> implements SplashAd {

    @Nullable
    public final m A;
    public final g B;
    private h C;
    private sg.bigo.ads.ad.splash.a.a D;
    private long E;

    @NonNull
    private final m F;
    private ViewGroup G;
    private AdCountDownButton H;
    private n I;
    private Runnable J;
    private Runnable K;
    private Runnable L;
    private Runnable M;
    private n N;
    private long X;
    private long Y;
    public sg.bigo.ads.ad.splash.a.g w;

    @NonNull
    public final sg.bigo.ads.ad.b.c x;
    boolean y;

    @NonNull
    final c z;

    /* renamed from: sg.bigo.ads.ad.splash.b$1 */
    public class AnonymousClass1 extends c {
        public AnonymousClass1() {
        }

        @Override // sg.bigo.ads.ad.splash.c, sg.bigo.ads.api.AdInteractionListener
        public final void onAdClicked() {
            super.onAdClicked();
            if (b.this.C != null) {
                b.this.C.b();
            }
        }

        @Override // sg.bigo.ads.ad.splash.c, sg.bigo.ads.api.SplashAdInteractionListener
        public final void onAdFinished() {
            super.onAdFinished();
        }

        @Override // sg.bigo.ads.ad.splash.c, sg.bigo.ads.api.AdInteractionListener
        public final void onAdImpression() {
            super.onAdImpression();
            b.this.E = SystemClock.elapsedRealtime();
            if (b.this.C != null) {
                b.this.C.a();
            }
            b.this.x();
        }
    }

    /* renamed from: sg.bigo.ads.ad.splash.b$10 */
    public class AnonymousClass10 extends n {

        /* renamed from: sg.bigo.ads.ad.splash.b$10$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.a(8, 12);
            }
        }

        public AnonymousClass10(long j) {
            super(j, 1000L);
        }

        @Override // sg.bigo.ads.common.utils.n
        public final void a() {
            b bVar = b.this;
            if (bVar.i || bVar.H()) {
                return;
            }
            d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.10.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b.this.a(8, 12);
                }
            });
        }

        @Override // sg.bigo.ads.common.utils.n
        public final void a(long j) {
        }
    }

    /* renamed from: sg.bigo.ads.ad.splash.b$11 */
    public class AnonymousClass11 implements Runnable {
        final /* synthetic */ ViewGroup a;

        /* renamed from: sg.bigo.ads.ad.splash.b$11$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                b.a(b.this, viewGroup);
            }
        }

        public AnonymousClass11(ViewGroup viewGroup) {
            viewGroup = viewGroup;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            if (bVar.i) {
                return;
            }
            d.a(bVar.L);
            if (b.this.w != null) {
                b.this.w.a(this);
            }
            d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.11.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                    b.a(b.this, viewGroup);
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.splash.b$12 */
    public class AnonymousClass12 implements Runnable {
        final /* synthetic */ ViewGroup a;

        public AnonymousClass12(ViewGroup viewGroup) {
            viewGroup = viewGroup;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            if (bVar.i) {
                return;
            }
            bVar.M();
            b.a(b.this, viewGroup);
        }
    }

    /* renamed from: sg.bigo.ads.ad.splash.b$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (b.this.A() || b.this.H.getVisibility() == 0) {
                return;
            }
            b.this.H.setVisibility(0);
            sg.bigo.ads.ad.interstitial.c.b((View) b.this.H);
        }
    }

    /* renamed from: sg.bigo.ads.ad.splash.b$3 */
    public class AnonymousClass3 implements w {
        final /* synthetic */ ViewGroup a;

        /* renamed from: sg.bigo.ads.ad.splash.b$3$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap a;

            /* renamed from: sg.bigo.ads.ad.splash.b$3$1$1 */
            public class C07941 implements ValueCallback<Bitmap> {
                final /* synthetic */ ImageView a;

                public C07941(ImageView imageView) {
                    imageView = imageView;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 != null) {
                        imageView.setImageBitmap(bitmap2);
                    }
                }
            }

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ImageView imageView;
                View viewFindViewWithTag = viewGroup.findViewWithTag("adview_background_main_tag");
                if (viewFindViewWithTag instanceof ImageView) {
                    imageView = (ImageView) viewFindViewWithTag;
                } else {
                    Context context = viewGroup.getContext();
                    if (context != null) {
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setTag("adview_background_main_tag");
                        imageView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        u.a(imageView2, viewGroup, null, 0);
                        imageView = imageView2;
                    } else {
                        imageView = null;
                    }
                }
                if (imageView != null) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    sg.bigo.ads.common.utils.d.a(imageView.getContext(), bitmap, new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.splash.b.3.1.1
                        final /* synthetic */ ImageView a;

                        public C07941(ImageView imageView3) {
                            imageView = imageView3;
                        }

                        @Override // android.webkit.ValueCallback
                        public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                            Bitmap bitmap2 = bitmap;
                            if (bitmap2 != null) {
                                imageView.setImageBitmap(bitmap2);
                            }
                        }
                    });
                }
            }
        }

        public AnonymousClass3(ViewGroup viewGroup) {
            viewGroup = viewGroup;
        }

        @Override // sg.bigo.ads.ad.interstitial.w
        public final void a() {
            Bitmap bitmap = sg.bigo.ads.ad.splash.a.b.j;
            if (b.this.i || bitmap == null) {
                return;
            }
            d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.3.1
                final /* synthetic */ Bitmap a;

                /* renamed from: sg.bigo.ads.ad.splash.b$3$1$1 */
                public class C07941 implements ValueCallback<Bitmap> {
                    final /* synthetic */ ImageView a;

                    public C07941(ImageView imageView3) {
                        imageView = imageView3;
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null) {
                            imageView.setImageBitmap(bitmap2);
                        }
                    }
                }

                public AnonymousClass1(Bitmap bitmap2) {
                    bitmap = bitmap2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView3;
                    View viewFindViewWithTag = viewGroup.findViewWithTag("adview_background_main_tag");
                    if (viewFindViewWithTag instanceof ImageView) {
                        imageView3 = (ImageView) viewFindViewWithTag;
                    } else {
                        Context context = viewGroup.getContext();
                        if (context != null) {
                            ImageView imageView2 = new ImageView(context);
                            imageView2.setTag("adview_background_main_tag");
                            imageView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                            u.a(imageView2, viewGroup, null, 0);
                            imageView3 = imageView2;
                        } else {
                            imageView3 = null;
                        }
                    }
                    if (imageView3 != null) {
                        imageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        sg.bigo.ads.common.utils.d.a(imageView3.getContext(), bitmap, new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.splash.b.3.1.1
                            final /* synthetic */ ImageView a;

                            public C07941(ImageView imageView32) {
                                imageView = imageView32;
                            }

                            @Override // android.webkit.ValueCallback
                            public final /* synthetic */ void onReceiveValue(Bitmap bitmap2) {
                                Bitmap bitmap22 = bitmap2;
                                if (bitmap22 != null) {
                                    imageView.setImageBitmap(bitmap22);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.splash.b$4 */
    public class AnonymousClass4 implements d.a<NativeAd> {
        final /* synthetic */ d.a a;

        /* renamed from: sg.bigo.ads.ad.splash.b$4$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if ((b.this.P() || b.this.Q()) && b.this.w == null) {
                    b bVar = b.this;
                    m unused = bVar.F;
                    m unused2 = b.this.A;
                    b bVar2 = b.this;
                    bVar.w = new sg.bigo.ads.ad.splash.a.g(bVar2, bVar2.B.b, b.this.B.a);
                }
            }
        }

        public AnonymousClass4(d.a aVar) {
            aVar = aVar;
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final /* synthetic */ void a(Ad ad) {
            b bVar = b.this;
            if (bVar.e || bVar.f) {
                return;
            }
            aVar.a(bVar);
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.splash.b.4.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if ((b.this.P() || b.this.Q()) && b.this.w == null) {
                        b bVar2 = b.this;
                        m unused = bVar2.F;
                        m unused2 = b.this.A;
                        b bVar22 = b.this;
                        bVar2.w = new sg.bigo.ads.ad.splash.a.g(bVar22, bVar22.B.b, b.this.B.a);
                    }
                }
            });
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
            b bVar = b.this;
            if (bVar.e || bVar.f) {
                return;
            }
            if (i == 1006) {
                sg.bigo.ads.controller.c.a.a(bVar.B == null ? "" : b.this.B.b.l());
            }
            aVar.a(b.this, i, i2, str);
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
            NativeAd nativeAd = (NativeAd) ad;
            b bVar = b.this;
            if (bVar.e || bVar.f || !(nativeAd instanceof sg.bigo.ads.ad.b.d)) {
                return;
            }
            if (((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.b.d) nativeAd).f()).bh() != null || z) {
                aVar.a(b.this);
            } else {
                aVar.a(b.this, i, i2, str);
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.splash.b$5 */
    public class AnonymousClass5 extends n {

        /* renamed from: sg.bigo.ads.ad.splash.b$5$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (b.this.C != null) {
                    b.this.C.j();
                }
            }
        }

        public AnonymousClass5(long j) {
            super(j, 1000L);
        }

        @Override // sg.bigo.ads.common.utils.n
        public final void a() {
            if (b.this.H.c) {
                if (b.this.C() || !b.this.A()) {
                    sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.5.1
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (b.this.C != null) {
                                b.this.C.j();
                            }
                        }
                    });
                }
                b.this.H.d();
            }
            b bVar = b.this;
            bVar.y = true;
            bVar.z.onAdFinished();
        }

        @Override // sg.bigo.ads.common.utils.n
        public final void a(long j) {
            b.this.H.a(j);
        }
    }

    /* renamed from: sg.bigo.ads.ad.splash.b$6 */
    public class AnonymousClass6 implements AdCountDownButton.a {
        public AnonymousClass6() {
        }

        @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.a
        public final void a() {
            if (b.this.A == null) {
                b.this.d(8);
            } else if (b.this.C()) {
                b.this.a(b.this.Q() ? 1 == ((sg.bigo.ads.core.a.a) b.this.x.f()).ad() ? 4 : 5 : 2, 2);
            } else {
                b.this.d(8);
            }
        }

        @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.a
        public final void a(Rect rect) {
        }
    }

    /* renamed from: sg.bigo.ads.ad.splash.b$7 */
    public class AnonymousClass7 implements AdCountDownButton.b {

        /* renamed from: sg.bigo.ads.ad.splash.b$7$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (b.this.C != null) {
                    b.this.C.j();
                }
            }
        }

        public AnonymousClass7() {
        }

        @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.b
        public final void a() {
            b.this.y = true;
            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.7.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (b.this.C != null) {
                        b.this.C.j();
                    }
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.splash.b$8 */
    public class AnonymousClass8 implements ViewTreeObserver.OnWindowFocusChangeListener {
        public AnonymousClass8() {
        }

        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public final void onWindowFocusChanged(boolean z) {
            b bVar = b.this;
            if (bVar.x.i) {
                return;
            }
            boolean zIsAttachedToWindow = bVar.H.isAttachedToWindow();
            if (z && zIsAttachedToWindow) {
                b.a(b.this, true);
                b.this.z();
            } else {
                b.a(b.this, false);
                b.this.y();
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.splash.b$9 */
    public class AnonymousClass9 implements Runnable {
        final /* synthetic */ ViewTreeObserver a;
        final /* synthetic */ ViewTreeObserver.OnWindowFocusChangeListener b;

        public AnonymousClass9(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener) {
            viewTreeObserver = viewTreeObserver;
            onWindowFocusChangeListener = onWindowFocusChangeListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                viewTreeObserver.removeOnWindowFocusChangeListener(onWindowFocusChangeListener);
            } catch (Throwable unused) {
            }
        }
    }

    public b(@NonNull sg.bigo.ads.ad.b.c cVar, g gVar, @NonNull m mVar, @Nullable m mVar2) {
        super(gVar);
        this.y = false;
        this.X = 0L;
        this.Y = 0L;
        this.F = mVar;
        this.A = mVar2;
        this.B = gVar;
        a((sg.bigo.ads.api.b.a) cVar);
        this.x = cVar;
        AnonymousClass1 anonymousClass1 = new c() { // from class: sg.bigo.ads.ad.splash.b.1
            public AnonymousClass1() {
            }

            @Override // sg.bigo.ads.ad.splash.c, sg.bigo.ads.api.AdInteractionListener
            public final void onAdClicked() {
                super.onAdClicked();
                if (b.this.C != null) {
                    b.this.C.b();
                }
            }

            @Override // sg.bigo.ads.ad.splash.c, sg.bigo.ads.api.SplashAdInteractionListener
            public final void onAdFinished() {
                super.onAdFinished();
            }

            @Override // sg.bigo.ads.ad.splash.c, sg.bigo.ads.api.AdInteractionListener
            public final void onAdImpression() {
                super.onAdImpression();
                b.this.E = SystemClock.elapsedRealtime();
                if (b.this.C != null) {
                    b.this.C.a();
                }
                b.this.x();
            }
        };
        this.z = anonymousClass1;
        cVar.setAdInteractionListener(anonymousClass1);
        int iAs = gVar.a.as();
        int iA = mVar2 != null ? mVar2.a("video_play_page.interactive_method", 0) : 0;
        if (1 == iAs && iA != 0) {
            this.C = new sg.bigo.ads.ad.splash.a.d(gVar, mVar, mVar2, this);
            return;
        }
        if (mVar2 == null || a.b(mVar) || a.b()) {
            this.C = new sg.bigo.ads.ad.splash.a.b(gVar, mVar, mVar2, this);
            return;
        }
        int iA2 = mVar2.a("video_play_page.ad_component_layout");
        if (iA2 == 3) {
            this.C = new e(gVar, mVar, mVar2, this);
        } else if (iA2 == 4 || iA2 == 5) {
            this.C = new f(iA2, gVar, mVar, mVar2, this);
        } else {
            this.C = new sg.bigo.ads.ad.splash.a.b(gVar, mVar, mVar2, this);
        }
    }

    private boolean F() {
        return f().aS() && P();
    }

    private void G() {
        ViewGroup viewGroup;
        if (this.A == null || !C()) {
            return;
        }
        if (this.D == null && (viewGroup = this.G) != null) {
            this.D = new sg.bigo.ads.ad.splash.a.a(viewGroup, this, this.A);
        }
        int iA = this.A.a("endpage.endpage_timing", 0);
        if (iA >= 3) {
            int i = iA == 4 ? 5000 : iA == 5 ? 10000 : 3000;
            if (this.N == null && !H()) {
                this.N = new n(i) { // from class: sg.bigo.ads.ad.splash.b.10

                    /* renamed from: sg.bigo.ads.ad.splash.b$10$1 */
                    public class AnonymousClass1 implements Runnable {
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            b.this.a(8, 12);
                        }
                    }

                    public AnonymousClass10(long i2) {
                        super(i2, 1000L);
                    }

                    @Override // sg.bigo.ads.common.utils.n
                    public final void a() {
                        b bVar = b.this;
                        if (bVar.i || bVar.H()) {
                            return;
                        }
                        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.10.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                b.this.a(8, 12);
                            }
                        });
                    }

                    @Override // sg.bigo.ads.common.utils.n
                    public final void a(long j) {
                    }
                };
            }
            this.N.c();
        }
    }

    public boolean H() {
        sg.bigo.ads.ad.splash.a.a aVar = this.D;
        return aVar != null && aVar.c == c.a.b;
    }

    public void M() {
        sg.bigo.ads.ad.splash.a.g gVar = this.w;
        if (gVar != null) {
            gVar.a(this.M);
            sg.bigo.ads.common.n.d.a(this.L);
            this.w.c();
            this.w = null;
            this.M = null;
            this.L = null;
        }
    }

    private void N() {
        int iA;
        AdCountDownButton adCountDownButton = this.H;
        if (adCountDownButton == null) {
            return;
        }
        adCountDownButton.d();
        m mVar = this.A;
        if (mVar == null || (iA = mVar.a("endpage.close_click_seconds", 0)) <= 0) {
            return;
        }
        this.H.clearAnimation();
        this.H.setVisibility(4);
        if (this.K == null) {
            this.K = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (b.this.A() || b.this.H.getVisibility() == 0) {
                        return;
                    }
                    b.this.H.setVisibility(0);
                    sg.bigo.ads.ad.interstitial.c.b((View) b.this.H);
                }
            };
        }
        sg.bigo.ads.common.n.d.a(2, this.K, iA * 1000);
    }

    private boolean O() {
        m mVar = this.A;
        return (mVar == null || 1 != mVar.a("video_play_page.is_auto_close", 0) || P()) ? false : true;
    }

    public boolean P() {
        m mVar = this.A;
        return mVar != null && 6 == mVar.a("video_play_page.ad_component_layout", 1);
    }

    public boolean Q() {
        m mVar;
        return C() && (mVar = this.A) != null && 2 == mVar.a("endpage.ad_component_layout", 1);
    }

    public final boolean A() {
        ViewGroup viewGroup;
        if (!O() || (viewGroup = this.G) == null || !(viewGroup.getContext() instanceof AdSplashActivity)) {
            return false;
        }
        d(9);
        return true;
    }

    public final boolean C() {
        m mVar;
        if (a.b() || (mVar = this.A) == null || mVar.a("endpage.endpage_timing", 0) <= 0) {
            return false;
        }
        return !O() || this.A.a("endpage.close_click_seconds", 0) > 0;
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.b.a
    @NonNull
    /* renamed from: D */
    public final sg.bigo.ads.core.a.a f() {
        return (sg.bigo.ads.core.a.a) this.x.f();
    }

    public final void E() {
        sg.bigo.ads.ad.interstitial.a.b bVar;
        sg.bigo.ads.ad.splash.a.g gVar = this.w;
        if (gVar == null || gVar.a != c.a.b) {
            this.x.a(8, 22);
            return;
        }
        Context context = this.b.e;
        if (gVar.f && (bVar = gVar.b) != null) {
            bVar.f.a(context, null, null);
            return;
        }
        sg.bigo.ads.ad.interstitial.a.a aVar = gVar.c;
        if (aVar != null) {
            sg.bigo.ads.ad.interstitial.a.b.a aVar2 = aVar.b;
            if (aVar2 instanceof sg.bigo.ads.ad.interstitial.a.a.b) {
                ((sg.bigo.ads.ad.interstitial.a.a.b) aVar2).a(context, null, null);
            } else if (aVar2 instanceof sg.bigo.ads.ad.interstitial.a.a.c) {
                ((sg.bigo.ads.ad.interstitial.a.a.c) aVar2).a(context, (i) null);
            }
        }
    }

    @Override // sg.bigo.ads.ad.c
    @NonNull
    public final <ValueType> ValueType b(String str, ValueType valuetype) {
        return (ValueType) this.x.b(str, (String) valuetype);
    }

    @Override // sg.bigo.ads.api.b.a
    public final p c_() {
        sg.bigo.ads.ad.b.c cVar = this.x;
        return cVar != null ? cVar.c_() : this.W;
    }

    public final void d(int i) {
        this.z.onAdSkipped();
        if (this.B != null) {
            this.X += SystemClock.elapsedRealtime() - this.Y;
            sg.bigo.ads.core.d.b.a(this.B.a, i, this.E > 0 ? SystemClock.elapsedRealtime() - this.E : 0L, this.X, this);
        }
    }

    @Override // sg.bigo.ads.ad.c
    public final void destroyInMainThread() {
        a.b = false;
        a.a = false;
        super.destroyInMainThread();
        this.x.destroy();
        n nVar = this.N;
        if (nVar != null) {
            nVar.b();
            this.N = null;
        }
        Runnable runnable = this.J;
        if (runnable != null) {
            sg.bigo.ads.common.n.d.b(runnable);
            this.J = null;
        }
        Runnable runnable2 = this.K;
        if (runnable2 != null) {
            sg.bigo.ads.common.n.d.a(runnable2);
            this.K = null;
        }
        h hVar = this.C;
        if (hVar != null) {
            hVar.c();
            this.C = null;
        }
        sg.bigo.ads.ad.splash.a.a aVar = this.D;
        if (aVar != null) {
            aVar.c();
            this.D = null;
        }
        a.a();
        M();
        this.G = null;
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public final String getCreativeId() {
        return this.x.getCreativeId();
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.Ad
    @Nullable
    public final String getExtraInfo(String str) {
        return null;
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final SplashAd.Style getStyle() {
        return a.c(this.F);
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.Ad
    public final boolean isExpired() {
        return false;
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final boolean isSkippable() {
        return this.y || isExpired() || this.i;
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final void setAdInteractionListener(SplashAdInteractionListener splashAdInteractionListener) {
        super.setAdInteractionListener((AdInteractionListener) splashAdInteractionListener);
        this.z.b = splashAdInteractionListener;
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final void show() {
        a((Activity) null, true);
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final void showInAdContainer(@NonNull ViewGroup viewGroup) {
        this.x.d(2);
        a(viewGroup);
    }

    public final void x() {
        m mVar;
        AdCountDownButton adCountDownButton = this.H;
        if (adCountDownButton == null) {
            this.y = true;
            this.z.onAdFinished();
            return;
        }
        adCountDownButton.setVisibility(0);
        m mVar2 = this.A;
        a.a(this.H, mVar2 == null ? 1 : mVar2.a("video_play_page.close_button_style"));
        int iMax = Math.max(0, this.F.a("splash_duration"));
        h hVar = this.C;
        if (hVar != null && hVar.i().get() && f().bh() == null && (mVar = this.A) != null) {
            iMax = x.b(mVar.a("video_play_page.time_for_show_backup", -1));
        }
        this.I = new n(iMax * 1000) { // from class: sg.bigo.ads.ad.splash.b.5

            /* renamed from: sg.bigo.ads.ad.splash.b$5$1 */
            public class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (b.this.C != null) {
                        b.this.C.j();
                    }
                }
            }

            public AnonymousClass5(long j) {
                super(j, 1000L);
            }

            @Override // sg.bigo.ads.common.utils.n
            public final void a() {
                if (b.this.H.c) {
                    if (b.this.C() || !b.this.A()) {
                        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.5.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (b.this.C != null) {
                                    b.this.C.j();
                                }
                            }
                        });
                    }
                    b.this.H.d();
                }
                b bVar = b.this;
                bVar.y = true;
                bVar.z.onAdFinished();
            }

            @Override // sg.bigo.ads.common.utils.n
            public final void a(long j) {
                b.this.H.a(j);
            }
        };
        int iMax2 = Math.max(0, this.F.a("splash_close"));
        this.H.setWithUnit(true);
        this.H.setTakeoverTickEvent(true);
        this.H.setOnCloseListener(new AdCountDownButton.a() { // from class: sg.bigo.ads.ad.splash.b.6
            public AnonymousClass6() {
            }

            @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.a
            public final void a() {
                if (b.this.A == null) {
                    b.this.d(8);
                } else if (b.this.C()) {
                    b.this.a(b.this.Q() ? 1 == ((sg.bigo.ads.core.a.a) b.this.x.f()).ad() ? 4 : 5 : 2, 2);
                } else {
                    b.this.d(8);
                }
            }

            @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.a
            public final void a(Rect rect) {
            }
        });
        h hVar2 = this.C;
        if (hVar2 != null && hVar2.i().get() && f().bh() == null) {
            AdCountDownButton adCountDownButton2 = this.H;
            adCountDownButton2.h.setVisibility(0);
            adCountDownButton2.g.setVisibility(0);
            adCountDownButton2.e();
        } else {
            this.H.a(iMax2, new AdCountDownButton.b() { // from class: sg.bigo.ads.ad.splash.b.7

                /* renamed from: sg.bigo.ads.ad.splash.b$7$1 */
                public class AnonymousClass1 implements Runnable {
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (b.this.C != null) {
                            b.this.C.j();
                        }
                    }
                }

                public AnonymousClass7() {
                }

                @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.b
                public final void a() {
                    b.this.y = true;
                    sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.7.1
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (b.this.C != null) {
                                b.this.C.j();
                            }
                        }
                    });
                }
            });
        }
        this.I.c();
        ViewTreeObserver viewTreeObserver = this.H.getViewTreeObserver();
        AnonymousClass8 anonymousClass8 = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: sg.bigo.ads.ad.splash.b.8
            public AnonymousClass8() {
            }

            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                b bVar = b.this;
                if (bVar.x.i) {
                    return;
                }
                boolean zIsAttachedToWindow = bVar.H.isAttachedToWindow();
                if (z && zIsAttachedToWindow) {
                    b.a(b.this, true);
                    b.this.z();
                } else {
                    b.a(b.this, false);
                    b.this.y();
                }
            }
        };
        viewTreeObserver.addOnWindowFocusChangeListener(anonymousClass8);
        this.J = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.9
            final /* synthetic */ ViewTreeObserver a;
            final /* synthetic */ ViewTreeObserver.OnWindowFocusChangeListener b;

            public AnonymousClass9(ViewTreeObserver viewTreeObserver2, ViewTreeObserver.OnWindowFocusChangeListener anonymousClass82) {
                viewTreeObserver = viewTreeObserver2;
                onWindowFocusChangeListener = anonymousClass82;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    viewTreeObserver.removeOnWindowFocusChangeListener(onWindowFocusChangeListener);
                } catch (Throwable unused) {
                }
            }
        };
    }

    public final void y() {
        AdCountDownButton adCountDownButton = this.H;
        if (adCountDownButton != null && !adCountDownButton.c) {
            adCountDownButton.b();
        }
        n nVar = this.I;
        if (nVar != null && !nVar.e()) {
            this.I.d();
            this.X += SystemClock.elapsedRealtime() - this.Y;
        }
        if (this.x.getVideoController() == null || !this.x.getVideoController().isPlaying()) {
            return;
        }
        this.x.getVideoController().pause();
    }

    public final void z() {
        AdCountDownButton adCountDownButton = this.H;
        if (adCountDownButton != null && !adCountDownButton.c) {
            adCountDownButton.c();
        }
        n nVar = this.I;
        if (nVar != null && nVar.e()) {
            this.I.c();
        }
        if (this.x.getVideoController() != null && this.x.getVideoController().isPaused()) {
            this.x.getVideoController().play();
        }
        this.Y = SystemClock.elapsedRealtime();
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final void show(Activity activity) {
        a(activity, false);
    }

    private void b(@NonNull ViewGroup viewGroup) {
        ImageView imageView = new ImageView(viewGroup.getContext());
        imageView.setTag("adview_background_main_tag");
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        u.a(imageView, viewGroup, null, 0);
        m mVar = this.A;
        if (mVar != null && 5 != mVar.a("video_play_page.background_colour")) {
            a.a(this.A.a("video_play_page.background_colour"), this.x, viewGroup);
            return;
        }
        AnonymousClass3 anonymousClass3 = new w() { // from class: sg.bigo.ads.ad.splash.b.3
            final /* synthetic */ ViewGroup a;

            /* renamed from: sg.bigo.ads.ad.splash.b$3$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ Bitmap a;

                /* renamed from: sg.bigo.ads.ad.splash.b$3$1$1 */
                public class C07941 implements ValueCallback<Bitmap> {
                    final /* synthetic */ ImageView a;

                    public C07941(ImageView imageView32) {
                        imageView = imageView32;
                    }

                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Bitmap bitmap2) {
                        Bitmap bitmap22 = bitmap2;
                        if (bitmap22 != null) {
                            imageView.setImageBitmap(bitmap22);
                        }
                    }
                }

                public AnonymousClass1(Bitmap bitmap2) {
                    bitmap = bitmap2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView32;
                    View viewFindViewWithTag = viewGroup.findViewWithTag("adview_background_main_tag");
                    if (viewFindViewWithTag instanceof ImageView) {
                        imageView32 = (ImageView) viewFindViewWithTag;
                    } else {
                        Context context = viewGroup.getContext();
                        if (context != null) {
                            ImageView imageView2 = new ImageView(context);
                            imageView2.setTag("adview_background_main_tag");
                            imageView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                            u.a(imageView2, viewGroup, null, 0);
                            imageView32 = imageView2;
                        } else {
                            imageView32 = null;
                        }
                    }
                    if (imageView32 != null) {
                        imageView32.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        sg.bigo.ads.common.utils.d.a(imageView32.getContext(), bitmap, new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.splash.b.3.1.1
                            final /* synthetic */ ImageView a;

                            public C07941(ImageView imageView322) {
                                imageView = imageView322;
                            }

                            @Override // android.webkit.ValueCallback
                            public final /* synthetic */ void onReceiveValue(Bitmap bitmap2) {
                                Bitmap bitmap22 = bitmap2;
                                if (bitmap22 != null) {
                                    imageView.setImageBitmap(bitmap22);
                                }
                            }
                        });
                    }
                }
            }

            public AnonymousClass3(ViewGroup viewGroup2) {
                viewGroup = viewGroup2;
            }

            @Override // sg.bigo.ads.ad.interstitial.w
            public final void a() {
                Bitmap bitmap2 = sg.bigo.ads.ad.splash.a.b.j;
                if (b.this.i || bitmap2 == null) {
                    return;
                }
                sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.3.1
                    final /* synthetic */ Bitmap a;

                    /* renamed from: sg.bigo.ads.ad.splash.b$3$1$1 */
                    public class C07941 implements ValueCallback<Bitmap> {
                        final /* synthetic */ ImageView a;

                        public C07941(ImageView imageView322) {
                            imageView = imageView322;
                        }

                        @Override // android.webkit.ValueCallback
                        public final /* synthetic */ void onReceiveValue(Bitmap bitmap2) {
                            Bitmap bitmap22 = bitmap2;
                            if (bitmap22 != null) {
                                imageView.setImageBitmap(bitmap22);
                            }
                        }
                    }

                    public AnonymousClass1(Bitmap bitmap22) {
                        bitmap = bitmap22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView imageView322;
                        View viewFindViewWithTag = viewGroup.findViewWithTag("adview_background_main_tag");
                        if (viewFindViewWithTag instanceof ImageView) {
                            imageView322 = (ImageView) viewFindViewWithTag;
                        } else {
                            Context context = viewGroup.getContext();
                            if (context != null) {
                                ImageView imageView2 = new ImageView(context);
                                imageView2.setTag("adview_background_main_tag");
                                imageView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                                u.a(imageView2, viewGroup, null, 0);
                                imageView322 = imageView2;
                            } else {
                                imageView322 = null;
                            }
                        }
                        if (imageView322 != null) {
                            imageView322.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            sg.bigo.ads.common.utils.d.a(imageView322.getContext(), bitmap, new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.splash.b.3.1.1
                                final /* synthetic */ ImageView a;

                                public C07941(ImageView imageView3222) {
                                    imageView = imageView3222;
                                }

                                @Override // android.webkit.ValueCallback
                                public final /* synthetic */ void onReceiveValue(Bitmap bitmap22) {
                                    Bitmap bitmap222 = bitmap22;
                                    if (bitmap222 != null) {
                                        imageView.setImageBitmap(bitmap222);
                                    }
                                }
                            });
                        }
                    }
                });
            }
        };
        h hVar = this.C;
        if (hVar != null) {
            hVar.a(anonymousClass3);
        }
    }

    @Override // sg.bigo.ads.api.b.a
    public final void a(int i) {
        super.a(i);
        this.x.a(i);
    }

    public final void a(int i, int i2) {
        sg.bigo.ads.ad.splash.a.g gVar;
        sg.bigo.ads.ad.splash.a.g gVar2;
        ViewGroup viewGroup = this.G;
        h hVar = this.C;
        if (hVar == null || viewGroup == null) {
            return;
        }
        if (this.D != null && hVar.d() == c.a.b) {
            this.C.a(false, viewGroup, -1);
        }
        if (Q() && (gVar2 = this.w) != null && gVar2.e()) {
            sg.bigo.ads.ad.splash.a.g gVar3 = this.w;
            if (!gVar3.d) {
                gVar3.e = 2;
                gVar3.a(true, viewGroup, i2);
                N();
                return;
            }
        }
        sg.bigo.ads.ad.splash.a.a aVar = this.D;
        if (aVar == null || aVar.c != c.a.c || ((gVar = this.w) != null && gVar.e == 2)) {
            d(i);
            return;
        }
        aVar.a(true, viewGroup, i2);
        N();
        if (this.w == null || !sg.bigo.ads.api.a.i.a.p().a()) {
            M();
            return;
        }
        sg.bigo.ads.ad.splash.a.g gVar4 = this.w;
        Runnable anonymousClass11 = this.M;
        if (anonymousClass11 == null) {
            anonymousClass11 = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.11
                final /* synthetic */ ViewGroup a;

                /* renamed from: sg.bigo.ads.ad.splash.b$11$1 */
                public class AnonymousClass1 implements Runnable {
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                        b.a(b.this, viewGroup);
                    }
                }

                public AnonymousClass11(ViewGroup viewGroup2) {
                    viewGroup = viewGroup2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b bVar = b.this;
                    if (bVar.i) {
                        return;
                    }
                    sg.bigo.ads.common.n.d.a(bVar.L);
                    if (b.this.w != null) {
                        b.this.w.a(this);
                    }
                    sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.11.1
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass11 anonymousClass112 = AnonymousClass11.this;
                            b.a(b.this, viewGroup);
                        }
                    });
                }
            };
            this.M = anonymousClass11;
        }
        sg.bigo.ads.ad.interstitial.a.b bVar = gVar4.b;
        if (bVar != null) {
            bVar.c = anonymousClass11;
        }
        int iB = sg.bigo.ads.api.a.i.a.p().b();
        if (iB > 0) {
            Runnable anonymousClass12 = this.L;
            if (anonymousClass12 == null) {
                anonymousClass12 = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.12
                    final /* synthetic */ ViewGroup a;

                    public AnonymousClass12(ViewGroup viewGroup2) {
                        viewGroup = viewGroup2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        b bVar2 = b.this;
                        if (bVar2.i) {
                            return;
                        }
                        bVar2.M();
                        b.a(b.this, viewGroup);
                    }
                };
                this.L = anonymousClass12;
            }
            sg.bigo.ads.common.n.d.a(2, anonymousClass12, iB * 1000);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.app.Activity] */
    private void a(Activity activity, boolean z) {
        sg.bigo.ads.api.a.h hVar;
        if (F()) {
            this.C = new j(this.B, this.F, this.A, this);
        }
        a(activity == 0, z);
        if (activity != 0) {
            this.x.b(activity);
        }
        this.x.d(1);
        this.x.a(true);
        sg.bigo.ads.core.d.b.a(f());
        if (activity != 0) {
            a(1);
        }
        if (activity == 0 && (hVar = sg.bigo.ads.api.a.i.a) != null && hVar.n().a(16)) {
            activity = sg.bigo.ads.common.f.b.b();
            a(2);
        }
        if (activity == 0) {
            activity = this.b.e;
        }
        if (activity != 0) {
            int iA = this.S.a();
            this.T = iA;
            sg.bigo.ads.api.b.a aVar = this.U;
            if (aVar != null) {
                aVar.c(iA);
            }
            AdSplashActivity.a(activity, this);
        }
    }

    public final void a(@NonNull ViewGroup viewGroup) {
        sg.bigo.ads.ad.splash.a.g gVar;
        String str;
        if (this.C != null) {
            g gVar2 = this.B;
            if (gVar2 != null) {
                sg.bigo.ads.core.d.b.a(gVar2.a, this);
            }
            if (isExpired()) {
                str = "The ad is expired.";
            } else {
                if (!this.i) {
                    ViewGroup viewGroup2 = (ViewGroup) sg.bigo.ads.common.utils.a.a(viewGroup.getContext(), R.layout.bigo_ad_splash_style_root, null, false);
                    u.a(viewGroup2, viewGroup, new ViewGroup.LayoutParams(-1, -1), -1);
                    ViewGroup viewGroup3 = (ViewGroup) viewGroup2.findViewById(R.id.bigo_ad_splash_ad_container);
                    this.G = viewGroup3;
                    this.H = (AdCountDownButton) viewGroup2.findViewById(R.id.bigo_ad_splash_btn_skip);
                    b(viewGroup3);
                    if (P() && (gVar = this.w) != null && gVar.e()) {
                        sg.bigo.ads.ad.splash.a.g gVar3 = this.w;
                        gVar3.e = 1;
                        gVar3.a(true, viewGroup3, 11);
                    } else {
                        this.C.a(true, viewGroup3, -1);
                    }
                    G();
                    return;
                }
                str = "The ad is destroyed.";
            }
            b(2000, 1, str);
        }
    }

    public static /* synthetic */ void a(b bVar, ViewGroup viewGroup) {
        sg.bigo.ads.ad.splash.a.g gVar;
        View viewFindViewById;
        sg.bigo.ads.ad.splash.a.a aVar = bVar.D;
        if (aVar != null && (viewFindViewById = aVar.b.findViewById(R.id.layout_playable_loading)) != null && viewFindViewById.getVisibility() == 0) {
            viewFindViewById.setVisibility(4);
        }
        if (!bVar.Q() || (gVar = bVar.w) == null || !gVar.e() || bVar.w.d) {
            return;
        }
        sg.bigo.ads.ad.splash.a.a aVar2 = bVar.D;
        if (aVar2 != null) {
            aVar2.a(false, viewGroup, -1);
        }
        sg.bigo.ads.ad.splash.a.g gVar2 = bVar.w;
        gVar2.e = 2;
        gVar2.a(true, viewGroup, 14);
    }

    public static /* synthetic */ void a(b bVar, boolean z) {
        h hVar = bVar.C;
        if (hVar != null) {
            hVar.a(z);
        }
        sg.bigo.ads.ad.splash.a.a aVar = bVar.D;
        if (aVar != null) {
            aVar.a(z);
        }
        sg.bigo.ads.ad.splash.a.g gVar = bVar.w;
        if (gVar != null) {
            gVar.a(z);
        }
        if (!z) {
            n nVar = bVar.N;
            if (nVar != null) {
                nVar.d();
                return;
            }
            return;
        }
        n nVar2 = bVar.N;
        if (nVar2 == null || !nVar2.e()) {
            return;
        }
        bVar.N.c();
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.b.d
    public final void a(@NonNull d.a<SplashAd> aVar) {
        super.a(aVar);
        m mVar = this.A;
        if (mVar != null && mVar.a("video_play_page.background_colour") == 4) {
            this.x.b(true);
        }
        this.x.a(new d.a<NativeAd>() { // from class: sg.bigo.ads.ad.splash.b.4
            final /* synthetic */ d.a a;

            /* renamed from: sg.bigo.ads.ad.splash.b$4$1 */
            public class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if ((b.this.P() || b.this.Q()) && b.this.w == null) {
                        b bVar2 = b.this;
                        m unused = bVar2.F;
                        m unused2 = b.this.A;
                        b bVar22 = b.this;
                        bVar2.w = new sg.bigo.ads.ad.splash.a.g(bVar22, bVar22.B.b, b.this.B.a);
                    }
                }
            }

            public AnonymousClass4(d.a aVar2) {
                aVar = aVar2;
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* synthetic */ void a(Ad ad) {
                b bVar = b.this;
                if (bVar.e || bVar.f) {
                    return;
                }
                aVar.a(bVar);
                sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.splash.b.4.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if ((b.this.P() || b.this.Q()) && b.this.w == null) {
                            b bVar2 = b.this;
                            m unused = bVar2.F;
                            m unused2 = b.this.A;
                            b bVar22 = b.this;
                            bVar2.w = new sg.bigo.ads.ad.splash.a.g(bVar22, bVar22.B.b, b.this.B.a);
                        }
                    }
                });
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                b bVar = b.this;
                if (bVar.e || bVar.f) {
                    return;
                }
                if (i == 1006) {
                    sg.bigo.ads.controller.c.a.a(bVar.B == null ? "" : b.this.B.b.l());
                }
                aVar.a(b.this, i, i2, str);
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                NativeAd nativeAd = (NativeAd) ad;
                b bVar = b.this;
                if (bVar.e || bVar.f || !(nativeAd instanceof sg.bigo.ads.ad.b.d)) {
                    return;
                }
                if (((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.b.d) nativeAd).f()).bh() != null || z) {
                    aVar.a(b.this);
                } else {
                    aVar.a(b.this, i, i2, str);
                }
            }
        });
    }

    @Override // sg.bigo.ads.api.b.a
    public final void a(boolean z, boolean z2) {
        super.a(z, z2);
        this.x.a(z, z2);
    }
}
