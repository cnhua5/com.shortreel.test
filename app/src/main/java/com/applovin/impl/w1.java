package com.applovin.impl;

import android.app.Activity;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.impl.b6;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class w1 extends v1 {
    private final x1 M;
    private g0 N;
    private long O;
    private final AtomicBoolean P;

    public w1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.M = new x1(this.a, this.d, this.b);
        this.P = new AtomicBoolean();
    }

    private long B() {
        com.applovin.impl.sdk.ad.b bVar = this.a;
        if (!(bVar instanceof com.applovin.impl.sdk.ad.a)) {
            return 0L;
        }
        float fT1 = ((com.applovin.impl.sdk.ad.a) bVar).t1();
        if (fT1 <= 0.0f) {
            fT1 = this.a.s();
        }
        return (long) (k7.c(fT1) * (this.a.I() / 100.0d));
    }

    private int C() {
        g0 g0Var;
        int iMin = 100;
        if (g()) {
            if (!D() && (g0Var = this.N) != null) {
                iMin = (int) Math.min(100.0d, ((this.O - g0Var.b()) / this.O) * 100.0d);
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a("AppLovinFullscreenActivity", "Ad engaged at " + iMin + "%");
            }
        }
        return iMin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a("AppLovinFullscreenActivity", "Marking ad as fully watched");
        }
        this.P.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        this.q = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        ArrayList arrayList = new ArrayList();
        com.applovin.impl.adview.g gVar = this.k;
        if (gVar != null) {
            arrayList.add(new e4(gVar, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        com.applovin.impl.adview.k kVar = this.j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = this.j;
            arrayList.add(new e4(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        this.a.getAdEventTracker().b(this.i, arrayList);
    }

    public boolean D() {
        if (!(this.J && this.a.n1()) && g()) {
            return this.P.get();
        }
        return true;
    }

    public void H() {
        long jZ;
        long millis = 0;
        if (this.a.Y() >= 0 || this.a.Z() >= 0) {
            if (this.a.Y() >= 0) {
                jZ = this.a.Y();
            } else {
                if (this.a.j1()) {
                    int iT1 = (int) ((com.applovin.impl.sdk.ad.a) this.a).t1();
                    if (iT1 > 0) {
                        millis = TimeUnit.SECONDS.toMillis(iT1);
                    } else {
                        int iS = (int) this.a.s();
                        if (iS > 0) {
                            millis = TimeUnit.SECONDS.toMillis(iS);
                        }
                    }
                }
                jZ = (long) (millis * (this.a.Z() / 100.0d));
            }
            c(jZ);
        }
    }

    @Override // com.applovin.impl.v1
    public void a(ViewGroup viewGroup) {
        this.M.a(this.k, this.j, this.i, viewGroup);
        if (((Boolean) this.b.a(v4.L5)).booleanValue() || !a(false)) {
            com.applovin.impl.adview.k kVar = this.j;
            if (kVar != null) {
                kVar.b();
            }
            this.i.renderAd(this.a);
            a("javascript:al_onPoststitialShow();", this.a.H());
            if (g()) {
                long jB = B();
                this.O = jB;
                if (jB > 0) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.a("AppLovinFullscreenActivity", "Scheduling timer for ad fully watched in " + this.O + "ms...");
                    }
                    this.N = g0.a(this.O, this.b, new Runnable() { // from class: com.applovin.impl.OoOo0ɨOoOo0ഌɨ
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f7329oOOoooOOoo.E();
                        }
                    });
                }
            }
            if (this.k != null) {
                if (this.a.s() >= 0) {
                    a(this.k, this.a.s(), new Runnable() { // from class: com.applovin.impl.oOoOɩoOoOΧɩ
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f7715oOOoooOOoo.F();
                        }
                    });
                } else {
                    this.k.setVisibility(0);
                }
            }
            H();
            this.b.r0().a(new p6(this.b, "updateMainViewOM", new Runnable() { // from class: com.applovin.impl.oOooɪoOooӒɪ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7723oOOoooOOoo.G();
                }
            }), b6.b.OTHER, TimeUnit.SECONDS.toMillis(1L));
            o();
            super.c(k7.e(this.b));
        }
    }

    @Override // com.applovin.impl.v1
    public void b(long j) {
    }

    @Override // com.applovin.impl.v1
    public void d() {
        super.d();
        z();
    }

    @Override // com.applovin.impl.v1
    public void e() {
        super.e();
        z();
    }

    @Override // com.applovin.impl.v1
    public void l() {
        super.a(C(), false, D(), -2L);
    }

    @Override // com.applovin.impl.v1
    public void u() {
    }

    @Override // com.applovin.impl.v1
    public void v() {
        a((ViewGroup) null);
    }

    @Override // com.applovin.impl.v1
    public void w() {
        super.w();
        this.P.set(true);
    }

    @Override // com.applovin.impl.v1
    public void z() {
        this.M.a(this.l);
        this.q = SystemClock.elapsedRealtime();
        this.P.set(true);
    }

    @Override // com.applovin.impl.v1
    public void a(String str) {
        if (!((Boolean) this.b.a(v4.D6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar = this.a;
            if (bVar != null) {
                bVar.a(str);
            }
            l();
        }
        g0 g0Var = this.N;
        if (g0Var != null) {
            g0Var.a();
            this.N = null;
        }
        super.a(str);
    }
}
