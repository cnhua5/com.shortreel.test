package com.alex;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alex.AlexMaxConst;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBiddingListener;
import com.thinkup.core.api.TUBiddingResult;
import com.thinkup.core.api.TUCustomLoadListener;
import com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class AlexMaxRewardedVideoAdapter extends CustomRewardVideoAdapter {
    static final String TAG = "AlexMaxRewardedVideoAdapter";
    double dynamicPrice;
    boolean isDynamicePrice;
    String mAdUnitId;
    TUBiddingListener mBiddingListener;
    Map<String, Object> mExtraMap;
    AlexMaxRewardAd mMaxRewardedAd;
    String mPayload;
    String mSdkKey;

    public class a implements MediationInitCallback {
        public a() {
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onFail(String str) {
            AlexMaxRewardedVideoAdapter.this.notifyATLoadFail("", "Max: " + str);
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onSuccess() {
            AlexMaxInitManager.getInstance().getApplovinSdk().getSettings().setUserIdentifier(((TUBaseAdInternalAdapter) AlexMaxRewardedVideoAdapter.this).mUserId);
            AlexMaxRewardedVideoAdapter.this.startLoadAd(false);
        }
    }

    public class b implements MaxRewardedAdListener {
        final /* synthetic */ boolean a;

        public class a implements Runnable {
            final /* synthetic */ MaxAd a;

            public a(MaxAd maxAd) {
                this.a = maxAd;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AlexMaxRewardedVideoAdapter.this.mBiddingListener != null) {
                    AlexMaxInitManager alexMaxInitManager = AlexMaxInitManager.getInstance();
                    AlexMaxRewardedVideoAdapter alexMaxRewardedVideoAdapter = AlexMaxRewardedVideoAdapter.this;
                    AlexMaxRewardedVideoAdapter.this.mBiddingListener.onC2SBidResult(TUBiddingResult.success(AlexMaxInitManager.getInstance().getMaxAdEcpm(this.a), alexMaxInitManager.saveC2SOffer(alexMaxRewardedVideoAdapter.mAdUnitId, alexMaxRewardedVideoAdapter.mMaxRewardedAd, this.a), null));
                    AlexMaxRewardedVideoAdapter.this.mBiddingListener = null;
                }
            }
        }

        public b(boolean z) {
            this.a = z;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            if (!this.a) {
                if (((TUBaseAdInternalAdapter) AlexMaxRewardedVideoAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AlexMaxRewardedVideoAdapter.this).mLoadListener.onAdLoadError(maxError.getCode() + "", maxError.getMessage());
                    return;
                }
                return;
            }
            TUBiddingListener tUBiddingListener = AlexMaxRewardedVideoAdapter.this.mBiddingListener;
            if (tUBiddingListener != null) {
                tUBiddingListener.onC2SBidResult(TUBiddingResult.fail("Max: error code:" + maxError.getCode() + " | error msg:" + maxError.getMessage()));
                AlexMaxRewardedVideoAdapter.this.mBiddingListener = null;
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            AlexMaxRewardedVideoAdapter alexMaxRewardedVideoAdapter = AlexMaxRewardedVideoAdapter.this;
            if (alexMaxRewardedVideoAdapter.mExtraMap == null) {
                alexMaxRewardedVideoAdapter.mExtraMap = AlexMaxInitManager.getInstance().handleMaxAd(maxAd);
            }
            if (this.a) {
                AlexMaxRewardedVideoAdapter.this.runOnNetworkRequestThread(new a(maxAd));
            } else if (((TUBaseAdInternalAdapter) AlexMaxRewardedVideoAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) AlexMaxRewardedVideoAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
            }
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        }
    }

    public class c implements MaxRewardedAdListener {
        public c() {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            if (((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            Log.e(AlexMaxRewardedVideoAdapter.TAG, "onAdDisplayFailed: errorCode: " + maxError.getCode() + ",errorMessage: " + maxError.getMessage());
            if (((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayFailed("" + maxError.getCode(), maxError.getMessage());
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            AlexMaxRewardedVideoAdapter.this.mExtraMap = AlexMaxInitManager.getInstance().handleMaxAd(maxAd);
            if (((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            if (((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            if (((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
            AlexMaxRewardedVideoAdapter alexMaxRewardedVideoAdapter = AlexMaxRewardedVideoAdapter.this;
            if (alexMaxRewardedVideoAdapter.mExtraMap == null) {
                alexMaxRewardedVideoAdapter.mExtraMap = AlexMaxInitManager.getInstance().handleMaxAd(maxAd);
            }
            if (maxReward != null) {
                try {
                    AlexMaxRewardedVideoAdapter alexMaxRewardedVideoAdapter2 = AlexMaxRewardedVideoAdapter.this;
                    if (alexMaxRewardedVideoAdapter2.mExtraMap == null) {
                        alexMaxRewardedVideoAdapter2.mExtraMap = new HashMap();
                    }
                    HashMap map = new HashMap();
                    map.put(AlexMaxConst.REWARD_EXTRA.REWARD_EXTRA_KEY_REWARD_AMOUNT, Integer.valueOf(maxReward.getAmount()));
                    map.put(AlexMaxConst.REWARD_EXTRA.REWARD_EXTRA_KEY_REWARD_LABEL, maxReward.getLabel());
                    AlexMaxRewardedVideoAdapter.this.mExtraMap.put(TUAdConst.REWARD_EXTRA.REWARD_INFO, map);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) AlexMaxRewardedVideoAdapter.this).mImpressionListener.onReward();
            }
        }
    }

    public class d implements MediationInitCallback {
        public d() {
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onFail(String str) {
            if (AlexMaxRewardedVideoAdapter.this.mBiddingListener != null) {
                AlexMaxRewardedVideoAdapter.this.mBiddingListener.onC2SBidResult(TUBiddingResult.fail("Max: " + str));
                AlexMaxRewardedVideoAdapter.this.mBiddingListener = null;
            }
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onSuccess() {
            if (AlexMaxRewardedVideoAdapter.this.checkBiddingCache()) {
                return;
            }
            AlexMaxRewardedVideoAdapter.this.startLoadAd(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkBiddingCache() {
        AlexMaxBiddingInfo value;
        Map.Entry<String, AlexMaxBiddingInfo> entryCheckC2SCacheOffer = AlexMaxInitManager.getInstance().checkC2SCacheOffer(this.mAdUnitId);
        if (entryCheckC2SCacheOffer == null || (value = entryCheckC2SCacheOffer.getValue()) == null) {
            return false;
        }
        Object obj = value.adObject;
        if (!(obj instanceof MaxRewardedAd) || !((MaxRewardedAd) obj).isReady()) {
            return false;
        }
        MaxAd maxAd = value.maxAd;
        String key = entryCheckC2SCacheOffer.getKey();
        TUBiddingListener tUBiddingListener = this.mBiddingListener;
        if (tUBiddingListener == null) {
            return true;
        }
        tUBiddingListener.onC2SBidResult(TUBiddingResult.success(AlexMaxInitManager.getInstance().getMaxAdEcpm(maxAd), key, null));
        this.mBiddingListener = null;
        return true;
    }

    private MaxRewardedAdListener createImpressionListener() {
        return new c();
    }

    private MaxRewardedAdListener createLoadListener(boolean z) {
        return new b(z);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoadAd(boolean z) {
        this.mMaxRewardedAd = AlexMaxRewardAd.getInstance(this.mAdUnitId);
        AlexMaxInitManager.getInstance().handleAutoLoad(this.mAdUnitId, getAdCustomExt());
        if (this.isDynamicePrice) {
            this.mMaxRewardedAd.setExtraParameter("jC7Fp", String.valueOf(this.dynamicPrice));
        }
        this.mMaxRewardedAd.load(createLoadListener(z));
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        if (this.mMaxRewardedAd != null) {
            this.mMaxRewardedAd = null;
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
        AlexMaxRewardAd alexMaxRewardAd = this.mMaxRewardedAd;
        if (alexMaxRewardAd != null) {
            return alexMaxRewardAd.isReady();
        }
        return false;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        initRequestParams(map);
        if (TextUtils.isEmpty(this.mPayload)) {
            if (!TextUtils.isEmpty(this.mSdkKey) && !TextUtils.isEmpty(this.mAdUnitId)) {
                AlexMaxInitManager.getInstance().initSDK(context, map, new a());
                return;
            }
            TUCustomLoadListener tUCustomLoadListener = this.mLoadListener;
            if (tUCustomLoadListener != null) {
                tUCustomLoadListener.onAdLoadError("", "Max: sdk_key、ad_unit_id could not be null.");
                return;
            }
            return;
        }
        AlexMaxBiddingInfo alexMaxBiddingInfoRequestC2SOffer = AlexMaxInitManager.getInstance().requestC2SOffer(this.mAdUnitId, this.mPayload);
        AppLovinSdk applovinSdk = AlexMaxInitManager.getInstance().getApplovinSdk();
        if (applovinSdk != null) {
            applovinSdk.getSettings().setUserIdentifier(this.mUserId);
        }
        if (alexMaxBiddingInfoRequestC2SOffer != null) {
            Object obj = alexMaxBiddingInfoRequestC2SOffer.adObject;
            if ((obj instanceof AlexMaxRewardAd) && ((AlexMaxRewardAd) obj).isReady()) {
                this.mMaxRewardedAd = (AlexMaxRewardAd) alexMaxBiddingInfoRequestC2SOffer.adObject;
                createLoadListener(false);
                if (this.mExtraMap == null) {
                    AlexMaxInitManager alexMaxInitManager = AlexMaxInitManager.getInstance();
                    AlexMaxRewardAd alexMaxRewardAd = this.mMaxRewardedAd;
                    this.mExtraMap = alexMaxInitManager.handleMaxAd(alexMaxRewardAd != null ? alexMaxRewardAd.getMaxAd() : null);
                }
                TUCustomLoadListener tUCustomLoadListener2 = this.mLoadListener;
                if (tUCustomLoadListener2 != null) {
                    tUCustomLoadListener2.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
        }
        TUCustomLoadListener tUCustomLoadListener3 = this.mLoadListener;
        if (tUCustomLoadListener3 != null) {
            tUCustomLoadListener3.onAdLoadError("", "Max: Bidding Cache is Empty or not ready.");
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return AlexMaxInitManager.getInstance().setUserDataConsent(context, z, z2);
    }

    @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        AlexMaxRewardAd alexMaxRewardAd = this.mMaxRewardedAd;
        if (alexMaxRewardAd != null) {
            alexMaxRewardAd.show(activity, createImpressionListener());
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, TUBiddingListener tUBiddingListener) {
        initRequestParams(map);
        this.mBiddingListener = tUBiddingListener;
        AlexMaxInitManager.getInstance().initSDK(context, map, new d());
        return true;
    }
}
