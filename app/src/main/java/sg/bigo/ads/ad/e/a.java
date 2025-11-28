package sg.bigo.ads.ad.e;

import android.app.Activity;
import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.ad.e.c;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.m;
import sg.bigo.ads.ad.interstitial.o;
import sg.bigo.ads.common.utils.n;
import sg.bigo.ads.common.utils.r;

/* loaded from: classes8.dex */
class a extends m {

    @Nullable
    protected b b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;

    /* renamed from: sg.bigo.ads.ad.e.a$1 */
    public class AnonymousClass1 implements AdCountDownButton.b {

        /* renamed from: sg.bigo.ads.ad.e.a$1$1 */
        public class RunnableC07581 implements Runnable {
            public RunnableC07581() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (a.this.A != null) {
                    a.this.A.d();
                }
                a.c(a.this);
                a.this.b();
            }
        }

        public AnonymousClass1() {
        }

        @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.b
        public final void a() {
            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.e.a.1.1
                public RunnableC07581() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (a.this.A != null) {
                        a.this.A.d();
                    }
                    a.c(a.this);
                    a.this.b();
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.ad.e.a$2 */
    public class AnonymousClass2 extends n {

        /* renamed from: sg.bigo.ads.ad.e.a$2$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (a.this.A != null) {
                    a.this.A.d();
                }
                a.c(a.this);
                a.this.b();
            }
        }

        public AnonymousClass2(long j) {
            super(j, 1000L);
        }

        @Override // sg.bigo.ads.common.utils.n
        public final void a() {
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.e.a.2.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (a.this.A != null) {
                        a.this.A.d();
                    }
                    a.c(a.this);
                    a.this.b();
                }
            });
        }

        @Override // sg.bigo.ads.common.utils.n
        public final void a(long j) {
            if (a.this.A != null) {
                a.this.A.a(j);
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.e.a$3 */
    public class AnonymousClass3 implements c.a {
        public AnonymousClass3() {
        }

        @Override // sg.bigo.ads.ad.e.c.a
        public final void a() {
            if (((m) a.this).a != null) {
                ((m) a.this).a.d();
            }
            if (a.this.A != null) {
                a.this.A.b();
            }
        }

        @Override // sg.bigo.ads.ad.e.c.a
        public final void b() {
            if (((m) a.this).a != null && ((m) a.this).a.e()) {
                ((m) a.this).a.c();
            }
            if (a.this.A == null || a.this.A.c) {
                return;
            }
            a.this.A.c();
        }

        @Override // sg.bigo.ads.ad.e.c.a
        public final void c() {
            a.s(a.this);
            a.this.T();
        }

        @Override // sg.bigo.ads.ad.e.c.a
        public final void d() {
        }
    }

    public a(@NonNull Activity activity) {
        super(activity);
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = false;
    }

    public static /* synthetic */ boolean c(a aVar) {
        aVar.f = true;
        return true;
    }

    public static /* synthetic */ boolean s(a aVar) {
        aVar.e = true;
        return true;
    }

    @Override // sg.bigo.ads.ad.interstitial.i, sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void N() {
        super.N();
        T t = this.y;
        if (t == 0) {
            return;
        }
        if (t instanceof b) {
            this.b = (b) t;
        }
        if (this.b == null) {
            a("Illegal reward banner content.");
        }
        if (this.A.getVisibility() != 0) {
            this.A.setVisibility(0);
            sg.bigo.ads.ad.interstitial.c.b((View) this.A);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i, sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void W() {
        if (this.c) {
            d(true);
        }
    }

    public void b() {
        b bVar = this.b;
        if (bVar != null && !this.d) {
            this.d = true;
            bVar.D();
        } else if (bVar == null) {
            sg.bigo.ads.common.t.a.a(2, "", "Failed to claim reward because of null RewardVideoAd.");
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.m
    public final void a() {
        T t = this.y;
        if (t == 0) {
            return;
        }
        sg.bigo.ads.ad.interstitial.n nVarC = ((o) t).C();
        if (nVarC == null) {
            this.A.a(15, new AdCountDownButton.b() { // from class: sg.bigo.ads.ad.e.a.1

                /* renamed from: sg.bigo.ads.ad.e.a$1$1 */
                public class RunnableC07581 implements Runnable {
                    public RunnableC07581() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (a.this.A != null) {
                            a.this.A.d();
                        }
                        a.c(a.this);
                        a.this.b();
                    }
                }

                public AnonymousClass1() {
                }

                @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.b
                public final void a() {
                    sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.e.a.1.1
                        public RunnableC07581() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (a.this.A != null) {
                                a.this.A.d();
                            }
                            a.c(a.this);
                            a.this.b();
                        }
                    });
                }
            });
            return;
        }
        int i = nVarC.b;
        if (i < 0) {
            this.A.setShowCloseButtonInCountdown(false);
        }
        this.A.setTakeoverTickEvent(true);
        this.A.a(i, (AdCountDownButton.b) null);
        int i2 = nVarC.e;
        AnonymousClass2 anonymousClass2 = new n(r.a.a(i2 >= 5 ? i2 : 15)) { // from class: sg.bigo.ads.ad.e.a.2

            /* renamed from: sg.bigo.ads.ad.e.a$2$1 */
            public class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (a.this.A != null) {
                        a.this.A.d();
                    }
                    a.c(a.this);
                    a.this.b();
                }
            }

            public AnonymousClass2(long j) {
                super(j, 1000L);
            }

            @Override // sg.bigo.ads.common.utils.n
            public final void a() {
                sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.e.a.2.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (a.this.A != null) {
                            a.this.A.d();
                        }
                        a.c(a.this);
                        a.this.b();
                    }
                });
            }

            @Override // sg.bigo.ads.common.utils.n
            public final void a(long j) {
                if (a.this.A != null) {
                    a.this.A.a(j);
                }
            }
        };
        ((m) this).a = anonymousClass2;
        anonymousClass2.c();
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final void d(boolean z) {
        if (this.A.getVisibility() == 0) {
            AdCountDownButton adCountDownButton = this.A;
            if (adCountDownButton.c) {
                if (!this.e && !this.f) {
                    new c(this.I).a(new c.a() { // from class: sg.bigo.ads.ad.e.a.3
                        public AnonymousClass3() {
                        }

                        @Override // sg.bigo.ads.ad.e.c.a
                        public final void a() {
                            if (((m) a.this).a != null) {
                                ((m) a.this).a.d();
                            }
                            if (a.this.A != null) {
                                a.this.A.b();
                            }
                        }

                        @Override // sg.bigo.ads.ad.e.c.a
                        public final void b() {
                            if (((m) a.this).a != null && ((m) a.this).a.e()) {
                                ((m) a.this).a.c();
                            }
                            if (a.this.A == null || a.this.A.c) {
                                return;
                            }
                            a.this.A.c();
                        }

                        @Override // sg.bigo.ads.ad.e.c.a
                        public final void c() {
                            a.s(a.this);
                            a.this.T();
                        }

                        @Override // sg.bigo.ads.ad.e.c.a
                        public final void d() {
                        }
                    });
                    return;
                }
                adCountDownButton.d();
                b();
                super.d(true);
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.m, sg.bigo.ads.ad.interstitial.i
    public final void g(@LayoutRes int i) {
        super.g(i);
    }
}
