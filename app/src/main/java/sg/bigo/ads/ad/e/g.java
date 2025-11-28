package sg.bigo.ads.ad.e;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.ad.e.c;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.d.m;
import sg.bigo.ads.ad.interstitial.t;
import sg.bigo.ads.ad.interstitial.u;
import sg.bigo.ads.ad.interstitial.x;
import sg.bigo.ads.ad.interstitial.z;
import sg.bigo.ads.api.VideoController;

/* loaded from: classes8.dex */
class g extends z {

    @Nullable
    protected h H;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;

    /* renamed from: sg.bigo.ads.ad.e.g$1 */
    public class AnonymousClass1 implements c.a {
        final /* synthetic */ VideoController a;
        private int c = -1;
        private boolean d = false;
        private boolean e = false;

        public AnonymousClass1(VideoController videoController) {
            videoController = videoController;
        }

        private void e() {
            if (g.this.c() == 3) {
                g.this.f(this.c);
            }
        }

        @Override // sg.bigo.ads.ad.e.c.a
        public final void a() {
            this.c = g.this.c();
            g.this.f(3);
            VideoController videoController = videoController;
            if (videoController != null && videoController.isPlaying()) {
                videoController.pause();
                this.d = true;
            }
            h hVar = g.this.H;
            if (hVar != null) {
                sg.bigo.ads.core.d.b.a((sg.bigo.ads.api.core.c) hVar.f(), g.this.c(), 2);
            }
            g.this.Z().c();
            ((z) g.this).G.b(false);
        }

        @Override // sg.bigo.ads.ad.e.c.a
        public final void b() {
            VideoController videoController;
            e();
            if (!this.e && this.d && (videoController = videoController) != null && videoController.isPaused()) {
                videoController.play();
            }
            g.this.Z().b();
            ((z) g.this).G.a(false);
        }

        @Override // sg.bigo.ads.ad.e.c.a
        public final void c() {
            this.e = true;
            g.f(g.this);
            if (g.this.K() || g.this.L()) {
                g.this.T();
                return;
            }
            if (g.this.r != null && g.this.r.y.a()) {
                e();
            } else if (!g.this.d && ((sg.bigo.ads.ad.interstitial.a) g.this).b.a("interstitial_video_style.video_play_page.skip_type") != 2) {
                g.this.T();
            } else {
                e();
                g.this.l(6);
            }
        }

        @Override // sg.bigo.ads.ad.e.c.a
        public final void d() {
            u uVarZ = g.this.Z();
            if (uVarZ instanceof m) {
                ((m) uVarZ).A();
            }
        }
    }

    public g(@NonNull Activity activity) {
        super(activity);
        this.L = true;
        this.M = false;
        this.N = false;
        this.O = false;
    }

    private void ar() {
        h hVar = this.H;
        if (hVar != null && !this.M) {
            this.M = true;
            hVar.H();
        } else if (hVar == null) {
            sg.bigo.ads.common.t.a.a(2, "", "Failed to claim reward because of null RewardVideoAd.");
        }
    }

    public static /* synthetic */ boolean f(g gVar) {
        gVar.O = true;
        return true;
    }

    @Override // sg.bigo.ads.ad.interstitial.z, sg.bigo.ads.ad.interstitial.a, sg.bigo.ads.ad.interstitial.i, sg.bigo.ads.ad.interstitial.k.b
    public final void C() {
        this.e = true;
        if (G()) {
            F();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i, sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void N() {
        super.N();
        T t = this.y;
        if (t == 0) {
            return;
        }
        if (t instanceof h) {
            this.H = (h) t;
        }
        if (this.H == null || !ab()) {
            a("Illegal video content.");
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i, sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void W() {
        if (this.L && c() == 0) {
            d(true);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.z, sg.bigo.ads.ad.interstitial.r
    public final int Y() {
        int i = ((sg.bigo.ads.ad.interstitial.a) this).b.a("interstitial_video_style.video_play_page.icon_strategy") != 2 ? 1 : 2;
        if (this.p.get()) {
            return 3;
        }
        return i;
    }

    @Override // sg.bigo.ads.ad.interstitial.z, sg.bigo.ads.ad.interstitial.i, sg.bigo.ads.ad.interstitial.k.b
    public final void b(String str) {
        this.N = true;
        super.b(str);
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void q() {
        super.q();
        sg.bigo.ads.core.a.a aVarF = ((t) this.y).f();
        if (!this.p.get() || aVarF.bh() == null || this.L) {
            return;
        }
        x xVar = this.h;
        xVar.b = 0;
        xVar.c = 15;
    }

    @Override // sg.bigo.ads.ad.interstitial.z, sg.bigo.ads.ad.interstitial.a
    public final void x() {
        super.x();
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton != null) {
            adCountDownButton.setShowCloseButtonInCountdown(this.L);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.z, sg.bigo.ads.ad.interstitial.a
    public final boolean f(boolean z) {
        if (this.p.get()) {
            AdCountDownButton adCountDownButton = this.A;
            if (adCountDownButton != null) {
                adCountDownButton.d();
            }
        } else if (!this.M && this.L && c() == 0 && !this.O) {
            new c(this.I).a(new c.a() { // from class: sg.bigo.ads.ad.e.g.1
                final /* synthetic */ VideoController a;
                private int c = -1;
                private boolean d = false;
                private boolean e = false;

                public AnonymousClass1(VideoController videoController) {
                    videoController = videoController;
                }

                private void e() {
                    if (g.this.c() == 3) {
                        g.this.f(this.c);
                    }
                }

                @Override // sg.bigo.ads.ad.e.c.a
                public final void a() {
                    this.c = g.this.c();
                    g.this.f(3);
                    VideoController videoController = videoController;
                    if (videoController != null && videoController.isPlaying()) {
                        videoController.pause();
                        this.d = true;
                    }
                    h hVar = g.this.H;
                    if (hVar != null) {
                        sg.bigo.ads.core.d.b.a((sg.bigo.ads.api.core.c) hVar.f(), g.this.c(), 2);
                    }
                    g.this.Z().c();
                    ((z) g.this).G.b(false);
                }

                @Override // sg.bigo.ads.ad.e.c.a
                public final void b() {
                    VideoController videoController;
                    e();
                    if (!this.e && this.d && (videoController = videoController) != null && videoController.isPaused()) {
                        videoController.play();
                    }
                    g.this.Z().b();
                    ((z) g.this).G.a(false);
                }

                @Override // sg.bigo.ads.ad.e.c.a
                public final void c() {
                    this.e = true;
                    g.f(g.this);
                    if (g.this.K() || g.this.L()) {
                        g.this.T();
                        return;
                    }
                    if (g.this.r != null && g.this.r.y.a()) {
                        e();
                    } else if (!g.this.d && ((sg.bigo.ads.ad.interstitial.a) g.this).b.a("interstitial_video_style.video_play_page.skip_type") != 2) {
                        g.this.T();
                    } else {
                        e();
                        g.this.l(6);
                    }
                }

                @Override // sg.bigo.ads.ad.e.c.a
                public final void d() {
                    u uVarZ = g.this.Z();
                    if (uVarZ instanceof m) {
                        ((m) uVarZ).A();
                    }
                }
            });
            return false;
        }
        boolean zF = super.f(z);
        if (zF && (this.p.get() || this.N)) {
            ar();
        }
        return zF;
    }

    @Override // sg.bigo.ads.ad.interstitial.z, sg.bigo.ads.api.VideoController.a
    public final void i(boolean z) {
        AdCountDownButton adCountDownButton;
        super.i(z);
        if (z || c() != 0 || this.L || (adCountDownButton = this.A) == null) {
            return;
        }
        adCountDownButton.setTakeoverTickEvent(false);
        this.A.a(15, (AdCountDownButton.b) null);
    }

    @Override // sg.bigo.ads.ad.interstitial.z, sg.bigo.ads.ad.interstitial.a, sg.bigo.ads.ad.interstitial.r, sg.bigo.ads.ad.interstitial.i
    public final void m() {
        boolean z;
        super.m();
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
        if (mVar != null) {
            z = this.L & (mVar.a("video_play_page.force_staying_time") != -1);
        } else {
            z = this.L & (((sg.bigo.ads.ad.interstitial.a) this).b.a("interstitial_video_style.style") != 2);
        }
        this.L = z;
        if (this.L) {
            return;
        }
        x xVar = this.h;
        xVar.b = 0;
        xVar.c = -1;
    }

    @Override // sg.bigo.ads.ad.interstitial.z, sg.bigo.ads.ad.interstitial.b.a.InterfaceC0767a
    public final void a(boolean z, boolean z2) {
        super.a(z, z2);
        if (z || z2) {
            AdCountDownButton adCountDownButton = this.A;
            if (adCountDownButton != null) {
                adCountDownButton.d();
            }
            ar();
        }
    }
}
