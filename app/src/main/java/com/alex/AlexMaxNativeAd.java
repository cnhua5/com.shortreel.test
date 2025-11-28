package com.alex;

import android.view.View;
import android.view.ViewGroup;
import com.alex.AlexMaxNativeAdapter;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.thinkup.nativead.unitgroup.api.CustomNativeAd;
import java.util.Map;

/* loaded from: classes3.dex */
public class AlexMaxNativeAd extends CustomNativeAd {
    AlexMaxNativeAdapter.LoadCallbackListener mLoadCallbackListener;
    MaxAd mMaxAd;
    MaxNativeAdLoader mMaxNativeAdLoader;
    private int mMediaHeight;
    View mMediaView;
    private int mMediaWidth;

    public class a extends MaxNativeAdListener {
        public a() {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd maxAd) {
            AlexMaxNativeAd.this.notifyAdClicked();
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdExpired(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            AlexMaxNativeAdapter.LoadCallbackListener loadCallbackListener = AlexMaxNativeAd.this.mLoadCallbackListener;
            if (loadCallbackListener != null) {
                loadCallbackListener.onFail("" + maxError.getCode(), maxError.getMessage());
            }
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            if (maxNativeAdView == null) {
                AlexMaxNativeAdapter.LoadCallbackListener loadCallbackListener = AlexMaxNativeAd.this.mLoadCallbackListener;
                if (loadCallbackListener != null) {
                    loadCallbackListener.onFail("", "Max return MaxNativeAdView is null.");
                    return;
                }
                return;
            }
            AlexMaxNativeAd alexMaxNativeAd = AlexMaxNativeAd.this;
            alexMaxNativeAd.mMediaView = maxNativeAdView;
            alexMaxNativeAd.mMaxAd = maxAd;
            Map<String, Object> mapHandleMaxAd = AlexMaxInitManager.getInstance().handleMaxAd(maxAd);
            AlexMaxNativeAd.this.setNetworkInfoMap(mapHandleMaxAd);
            AlexMaxNativeAd alexMaxNativeAd2 = AlexMaxNativeAd.this;
            AlexMaxNativeAdapter.LoadCallbackListener loadCallbackListener2 = alexMaxNativeAd2.mLoadCallbackListener;
            if (loadCallbackListener2 != null) {
                loadCallbackListener2.onSuccess(alexMaxNativeAd2, maxAd, mapHandleMaxAd);
            }
        }
    }

    public class b implements MaxAdRevenueListener {
        public b() {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            AlexMaxNativeAd.this.notifyAdImpression();
        }
    }

    public AlexMaxNativeAd(MaxNativeAdLoader maxNativeAdLoader, AlexMaxNativeAdapter.LoadCallbackListener loadCallbackListener, int i, int i2) {
        this.mMaxNativeAdLoader = maxNativeAdLoader;
        this.mLoadCallbackListener = loadCallbackListener;
        this.mMediaWidth = i;
        this.mMediaHeight = i2;
        maxNativeAdLoader.setNativeAdListener(new a());
        this.mMaxNativeAdLoader.setRevenueListener(new b());
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void destroy() {
        super.destroy();
        MaxNativeAdLoader maxNativeAdLoader = this.mMaxNativeAdLoader;
        if (maxNativeAdLoader != null) {
            maxNativeAdLoader.destroy(this.mMaxAd);
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (this.mMediaWidth != 0 && this.mMediaHeight != 0) {
            this.mMediaView.setLayoutParams(new ViewGroup.LayoutParams(this.mMediaWidth, this.mMediaHeight));
        }
        return this.mMediaView;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public boolean isNativeExpress() {
        return true;
    }

    public void startLoad() {
        this.mMaxNativeAdLoader.loadAd();
    }
}
