package com.thinkup.network.kwai;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import com.kwai.network.sdk.KwaiAdSDK;
import com.kwai.network.sdk.api.KwaiAdLoaderManager;
import com.kwai.network.sdk.event.AllianceConstants;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUBiddingListener;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.thinkup.interstitial.unitgroup.api.CustomInterstitialEventListener;
import com.thinkup.network.kwai.KwaiTUConst;
import java.util.Map;
import p067OOO0OOO0.C1084oOooooOooo;
import p067OOO0OOO0.oOooOoOooO;
import p287oOoooOoo.InterfaceC6563oOooOoOooO;
import p287oOoooOoo.oOoOoOoO;

/* loaded from: classes7.dex */
public class KwaiTUInterstitialAdapter extends CustomInterstitialAdapter {
    private boolean m;
    private oOoOoOoO n;
    private String o;
    private oOooOoOooO o0;
    private double oo;

    /* renamed from: com.thinkup.network.kwai.KwaiTUInterstitialAdapter$2, reason: invalid class name */
    public class AnonymousClass2 implements p077OOOoOOOo.oOooOoOooO {
        public AnonymousClass2() {
        }

        @Override // p150Ooo0Ooo0.oOooOoOooO
        public final void onAdClick() {
            if (((CustomInterstitialAdapter) KwaiTUInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KwaiTUInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // p150Ooo0Ooo0.oOooOoOooO
        public final void onAdClose() {
            if (((CustomInterstitialAdapter) KwaiTUInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KwaiTUInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
            }
        }

        @Override // p150Ooo0Ooo0.oOooOoOooO
        public final void onAdPlayComplete() {
        }

        @Override // p150Ooo0Ooo0.oOooOoOooO
        public final void onAdShow() {
            if (((CustomInterstitialAdapter) KwaiTUInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KwaiTUInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
            }
        }

        @Override // p150Ooo0Ooo0.oOooOoOooO
        public final void onAdShowFailed(@NonNull p272oOOoOO.oOoOoOoO oooooooo) {
            if (((CustomInterstitialAdapter) KwaiTUInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KwaiTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoError(String.valueOf(oooooooo.m18116oOooOoOooO()), oooooooo.m18117oOooooOooo());
            }
        }
    }

    /* renamed from: com.thinkup.network.kwai.KwaiTUInterstitialAdapter$3, reason: invalid class name */
    public class AnonymousClass3 implements InterfaceC6563oOooOoOooO {
        public AnonymousClass3() {
        }

        @Override // p287oOoooOoo.InterfaceC6563oOooOoOooO
        public final void onAdLoadFailed(String str, @NonNull p272oOOoOO.oOoOoOoO oooooooo) {
            KwaiTUInterstitialAdapter.this.notifyATLoadFail(String.valueOf(oooooooo.m18116oOooOoOooO()), oooooooo.m18117oOooooOooo());
        }

        @Override // p287oOoooOoo.InterfaceC6563oOooOoOooO
        public final void onAdLoadStart(String str) {
        }

        @Override // p287oOoooOoo.InterfaceC6563oOooOoOooO
        public final void onAdLoadSuccess(String str, @NonNull oOooOoOooO oooooooooo) {
            KwaiTUInterstitialAdapter.o(KwaiTUInterstitialAdapter.this, oooooooooo);
        }
    }

    @Override // com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        oOoOoOoO oooooooo = this.n;
        if (oooooooo != null) {
            oooooooo.release();
            this.n = null;
        }
        if (this.o0 != null) {
            this.o0 = null;
        }
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return KwaiTUInitManager.getInstance().getNetworkName();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.o;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return KwaiTUInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public boolean isAdReady() {
        oOooOoOooO oooooooooo = this.o0;
        return oooooooooo != null && oooooooooo.isReady();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, final Map<String, Object> map, Map<String, Object> map2) {
        this.o = TUInitMediation.getStringFromMap(map, KwaiTUInitManager.TAG_ID_KEY);
        this.oo = TUInitMediation.getDoubleFromMap(map, "bid_floor");
        if (TextUtils.isEmpty(this.o)) {
            notifyATLoadFail("", KwaiTUConst.ErrorMsg.TAG_ID_ILLEGAL);
        } else {
            KwaiTUInitManager.getInstance().initSDK(context, map, new MediationInitCallback() { // from class: com.thinkup.network.kwai.KwaiTUInterstitialAdapter.1
                @Override // com.thinkup.core.api.MediationInitCallback
                public final void onFail(String str) {
                    KwaiTUInterstitialAdapter.this.notifyATLoadFail("", str);
                }

                @Override // com.thinkup.core.api.MediationInitCallback
                public final void onSuccess() {
                    KwaiTUInterstitialAdapter.o(KwaiTUInterstitialAdapter.this, map);
                }
            });
        }
    }

    @Override // com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        oOooOoOooO oooooooooo = this.o0;
        if (oooooooooo == null) {
            CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
            if (customInterstitialEventListener != null) {
                customInterstitialEventListener.onInterstitialAdVideoError("", KwaiTUConst.ErrorMsg.SHOW_INTERSTITIAL_AD_FAILED);
                return;
            }
            return;
        }
        try {
            oooooooooo.show(activity);
        } catch (Throwable th) {
            CustomInterstitialEventListener customInterstitialEventListener2 = this.mImpressListener;
            if (customInterstitialEventListener2 != null) {
                customInterstitialEventListener2.onInterstitialAdVideoError("", "show failed: " + th.getMessage());
            }
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, TUBiddingListener tUBiddingListener) {
        this.m = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    private void o(Map<String, Object> map) {
        KwaiAdLoaderManager kwaiAdLoaderManager = KwaiAdSDK.getKwaiAdLoaderManager();
        if (kwaiAdLoaderManager == null) {
            notifyATLoadFail("", KwaiTUConst.ErrorMsg.GET_LOADER_FAILED);
            return;
        }
        this.n = kwaiAdLoaderManager.buildInterstitialAdLoader(new C1084oOooooOooo.C0016oOooooOooo(new AnonymousClass3()).m1511oOooooOooo(new AnonymousClass2()).m1510oOooOoOooO());
        p067OOO0OOO0.oOoOoOoO oooooooo = new p067OOO0OOO0.oOoOoOoO(this.o);
        if (this.m) {
            double d = this.oo;
            if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
                oooooooo.f3387oOooooOooo.put("bidfloor", String.valueOf(d));
                oooooooo.f3387oOooooOooo.put(AllianceConstants.Request.BID_FLOOR_CURRENCY, "USD");
            }
        }
        KwaiTUInitManager.getInstance();
        KwaiTUInitManager.o((Map<String, String>) oooooooo.f3387oOooooOooo, map);
        this.n.loadAd(oooooooo);
    }

    private void o(@NonNull oOooOoOooO oooooooooo) {
        this.o0 = oooooooooo;
        KwaiTUInitManager.getInstance().notifyAdLoadSuccess(this.m, oooooooooo, this.mLoadListener, this.mBiddingListener);
    }

    public static /* synthetic */ void o(KwaiTUInterstitialAdapter kwaiTUInterstitialAdapter, Map map) {
        KwaiAdLoaderManager kwaiAdLoaderManager = KwaiAdSDK.getKwaiAdLoaderManager();
        if (kwaiAdLoaderManager != null) {
            kwaiTUInterstitialAdapter.n = kwaiAdLoaderManager.buildInterstitialAdLoader(new C1084oOooooOooo.C0016oOooooOooo(kwaiTUInterstitialAdapter.new AnonymousClass3()).m1511oOooooOooo(kwaiTUInterstitialAdapter.new AnonymousClass2()).m1510oOooOoOooO());
            p067OOO0OOO0.oOoOoOoO oooooooo = new p067OOO0OOO0.oOoOoOoO(kwaiTUInterstitialAdapter.o);
            if (kwaiTUInterstitialAdapter.m) {
                double d = kwaiTUInterstitialAdapter.oo;
                if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    oooooooo.f3387oOooooOooo.put("bidfloor", String.valueOf(d));
                    oooooooo.f3387oOooooOooo.put(AllianceConstants.Request.BID_FLOOR_CURRENCY, "USD");
                }
            }
            KwaiTUInitManager.getInstance();
            KwaiTUInitManager.o((Map<String, String>) oooooooo.f3387oOooooOooo, (Map<String, Object>) map);
            kwaiTUInterstitialAdapter.n.loadAd(oooooooo);
            return;
        }
        kwaiTUInterstitialAdapter.notifyATLoadFail("", KwaiTUConst.ErrorMsg.GET_LOADER_FAILED);
    }

    public static /* synthetic */ void o(KwaiTUInterstitialAdapter kwaiTUInterstitialAdapter, oOooOoOooO oooooooooo) {
        kwaiTUInterstitialAdapter.o0 = oooooooooo;
        KwaiTUInitManager.getInstance().notifyAdLoadSuccess(kwaiTUInterstitialAdapter.m, oooooooooo, kwaiTUInterstitialAdapter.mLoadListener, kwaiTUInterstitialAdapter.mBiddingListener);
    }
}
