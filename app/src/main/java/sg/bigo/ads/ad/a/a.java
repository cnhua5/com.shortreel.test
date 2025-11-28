package sg.bigo.ads.ad.a;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.ad.b.a.c;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.IconAds;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.a.h;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.b;
import sg.bigo.ads.api.b.d;
import sg.bigo.ads.api.b.e;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.common.utils.k;

/* loaded from: classes8.dex */
public final class a extends e<IconAds, sg.bigo.ads.core.a.a> implements IconAds, d<IconAds> {
    public final c[] a;
    private long d;
    private final sg.bigo.ads.api.d e;
    private final AtomicBoolean f;
    private final AtomicBoolean g;
    private final AtomicBoolean h;
    private final AtomicBoolean i;
    private final AtomicBoolean j;
    private sg.bigo.ads.api.d k;
    private int l;

    /* renamed from: sg.bigo.ads.ad.a.a$a, reason: collision with other inner class name */
    public static class C0746a implements AdInteractionListener {
        protected final c a;
        protected final sg.bigo.ads.api.d b;

        public C0746a(c cVar, sg.bigo.ads.api.d dVar) {
            this.a = cVar;
            this.b = dVar;
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdClicked() {
            sg.bigo.ads.api.d dVar = this.b;
            if (dVar != null) {
                dVar.b(this.a);
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdClosed() {
            sg.bigo.ads.api.d dVar = this.b;
            if (dVar != null) {
                dVar.d(this.a);
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdError(@NonNull AdError adError) {
            sg.bigo.ads.api.d dVar = this.b;
            if (dVar != null) {
                dVar.a(this.a, adError);
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdImpression() {
            sg.bigo.ads.api.d dVar = this.b;
            if (dVar != null) {
                dVar.a(this.a);
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdOpened() {
            sg.bigo.ads.api.d dVar = this.b;
            if (dVar != null) {
                dVar.c(this.a);
            }
        }
    }

    public a(b bVar, g... gVarArr) {
        super(bVar);
        this.e = new sg.bigo.ads.api.d() { // from class: sg.bigo.ads.ad.a.a.1
            @Override // sg.bigo.ads.api.d
            public final void a(@NonNull NativeAd nativeAd) {
                a.a(a.this, nativeAd);
                if (a.this.k != null) {
                    a.this.k.a(nativeAd);
                }
            }

            @Override // sg.bigo.ads.api.d
            public final void b(@NonNull NativeAd nativeAd) {
                if (a.this.k != null) {
                    a.this.k.b(nativeAd);
                }
            }

            @Override // sg.bigo.ads.api.d
            public final void c(@NonNull NativeAd nativeAd) {
                if (a.this.k != null) {
                    a.this.k.c(nativeAd);
                }
            }

            @Override // sg.bigo.ads.api.d
            public final void d(@NonNull NativeAd nativeAd) {
                if (a.this.k != null) {
                    a.this.k.d(nativeAd);
                }
            }

            @Override // sg.bigo.ads.api.d
            public final void a(@NonNull NativeAd nativeAd, @NonNull AdError adError) {
                if (a.this.k != null) {
                    a.this.k.a(nativeAd, adError);
                }
            }
        };
        ArrayList arrayList = new ArrayList();
        for (g gVar : gVarArr) {
            sg.bigo.ads.ad.b.c cVarA = sg.bigo.ads.ad.b.a.a(gVar);
            if (cVarA instanceof c) {
                arrayList.add((c) cVarA);
            }
        }
        c[] cVarArr = new c[arrayList.size()];
        k.a(arrayList, cVarArr);
        this.a = cVarArr;
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.l = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // sg.bigo.ads.api.b.a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public sg.bigo.ads.core.a.a f() {
        for (c cVar : this.a) {
            sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) cVar.f();
            if (aVar != null) {
                return aVar;
            }
        }
        return null;
    }

    @Override // sg.bigo.ads.api.b.a
    public final void b() {
        if (this.f.compareAndSet(false, true)) {
            Object obj = this.R;
            if (obj instanceof sg.bigo.ads.api.b.c) {
                this.l = ((sg.bigo.ads.api.b.c) obj).l();
            }
            boolean zBooleanValue = false;
            for (c cVar : this.a) {
                if (cVar != null) {
                    cVar.b();
                    zBooleanValue |= ((Boolean) cVar.b("is_cache", (String) Boolean.FALSE)).booleanValue();
                }
            }
            sg.bigo.ads.core.d.b.a(this, zBooleanValue);
        }
    }

    @Override // sg.bigo.ads.api.b.a
    public final void c() {
        if (this.g.compareAndSet(false, true)) {
            for (c cVar : this.a) {
                if (cVar != null) {
                    cVar.c();
                }
            }
            a(TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        }
    }

    @Override // sg.bigo.ads.api.b.a
    public final String d() {
        return "";
    }

    @Override // sg.bigo.ads.api.Ad
    public final void destroy() {
        for (c cVar : this.a) {
            cVar.destroy();
        }
        sg.bigo.ads.core.d.b.a(f(), SystemClock.elapsedRealtime() - this.d);
    }

    @Override // sg.bigo.ads.api.b.a
    public final long e() {
        h hVar = i.a;
        if (hVar != null) {
            return hVar.i();
        }
        return 0L;
    }

    @Override // sg.bigo.ads.api.b.a
    public final double g() {
        c[] cVarArr = this.a;
        double dG = AudioStats.AUDIO_AMPLITUDE_NONE;
        for (c cVar : cVarArr) {
            dG += cVar.g();
        }
        return dG;
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public final AdBid getBid() {
        return null;
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public final String getCreativeId() {
        return "";
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public final String getExtraInfo(String str) {
        sg.bigo.ads.core.a.a aVarF = f();
        return aVarF != null ? aVarF.b(str) : "";
    }

    @Override // sg.bigo.ads.api.IconAds
    public final NativeAd[] getNativeAds() {
        c[] cVarArr = this.a;
        return (NativeAd[]) Arrays.copyOf(cVarArr, cVarArr.length);
    }

    @Override // sg.bigo.ads.api.b.e
    public final int h() {
        return this.l;
    }

    @Override // sg.bigo.ads.api.b.e
    public final int i() {
        return this.a.length;
    }

    @Override // sg.bigo.ads.api.Ad
    public final boolean isExpired() {
        for (c cVar : this.a) {
            if (!cVar.isExpired()) {
                return false;
            }
        }
        return true;
    }

    @Override // sg.bigo.ads.api.b.e
    public final int j() {
        int i = 0;
        for (c cVar : this.a) {
            if (!cVar.y) {
                i++;
            }
        }
        return i;
    }

    @Override // sg.bigo.ads.api.Ad, sg.bigo.ads.api.IconAds
    @Deprecated
    public final void setAdInteractionListener(AdInteractionListener adInteractionListener) {
    }

    @Override // sg.bigo.ads.api.b.a
    public final void a(int i, int i2, String str) {
        if (this.h.compareAndSet(false, true)) {
            for (c cVar : this.a) {
                if (cVar != null) {
                    cVar.a(i, i2, str);
                }
            }
            sg.bigo.ads.core.d.b.a(this, i, i2, str);
        }
    }

    @Override // sg.bigo.ads.api.IconAds
    public final void setAdInteractionListener(sg.bigo.ads.api.d dVar) {
        this.k = dVar;
    }

    private void a(String str) {
        sg.bigo.ads.core.b.b.a().a(str, sg.bigo.ads.core.b.a.a(str, this.R.h(), this.R, null, null, null, null, this));
    }

    @Override // sg.bigo.ads.api.b.a
    public final void a(String str, String str2, int i) {
        if (this.j.compareAndSet(false, true)) {
            sg.bigo.ads.core.d.b.a(this, str, str2, i);
        }
    }

    public static /* synthetic */ void a(a aVar, NativeAd nativeAd) {
        if (aVar.i.compareAndSet(false, true)) {
            aVar.d = SystemClock.elapsedRealtime();
            aVar.a("impression");
            if (nativeAd instanceof c) {
                c cVar = (c) nativeAd;
                sg.bigo.ads.core.d.b.a(cVar.b.e, aVar, (String) cVar.b("show_proportion", ""), cVar.i(), ((Integer) cVar.b("render_style", (String) 0)).intValue(), cVar.u(), ((Long) cVar.b("attach_render_cost", (String) (-1L))).longValue(), SystemClock.elapsedRealtime() - cVar.l, -1, -1, -1);
            }
        }
    }

    @Override // sg.bigo.ads.api.b.d
    public final void a(@NonNull final d.a<IconAds> aVar) {
        final HashSet hashSet = new HashSet(Arrays.asList(this.a));
        final HashSet hashSet2 = new HashSet();
        final d.a<IconAds> aVar2 = new d.a<IconAds>() { // from class: sg.bigo.ads.ad.a.a.2
            private void a() {
                if (k.a(hashSet)) {
                    if (k.a(hashSet2)) {
                        aVar.a(a.this, 1020, 1500, "all icon ads are invalid.");
                    } else {
                        aVar.a(a.this);
                    }
                }
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* bridge */ /* synthetic */ void a(Ad ad) {
                a();
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* bridge */ /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                a();
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                a();
            }
        };
        for (c cVar : this.a) {
            cVar.a((sg.bigo.ads.api.b.a) this);
            cVar.b(TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
            cVar.b("impression");
            cVar.c("06002008");
            cVar.c("06002010");
            cVar.c("06002029");
            cVar.setAdInteractionListener(new C0746a(cVar, this.e));
            cVar.a(new d.a<NativeAd>() { // from class: sg.bigo.ads.ad.a.a.3
                @Override // sg.bigo.ads.api.b.d.a
                public final /* synthetic */ void a(Ad ad) {
                    NativeAd nativeAd = (NativeAd) ad;
                    hashSet.remove(nativeAd);
                    hashSet2.add(nativeAd);
                    aVar2.a(a.this);
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                    hashSet.remove((NativeAd) ad);
                    aVar2.a(a.this, i, i2, str);
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                    NativeAd nativeAd = (NativeAd) ad;
                    hashSet.remove(nativeAd);
                    hashSet2.add(nativeAd);
                    aVar2.a(a.this, z, i, i2, str, z2);
                }
            });
        }
    }

    @Override // sg.bigo.ads.api.b.g
    public final sg.bigo.ads.api.core.c[] a() {
        ArrayList arrayList = new ArrayList();
        for (c cVar : this.a) {
            arrayList.add(cVar.f());
        }
        sg.bigo.ads.api.core.c[] cVarArr = new sg.bigo.ads.api.core.c[arrayList.size()];
        k.a(arrayList, cVarArr);
        return cVarArr;
    }
}
