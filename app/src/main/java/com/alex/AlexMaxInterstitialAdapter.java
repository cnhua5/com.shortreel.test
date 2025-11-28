package com.alex;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBiddingListener;
import com.thinkup.core.api.TUBiddingResult;
import com.thinkup.core.api.TUCustomLoadListener;
import com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter;
import java.util.Map;

/* loaded from: classes3.dex */
public class AlexMaxInterstitialAdapter extends CustomInterstitialAdapter {
    static final String TAG = "AlexMaxInterstitialAdapter";
    double dynamicPrice;
    boolean isDynamicePrice;
    String mAdUnitId;
    TUBiddingListener mBiddingListener;
    Map<String, Object> mExtraMap;
    MaxInterstitialAd mMaxInterstitialAd;
    String mPayload;
    String mSdkKey;

    public class a implements MediationInitCallback {
        public a() {
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onFail(String str) {
            AlexMaxInterstitialAdapter.this.notifyATLoadFail("", "Max: " + str);
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onSuccess() {
            AlexMaxInterstitialAdapter.this.startLoadAd(false);
        }
    }

    public class b implements MaxAdListener {
        final /* synthetic */ boolean a;

        public class a implements Runnable {
            final /* synthetic */ MaxAd a;

            public a(MaxAd maxAd) {
                this.a = maxAd;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AlexMaxInterstitialAdapter.this.mBiddingListener != null) {
                    AlexMaxInterstitialAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(TUBiddingResult.success(AlexMaxInitManager.getInstance().getMaxAdEcpm(this.a), AlexMaxInitManager.getInstance().getToken(), null), null);
                    AlexMaxInterstitialAdapter.this.mBiddingListener = null;
                }
            }
        }

        public b(boolean z) {
            this.a = z;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            if (((CustomInterstitialAdapter) AlexMaxInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) AlexMaxInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            ((TUBaseAdInternalAdapter) AlexMaxInterstitialAdapter.this).mDismissType = 99;
            Log.e(AlexMaxInterstitialAdapter.TAG, "onAdDisplayFailed: errorCode: " + maxError.getCode() + ",errorMessage: " + maxError.getMessage());
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            AlexMaxInterstitialAdapter.this.mExtraMap = AlexMaxInitManager.getInstance().handleMaxAd(maxAd);
            if (((CustomInterstitialAdapter) AlexMaxInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) AlexMaxInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            if (((CustomInterstitialAdapter) AlexMaxInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) AlexMaxInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            if (!this.a) {
                if (((TUBaseAdInternalAdapter) AlexMaxInterstitialAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AlexMaxInterstitialAdapter.this).mLoadListener.onAdLoadError(maxError.getCode() + "", maxError.getMessage());
                    return;
                }
                return;
            }
            TUBiddingListener tUBiddingListener = AlexMaxInterstitialAdapter.this.mBiddingListener;
            if (tUBiddingListener != null) {
                tUBiddingListener.onC2SBidResult(TUBiddingResult.fail("Max: error code:" + maxError.getCode() + " | error msg:" + maxError.getMessage()));
                AlexMaxInterstitialAdapter.this.mBiddingListener = null;
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            AlexMaxInterstitialAdapter alexMaxInterstitialAdapter = AlexMaxInterstitialAdapter.this;
            if (alexMaxInterstitialAdapter.mExtraMap == null) {
                alexMaxInterstitialAdapter.mExtraMap = AlexMaxInitManager.getInstance().handleMaxAd(maxAd);
            }
            if (this.a) {
                AlexMaxInterstitialAdapter.this.runOnNetworkRequestThread(new a(maxAd));
            } else if (((TUBaseAdInternalAdapter) AlexMaxInterstitialAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) AlexMaxInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
            }
        }
    }

    public class c implements MediationInitCallback {
        public c() {
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onFail(String str) {
            if (AlexMaxInterstitialAdapter.this.mBiddingListener != null) {
                AlexMaxInterstitialAdapter.this.mBiddingListener.onC2SBidResult(TUBiddingResult.fail("Max: " + str));
                AlexMaxInterstitialAdapter.this.mBiddingListener = null;
            }
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onSuccess() {
            AlexMaxInterstitialAdapter.this.startLoadAd(true);
        }
    }

    private void initRequestParams(Map<String, Object> map) {
        this.mSdkKey = "";
        this.mAdUnitId = "";
        if (map.containsKey(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY)) {
            this.mSdkKey = (String) map.get(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY);
        }
        if (map.containsKey("unit_id")) {
            this.mAdUnitId = (String) map.get("unit_id");
        }
        if (map.containsKey("payload")) {
            this.mPayload = map.get("payload").toString();
        }
        double maxPriceValue = AlexMaxConst.getMaxPriceValue(map);
        if (maxPriceValue != -1.0d) {
            this.isDynamicePrice = true;
            this.dynamicPrice = maxPriceValue;
        }
    }

    private void registerListener(boolean z) {
        this.mMaxInterstitialAd.setListener(new b(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoadAd(boolean z) {
        this.mMaxInterstitialAd = new MaxInterstitialAd(this.mAdUnitId);
        AlexMaxInitManager.getInstance().handleAutoLoad(this.mAdUnitId, getAdCustomExt());
        if (this.isDynamicePrice) {
            this.mMaxInterstitialAd.setExtraParameter("jC7Fp", String.valueOf(this.dynamicPrice));
        }
        registerListener(z);
        this.mMaxInterstitialAd.loadAd();
    }

    @Override // com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        MaxInterstitialAd maxInterstitialAd = this.mMaxInterstitialAd;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.setListener(null);
            this.mMaxInterstitialAd.destroy();
            this.mMaxInterstitialAd = null;
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.mExtraMap;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return AlexMaxInitManager.getInstance().getNetworkName();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.mAdUnitId;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return AlexMaxInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public boolean isAdReady() {
        MaxInterstitialAd maxInterstitialAd = this.mMaxInterstitialAd;
        if (maxInterstitialAd != null) {
            return maxInterstitialAd.isReady();
        }
        return false;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        initRequestParams(map);
        if (!TextUtils.isEmpty(this.mSdkKey) && !TextUtils.isEmpty(this.mAdUnitId)) {
            AlexMaxInitManager.getInstance().initSDK(context, map, new a());
            return;
        }
        TUCustomLoadListener tUCustomLoadListener = this.mLoadListener;
        if (tUCustomLoadListener != null) {
            tUCustomLoadListener.onAdLoadError("", "Max: sdk_key、ad_unit_id could not be null.");
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return AlexMaxInitManager.getInstance().setUserDataConsent(context, z, z2);
    }

    @Override // com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        try {
            MaxInterstitialAd maxInterstitialAd = this.mMaxInterstitialAd;
            if (maxInterstitialAd != null) {
                maxInterstitialAd.showAd(activity);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, TUBiddingListener tUBiddingListener) {
        initRequestParams(map);
        this.mBiddingListener = tUBiddingListener;
        AlexMaxInitManager.getInstance().initSDK(context, map, new c());
        return true;
    }
}
