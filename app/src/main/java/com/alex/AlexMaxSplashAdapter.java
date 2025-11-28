package com.alex;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBiddingListener;
import com.thinkup.core.api.TUBiddingResult;
import com.thinkup.core.api.TUCustomLoadListener;
import com.thinkup.splashad.unitgroup.api.CustomSplashAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class AlexMaxSplashAdapter extends CustomSplashAdapter {
    static final String TAG = "AlexMaxSplashAdapter";
    double dynamicPrice;
    boolean isDynamicePrice;
    String mAdUnitId;
    Map<String, Object> mExtraMap;
    private MaxAppOpenAd mMaxAppOpenAd;
    String mPayload;
    String mSdkKey;

    public class a implements MediationInitCallback {
        public a() {
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onFail(String str) {
            AlexMaxSplashAdapter.this.notifyATLoadFail("", "Max: " + str);
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onSuccess() {
            AlexMaxSplashAdapter.this.startLoadAd(false);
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
                if (AlexMaxSplashAdapter.this.mBiddingListener != null) {
                    AlexMaxSplashAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(TUBiddingResult.success(AlexMaxInitManager.getInstance().getMaxAdEcpm(this.a), AlexMaxInitManager.getInstance().getToken(), null), null);
                    AlexMaxSplashAdapter.this.mBiddingListener = null;
                }
            }
        }

        public b(boolean z) {
            this.a = z;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            if (((CustomSplashAdapter) AlexMaxSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) AlexMaxSplashAdapter.this).mImpressionListener.onSplashAdClicked();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            if (((CustomSplashAdapter) AlexMaxSplashAdapter.this).mImpressionListener != null) {
                ((TUBaseAdInternalAdapter) AlexMaxSplashAdapter.this).mDismissType = 99;
                ((CustomSplashAdapter) AlexMaxSplashAdapter.this).mImpressionListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, maxError.getCode() + "", maxError.getMessage()));
                ((CustomSplashAdapter) AlexMaxSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            AlexMaxSplashAdapter.this.mExtraMap = AlexMaxInitManager.getInstance().handleMaxAd(maxAd);
            if (((CustomSplashAdapter) AlexMaxSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) AlexMaxSplashAdapter.this).mImpressionListener.onSplashAdShow();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            if (((CustomSplashAdapter) AlexMaxSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) AlexMaxSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            AlexMaxSplashAdapter.this.notifyATLoadFail(maxError.getCode() + "", maxError.getMessage());
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            AlexMaxSplashAdapter alexMaxSplashAdapter = AlexMaxSplashAdapter.this;
            if (alexMaxSplashAdapter.mExtraMap == null) {
                alexMaxSplashAdapter.mExtraMap = AlexMaxInitManager.getInstance().handleMaxAd(maxAd);
            }
            if (this.a) {
                AlexMaxSplashAdapter.this.runOnNetworkRequestThread(new a(maxAd));
            } else if (((TUBaseAdInternalAdapter) AlexMaxSplashAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) AlexMaxSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
            }
        }
    }

    public class c implements MediationInitCallback {
        public c() {
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onFail(String str) {
            if (AlexMaxSplashAdapter.this.mBiddingListener != null) {
                AlexMaxSplashAdapter.this.mBiddingListener.onC2SBidResult(TUBiddingResult.fail("Max: " + str));
                AlexMaxSplashAdapter.this.mBiddingListener = null;
            }
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onSuccess() {
            AlexMaxSplashAdapter.this.startLoadAd(true);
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
        this.mMaxAppOpenAd.setListener(new b(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoadAd(boolean z) {
        this.mMaxAppOpenAd = new MaxAppOpenAd(this.mAdUnitId);
        AlexMaxInitManager.getInstance().handleAutoLoad(this.mAdUnitId, getAdCustomExt());
        if (this.isDynamicePrice) {
            this.mMaxAppOpenAd.setExtraParameter("jC7Fp", String.valueOf(this.dynamicPrice));
        }
        registerListener(z);
        this.mMaxAppOpenAd.loadAd();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        MaxAppOpenAd maxAppOpenAd = this.mMaxAppOpenAd;
        if (maxAppOpenAd != null) {
            maxAppOpenAd.destroy();
            this.mMaxAppOpenAd = null;
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdInternalAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public Map<Integer, Class<? extends TUBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, AlexMaxNativeAdapter.class);
        map.put(3, AlexMaxInterstitialAdapter.class);
        return map;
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
        MaxAppOpenAd maxAppOpenAd = this.mMaxAppOpenAd;
        return maxAppOpenAd != null && maxAppOpenAd.isReady();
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

    @Override // com.thinkup.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        this.mMaxAppOpenAd.showAd();
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, TUBiddingListener tUBiddingListener) {
        initRequestParams(map);
        this.mBiddingListener = tUBiddingListener;
        AlexMaxInitManager.getInstance().initSDK(context, map, new c());
        return true;
    }
}
