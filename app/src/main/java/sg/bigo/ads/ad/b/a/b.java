package sg.bigo.ads.ad.b.a;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.thinkup.core.common.on.oon;
import java.util.List;
import sg.bigo.ads.ad.b.c;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.b.d;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.f.a.k;

/* loaded from: classes8.dex */
public final class b extends sg.bigo.ads.ad.b.d {
    private boolean X;
    private boolean Y;
    private a x;
    private d.a<NativeAd> y;
    private boolean z;

    /* renamed from: sg.bigo.ads.ad.b.a.b$1 */
    public class AnonymousClass1 implements d.a<NativeAd> {
        final /* synthetic */ d.a a;

        public AnonymousClass1(d.a aVar) {
            aVar = aVar;
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final /* synthetic */ void a(Ad ad) {
            NativeAd nativeAd = (NativeAd) ad;
            aVar.a(nativeAd);
            if (nativeAd instanceof a) {
                b.a(b.this);
            } else if (nativeAd instanceof b) {
                b.b(b.this);
            }
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final /* bridge */ /* synthetic */ void a(Ad ad, int i, int i2, String str) {
            aVar.a((NativeAd) ad, i, i2, str);
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
        }
    }

    /* renamed from: sg.bigo.ads.ad.b.a.b$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (b.this.F != null) {
                b.d(b.this);
                b.this.x.a(b.this.F);
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.b.a.b$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.d(b.this);
            if (((sg.bigo.ads.ad.b.d) b.this).K == null || b.this.F == null) {
                return;
            }
            b bVar = b.this;
            b.super.a(bVar.F);
        }
    }

    /* renamed from: sg.bigo.ads.ad.b.a.b$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ MediaView a;

        public AnonymousClass4(MediaView mediaView) {
            mediaView = mediaView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            mediaView.removeAllViews();
            b.super.a(mediaView);
        }
    }

    /* renamed from: sg.bigo.ads.ad.b.a.b$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ MediaView a;

        public AnonymousClass5(MediaView mediaView) {
            mediaView = mediaView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            mediaView.removeAllViews();
            b.this.x.a(mediaView);
        }
    }

    public b(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        this.z = false;
        this.X = false;
        this.Y = false;
        this.x = new a(gVar);
    }

    public static /* synthetic */ void b(b bVar) {
        bVar.X = true;
        if (!bVar.Y || bVar.i) {
            return;
        }
        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.b.a.b.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.d(b.this);
                if (((sg.bigo.ads.ad.b.d) b.this).K == null || b.this.F == null) {
                    return;
                }
                b bVar2 = b.this;
                b.super.a(bVar2.F);
            }
        });
    }

    public static /* synthetic */ void d(b bVar) {
        MediaView mediaView = bVar.F;
        if (mediaView != null) {
            View viewFindViewWithTag = mediaView.findViewWithTag("blur_image_view");
            bVar.F.removeAllViews();
            if (viewFindViewWithTag != null) {
                u.a(viewFindViewWithTag, bVar.F, null, 0);
            }
        }
    }

    @Override // sg.bigo.ads.ad.b.d
    @NonNull
    public final k E() {
        return new k(0, 1);
    }

    @Override // sg.bigo.ads.ad.d, sg.bigo.ads.ad.c
    public final void a() {
        super.a();
        this.x.a();
    }

    @Override // sg.bigo.ads.ad.c
    public final String i() {
        View view = this.c;
        return view == null ? "" : view.getWidth() > this.c.getHeight() * 2 ? oon.o : oon.n;
    }

    @Override // sg.bigo.ads.ad.b.c
    public final void y() {
        this.x.a(this.y, 0);
        c.b bVar = ((sg.bigo.ads.ad.b.c) this).B;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // sg.bigo.ads.ad.b.c
    public final void a(@NonNull ViewGroup viewGroup, MediaView mediaView, @Nullable View view, @Nullable AdOptionsView adOptionsView, @Nullable List<View> list, int i, @Nullable View... viewArr) {
        super.a(viewGroup, mediaView, view, adOptionsView, list, i, viewArr);
        this.Y = true;
        mediaView.setMediaAreaClickable(true);
        mediaView.b().a(false);
        u.a(this.c, ((sg.bigo.ads.ad.b.c) this).C);
    }

    @Override // sg.bigo.ads.ad.b.d, sg.bigo.ads.ad.b.c, sg.bigo.ads.ad.c
    public final void h() {
        if (((sg.bigo.ads.ad.b.c) this).A > 0) {
            a("attach_render_cost", Long.valueOf(SystemClock.elapsedRealtime() - ((sg.bigo.ads.ad.b.c) this).A));
        }
        super.h();
    }

    public static /* synthetic */ void a(b bVar) {
        bVar.z = true;
        if (!bVar.Y || bVar.X || bVar.i) {
            return;
        }
        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.b.a.b.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (b.this.F != null) {
                    b.d(b.this);
                    b.this.x.a(b.this.F);
                }
            }
        });
    }

    @Override // sg.bigo.ads.ad.b.d, sg.bigo.ads.ad.b.c
    public final void a(@Nullable MediaView mediaView) {
        Runnable anonymousClass5;
        if (mediaView == null) {
            return;
        }
        if (this.X && ((sg.bigo.ads.ad.b.d) this).K != null) {
            anonymousClass5 = new Runnable() { // from class: sg.bigo.ads.ad.b.a.b.4
                final /* synthetic */ MediaView a;

                public AnonymousClass4(MediaView mediaView2) {
                    mediaView = mediaView2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    mediaView.removeAllViews();
                    b.super.a(mediaView);
                }
            };
        } else if (!this.z) {
            return;
        } else {
            anonymousClass5 = new Runnable() { // from class: sg.bigo.ads.ad.b.a.b.5
                final /* synthetic */ MediaView a;

                public AnonymousClass5(MediaView mediaView2) {
                    mediaView = mediaView2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    mediaView.removeAllViews();
                    b.this.x.a(mediaView);
                }
            };
        }
        sg.bigo.ads.common.n.d.b(anonymousClass5);
    }

    @Override // sg.bigo.ads.ad.b.d, sg.bigo.ads.ad.b.c
    public final void a(@NonNull d.a<NativeAd> aVar, int i) {
        AnonymousClass1 anonymousClass1 = new d.a<NativeAd>() { // from class: sg.bigo.ads.ad.b.a.b.1
            final /* synthetic */ d.a a;

            public AnonymousClass1(d.a aVar2) {
                aVar = aVar2;
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* synthetic */ void a(Ad ad) {
                NativeAd nativeAd = (NativeAd) ad;
                aVar.a(nativeAd);
                if (nativeAd instanceof a) {
                    b.a(b.this);
                } else if (nativeAd instanceof b) {
                    b.b(b.this);
                }
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* bridge */ /* synthetic */ void a(Ad ad, int i2, int i22, String str) {
                aVar.a((NativeAd) ad, i2, i22, str);
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i2, int i22, String str, boolean z2) {
            }
        };
        this.y = anonymousClass1;
        super.a(anonymousClass1, i);
    }
}
