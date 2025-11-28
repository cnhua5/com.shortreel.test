package p016O0O0oO0O0o;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.unity3d.scar.adapter.common.O0O0oO0O0o;

/* renamed from: O0O0o͠O0O0oੰ͠.oOOooşoOOooವş */
/* loaded from: classes7.dex */
public class oOOoooOOoo extends AbstractC0861oOooooOooo {

    /* renamed from: oOOooşoOOooವş */
    public final AdListener f109oOOoooOOoo = new oOooOoOooO();

    /* renamed from: oOoOŞoOoO๓Ş */
    public final oOoOoOoO f110oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final O0O0oO0O0o f111oOooooOooo;

    /* renamed from: O0O0o͠O0O0oੰ͠.oOOooşoOOooವş$oOooOęoOooOၑę */
    public class oOooOoOooO extends AdListener {
        public oOooOoOooO() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClicked() {
            super.onAdClicked();
            oOOoooOOoo.this.f111oOooooOooo.onAdClicked();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClosed() {
            super.onAdClosed();
            oOOoooOOoo.this.f111oOooooOooo.onAdClosed();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            oOOoooOOoo.this.f110oOoOoOoO.m127oOOoooOOoo();
            oOOoooOOoo.this.f111oOooooOooo.onAdFailedToLoad(loadAdError.getCode(), loadAdError.getMessage());
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
            super.onAdImpression();
            oOOoooOOoo.this.f111oOooooOooo.onAdImpression();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            super.onAdLoaded();
            oOOoooOOoo.this.f111oOooooOooo.onAdLoaded();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
            super.onAdOpened();
            oOOoooOOoo.this.f111oOooooOooo.onAdOpened();
        }
    }

    public oOOoooOOoo(O0O0oO0O0o o0O0oO0O0o, oOoOoOoO oooooooo) {
        this.f111oOooooOooo = o0O0oO0O0o;
        this.f110oOoOoOoO = oooooooo;
    }

    /* renamed from: oOOooşoOOooವş */
    public AdListener m126oOOoooOOoo() {
        return this.f109oOOoooOOoo;
    }
}
