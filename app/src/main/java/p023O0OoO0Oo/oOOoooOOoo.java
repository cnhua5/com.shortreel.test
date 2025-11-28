package p023O0OoO0Oo;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.unity3d.scar.adapter.common.O0O0oO0O0o;

/* renamed from: O0OoͨO0Oo࣐ͨ.oOOooşoOOooವş */
/* loaded from: classes7.dex */
public class oOOoooOOoo extends AbstractC0879oOooooOooo {

    /* renamed from: oOOooşoOOooವş */
    public final AdListener f305oOOoooOOoo = new oOooOoOooO();

    /* renamed from: oOoOŞoOoO๓Ş */
    public final oOoOoOoO f306oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final O0O0oO0O0o f307oOooooOooo;

    /* renamed from: O0OoͨO0Oo࣐ͨ.oOOooşoOOooವş$oOooOęoOooOၑę */
    public class oOooOoOooO extends AdListener {
        public oOooOoOooO() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClicked() {
            super.onAdClicked();
            oOOoooOOoo.this.f307oOooooOooo.onAdClicked();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClosed() {
            super.onAdClosed();
            oOOoooOOoo.this.f307oOooooOooo.onAdClosed();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            oOOoooOOoo.this.f306oOoOoOoO.m206oOOoooOOoo();
            oOOoooOOoo.this.f307oOooooOooo.onAdFailedToLoad(loadAdError.getCode(), loadAdError.getMessage());
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
            super.onAdImpression();
            oOOoooOOoo.this.f307oOooooOooo.onAdImpression();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            super.onAdLoaded();
            oOOoooOOoo.this.f307oOooooOooo.onAdLoaded();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
            super.onAdOpened();
            oOOoooOOoo.this.f307oOooooOooo.onAdOpened();
        }
    }

    public oOOoooOOoo(O0O0oO0O0o o0O0oO0O0o, oOoOoOoO oooooooo) {
        this.f307oOooooOooo = o0O0oO0O0o;
        this.f306oOoOoOoO = oooooooo;
    }

    /* renamed from: oOOooşoOOooವş */
    public AdListener m205oOOoooOOoo() {
        return this.f305oOOoooOOoo;
    }
}
