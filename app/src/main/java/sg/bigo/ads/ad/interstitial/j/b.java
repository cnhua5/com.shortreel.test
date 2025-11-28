package sg.bigo.ads.ad.interstitial.j;

import android.app.Activity;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.d.w;

/* loaded from: classes8.dex */
public class b extends a {
    private w c;

    public b(@NonNull Activity activity) {
        super(activity);
    }

    private w b() {
        if (this.c == null) {
            this.c = sg.bigo.ads.ad.interstitial.d.a.a(this.C, ((a) this).b, 0);
        }
        return this.c;
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final boolean O() {
        return true;
    }

    @Override // sg.bigo.ads.ad.interstitial.j.a, sg.bigo.ads.ad.interstitial.i
    public final int R() {
        return R.layout.bigo_ad_activity_popup_vpaid;
    }

    @Override // sg.bigo.ads.ad.interstitial.j.a, sg.bigo.ads.ad.interstitial.r, sg.bigo.ads.ad.interstitial.i
    public final void g(int i) {
        super.g(i);
        b().a(o(R.id.inter_container), o(R.id.media_layout));
        b().g(this.D);
    }
}
