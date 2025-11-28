package sg.bigo.ads.ad.e;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.x;

/* loaded from: classes8.dex */
public class f extends sg.bigo.ads.ad.interstitial.j.a {

    @Nullable
    protected h c;
    private boolean d;
    private boolean e;

    public f(@NonNull Activity activity) {
        super(activity);
        this.d = true;
        this.e = false;
    }

    @Override // sg.bigo.ads.ad.interstitial.i, sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void N() {
        super.N();
        T t = this.y;
        if (t == 0) {
            return;
        }
        if (t instanceof h) {
            this.c = (h) t;
        }
        if (this.c == null || !ac()) {
            a("Illegal VPAID content.");
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i, sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void W() {
        if (this.d) {
            d(true);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.r
    public final int Y() {
        return 2;
    }

    @Override // sg.bigo.ads.ad.interstitial.j.a
    public final void a() {
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton != null) {
            adCountDownButton.setShowCloseButtonInCountdown(false);
        }
        super.a();
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final void d(boolean z) {
        if (this.A.getVisibility() == 0) {
            AdCountDownButton adCountDownButton = this.A;
            if (adCountDownButton.c) {
                if (!this.e) {
                    adCountDownButton.d();
                    h hVar = this.c;
                    if (hVar != null) {
                        this.e = true;
                        hVar.H();
                    }
                }
                super.d(true);
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.j.a, sg.bigo.ads.ad.interstitial.r, sg.bigo.ads.ad.interstitial.i
    public final void m() {
        super.m();
        x xVar = ((sg.bigo.ads.ad.interstitial.j.a) this).a;
        if (xVar != null) {
            xVar.c = 15;
            xVar.f = true;
            xVar.g = false;
        }
    }
}
