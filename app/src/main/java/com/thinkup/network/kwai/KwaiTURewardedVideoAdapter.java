package com.thinkup.network.kwai;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.kwai.network.sdk.KwaiAdSDK;
import com.kwai.network.sdk.api.KwaiAdLoaderManager;
import com.kwai.network.sdk.event.AllianceConstants;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBiddingListener;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.network.kwai.KwaiTUConst;
import com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener;
import java.util.Map;
import p088OOoOOOoO.C1123oOooooOooo;
import p088OOoOOOoO.oOooOoOooO;
import p287oOoooOoo.InterfaceC6563oOooOoOooO;
import p287oOoooOoo.oOoOoOoO;

/* loaded from: classes7.dex */
public class KwaiTURewardedVideoAdapter extends CustomRewardVideoAdapter {
    private String m;
    private oOoOoOoO n;
    private boolean o;
    private oOooOoOooO o0;
    private double oo;

    /* renamed from: com.thinkup.network.kwai.KwaiTURewardedVideoAdapter$2, reason: invalid class name */
    public class AnonymousClass2 implements p275oOo0oOo0.oOooOoOooO {
        public AnonymousClass2() {
        }

        @Override // p150Ooo0Ooo0.oOooOoOooO
        public final void onAdClick() {
            if (((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
            }
        }

        @Override // p150Ooo0Ooo0.oOooOoOooO
        public final void onAdClose() {
            if (((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // p150Ooo0Ooo0.oOooOoOooO
        public final void onAdPlayComplete() {
            if (((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
        }

        @Override // p150Ooo0Ooo0.oOooOoOooO
        public final void onAdShow() {
            if (((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
            }
        }

        @Override // p150Ooo0Ooo0.oOooOoOooO
        public final void onAdShowFailed(@NonNull p272oOOoOO.oOoOoOoO oooooooo) {
            if (((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayFailed(String.valueOf(oooooooo.m18116oOooOoOooO()), oooooooo.m18117oOooooOooo());
            }
        }

        @Override // p275oOo0oOo0.oOooOoOooO
        public final void onRewardEarned() {
            if (((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KwaiTURewardedVideoAdapter.this).mImpressionListener.onReward();
            }
        }
    }

    /* renamed from: com.thinkup.network.kwai.KwaiTURewardedVideoAdapter$3, reason: invalid class name */
    public class AnonymousClass3 implements InterfaceC6563oOooOoOooO {
        public AnonymousClass3() {
        }

        @Override // p287oOoooOoo.InterfaceC6563oOooOoOooO
        public final void onAdLoadFailed(@Nullable String str, @NonNull p272oOOoOO.oOoOoOoO oooooooo) {
            KwaiTURewardedVideoAdapter.this.notifyATLoadFail(String.valueOf(oooooooo.m18116oOooOoOooO()), oooooooo.m18117oOooooOooo());
        }

        @Override // p287oOoooOoo.InterfaceC6563oOooOoOooO
        public final void onAdLoadStart(@Nullable String str) {
        }

        @Override // p287oOoooOoo.InterfaceC6563oOooOoOooO
        public final void onAdLoadSuccess(@Nullable String str, @NonNull oOooOoOooO oooooooooo) {
            KwaiTURewardedVideoAdapter.this.o0 = oooooooooo;
            KwaiTUInitManager.getInstance().notifyAdLoadSuccess(KwaiTURewardedVideoAdapter.this.o, oooooooooo, ((TUBaseAdInternalAdapter) KwaiTURewardedVideoAdapter.this).mLoadListener, KwaiTURewardedVideoAdapter.this.mBiddingListener);
        }
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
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
        return this.m;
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
        this.m = TUInitMediation.getStringFromMap(map, KwaiTUInitManager.TAG_ID_KEY);
        this.oo = TUInitMediation.getDoubleFromMap(map, "bid_floor");
        if (TextUtils.isEmpty(this.m)) {
            notifyATLoadFail("", KwaiTUConst.ErrorMsg.TAG_ID_ILLEGAL);
        } else {
            KwaiTUInitManager.getInstance().initSDK(context, map, new MediationInitCallback() { // from class: com.thinkup.network.kwai.KwaiTURewardedVideoAdapter.1
                @Override // com.thinkup.core.api.MediationInitCallback
                public final void onFail(String str) {
                    KwaiTURewardedVideoAdapter.this.notifyATLoadFail("", str);
                }

                @Override // com.thinkup.core.api.MediationInitCallback
                public final void onSuccess() {
                    KwaiTURewardedVideoAdapter.o(KwaiTURewardedVideoAdapter.this, map);
                }
            });
        }
    }

    @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        oOooOoOooO oooooooooo = this.o0;
        if (oooooooooo == null) {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = this.mImpressionListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onRewardedVideoAdPlayFailed("", KwaiTUConst.ErrorMsg.SHOW_REWARD_AD_FAILED);
                return;
            }
            return;
        }
        try {
            oooooooooo.show(activity);
        } catch (Throwable th) {
            CustomRewardedVideoEventListener customRewardedVideoEventListener2 = this.mImpressionListener;
            if (customRewardedVideoEventListener2 != null) {
                customRewardedVideoEventListener2.onRewardedVideoAdPlayFailed("", "show failed: " + th.getMessage());
            }
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, TUBiddingListener tUBiddingListener) {
        this.o = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    private void o(Map<String, Object> map) {
        KwaiAdLoaderManager kwaiAdLoaderManager = KwaiAdSDK.getKwaiAdLoaderManager();
        if (kwaiAdLoaderManager != null) {
            this.n = kwaiAdLoaderManager.buildRewardAdLoader(new C1123oOooooOooo.C0024oOooooOooo(new AnonymousClass3()).m1878oOooooOooo(new AnonymousClass2()).m1877oOooOoOooO());
            p088OOoOOOoO.oOoOoOoO oooooooo = new p088OOoOOOoO.oOoOoOoO(this.m);
            if (this.o) {
                double d = this.oo;
                if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    oooooooo.f3387oOooooOooo.put("bidfloor", String.valueOf(d));
                    oooooooo.f3387oOooooOooo.put(AllianceConstants.Request.BID_FLOOR_CURRENCY, "USD");
                }
            }
            oooooooo.f3387oOooooOooo.put(AllianceConstants.Request.MEDIATION_TYPE, "2");
            KwaiTUInitManager.getInstance();
            KwaiTUInitManager.o((Map<String, String>) oooooooo.f3387oOooooOooo, map);
            this.n.loadAd(oooooooo);
            return;
        }
        notifyATLoadFail("", KwaiTUConst.ErrorMsg.GET_LOADER_FAILED);
    }

    public static /* synthetic */ void o(KwaiTURewardedVideoAdapter kwaiTURewardedVideoAdapter, Map map) {
        KwaiAdLoaderManager kwaiAdLoaderManager = KwaiAdSDK.getKwaiAdLoaderManager();
        if (kwaiAdLoaderManager != null) {
            kwaiTURewardedVideoAdapter.n = kwaiAdLoaderManager.buildRewardAdLoader(new C1123oOooooOooo.C0024oOooooOooo(kwaiTURewardedVideoAdapter.new AnonymousClass3()).m1878oOooooOooo(kwaiTURewardedVideoAdapter.new AnonymousClass2()).m1877oOooOoOooO());
            p088OOoOOOoO.oOoOoOoO oooooooo = new p088OOoOOOoO.oOoOoOoO(kwaiTURewardedVideoAdapter.m);
            if (kwaiTURewardedVideoAdapter.o) {
                double d = kwaiTURewardedVideoAdapter.oo;
                if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    oooooooo.f3387oOooooOooo.put("bidfloor", String.valueOf(d));
                    oooooooo.f3387oOooooOooo.put(AllianceConstants.Request.BID_FLOOR_CURRENCY, "USD");
                }
            }
            oooooooo.f3387oOooooOooo.put(AllianceConstants.Request.MEDIATION_TYPE, "2");
            KwaiTUInitManager.getInstance();
            KwaiTUInitManager.o((Map<String, String>) oooooooo.f3387oOooooOooo, (Map<String, Object>) map);
            kwaiTURewardedVideoAdapter.n.loadAd(oooooooo);
            return;
        }
        kwaiTURewardedVideoAdapter.notifyATLoadFail("", KwaiTUConst.ErrorMsg.GET_LOADER_FAILED);
    }
}
