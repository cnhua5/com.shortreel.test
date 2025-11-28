package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.os.SystemClock;
import android.util.Pair;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import sg.bigo.ads.ad.b.b;
import sg.bigo.ads.ad.interstitial.k;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InterstitialAd;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.b.d;
import sg.bigo.ads.common.p.h;

/* loaded from: classes8.dex */
public class t extends k<sg.bigo.ads.core.a.a> {

    @Nullable
    public sg.bigo.ads.ad.interstitial.a.b A;

    @Nullable
    public sg.bigo.ads.ad.interstitial.a.a B;

    @Nullable
    b C;

    @Nullable
    l D;
    private final a E;
    private final Map<sg.bigo.ads.ad.b.c, sg.bigo.ads.ad.interstitial.multi_img.b> F;
    private final Map<sg.bigo.ads.ad.b.c, sg.bigo.ads.ad.interstitial.multi_img.b> G;

    @NonNull
    public sg.bigo.ads.ad.b.c z;

    /* renamed from: sg.bigo.ads.ad.interstitial.t$2 */
    public class AnonymousClass2 implements ValueCallback<Boolean> {
        final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.b a;

        public AnonymousClass2(sg.bigo.ads.ad.interstitial.multi_img.b bVar) {
            bVar = bVar;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Boolean bool) {
            if (!bool.booleanValue()) {
                bVar.b();
            }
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
            k.b bVar = ((k) t.this).x;
            if (bVar != null) {
                bVar.C();
            }
            if (t.this.D != null) {
                t.this.D.k = SystemClock.elapsedRealtime();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdClosed() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdClosed();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdError(@NonNull AdError adError) {
            k.b bVar;
            if (this.a != null) {
                if (adError.getCode() == 2002 && t.this.n()) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialNativeImpl", "don't call onAdError when video has impressed");
                } else {
                    this.a.onAdError(adError);
                }
            }
            if (adError.getCode() != 2002 || (bVar = ((k) t.this).x) == null) {
                return;
            }
            bVar.b(adError.getMessage());
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdImpression() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdImpression();
            }
            if (t.this.D != null) {
                t.this.D.l = SystemClock.elapsedRealtime();
            }
            sg.bigo.ads.ad.interstitial.multi_img.b bVarC = t.this.C();
            if (bVarC != null) {
                bVarC.b();
            }
            sg.bigo.ads.ad.interstitial.multi_img.b bVarD = t.this.D();
            if (bVarD != null) {
                bVarD.b();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdOpened() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdOpened();
            }
        }
    }

    public class b {
        Map<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>> a;

        public b() {
        }
    }

    public t(@NonNull sg.bigo.ads.api.core.g gVar) {
        sg.bigo.ads.api.core.c cVar;
        sg.bigo.ads.api.a.m mVarE;
        int iA;
        super(gVar);
        a aVar = new a();
        this.E = aVar;
        this.F = new HashMap();
        this.G = new HashMap();
        sg.bigo.ads.ad.b.c cVarA = null;
        if (gVar != null && (cVar = gVar.a) != null && (mVarE = cVar.e()) != null && ((33 == (iA = mVarE.a("video_play_page.ad_component_layout")) && !gVar.a.ar()) || (6 == iA && gVar.a.ar()))) {
            int iW = gVar.a.w();
            if (iW == 1) {
                cVarA = new sg.bigo.ads.ad.b.a.f(gVar);
            } else if (iW == 2) {
                cVarA = new sg.bigo.ads.ad.b.a.g(gVar);
            }
        }
        cVarA = cVarA == null ? sg.bigo.ads.ad.b.a.a(gVar) : cVarA;
        if (cVarA == null) {
            throw new IllegalArgumentException("Illegal adx type.");
        }
        this.z = cVarA;
        cVarA.a(true);
        if (this.z instanceof sg.bigo.ads.ad.b.b) {
            this.C = new b();
        }
        this.z.setAdInteractionListener(aVar);
        a((sg.bigo.ads.api.b.a) cVarA);
    }

    public static /* synthetic */ Pair a(t tVar, NativeAd nativeAd, sg.bigo.ads.api.a.l lVar, sg.bigo.ads.api.core.c cVar) {
        sg.bigo.ads.core.f.a.p pVar;
        t tVar2;
        sg.bigo.ads.api.a.l lVar2;
        sg.bigo.ads.api.core.c cVar2;
        boolean z = nativeAd instanceof sg.bigo.ads.ad.b.d;
        sg.bigo.ads.core.player.c cVar3 = z ? ((sg.bigo.ads.ad.b.d) nativeAd).J : null;
        if (z) {
            pVar = ((sg.bigo.ads.ad.b.d) nativeAd).K;
            lVar2 = lVar;
            cVar2 = cVar;
            tVar2 = tVar;
        } else {
            pVar = null;
            tVar2 = tVar;
            lVar2 = lVar;
            cVar2 = cVar;
        }
        sg.bigo.ads.ad.interstitial.a.b bVar = new sg.bigo.ads.ad.interstitial.a.b(tVar2, lVar2, cVar2, cVar3, pVar);
        sg.bigo.ads.ad.interstitial.a.a aVar = new sg.bigo.ads.ad.interstitial.a.a(bVar.a, tVar, lVar, cVar, z ? ((sg.bigo.ads.ad.b.d) nativeAd).J : null, z ? ((sg.bigo.ads.ad.b.d) nativeAd).K : null);
        int i = bVar.a ? 1 : aVar.a ? 2 : 0;
        if (cVar.e() != null) {
            i = cVar.h() ? i : 0;
        }
        cVar.d(i);
        cVar.e((bVar.a || (aVar.b instanceof sg.bigo.ads.ad.interstitial.a.a.b)) ? 1 : 2);
        return new Pair(bVar, aVar);
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public Class<? extends sg.bigo.ads.controller.e.b<?>> A() {
        return G() ? sg.bigo.ads.ad.interstitial.h.a.class : y() ? F() ? sg.bigo.ads.ad.interstitial.j.a.class : z.class : y.class;
    }

    @Nullable
    public final sg.bigo.ads.ad.interstitial.multi_img.b C() {
        sg.bigo.ads.ad.b.c cVar = this.z;
        if (cVar instanceof sg.bigo.ads.ad.b.b) {
            return null;
        }
        sg.bigo.ads.ad.interstitial.multi_img.b bVarB = this.F.get(cVar);
        if (bVarB == null) {
            sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) this.z.f();
            if (aVar != null) {
                bVarB = sg.bigo.ads.ad.interstitial.multi_img.b.b(this.z, aVar.e());
            }
            if (bVarB != null) {
                this.F.put(this.z, bVarB);
            }
        }
        return bVarB;
    }

    @Nullable
    public final sg.bigo.ads.ad.interstitial.multi_img.b D() {
        sg.bigo.ads.ad.b.c cVar = this.z;
        if (cVar instanceof sg.bigo.ads.ad.b.b) {
            return null;
        }
        sg.bigo.ads.ad.interstitial.multi_img.b bVarA = this.G.get(cVar);
        if (bVarA == null) {
            sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) this.z.f();
            if (aVar != null) {
                bVarA = sg.bigo.ads.ad.interstitial.multi_img.b.a(this.z, aVar.e());
            }
            if (bVarA != null) {
                this.G.put(this.z, bVarA);
            }
        }
        return bVarA;
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.b.a
    @NonNull
    /* renamed from: E */
    public final sg.bigo.ads.core.a.a f() {
        return (sg.bigo.ads.core.a.a) this.z.f();
    }

    public final boolean F() {
        return ((sg.bigo.ads.core.a.a) this.z.f()).aS();
    }

    public boolean G() {
        sg.bigo.ads.ad.b.c cVar = this.z;
        return (cVar instanceof sg.bigo.ads.ad.b.a.f) || (cVar instanceof sg.bigo.ads.ad.b.a.g);
    }

    @Override // sg.bigo.ads.ad.c
    @NonNull
    public final <ValueType> ValueType b(String str, ValueType valuetype) {
        return (ValueType) this.z.b(str, (String) valuetype);
    }

    @Override // sg.bigo.ads.api.b.a
    public final sg.bigo.ads.api.core.p c_() {
        sg.bigo.ads.ad.b.c cVar = this.z;
        return cVar != null ? cVar.c_() : this.W;
    }

    @Override // sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.d, sg.bigo.ads.ad.c
    public void destroyInMainThread() {
        super.destroyInMainThread();
        this.z.destroy();
        this.C = null;
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public String getCreativeId() {
        sg.bigo.ads.ad.b.c cVar = this.z;
        return cVar != null ? cVar.getCreativeId() : "";
    }

    @Override // sg.bigo.ads.ad.c
    public final boolean n() {
        sg.bigo.ads.ad.b.c cVar = this.z;
        return (cVar != null && cVar.n()) || super.n();
    }

    @Override // sg.bigo.ads.ad.c
    public final void s() {
        this.z.s();
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.Ad, sg.bigo.ads.api.IconAds
    public void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        super.setAdInteractionListener(adInteractionListener);
        this.E.a = adInteractionListener;
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public final boolean y() {
        return ((sg.bigo.ads.core.a.a) this.z.f()).aR();
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.t$1 */
    public class AnonymousClass1 implements d.a<NativeAd> {
        final /* synthetic */ d.a a;

        public AnonymousClass1(d.a aVar) {
            aVar = aVar;
        }

        private void a(int i, int i2, String str) {
            t tVar = t.this;
            if (tVar.e || tVar.f) {
                return;
            }
            aVar.a(tVar, i, i2, str);
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final /* bridge */ /* synthetic */ void a(Ad ad, int i, int i2, String str) {
            a(i, i2, str);
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
            b.a aVar;
            NativeAd nativeAd = (NativeAd) ad;
            t tVar = t.this;
            if (tVar.e || tVar.f || !(nativeAd instanceof sg.bigo.ads.ad.b.d)) {
                return;
            }
            boolean z3 = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.b.d) nativeAd).f()).bh() != null || z;
            if (!(t.this.z instanceof sg.bigo.ads.ad.b.b)) {
                if (z3) {
                    a(nativeAd);
                    return;
                } else {
                    if (z2) {
                        a(i, i2, str);
                        return;
                    }
                    return;
                }
            }
            sg.bigo.ads.ad.b.b bVar = (sg.bigo.ads.ad.b.b) t.this.z;
            if (z3) {
                sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.b.1
                    final /* synthetic */ NativeAd a;

                    public AnonymousClass1(NativeAd nativeAd2) {
                        nativeAd = nativeAd2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (b.this.z != null) {
                            b.this.z.a(nativeAd);
                        }
                    }
                });
            } else {
                if (!z2 || (aVar = bVar.z) == null) {
                    return;
                }
                aVar.a(i, i2, str);
            }
        }

        /* JADX WARN: Type inference failed for: r6v3, types: [sg.bigo.ads.api.core.c] */
        /* JADX WARN: Type inference failed for: r9v0, types: [sg.bigo.ads.api.core.c] */
        @Override // sg.bigo.ads.api.b.d.a
        public void a(NativeAd nativeAd) {
            Set<Map.Entry<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>>> setEntrySet;
            Map.Entry<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>> next;
            sg.bigo.ads.api.core.g gVar = t.this.b;
            if (t.this.C != null) {
                b bVar = t.this.C;
                sg.bigo.ads.ad.b.c cVar = t.this.z;
                sg.bigo.ads.api.a.l lVar = gVar.b;
                HashMap map = new HashMap();
                bVar.a = map;
                boolean z = false;
                if (cVar instanceof sg.bigo.ads.ad.b.b) {
                    sg.bigo.ads.ad.b.b bVar2 = (sg.bigo.ads.ad.b.b) cVar;
                    sg.bigo.ads.ad.b.d dVar = bVar2.x;
                    sg.bigo.ads.ad.b.d dVar2 = bVar2.y;
                    if (dVar != null) {
                        map.put(cVar, t.a(t.this, dVar, lVar, (sg.bigo.ads.api.core.c) dVar.f()));
                        z = true;
                    }
                    if (dVar2 != null) {
                        bVar.a.put(cVar, t.a(t.this, dVar2, lVar, (sg.bigo.ads.api.core.c) dVar2.f()));
                        z = true;
                    }
                }
                if (z) {
                    b bVar3 = t.this.C;
                    Map<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>> map2 = bVar3.a;
                    Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a> value = null;
                    if (map2 != null && !map2.isEmpty() && (setEntrySet = bVar3.a.entrySet()) != null && !setEntrySet.isEmpty() && (next = setEntrySet.iterator().next()) != null) {
                        value = next.getValue();
                    }
                    if (value != null) {
                        t.this.A = (sg.bigo.ads.ad.interstitial.a.b) value.first;
                        t.this.B = (sg.bigo.ads.ad.interstitial.a.a) value.second;
                    }
                }
            }
            if (t.this.A == null || t.this.B == null) {
                Pair pairA = t.a(t.this, nativeAd, gVar.b, gVar.a);
                t.this.A = (sg.bigo.ads.ad.interstitial.a.b) pairA.first;
                t.this.B = (sg.bigo.ads.ad.interstitial.a.a) pairA.second;
            }
            t tVar = t.this;
            if (tVar.e || tVar.f) {
                return;
            }
            tVar.a(tVar.z, 0);
            aVar.a(t.this);
        }
    }

    @Override // sg.bigo.ads.api.b.a
    public final void b(int i) {
        super.b(i);
        sg.bigo.ads.ad.b.c cVar = this.z;
        if (cVar != null) {
            cVar.b(i);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public final void b(@NonNull Activity activity) {
        super.b(activity);
        sg.bigo.ads.ad.b.c cVar = this.z;
        if (cVar != null) {
            cVar.b(activity);
        }
    }

    @Override // sg.bigo.ads.api.b.a
    public final void a(int i) {
        super.a(i);
        sg.bigo.ads.ad.b.c cVar = this.z;
        if (cVar != null) {
            cVar.a(i);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public void b(@NonNull d.a<InterstitialAd> aVar) {
        sg.bigo.ads.api.a.m mVarE;
        sg.bigo.ads.api.a.m mVarE2;
        sg.bigo.ads.api.a.m mVarE3;
        sg.bigo.ads.api.a.m mVarE4;
        sg.bigo.ads.ad.b.c cVar = this.z;
        sg.bigo.ads.api.a.m mVarE5 = f().e();
        boolean z = true;
        if ((mVarE5 == null || (mVarE5.a("video_play_page.cta_color") != 3 && mVarE5.a("video_play_page.background_colour") != 3 && mVarE5.a("video_play_page.mediaview_colour") != 3 && mVarE5.a("video_play_page.ad_component_colour") != 3)) && (((mVarE = f().e()) == null || mVarE.a("mid_page.cta_color") != 3) && (((mVarE2 = f().e()) == null || (mVarE2.a("endpage.cta_color") != 3 && mVarE2.a("endpage.background_colour") != 3 && mVarE2.a("endpage.mediaview_colour") != 3)) && (((mVarE3 = f().e()) == null || (mVarE3.a("layer.cta_color") != 3 && mVarE3.a("layer.mediaview_colour") != 3)) && ((mVarE4 = f().e()) == null || (mVarE4.a("video_play_page.is_widget") != 1 && mVarE4.a("endpage.is_widget") != 1)))))) {
            z = false;
        }
        cVar.b(z);
        this.z.a(new d.a<NativeAd>() { // from class: sg.bigo.ads.ad.interstitial.t.1
            final /* synthetic */ d.a a;

            public AnonymousClass1(d.a aVar2) {
                aVar = aVar2;
            }

            private void a(int i, int i2, String str) {
                t tVar = t.this;
                if (tVar.e || tVar.f) {
                    return;
                }
                aVar.a(tVar, i, i2, str);
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* bridge */ /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                a(i, i2, str);
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* synthetic */ void a(Ad ad, boolean z2, int i, int i2, String str, boolean z22) {
                b.a aVar2;
                NativeAd nativeAd2 = (NativeAd) ad;
                t tVar = t.this;
                if (tVar.e || tVar.f || !(nativeAd2 instanceof sg.bigo.ads.ad.b.d)) {
                    return;
                }
                boolean z3 = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.b.d) nativeAd2).f()).bh() != null || z2;
                if (!(t.this.z instanceof sg.bigo.ads.ad.b.b)) {
                    if (z3) {
                        a(nativeAd2);
                        return;
                    } else {
                        if (z22) {
                            a(i, i2, str);
                            return;
                        }
                        return;
                    }
                }
                sg.bigo.ads.ad.b.b bVar = (sg.bigo.ads.ad.b.b) t.this.z;
                if (z3) {
                    sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.b.1
                        final /* synthetic */ NativeAd a;

                        public AnonymousClass1(NativeAd nativeAd22) {
                            nativeAd = nativeAd22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (b.this.z != null) {
                                b.this.z.a(nativeAd);
                            }
                        }
                    });
                } else {
                    if (!z22 || (aVar2 = bVar.z) == null) {
                        return;
                    }
                    aVar2.a(i, i2, str);
                }
            }

            /* JADX WARN: Type inference failed for: r6v3, types: [sg.bigo.ads.api.core.c] */
            /* JADX WARN: Type inference failed for: r9v0, types: [sg.bigo.ads.api.core.c] */
            @Override // sg.bigo.ads.api.b.d.a
            public void a(NativeAd nativeAd) {
                Set<Map.Entry<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>>> setEntrySet;
                Map.Entry<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>> next;
                sg.bigo.ads.api.core.g gVar = t.this.b;
                if (t.this.C != null) {
                    b bVar = t.this.C;
                    sg.bigo.ads.ad.b.c cVar2 = t.this.z;
                    sg.bigo.ads.api.a.l lVar = gVar.b;
                    HashMap map = new HashMap();
                    bVar.a = map;
                    boolean z2 = false;
                    if (cVar2 instanceof sg.bigo.ads.ad.b.b) {
                        sg.bigo.ads.ad.b.b bVar2 = (sg.bigo.ads.ad.b.b) cVar2;
                        sg.bigo.ads.ad.b.d dVar = bVar2.x;
                        sg.bigo.ads.ad.b.d dVar2 = bVar2.y;
                        if (dVar != null) {
                            map.put(cVar2, t.a(t.this, dVar, lVar, (sg.bigo.ads.api.core.c) dVar.f()));
                            z2 = true;
                        }
                        if (dVar2 != null) {
                            bVar.a.put(cVar2, t.a(t.this, dVar2, lVar, (sg.bigo.ads.api.core.c) dVar2.f()));
                            z2 = true;
                        }
                    }
                    if (z2) {
                        b bVar3 = t.this.C;
                        Map<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>> map2 = bVar3.a;
                        Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a> value = null;
                        if (map2 != null && !map2.isEmpty() && (setEntrySet = bVar3.a.entrySet()) != null && !setEntrySet.isEmpty() && (next = setEntrySet.iterator().next()) != null) {
                            value = next.getValue();
                        }
                        if (value != null) {
                            t.this.A = (sg.bigo.ads.ad.interstitial.a.b) value.first;
                            t.this.B = (sg.bigo.ads.ad.interstitial.a.a) value.second;
                        }
                    }
                }
                if (t.this.A == null || t.this.B == null) {
                    Pair pairA = t.a(t.this, nativeAd, gVar.b, gVar.a);
                    t.this.A = (sg.bigo.ads.ad.interstitial.a.b) pairA.first;
                    t.this.B = (sg.bigo.ads.ad.interstitial.a.a) pairA.second;
                }
                t tVar = t.this;
                if (tVar.e || tVar.f) {
                    return;
                }
                tVar.a(tVar.z, 0);
                aVar.a(t.this);
            }
        }, 0);
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public final void a(int i, int i2) {
        super.a(i, i2);
        l lVar = this.D;
        if (lVar != null) {
            lVar.s = true;
            lVar.m = SystemClock.elapsedRealtime();
        }
    }

    public void a(sg.bigo.ads.ad.b.c cVar, int i) {
        while (cVar != null && i <= 5) {
            if (!(cVar instanceof sg.bigo.ads.ad.b.b)) {
                sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) cVar.f();
                sg.bigo.ads.api.a.m mVarE = aVar.e();
                sg.bigo.ads.ad.interstitial.multi_img.b bVarB = sg.bigo.ads.ad.interstitial.multi_img.b.b(cVar, mVarE);
                if (bVarB != null) {
                    this.F.put(cVar, bVarB);
                }
                sg.bigo.ads.ad.interstitial.multi_img.b bVarA = sg.bigo.ads.ad.interstitial.multi_img.b.a(cVar, mVarE);
                if (bVarA != null) {
                    this.G.put(cVar, bVarA);
                }
                if (bVarB == null && bVarA == null) {
                    return;
                }
                if (bVarB != null && bVarB.g == 1) {
                    bVarB.b();
                    return;
                }
                if (bVarA != null && bVarA.g == 1) {
                    bVarA.b();
                    return;
                }
                if (bVarB != null && bVarB.g == 2) {
                    a(aVar, bVarB);
                    return;
                } else {
                    if (bVarA == null || bVarA.g != 2) {
                        return;
                    }
                    a(aVar, bVarA);
                    return;
                }
            }
            sg.bigo.ads.ad.b.b bVar = (sg.bigo.ads.ad.b.b) cVar;
            i++;
            a(bVar.x, i);
            cVar = bVar.y;
        }
    }

    private void a(sg.bigo.ads.core.a.a aVar, sg.bigo.ads.ad.interstitial.multi_img.b bVar) {
        if (aVar.aR()) {
            sg.bigo.ads.core.player.b.a().a(aVar.aP(), new ValueCallback<Boolean>() { // from class: sg.bigo.ads.ad.interstitial.t.2
                final /* synthetic */ sg.bigo.ads.ad.interstitial.multi_img.b a;

                public AnonymousClass2(sg.bigo.ads.ad.interstitial.multi_img.b bVar2) {
                    bVar = bVar2;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Boolean bool) {
                    if (!bool.booleanValue()) {
                        bVar.b();
                    }
                }
            });
            return;
        }
        if (h.a.a.a(aVar.aT())) {
            return;
        }
        bVar2.b();
    }

    @Override // sg.bigo.ads.api.b.a
    public final void a(boolean z, boolean z2) {
        super.a(z, z2);
        sg.bigo.ads.ad.b.c cVar = this.z;
        if (cVar != null) {
            cVar.a(z, z2);
        }
    }
}
