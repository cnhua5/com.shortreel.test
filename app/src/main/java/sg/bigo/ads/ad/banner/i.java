package sg.bigo.ads.ad.banner;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.core.common.n.mo;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InnerBannerAd;
import sg.bigo.ads.api.a.l;
import sg.bigo.ads.api.b.d;
import sg.bigo.ads.api.core.q;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.controller.e.a;
import sg.bigo.ads.controller.loader.AbstractAdLoader;

/* loaded from: classes8.dex */
public final class i extends sg.bigo.ads.ad.c<InnerBannerAd, sg.bigo.ads.api.core.c> implements InnerBannerAd, sg.bigo.ads.api.b.d<InnerBannerAd> {
    private AbstractAdLoader A;
    private d.a<InnerBannerAd> B;
    private a C;
    InnerBannerAd w;
    private FrameLayout x;
    private sg.bigo.ads.api.core.g y;
    private b z;

    /* renamed from: sg.bigo.ads.ad.banner.i$1 */
    public class AnonymousClass1 implements d.a<InnerBannerAd> {
        final /* synthetic */ d.a a;

        public AnonymousClass1(d.a aVar) {
            aVar = aVar;
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final /* synthetic */ void a(@NonNull Ad ad) {
            InnerBannerAd innerBannerAd = (InnerBannerAd) ad;
            if (i.this.w != null && i.this.w != innerBannerAd) {
                i.a(i.this, i.this.w);
            }
            i.this.w = innerBannerAd;
            if (!innerBannerAd.isInnerBannerAdFromAutoRefresh()) {
                aVar.a(i.this);
                return;
            }
            i.b(i.this);
            if (i.this.A != null) {
                i.this.A.a((Ad) i.this, true);
            }
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
            InnerBannerAd innerBannerAd = (InnerBannerAd) ad;
            if (innerBannerAd == null || !innerBannerAd.isInnerBannerAdFromAutoRefresh()) {
                aVar.a(i.this, i, i2, str);
            } else {
                i.this.a(i, i2, str);
            }
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
            aVar.a(i.this, z, i, i2, str, z2);
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.i$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ InnerBannerAd a;

        public AnonymousClass2(InnerBannerAd innerBannerAd) {
            innerBannerAd = innerBannerAd;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InnerBannerAd innerBannerAd = innerBannerAd;
            if (innerBannerAd != null) {
                innerBannerAd.destroy();
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.i$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i.this.x();
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.i$4 */
    public class AnonymousClass4 implements sg.bigo.ads.controller.c {
        final /* synthetic */ a.C0824a[] a;

        public AnonymousClass4(a.C0824a[] c0824aArr) {
            c0824aArr = c0824aArr;
        }

        @Override // sg.bigo.ads.controller.e
        public final /* synthetic */ void a(int i, int i2, int i3, @NonNull String str, @Nullable Pair<sg.bigo.ads.api.b, l> pair) {
            sg.bigo.ads.api.b bVar;
            q qVar;
            q qVar2;
            q qVar3;
            q qVar4;
            Pair<sg.bigo.ads.api.b, l> pair2 = pair;
            sg.bigo.ads.common.t.a.a(2, mo.nm.n, "Banner auto-refresh failed: ".concat(String.valueOf(str)));
            String str2 = null;
            if (pair2 != null) {
                sg.bigo.ads.api.b bVar2 = (sg.bigo.ads.api.b) pair2.first;
                if (bVar2 != null) {
                    bVar2.g.a();
                }
                bVar = bVar2;
            } else {
                bVar = null;
            }
            a.C0824a c0824a = c0824aArr[0];
            l lVar = pair2 != null ? (l) pair2.second : null;
            int i4 = (c0824a == null || (qVar4 = c0824a.g) == null) ? 3 : qVar4.a ? 1 : 0;
            boolean z = (c0824a == null || (qVar3 = c0824a.g) == null || !qVar3.b) ? false : true;
            int i5 = (c0824a == null || (qVar2 = c0824a.g) == null) ? 4 : qVar2.c;
            if (c0824a != null && (qVar = c0824a.g) != null) {
                str2 = qVar.d;
            }
            sg.bigo.ads.core.d.b.a(lVar, bVar, i2, i3, str, 1, 0, i4, z, i5, str2);
        }

        @Override // sg.bigo.ads.controller.e
        public final /* synthetic */ void a(int i, @NonNull sg.bigo.ads.api.b bVar, @NonNull sg.bigo.ads.api.core.g[] gVarArr) {
            q qVar;
            q qVar2;
            q qVar3;
            q qVar4;
            sg.bigo.ads.api.core.g gVar = (sg.bigo.ads.api.core.g) k.b(gVarArr);
            gVar.c.g.a();
            a.C0824a c0824a = c0824aArr[0];
            sg.bigo.ads.core.d.b.a(new sg.bigo.ads.api.core.c[]{gVar.a}, gVar.c, gVar.b.s() && gVar.a.ac(), 1, 0, (c0824a == null || (qVar4 = c0824a.g) == null) ? 3 : qVar4.a ? 1 : 0, (c0824a == null || (qVar3 = c0824a.g) == null || !qVar3.b) ? false : true, (c0824a == null || (qVar2 = c0824a.g) == null) ? 4 : qVar2.c, (c0824a == null || (qVar = c0824a.g) == null) ? null : qVar.d);
            i.a(i.this, gVar.a, gVar);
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
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdError(adError);
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdImpression() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdImpression();
            }
            if (i.this.z != null) {
                b bVar = i.this.z;
                sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Start auto refreshing after " + (bVar.a / 1000) + " s");
                bVar.b.removeCallbacksAndMessages(null);
                bVar.b.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.banner.i.b.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        i.e(i.this);
                    }
                }, (long) bVar.a);
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdOpened() {
        }
    }

    public class b {
        int a = 20000;
        final Handler b = new Handler(Looper.getMainLooper());

        /* renamed from: sg.bigo.ads.ad.banner.i$b$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                i.e(i.this);
            }
        }

        public b() {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Enable bigo adx banner auto refreshing");
        }
    }

    public i(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        this.C = new a();
        if (!gVar.b.w() && gVar.b.j()) {
            b bVar = new b();
            this.z = bVar;
            int iK = gVar.b.k();
            if (iK >= 10) {
                bVar.a = iK * 1000;
            }
        }
        InnerBannerAd innerBannerAdB = d.b(gVar);
        this.w = innerBannerAdB;
        if (innerBannerAdB == null) {
            throw new IllegalArgumentException("UnifiedBannerWrapper Illegal adx type.");
        }
    }

    public static /* synthetic */ void e(i iVar) {
        sg.bigo.ads.api.b bVarA = iVar.b.c.a();
        if (bVarA != null) {
            bVarA.c = 1;
            a.C0824a[] c0824aArr = new a.C0824a[1];
            c0824aArr[0] = BigoAdSdk.a(bVarA, new sg.bigo.ads.controller.c() { // from class: sg.bigo.ads.ad.banner.i.4
                final /* synthetic */ a.C0824a[] a;

                public AnonymousClass4(a.C0824a[] c0824aArr2) {
                    c0824aArr = c0824aArr2;
                }

                @Override // sg.bigo.ads.controller.e
                public final /* synthetic */ void a(int i, int i2, int i3, @NonNull String str, @Nullable Pair<sg.bigo.ads.api.b, l> pair) {
                    sg.bigo.ads.api.b bVar;
                    q qVar;
                    q qVar2;
                    q qVar3;
                    q qVar4;
                    Pair<sg.bigo.ads.api.b, l> pair2 = pair;
                    sg.bigo.ads.common.t.a.a(2, mo.nm.n, "Banner auto-refresh failed: ".concat(String.valueOf(str)));
                    String str2 = null;
                    if (pair2 != null) {
                        sg.bigo.ads.api.b bVar2 = (sg.bigo.ads.api.b) pair2.first;
                        if (bVar2 != null) {
                            bVar2.g.a();
                        }
                        bVar = bVar2;
                    } else {
                        bVar = null;
                    }
                    a.C0824a c0824a = c0824aArr[0];
                    l lVar = pair2 != null ? (l) pair2.second : null;
                    int i4 = (c0824a == null || (qVar4 = c0824a.g) == null) ? 3 : qVar4.a ? 1 : 0;
                    boolean z = (c0824a == null || (qVar3 = c0824a.g) == null || !qVar3.b) ? false : true;
                    int i5 = (c0824a == null || (qVar2 = c0824a.g) == null) ? 4 : qVar2.c;
                    if (c0824a != null && (qVar = c0824a.g) != null) {
                        str2 = qVar.d;
                    }
                    sg.bigo.ads.core.d.b.a(lVar, bVar, i2, i3, str, 1, 0, i4, z, i5, str2);
                }

                @Override // sg.bigo.ads.controller.e
                public final /* synthetic */ void a(int i, @NonNull sg.bigo.ads.api.b bVar, @NonNull sg.bigo.ads.api.core.g[] gVarArr) {
                    q qVar;
                    q qVar2;
                    q qVar3;
                    q qVar4;
                    sg.bigo.ads.api.core.g gVar = (sg.bigo.ads.api.core.g) k.b(gVarArr);
                    gVar.c.g.a();
                    a.C0824a c0824a = c0824aArr[0];
                    sg.bigo.ads.core.d.b.a(new sg.bigo.ads.api.core.c[]{gVar.a}, gVar.c, gVar.b.s() && gVar.a.ac(), 1, 0, (c0824a == null || (qVar4 = c0824a.g) == null) ? 3 : qVar4.a ? 1 : 0, (c0824a == null || (qVar3 = c0824a.g) == null || !qVar3.b) ? false : true, (c0824a == null || (qVar2 = c0824a.g) == null) ? 4 : qVar2.c, (c0824a == null || (qVar = c0824a.g) == null) ? null : qVar.d);
                    i.a(i.this, gVar.a, gVar);
                }
            });
        }
        sg.bigo.ads.common.t.a.a(0, 3, mo.nm.n, "Start auto refreshing for bigo adx banner");
    }

    public View x() {
        if (this.x == null) {
            this.x = new FrameLayout(this.b.e);
        }
        if (this.w == null) {
            return null;
        }
        this.x.removeAllViews();
        u.a(this.w.adView(), this.x, null, -1);
        return this.x;
    }

    @Override // sg.bigo.ads.api.b.a, java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(Ad ad) {
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            return innerBannerAd.compareTo(ad);
        }
        return 0;
    }

    @Override // sg.bigo.ads.api.BannerAd
    public final View adView() {
        String str;
        if (!sg.bigo.ads.common.n.d.b()) {
            t.a("adView() must run on UI thread");
        }
        if (isExpired()) {
            str = "The ad is expired.";
        } else {
            if (!this.i) {
                FrameLayout frameLayout = this.x;
                return frameLayout != null ? frameLayout : x();
            }
            str = "The ad is destroyed.";
        }
        b(2000, 1, str);
        return null;
    }

    @Override // sg.bigo.ads.api.b.a
    public final int b_() {
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            return innerBannerAd.updateFormOpenTimes();
        }
        return 0;
    }

    @Override // sg.bigo.ads.ad.c
    public final void destroyInMainThread() {
        super.destroyInMainThread();
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            innerBannerAd.destroy();
        }
        b bVar = this.z;
        if (bVar != null) {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "bigo adx banner auto refreshing stop");
            bVar.b.removeCallbacksAndMessages(null);
        }
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.Ad
    @Nullable
    public final AdBid getBid() {
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            return innerBannerAd.getBid();
        }
        return null;
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public final String getCreativeId() {
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            return innerBannerAd.getCreativeId();
        }
        return null;
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.Ad
    @Nullable
    public final String getExtraInfo(String str) {
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            return innerBannerAd.getExtraInfo(str);
        }
        return null;
    }

    @Override // sg.bigo.ads.api.BannerAd
    public final int getHeight() {
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            return innerBannerAd.getHeight();
        }
        return 0;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final sg.bigo.ads.api.core.c getInnerBannerAdData() {
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            return innerBannerAd.getInnerBannerAdData();
        }
        return null;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final WebView getWebView() {
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd == null) {
            return null;
        }
        return innerBannerAd.getWebView();
    }

    @Override // sg.bigo.ads.api.BannerAd
    public final int getWidth() {
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            return innerBannerAd.getWidth();
        }
        return 0;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final void handleInnerBannerAdResponse(@NonNull d.a<InnerBannerAd> aVar) {
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.Ad
    public final boolean isExpired() {
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            return innerBannerAd.isExpired();
        }
        return false;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final boolean isInnerBannerAdFromAutoRefresh() {
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            return innerBannerAd.isInnerBannerAdFromAutoRefresh();
        }
        return false;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final void markFromAutoFresh(sg.bigo.ads.api.core.c cVar) {
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.Ad, sg.bigo.ads.api.IconAds
    public final void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        super.setAdInteractionListener(adInteractionListener);
        a aVar = this.C;
        aVar.a = adInteractionListener;
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            innerBannerAd.setAdInteractionListener(aVar);
        }
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final int updateFormOpenTimes() {
        return 0;
    }

    public static /* synthetic */ void b(i iVar) {
        if (iVar.w != null) {
            iVar.a();
            iVar.b = iVar.y;
            iVar.w.setAdInteractionListener(iVar.C);
            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.banner.i.3
                public AnonymousClass3() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    i.this.x();
                }
            });
        }
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.b.a
    @NonNull
    public final sg.bigo.ads.api.core.c f() {
        return getInnerBannerAdData();
    }

    public static /* synthetic */ void a(i iVar, InnerBannerAd innerBannerAd) {
        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.banner.i.2
            final /* synthetic */ InnerBannerAd a;

            public AnonymousClass2(InnerBannerAd innerBannerAd2) {
                innerBannerAd = innerBannerAd2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                InnerBannerAd innerBannerAd2 = innerBannerAd;
                if (innerBannerAd2 != null) {
                    innerBannerAd2.destroy();
                }
            }
        });
    }

    public static /* synthetic */ void a(i iVar, sg.bigo.ads.api.core.c cVar, sg.bigo.ads.api.core.g gVar) {
        InnerBannerAd innerBannerAdB = d.b(gVar);
        if (innerBannerAdB != null) {
            iVar.y = gVar;
            innerBannerAdB.markFromAutoFresh(cVar);
            innerBannerAdB.handleInnerBannerAdResponse(iVar.B);
        }
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.b.d
    public final void a(@NonNull d.a<InnerBannerAd> aVar) {
        super.a(aVar);
        if (this.A == null && (aVar instanceof AbstractAdLoader.b)) {
            this.A = ((AbstractAdLoader.b) aVar).a();
        }
        AnonymousClass1 anonymousClass1 = new d.a<InnerBannerAd>() { // from class: sg.bigo.ads.ad.banner.i.1
            final /* synthetic */ d.a a;

            public AnonymousClass1(d.a aVar2) {
                aVar = aVar2;
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* synthetic */ void a(@NonNull Ad ad) {
                InnerBannerAd innerBannerAd = (InnerBannerAd) ad;
                if (i.this.w != null && i.this.w != innerBannerAd) {
                    i.a(i.this, i.this.w);
                }
                i.this.w = innerBannerAd;
                if (!innerBannerAd.isInnerBannerAdFromAutoRefresh()) {
                    aVar.a(i.this);
                    return;
                }
                i.b(i.this);
                if (i.this.A != null) {
                    i.this.A.a((Ad) i.this, true);
                }
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                InnerBannerAd innerBannerAd = (InnerBannerAd) ad;
                if (innerBannerAd == null || !innerBannerAd.isInnerBannerAdFromAutoRefresh()) {
                    aVar.a(i.this, i, i2, str);
                } else {
                    i.this.a(i, i2, str);
                }
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                aVar.a(i.this, z, i, i2, str, z2);
            }
        };
        this.B = anonymousClass1;
        InnerBannerAd innerBannerAd = this.w;
        if (innerBannerAd != null) {
            innerBannerAd.handleInnerBannerAdResponse(anonymousClass1);
        } else {
            aVar2.a(this, 1005, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_FAST_STOP, "banner adx_type error");
        }
    }
}
