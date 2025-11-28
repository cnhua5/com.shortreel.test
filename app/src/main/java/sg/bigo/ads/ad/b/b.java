package sg.bigo.ads.ad.b;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.api.b.d;

/* loaded from: classes8.dex */
public final class b extends d {

    @Nullable
    public d x;

    @Nullable
    public d y;

    @Nullable
    public a z;

    public abstract class a {

        @NonNull
        protected final d.a<NativeAd> a;

        @NonNull
        protected final d.a<NativeAd> b;

        @NonNull
        protected final d.a<NativeAd> c;

        @NonNull
        final List<d> d = new ArrayList();

        @NonNull
        public final String[] e = {"", ""};

        @NonNull
        private final List<sg.bigo.ads.common.p.g> k = new ArrayList();
        protected int f = 0;
        protected int g = 0;
        protected boolean h = false;
        protected boolean i = false;

        public a(final d.a<NativeAd> aVar) {
            this.c = aVar;
            this.a = new d.a<NativeAd>() { // from class: sg.bigo.ads.ad.b.b.a.1
                @Override // sg.bigo.ads.api.b.d.a
                public final /* synthetic */ void a(Ad ad) {
                    final NativeAd nativeAd = (NativeAd) ad;
                    sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.b.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.a(nativeAd);
                        }
                    });
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* bridge */ /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                    a.this.a(i, i2, str);
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                    aVar.a((NativeAd) ad, z, i, i2, str, z2);
                }
            };
            this.b = new d.a<NativeAd>() { // from class: sg.bigo.ads.ad.b.b.a.2
                @Override // sg.bigo.ads.api.b.d.a
                public final /* synthetic */ void a(Ad ad) {
                    final NativeAd nativeAd = (NativeAd) ad;
                    sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.b.a.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.a(nativeAd);
                        }
                    });
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* bridge */ /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                    a.this.a(i, i2, str);
                }

                @Override // sg.bigo.ads.api.b.d.a
                public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                    aVar.a((NativeAd) ad, z, i, i2, str, z2);
                }
            };
        }

        public final d.a<NativeAd> a() {
            return this.a;
        }

        public final d.a<NativeAd> b() {
            return this.b;
        }

        public abstract void c();

        public final void a(final int i, final int i2, final String str) {
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.b.a.4
                @Override // java.lang.Runnable
                public final void run() {
                    sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) b.this.f();
                    if (aVar != null) {
                        String str2 = str;
                        if (str2 == null) {
                            str2 = "";
                        }
                        aVar.c(str2);
                    }
                    a aVar2 = a.this;
                    int i3 = aVar2.g + 1;
                    aVar2.g = i3;
                    if (aVar2.h || aVar2.i) {
                        return;
                    }
                    int i4 = aVar2.f;
                    if (i3 + i4 == 2) {
                        d.a<NativeAd> aVar3 = aVar2.c;
                        b bVar = b.this;
                        if (i4 > 0) {
                            aVar3.a(bVar);
                            a.this.h = true;
                        } else {
                            aVar3.a(bVar, i, i2, str);
                            a.this.i = true;
                        }
                    }
                }
            });
        }

        private void a(@NonNull final d dVar) {
            final String strAT;
            sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) dVar.f();
            if (aVar != null) {
                strAT = aVar.aT();
                if (TextUtils.isEmpty(strAT) || !URLUtil.isNetworkUrl(strAT)) {
                    strAT = aVar.az();
                }
            } else {
                strAT = null;
            }
            if (TextUtils.isEmpty(strAT) || !URLUtil.isNetworkUrl(strAT)) {
                return;
            }
            sg.bigo.ads.common.p.g gVar = new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.b.b.a.3
                @Override // sg.bigo.ads.common.p.g
                public final void a(int i, @NonNull String str, String str2) {
                }

                @Override // sg.bigo.ads.common.p.g
                public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
                    if (dVar == b.this.x) {
                        a.this.e[0] = strAT;
                    } else if (dVar == b.this.y) {
                        a.this.e[1] = strAT;
                    }
                }
            };
            this.k.add(gVar);
            sg.bigo.ads.common.p.e.a(b.this.b.e, strAT, aVar.al(), gVar);
        }

        public final void a(NativeAd nativeAd) {
            if ((nativeAd instanceof d) && !this.d.contains(nativeAd)) {
                d dVar = (d) nativeAd;
                if (nativeAd == b.this.x) {
                    this.d.add(0, dVar);
                } else {
                    this.d.add(dVar);
                }
                a(dVar);
            }
            c();
        }
    }

    /* renamed from: sg.bigo.ads.ad.b.b$b, reason: collision with other inner class name */
    public class C0750b extends a {
        public C0750b(d.a<NativeAd> aVar) {
            super(aVar);
        }

        @Override // sg.bigo.ads.ad.b.b.a
        public final void c() {
            int i = this.f + 1;
            this.f = i;
            if (this.h || this.i || i + this.g != 2) {
                return;
            }
            this.c.a(b.this);
            this.h = true;
        }
    }

    public class c extends a {
        public c(d.a<NativeAd> aVar) {
            super(aVar);
        }

        @Override // sg.bigo.ads.ad.b.b.a
        public final void c() {
            this.f++;
            if (this.h || this.i) {
                return;
            }
            this.c.a(b.this);
            this.h = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [sg.bigo.ads.api.core.c] */
    public b(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        ?? F = f();
        List<sg.bigo.ads.api.core.c> listAm = F.am();
        this.x = new d(gVar.a(F));
        if (listAm == null || listAm.size() <= 0) {
            return;
        }
        this.y = new d(gVar.a(listAm.get(0)));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [sg.bigo.ads.api.core.c] */
    @Override // sg.bigo.ads.ad.b.d, sg.bigo.ads.ad.b.c, sg.bigo.ads.ad.d, sg.bigo.ads.ad.c
    public final void destroyInMainThread() {
        super.destroyInMainThread();
        d dVar = this.x;
        if (dVar != null) {
            dVar.destroy();
        }
        d dVar2 = this.y;
        if (dVar2 != null) {
            dVar2.destroy();
        }
        if (this.q) {
            return;
        }
        this.q = true;
        sg.bigo.ads.core.d.b.a((sg.bigo.ads.api.core.c) f(), SystemClock.elapsedRealtime() - this.k);
    }

    @Override // sg.bigo.ads.ad.b.d, sg.bigo.ads.ad.c, sg.bigo.ads.api.Ad, sg.bigo.ads.api.IconAds
    public final void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        super.setAdInteractionListener(adInteractionListener);
        d dVar = this.x;
        if (dVar != null) {
            dVar.setAdInteractionListener(adInteractionListener);
        }
        d dVar2 = this.y;
        if (dVar2 != null) {
            dVar2.setAdInteractionListener(adInteractionListener);
        }
    }

    @Nullable
    public final List<d> x() {
        a aVar = this.z;
        if (aVar != null) {
            return aVar.d;
        }
        return null;
    }

    @Override // sg.bigo.ads.api.b.a
    public final void a(int i) {
        super.a(i);
        d dVar = this.x;
        if (dVar != null) {
            dVar.a(i);
        }
        d dVar2 = this.y;
        if (dVar2 != null) {
            dVar2.a(i);
        }
    }

    @Override // sg.bigo.ads.api.b.a
    public final void b(int i) {
        super.b(i);
        d dVar = this.x;
        if (dVar != null) {
            dVar.b(i);
        }
        d dVar2 = this.y;
        if (dVar2 != null) {
            dVar2.b(i);
        }
    }

    @Override // sg.bigo.ads.api.b.a
    public final void c(int i) {
        super.c(i);
        d dVar = this.x;
        if (dVar != null) {
            dVar.c(i);
        }
        d dVar2 = this.y;
        if (dVar2 != null) {
            dVar2.c(i);
        }
    }

    @Override // sg.bigo.ads.ad.c
    public final void a(sg.bigo.ads.api.b.a aVar) {
        super.a(aVar);
        d dVar = this.x;
        if (dVar != null) {
            dVar.a(aVar);
        }
        d dVar2 = this.y;
        if (dVar2 != null) {
            dVar2.a(aVar);
        }
    }

    @Override // sg.bigo.ads.ad.b.c
    public final void b(Activity activity) {
        super.b(activity);
        d dVar = this.x;
        if (dVar != null) {
            dVar.b(activity);
        }
        d dVar2 = this.y;
        if (dVar2 != null) {
            dVar2.b(activity);
        }
    }

    @Override // sg.bigo.ads.ad.b.d, sg.bigo.ads.ad.b.c
    public final void a(@NonNull d.a<NativeAd> aVar, int i) {
        m mVarE;
        if (aVar == null) {
            return;
        }
        d dVar = this.x;
        d dVar2 = this.y;
        int iA = 0;
        int i2 = dVar == null ? 0 : 1;
        if (dVar2 != null) {
            i2++;
        }
        if (i2 == 0) {
            aVar.a(this, 1023, 10205, "Double video empty ads.");
            return;
        }
        if (i2 == 1) {
            if (dVar == null) {
                dVar = dVar2;
            }
            dVar.a(aVar, i);
            return;
        }
        sg.bigo.ads.core.a.a aVar2 = (sg.bigo.ads.core.a.a) f();
        if (aVar2 != null && (mVarE = aVar2.e()) != null) {
            iA = mVarE.a("multi_ads.ad_fill_tactic");
        }
        a c0750b = iA == 2 ? new C0750b(aVar) : new c(aVar);
        dVar.a(c0750b.a(), i);
        dVar2.a(c0750b.b(), i);
        this.z = c0750b;
    }

    @Override // sg.bigo.ads.ad.b.e
    public final void b(boolean z) {
        super.b(z);
        d dVar = this.x;
        if (dVar != null) {
            dVar.b(z);
        }
        d dVar2 = this.y;
        if (dVar2 != null) {
            dVar2.b(z);
        }
    }

    @Override // sg.bigo.ads.ad.b.c
    public final void a(boolean z) {
        super.a(z);
        d dVar = this.x;
        if (dVar != null) {
            dVar.a(z);
        }
        d dVar2 = this.y;
        if (dVar2 != null) {
            dVar2.a(z);
        }
    }

    @Override // sg.bigo.ads.api.b.a
    public final void a(boolean z, boolean z2) {
        super.a(z, z2);
        d dVar = this.x;
        if (dVar != null) {
            dVar.a(z, z2);
        }
        d dVar2 = this.y;
        if (dVar2 != null) {
            dVar2.a(z, z2);
        }
    }
}
