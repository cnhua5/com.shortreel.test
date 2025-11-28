package p016O0O0oO0O0o;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.unity3d.scar.adapter.common.O0Oo0O0Oo0;
import p006O00o0O00o0.InterfaceC0849oOooooOooo;

/* renamed from: O0O0o͠O0O0oੰ͠.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes7.dex */
public class O0OOoO0OOo extends AbstractC0861oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f104oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0O0oO0O0o f105oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final RewardedAdLoadCallback f103oOOoooOOoo = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final OnUserEarnedRewardListener f101O000oO000o = new C0859oOooooOooo();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final FullScreenContentCallback f102O00ooO00oo = new oOoOoOoO();

    /* renamed from: O0O0o͠O0O0oੰ͠.O0OOoŨO0OOoચŨ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO extends FullScreenContentCallback {
        public oOoOoOoO() {
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdClicked() {
            super.onAdClicked();
            O0OOoO0OOo.this.f104oOoOoOoO.onAdClicked();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdDismissedFullScreenContent() {
            super.onAdDismissedFullScreenContent();
            O0OOoO0OOo.this.f104oOoOoOoO.onAdClosed();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdFailedToShowFullScreenContent(AdError adError) {
            super.onAdFailedToShowFullScreenContent(adError);
            O0OOoO0OOo.this.f104oOoOoOoO.onAdFailedToShow(adError.getCode(), adError.toString());
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdImpression() {
            super.onAdImpression();
            O0OOoO0OOo.this.f104oOoOoOoO.onAdImpression();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdShowedFullScreenContent() {
            super.onAdShowedFullScreenContent();
            O0OOoO0OOo.this.f104oOoOoOoO.onAdOpened();
        }
    }

    /* renamed from: O0O0o͠O0O0oੰ͠.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends RewardedAdLoadCallback {
        public oOooOoOooO() {
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            O0OOoO0OOo.this.f104oOoOoOoO.onAdFailedToLoad(loadAdError.getCode(), loadAdError.toString());
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdLoaded(RewardedAd rewardedAd) {
            super.onAdLoaded((oOooOoOooO) rewardedAd);
            O0OOoO0OOo.this.f104oOoOoOoO.onAdLoaded();
            rewardedAd.setFullScreenContentCallback(O0OOoO0OOo.this.f102O00ooO00oo);
            O0OOoO0OOo.this.f105oOooooOooo.m128oOoOoOoO(rewardedAd);
            InterfaceC0849oOooooOooo interfaceC0849oOooooOooo = O0OOoO0OOo.this.f123oOooOoOooO;
            if (interfaceC0849oOooooOooo != null) {
                interfaceC0849oOooooOooo.onAdLoaded();
            }
        }
    }

    /* renamed from: O0O0o͠O0O0oੰ͠.O0OOoŨO0OOoચŨ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C0859oOooooOooo implements OnUserEarnedRewardListener {
        public C0859oOooooOooo() {
        }

        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
        public void onUserEarnedReward(RewardItem rewardItem) {
            O0OOoO0OOo.this.f104oOoOoOoO.onUserEarnedReward();
        }
    }

    public O0OOoO0OOo(O0Oo0O0Oo0 o0Oo0O0Oo0, O0O0oO0O0o o0O0oO0O0o) {
        this.f104oOoOoOoO = o0Oo0O0Oo0;
        this.f105oOooooOooo = o0O0oO0O0o;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public RewardedAdLoadCallback m122O000oO000o() {
        return this.f103oOOoooOOoo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public OnUserEarnedRewardListener m123O00ooO00oo() {
        return this.f101O000oO000o;
    }
}
