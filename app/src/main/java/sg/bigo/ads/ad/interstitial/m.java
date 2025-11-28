package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;

/* loaded from: classes8.dex */
public class m extends i<o> {
    public sg.bigo.ads.common.utils.n a;
    private RelativeLayout b;

    public m(@NonNull Activity activity) {
        super(activity);
    }

    @Override // sg.bigo.ads.ad.interstitial.i, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void D() {
        super.D();
        RelativeLayout relativeLayout = this.b;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        sg.bigo.ads.common.utils.n nVar = this.a;
        if (nVar != null) {
            nVar.b();
            this.a = null;
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public int R() {
        return R.layout.bigo_ad_activity_interstitial_banner;
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final boolean S() {
        return false;
    }

    public void a() {
        n nVarC;
        T t = this.y;
        if (t == 0 || (nVarC = ((o) t).C()) == null) {
            return;
        }
        int iMax = Math.max(nVarC.b, 0);
        this.A.setTakeoverTickEvent(true);
        this.A.a(iMax, (AdCountDownButton.b) null);
        sg.bigo.ads.common.utils.n nVar = new sg.bigo.ads.common.utils.n(sg.bigo.ads.common.utils.r.a.a(Math.max(nVarC.e, 0))) { // from class: sg.bigo.ads.ad.interstitial.m.2
            @Override // sg.bigo.ads.common.utils.n
            public final void a() {
                AdCountDownButton adCountDownButton = m.this.A;
                if (adCountDownButton != null) {
                    adCountDownButton.d();
                    m.this.A.setTakeoverTickEvent(false);
                }
            }

            @Override // sg.bigo.ads.common.utils.n
            public final void a(long j) {
                AdCountDownButton adCountDownButton = m.this.A;
                if (adCountDownButton != null) {
                    adCountDownButton.a(j);
                }
            }
        };
        this.a = nVar;
        nVar.c();
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final boolean f() {
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public void g(@LayoutRes int i) {
        T t = this.y;
        if (t == 0) {
            a("Illegal InterstitialAd.");
            return;
        }
        ((o) t).A = new sg.bigo.ads.ad.banner.h() { // from class: sg.bigo.ads.ad.interstitial.m.1
            @Override // sg.bigo.ads.ad.banner.h
            public final void a() {
                m.this.d(true);
            }

            @Override // sg.bigo.ads.ad.banner.h
            public final void b() {
            }

            @Override // sg.bigo.ads.ad.banner.h
            public final void a(String str) {
            }

            @Override // sg.bigo.ads.ad.banner.h
            public final void a(sg.bigo.ads.common.i iVar, sg.bigo.ads.api.core.e eVar) {
            }
        };
        this.b = (RelativeLayout) this.z.findViewById(R.id.inter_banner_container);
        ((o) this.y).a(this.A, o(R.id.click_proxy));
        o oVar = (o) this.y;
        if (!sg.bigo.ads.common.n.d.b()) {
            sg.bigo.ads.common.utils.t.a("adView() must run on UI thread");
        }
        View viewC = oVar.z.c();
        oVar.a(viewC, false);
        if (viewC != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            sg.bigo.ads.common.utils.u.a(viewC, this.b, layoutParams, 0);
        }
        a();
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    @CallSuper
    public final void h() {
        super.h();
        sg.bigo.ads.common.utils.n nVar = this.a;
        if (nVar == null || !nVar.e()) {
            return;
        }
        this.a.c();
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    @CallSuper
    public final void j() {
        super.j();
        sg.bigo.ads.common.utils.n nVar = this.a;
        if (nVar != null) {
            nVar.d();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final void m() {
    }
}
