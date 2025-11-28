package sg.bigo.ads.ad.interstitial.d;

import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* loaded from: classes8.dex */
public final class v extends t {
    public v(@NonNull sg.bigo.ads.ad.b.c cVar) {
        super(cVar);
    }

    @Override // sg.bigo.ads.ad.interstitial.d.t
    public final boolean B() {
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.d.t
    public final int[] z() {
        int i;
        int i2;
        if (x() == 1) {
            i = ViewCompat.MEASURED_SIZE_MASK;
            i2 = -1;
        } else {
            i = 2105636;
            i2 = ViewCompat.MEASURED_STATE_MASK;
        }
        return new int[]{i, i2};
    }
}
