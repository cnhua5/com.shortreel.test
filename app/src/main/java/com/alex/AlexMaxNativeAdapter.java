package com.alex;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBiddingListener;
import com.thinkup.core.api.TUBiddingResult;
import com.thinkup.core.api.TUCustomLoadListener;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.nativead.unitgroup.api.CustomNativeAd;
import com.thinkup.nativead.unitgroup.api.CustomNativeAdapter;
import java.util.Map;

/* loaded from: classes3.dex */
public class AlexMaxNativeAdapter extends CustomNativeAdapter {
    static final String TAG = "AlexMaxNativeAdapter";
    double dynamicPrice;
    boolean isDynamicePrice;
    String mAdUnitId;
    Map<String, Object> mExtraMap;
    String mPayload;
    String mSdkKey;
    String mUnitType;
    private MaxNativeAdLoader nativeAdLoader;
    private int mMediaWidth = 0;
    private int mMediaHeight = 0;

    public interface LoadCallbackListener {
        void onFail(String str, String str2);

        void onSuccess(CustomNativeAd customNativeAd, MaxAd maxAd, Map<String, Object> map);
    }

    public class a implements MediationInitCallback {
        final /* synthetic */ Context a;
        final /* synthetic */ Map b;

        public a(Context context, Map map) {
            this.a = context;
            this.b = map;
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onFail(String str) {
            AlexMaxNativeAdapter.this.notifyATLoadFail("", "Max: " + str);
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onSuccess() {
            AlexMaxNativeAdapter.this.startLoadAd(this.a.getApplicationContext(), false, this.b);
        }
    }

    public class b implements LoadCallbackListener {
        final /* synthetic */ boolean a;

        public class a implements Runnable {
            final /* synthetic */ MaxAd a;
            final /* synthetic */ CustomNativeAd b;

            public a(MaxAd maxAd, CustomNativeAd customNativeAd) {
                this.a = maxAd;
                this.b = customNativeAd;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AlexMaxNativeAdapter.this.mBiddingListener != null) {
                    AlexMaxNativeAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(TUBiddingResult.success(AlexMaxInitManager.getInstance().getMaxAdEcpm(this.a), AlexMaxInitManager.getInstance().getToken(), null), this.b);
                }
            }
        }

        public b(boolean z) {
            this.a = z;
        }

        @Override // com.alex.AlexMaxNativeAdapter.LoadCallbackListener
        public void onFail(String str, String str2) {
            AlexMaxNativeAdapter.this.notifyATLoadFail(str, str2);
        }

        @Override // com.alex.AlexMaxNativeAdapter.LoadCallbackListener
        public void onSuccess(CustomNativeAd customNativeAd, MaxAd maxAd, Map<String, Object> map) {
            AlexMaxNativeAdapter alexMaxNativeAdapter = AlexMaxNativeAdapter.this;
            alexMaxNativeAdapter.mExtraMap = map;
            if (this.a) {
                alexMaxNativeAdapter.runOnNetworkRequestThread(new a(maxAd, customNativeAd));
            } else if (((TUBaseAdInternalAdapter) alexMaxNativeAdapter).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) AlexMaxNativeAdapter.this).mLoadListener.onAdCacheLoaded(customNativeAd);
            }
        }
    }

    public class c implements MediationInitCallback {
        final /* synthetic */ Context a;
        final /* synthetic */ Map b;

        public c(Context context, Map map) {
            this.a = context;
            this.b = map;
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onFail(String str) {
            if (AlexMaxNativeAdapter.this.mBiddingListener != null) {
                AlexMaxNativeAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(TUBiddingResult.fail("Max: " + str), null);
            }
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onSuccess() {
            AlexMaxNativeAdapter.this.startLoadAd(this.a, true, this.b);
        }
    }

    private void initRequestParams(Map<String, Object> map, Map<String, Object> map2) {
        this.mSdkKey = "";
        this.mAdUnitId = "";
        this.mUnitType = "";
        if (map.containsKey(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY)) {
            this.mSdkKey = (String) map.get(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY);
        }
        if (map.containsKey("unit_id")) {
            this.mAdUnitId = (String) map.get("unit_id");
        }
        if (map.containsKey("payload")) {
            this.mPayload = map.get("payload").toString();
        }
        if (map.containsKey("unit_type")) {
            this.mUnitType = map.get("unit_type").toString();
        }
        double maxPriceValue = AlexMaxConst.getMaxPriceValue(map);
        if (maxPriceValue != -1.0d) {
            this.isDynamicePrice = true;
            this.dynamicPrice = maxPriceValue;
        }
        this.mMediaWidth = TUInitMediation.getIntFromMap(map2, TUAdConst.KEY.AD_WIDTH, 0);
        this.mMediaHeight = TUInitMediation.getIntFromMap(map2, TUAdConst.KEY.AD_HEIGHT, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoadAd(Context context, boolean z, Map<String, Object> map) {
        this.nativeAdLoader = new MaxNativeAdLoader(this.mAdUnitId);
        AlexMaxInitManager.getInstance().handleAutoLoad(this.mAdUnitId, getAdCustomExt());
        if (this.isDynamicePrice) {
            this.nativeAdLoader.setExtraParameter("jC7Fp", String.valueOf(this.dynamicPrice));
        }
        b bVar = new b(z);
        if (TextUtils.equals(this.mUnitType, "2")) {
            new AlexMaxManualNativeAd(context, this.nativeAdLoader, bVar).startLoad(map);
        } else {
            new AlexMaxNativeAd(this.nativeAdLoader, bVar, this.mMediaWidth, this.mMediaHeight).startLoad();
        }
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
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
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        initRequestParams(map, map2);
        if (!TextUtils.isEmpty(this.mSdkKey) && !TextUtils.isEmpty(this.mAdUnitId)) {
            AlexMaxInitManager.getInstance().initSDK(context, map, new a(context, map2));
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

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, TUBiddingListener tUBiddingListener) {
        initRequestParams(map, map2);
        this.mBiddingListener = tUBiddingListener;
        AlexMaxInitManager.getInstance().initSDK(context, map, new c(context, map2));
        return true;
    }
}
