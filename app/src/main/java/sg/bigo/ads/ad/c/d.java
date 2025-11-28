package sg.bigo.ads.ad.c;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttm.player.MediaPlayer;
import sg.bigo.ads.ad.b.c;
import sg.bigo.ads.ad.c.a.a.AnonymousClass2;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InnerBannerAd;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.b.d;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.i;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.p.e;
import sg.bigo.ads.common.p.f;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.t;

/* loaded from: classes8.dex */
public final class d implements c.b, InnerBannerAd {

    @Nullable
    private sg.bigo.ads.ad.b.c a;

    @Nullable
    private sg.bigo.ads.ad.c.b b;
    private Boolean c;
    private b d;
    private sg.bigo.ads.ad.c.a.a e;

    @Nullable
    private c f;
    private int g;
    private int h;
    private boolean i;
    private final g j;
    private long k;
    private d.a<InnerBannerAd> l;
    private final a m;
    private c.a n;

    /* renamed from: sg.bigo.ads.ad.c.d$1 */
    public class AnonymousClass1 implements c.a {
        public AnonymousClass1() {
        }

        @Override // sg.bigo.ads.ad.b.c.a
        public final void a() {
            if (d.this.e != null) {
                d.this.e.f();
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.c.d$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.this.c();
        }
    }

    public class a implements AdInteractionListener {

        @Nullable
        AdInteractionListener a;

        public a() {
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdClicked() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdClicked();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdClosed() {
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdError(@NonNull AdError adError) {
            if (this.a != null) {
                if (adError.getCode() == 2002 && d.g(d.this)) {
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerNativeAd", "don't call onAdError when video has impressed");
                } else {
                    this.a.onAdError(adError);
                }
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdImpression() {
            d.this.k = SystemClock.elapsedRealtime();
            if (d.this.e != null && d.this.f != null) {
                d.this.e.a(d.this.f.b);
            }
            if (d.this.a != null) {
                d.this.a.a(d.this.n);
            }
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdImpression();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdOpened() {
        }
    }

    public class b {
        d.a<NativeAd> a;
        d.a<NativeAd> b;

        /* renamed from: sg.bigo.ads.ad.c.d$b$1 */
        public class AnonymousClass1 implements d.a<NativeAd> {
            final /* synthetic */ d a;
            final /* synthetic */ d.a b;

            public AnonymousClass1(d dVar, d.a aVar) {
                dVar = dVar;
                aVar = aVar;
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* synthetic */ void a(Ad ad) {
                boolean z = false;
                if (d.this.e == null) {
                    d.c(d.this);
                    d.this.a((d.a<InnerBannerAd>) aVar, 1, false);
                    return;
                }
                sg.bigo.ads.common.t.a.a(0, 3, "BannerNativeAd", "native-banner icon load success");
                d.d(d.this);
                if (d.this.b != null) {
                    sg.bigo.ads.ad.c.a.a aVar = d.this.e;
                    ImageView imageView = d.this.b.a;
                    if (d.this.a != null && d.this.a.n()) {
                        z = true;
                    }
                    aVar.a(imageView, z);
                }
                d.this.a(1, 3);
                d.this.a((d.a<InnerBannerAd>) aVar, 1, true);
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                sg.bigo.ads.common.t.a.a(0, 3, "BannerNativeAd", "native-banner icon load failed");
                d.c(d.this);
                if (i2 == 10103) {
                    d.this.a(1, 1);
                } else {
                    d.this.a(1, 4);
                }
                d.this.a((d.a<InnerBannerAd>) aVar, 1, false);
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
            }
        }

        /* renamed from: sg.bigo.ads.ad.c.d$b$2 */
        public class AnonymousClass2 implements d.a<NativeAd> {
            final /* synthetic */ d a;
            final /* synthetic */ d.a b;

            public AnonymousClass2(d dVar, d.a aVar) {
                dVar = dVar;
                aVar = aVar;
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* synthetic */ void a(Ad ad) {
                NativeAd nativeAd = (NativeAd) ad;
                boolean z = false;
                if (d.this.e == null) {
                    d.c(d.this);
                    d.this.a((d.a<InnerBannerAd>) aVar, 1, false);
                    return;
                }
                d.d(d.this);
                b.a(b.this, nativeAd, 3);
                sg.bigo.ads.ad.c.a.a aVar = d.this.e;
                aVar.a(aVar.new AnonymousClass2(), nativeAd instanceof sg.bigo.ads.ad.b.a.a);
                sg.bigo.ads.ad.c.a.a aVar2 = d.this.e;
                if (d.this.a != null && d.this.a.n()) {
                    z = true;
                }
                aVar2.a(z);
                d.this.a((d.a<InnerBannerAd>) aVar, 1, true);
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                b bVar;
                int i3;
                NativeAd nativeAd = (NativeAd) ad;
                sg.bigo.ads.common.t.a.a(0, 3, "BannerNativeAd", "native-banner main media load failed");
                d.c(d.this);
                if (i2 == 1401 || i2 == 10074 || i2 == 10103 || i2 == 1300) {
                    bVar = b.this;
                    i3 = 1;
                } else {
                    bVar = b.this;
                    i3 = 4;
                }
                b.a(bVar, nativeAd, i3);
                d.this.a((d.a<InnerBannerAd>) aVar, 1, false);
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
            }
        }

        public b(d.a<InnerBannerAd> aVar) {
            this.a = new d.a<NativeAd>() { // from class: sg.bigo.ads.ad.c.d.b.1
                final /* synthetic */ d a;
                final /* synthetic */ d.a b;

                public AnonymousClass1(d dVar, d.a aVar2) {
                    dVar = dVar;
                    aVar = aVar2;
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* synthetic */ void a(Ad ad) {
                    boolean z = false;
                    if (d.this.e == null) {
                        d.c(d.this);
                        d.this.a((d.a<InnerBannerAd>) aVar, 1, false);
                        return;
                    }
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerNativeAd", "native-banner icon load success");
                    d.d(d.this);
                    if (d.this.b != null) {
                        sg.bigo.ads.ad.c.a.a aVar2 = d.this.e;
                        ImageView imageView = d.this.b.a;
                        if (d.this.a != null && d.this.a.n()) {
                            z = true;
                        }
                        aVar2.a(imageView, z);
                    }
                    d.this.a(1, 3);
                    d.this.a((d.a<InnerBannerAd>) aVar, 1, true);
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerNativeAd", "native-banner icon load failed");
                    d.c(d.this);
                    if (i2 == 10103) {
                        d.this.a(1, 1);
                    } else {
                        d.this.a(1, 4);
                    }
                    d.this.a((d.a<InnerBannerAd>) aVar, 1, false);
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                }
            };
            this.b = new d.a<NativeAd>() { // from class: sg.bigo.ads.ad.c.d.b.2
                final /* synthetic */ d a;
                final /* synthetic */ d.a b;

                public AnonymousClass2(d dVar, d.a aVar2) {
                    dVar = dVar;
                    aVar = aVar2;
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* synthetic */ void a(Ad ad) {
                    NativeAd nativeAd = (NativeAd) ad;
                    boolean z = false;
                    if (d.this.e == null) {
                        d.c(d.this);
                        d.this.a((d.a<InnerBannerAd>) aVar, 1, false);
                        return;
                    }
                    d.d(d.this);
                    b.a(b.this, nativeAd, 3);
                    sg.bigo.ads.ad.c.a.a aVar2 = d.this.e;
                    aVar2.a(aVar2.new AnonymousClass2(), nativeAd instanceof sg.bigo.ads.ad.b.a.a);
                    sg.bigo.ads.ad.c.a.a aVar22 = d.this.e;
                    if (d.this.a != null && d.this.a.n()) {
                        z = true;
                    }
                    aVar22.a(z);
                    d.this.a((d.a<InnerBannerAd>) aVar, 1, true);
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                    b bVar;
                    int i3;
                    NativeAd nativeAd = (NativeAd) ad;
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerNativeAd", "native-banner main media load failed");
                    d.c(d.this);
                    if (i2 == 1401 || i2 == 10074 || i2 == 10103 || i2 == 1300) {
                        bVar = b.this;
                        i3 = 1;
                    } else {
                        bVar = b.this;
                        i3 = 4;
                    }
                    b.a(bVar, nativeAd, i3);
                    d.this.a((d.a<InnerBannerAd>) aVar, 1, false);
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                }
            };
        }

        public final void a() {
            this.a = null;
            this.b = null;
        }

        public static /* synthetic */ void a(b bVar, NativeAd nativeAd, int i) {
            d dVar;
            int i2;
            if (nativeAd instanceof sg.bigo.ads.ad.b.a.b) {
                dVar = d.this;
                i2 = 3;
            } else {
                if (!(nativeAd instanceof sg.bigo.ads.ad.b.a.a)) {
                    return;
                }
                dVar = d.this;
                i2 = 2;
            }
            dVar.a(i2, i);
        }
    }

    public d(@NonNull g gVar) {
        this.g = 0;
        this.h = 0;
        this.i = false;
        a aVar = new a();
        this.m = aVar;
        this.n = new c.a() { // from class: sg.bigo.ads.ad.c.d.1
            public AnonymousClass1() {
            }

            @Override // sg.bigo.ads.ad.b.c.a
            public final void a() {
                if (d.this.e != null) {
                    d.this.e.f();
                }
            }
        };
        this.j = gVar;
        sg.bigo.ads.ad.b.c cVarA = sg.bigo.ads.ad.b.a.a(gVar);
        this.a = cVarA;
        if (cVarA != null) {
            cVarA.setAdInteractionListener(aVar);
            this.f = new c(gVar);
            this.b = new sg.bigo.ads.ad.c.b(this.a);
            i.b bVarAw = ((sg.bigo.ads.core.a.a) this.a.f()).aw();
            sg.bigo.ads.ad.b.c cVar = this.a;
            this.e = cVar != null ? sg.bigo.ads.ad.c.a.a.a(cVar, cVar.b.f, bVarAw) : null;
            this.c = Boolean.FALSE;
            this.d = null;
            this.g = 0;
            this.h = 0;
            this.i = false;
        }
    }

    public static /* synthetic */ int c(d dVar) {
        int i = dVar.h;
        dVar.h = i + 1;
        return i;
    }

    public static /* synthetic */ int d(d dVar) {
        int i = dVar.g;
        dVar.g = i + 1;
        return i;
    }

    private int e() {
        c cVar = this.f;
        return (cVar == null || cVar.c != 2) ? 3 : 1;
    }

    public static /* synthetic */ boolean g(d dVar) {
        sg.bigo.ads.ad.b.c cVar = dVar.a;
        return cVar != null && cVar.n();
    }

    @Override // sg.bigo.ads.api.BannerAd
    public final View adView() {
        if (!sg.bigo.ads.common.n.d.b()) {
            t.a("adView() must run on UI thread");
        }
        if (this.a == null) {
            return null;
        }
        if (isExpired()) {
            this.a.b(2000, 1, "The ad is expired.");
            return null;
        }
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar.i) {
            cVar.b(2000, 1, "The ad is destroyed.");
            return null;
        }
        sg.bigo.ads.ad.c.a.a aVar = this.e;
        if (aVar != null) {
            return aVar.e();
        }
        cVar.a(2000, "mNativeBannerRender is null.");
        return null;
    }

    @Override // sg.bigo.ads.ad.b.c.b
    public final void b() {
        this.i = true;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Ad ad) {
        Ad ad2 = ad;
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.compareTo(ad2);
        }
        return 0;
    }

    @Override // sg.bigo.ads.api.Ad
    public final void destroy() {
        destroyInMainThread();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [sg.bigo.ads.api.core.c] */
    @Override // sg.bigo.ads.api.InnerBannerAd
    public final void destroyInMainThread() {
        if (sg.bigo.ads.common.n.d.b()) {
            c();
        } else {
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.c.d.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    d.this.c();
                }
            });
        }
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            sg.bigo.ads.core.d.b.a((sg.bigo.ads.api.core.c) cVar.f(), SystemClock.elapsedRealtime() - this.k);
        }
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public final AdBid getBid() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.getBid();
        }
        return null;
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public final String getCreativeId() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        return cVar != null ? cVar.getCreativeId() : "";
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public final String getExtraInfo(String str) {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.getExtraInfo(str);
        }
        return null;
    }

    @Override // sg.bigo.ads.api.BannerAd
    public final int getHeight() {
        sg.bigo.ads.ad.c.a.a aVar = this.e;
        if (aVar != null) {
            return aVar.j();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [sg.bigo.ads.api.core.c] */
    @Override // sg.bigo.ads.api.InnerBannerAd
    public final sg.bigo.ads.api.core.c getInnerBannerAdData() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.f();
        }
        return null;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final WebView getWebView() {
        return null;
    }

    @Override // sg.bigo.ads.api.BannerAd
    public final int getWidth() {
        sg.bigo.ads.ad.c.a.a aVar = this.e;
        if (aVar != null) {
            return aVar.i();
        }
        return 0;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final void handleInnerBannerAdResponse(@NonNull d.a<InnerBannerAd> aVar) {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar == null) {
            aVar.a(this, 1005, MediaPlayer.MEDIA_PLAYER_OPTION_CACHE_OPEN_END_TIME, "native banner mNativeAd is null");
            return;
        }
        cVar.b(true);
        this.l = aVar;
        if (this.d == null) {
            this.d = new b(aVar);
        }
        a(1, 2);
        a(2, 2);
        a(3, 2);
        sg.bigo.ads.ad.b.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.a((c.b) this);
            this.a.a(this.d.b, 0);
        }
    }

    @Override // sg.bigo.ads.api.Ad
    public final boolean isExpired() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.isExpired();
        }
        return false;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final boolean isInnerBannerAdFromAutoRefresh() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return ((sg.bigo.ads.core.a.a) cVar.f()).bl();
        }
        return false;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final void markFromAutoFresh(sg.bigo.ads.api.core.c cVar) {
        if (cVar instanceof o) {
            ((o) cVar).bk();
        }
        sg.bigo.ads.ad.b.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.a();
        }
    }

    @Override // sg.bigo.ads.api.Ad, sg.bigo.ads.api.IconAds
    public final void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        this.m.a = adInteractionListener;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final int updateFormOpenTimes() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.b_();
        }
        return 0;
    }

    public void c() {
        b bVar = this.d;
        if (bVar != null) {
            bVar.a();
            this.d = null;
        }
        sg.bigo.ads.ad.c.a.a aVar = this.e;
        if (aVar != null) {
            aVar.h();
        }
        sg.bigo.ads.ad.c.b bVar2 = this.b;
        if (bVar2 != null) {
            bVar2.a();
        }
    }

    private void d() {
        sg.bigo.ads.ad.c.b bVar;
        sg.bigo.ads.ad.c.a.a aVar = this.e;
        if (aVar == null || (bVar = this.b) == null) {
            return;
        }
        aVar.a(bVar.a, e());
    }

    @Override // sg.bigo.ads.ad.b.c.b
    public final void a() {
        a(this.l, 2, false);
        sg.bigo.ads.ad.c.b bVar = this.b;
        d.a<NativeAd> aVar = this.d.a;
        sg.bigo.ads.ad.b.c cVar = bVar.b;
        if (cVar != null) {
            sg.bigo.ads.core.a.a aVar2 = (sg.bigo.ads.core.a.a) cVar.f();
            if (aVar2.av() == null) {
                aVar.a(bVar.b, 3001, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LOUDNESS_STRATEGY_3_NOISE_GATE_COMPRESSRATIO, "banner icon is empty");
                return;
            }
            String strC = aVar2.av().c();
            if (q.a((CharSequence) strC)) {
                aVar.a(bVar.b, 3001, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LOUDNESS_STRATEGY_3_NOISE_GATE_COMPRESSRATIO, "banner icon url is empty");
            } else if (sg.bigo.ads.api.a.i.a.n().a(9) && URLUtil.isHttpUrl(strC)) {
                aVar.a(bVar.b, 3001, MediaPlayer.MEDIA_PLAYER_OPTION_RTM_ABR_FUNCTION_CALL, "Invalid http banner icon url");
            } else {
                e.b(bVar.b.b.e, sg.bigo.ads.common.u.a.e.j(), strC, aVar2.al(), new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.c.b.1
                    final /* synthetic */ d.a a;

                    public AnonymousClass1(d.a aVar3) {
                        aVar = aVar3;
                    }

                    @Override // sg.bigo.ads.common.p.g
                    public final void a(int i, @NonNull String str, String str2) {
                        d.a aVar3;
                        b bVar2 = b.this;
                        sg.bigo.ads.ad.b.c cVar2 = bVar2.b;
                        if (cVar2 == null || bVar2.a == null || (aVar3 = aVar) == null) {
                            return;
                        }
                        aVar3.a(cVar2, i, 3001, str);
                    }

                    @Override // sg.bigo.ads.common.p.g
                    public final void a(@NonNull Bitmap bitmap, @NonNull f fVar) {
                        b bVar2 = b.this;
                        sg.bigo.ads.ad.b.c cVar2 = bVar2.b;
                        if (cVar2 == null || bVar2.a == null || aVar == null) {
                            return;
                        }
                        cVar2.a(bitmap, 1);
                        b.this.a.setImageBitmap(bitmap);
                        aVar.a(b.this.b);
                    }
                });
            }
        }
    }

    public final void a(int i, int i2) {
        String str;
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar == null) {
            return;
        }
        if (i == 1) {
            str = "icon_sta";
        } else if (i == 2) {
            str = "img_sta";
        } else if (i != 3 || !(cVar instanceof sg.bigo.ads.ad.b.a.b)) {
            return;
        } else {
            str = "vid_sta";
        }
        cVar.a(str, Integer.valueOf(i2));
    }

    public synchronized void a(d.a<InnerBannerAd> aVar, int i, boolean z) {
        if (aVar == null) {
            return;
        }
        if (this.c.booleanValue()) {
            return;
        }
        c cVar = this.f;
        int i2 = 2;
        if (cVar != null && cVar.a == 2 && i == 2) {
            d();
            aVar.a(this);
            this.c = Boolean.TRUE;
            return;
        }
        sg.bigo.ads.ad.b.c cVar2 = this.a;
        if (cVar2 != null && ((sg.bigo.ads.core.a.a) cVar2.f()).aR()) {
            i2 = 3;
        }
        if (!z) {
            if (this.h == i2 || this.i) {
                if (this.i) {
                    aVar.a(this, 1005, 1006, "native banner VAST parse failed");
                } else {
                    aVar.a(this, 1005, MediaPlayer.MEDIA_PLAYER_OPTION_CACHE_OPEN_END_TIME, "native banner download icon & main resources all failed");
                }
            }
        }
        d();
        aVar.a(this);
        this.c = Boolean.TRUE;
    }
}
