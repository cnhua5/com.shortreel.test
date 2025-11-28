package com.alex;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.thinkup.banner.unitgroup.api.CustomBannerAdapter;
import com.thinkup.banner.unitgroup.api.CustomBannerEventListener;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBiddingListener;
import com.thinkup.core.api.TUBiddingResult;
import com.thinkup.core.api.TUCustomLoadListener;
import java.util.Map;

/* loaded from: classes3.dex */
public class AlexMaxBannerAdapter extends CustomBannerAdapter {
    static final String TAG = "AlexMaxBannerAdapter";
    double dynamicPrice;
    boolean isDynamicePrice;
    String mAdUnitId;
    TUBiddingListener mBiddingListener;
    Map<String, Object> mExtraMap;
    MaxAdView mMaxAdView;
    String mPayload;
    String mSdkKey;
    String mUnitType;

    public class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ Map b;
        final /* synthetic */ Map c;

        /* renamed from: com.alex.AlexMaxBannerAdapter$a$a, reason: collision with other inner class name */
        public class C0089a implements MediationInitCallback {

            /* renamed from: com.alex.AlexMaxBannerAdapter$a$a$a, reason: collision with other inner class name */
            public class RunnableC0090a implements Runnable {
                public RunnableC0090a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a aVar = a.this;
                        AlexMaxBannerAdapter.this.startLoadAd(aVar.a, aVar.c, false);
                    } catch (Throwable th) {
                        if (((TUBaseAdInternalAdapter) AlexMaxBannerAdapter.this).mLoadListener != null) {
                            ((TUBaseAdInternalAdapter) AlexMaxBannerAdapter.this).mLoadListener.onAdLoadError("", th.getMessage());
                        }
                    }
                }
            }

            public C0089a() {
            }

            @Override // com.thinkup.core.api.MediationInitCallback
            public void onFail(String str) {
                AlexMaxBannerAdapter.this.notifyATLoadFail("", "Max: " + str);
            }

            @Override // com.thinkup.core.api.MediationInitCallback
            public void onSuccess() {
                AlexMaxBannerAdapter.this.postOnMainThread(new RunnableC0090a());
            }
        }

        public a(Context context, Map map, Map map2) {
            this.a = context;
            this.b = map;
            this.c = map2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlexMaxInitManager.getInstance().initSDK(this.a, this.b, new C0089a());
        }
    }

    public class b implements MaxAdViewAdListener {
        final /* synthetic */ boolean a;

        public class a implements Runnable {
            final /* synthetic */ MaxAd a;

            public a(MaxAd maxAd) {
                this.a = maxAd;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AlexMaxBannerAdapter.this.mBiddingListener != null) {
                    AlexMaxBannerAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(TUBiddingResult.success(AlexMaxInitManager.getInstance().getMaxAdEcpm(this.a), AlexMaxInitManager.getInstance().getToken(), null), null);
                    AlexMaxBannerAdapter.this.mBiddingListener = null;
                }
            }
        }

        public b(boolean z) {
            this.a = z;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            CustomBannerEventListener customBannerEventListener = AlexMaxBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClicked();
            }
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            Log.e(AlexMaxBannerAdapter.TAG, "onAdDisplayFailed: errorCode: " + maxError.getCode() + ",errorMessage: " + maxError.getMessage());
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            if (!this.a) {
                if (((TUBaseAdInternalAdapter) AlexMaxBannerAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AlexMaxBannerAdapter.this).mLoadListener.onAdLoadError(maxError.getCode() + "", maxError.getMessage());
                    return;
                }
                return;
            }
            TUBiddingListener tUBiddingListener = AlexMaxBannerAdapter.this.mBiddingListener;
            if (tUBiddingListener != null) {
                tUBiddingListener.onC2SBidResult(TUBiddingResult.fail("Max: error code:" + maxError.getCode() + " | error msg:" + maxError.getMessage()));
                AlexMaxBannerAdapter.this.mBiddingListener = null;
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            AlexMaxBannerAdapter.this.registerImpressionListener();
            AlexMaxBannerAdapter.this.mExtraMap = AlexMaxInitManager.getInstance().handleMaxAd(maxAd);
            if (this.a) {
                AlexMaxBannerAdapter.this.runOnNetworkRequestThread(new a(maxAd));
            } else if (((TUBaseAdInternalAdapter) AlexMaxBannerAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) AlexMaxBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
            }
        }
    }

    public class c implements ViewTreeObserver.OnPreDrawListener {
        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            MaxAdView maxAdView = AlexMaxBannerAdapter.this.mMaxAdView;
            if (maxAdView == null || !maxAdView.isShown()) {
                return true;
            }
            AlexMaxBannerAdapter.this.mMaxAdView.getViewTreeObserver().removeOnPreDrawListener(this);
            CustomBannerEventListener customBannerEventListener = AlexMaxBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener == null) {
                return true;
            }
            customBannerEventListener.onBannerAdShow();
            return true;
        }
    }

    public class d implements MediationInitCallback {
        final /* synthetic */ Context a;
        final /* synthetic */ Map b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = d.this;
                AlexMaxBannerAdapter.this.startLoadAd(dVar.a, dVar.b, true);
            }
        }

        public d(Context context, Map map) {
            this.a = context;
            this.b = map;
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onFail(String str) {
            if (AlexMaxBannerAdapter.this.mBiddingListener != null) {
                AlexMaxBannerAdapter.this.mBiddingListener.onC2SBidResult(TUBiddingResult.fail("Max: " + str));
                AlexMaxBannerAdapter.this.mBiddingListener = null;
            }
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public void onSuccess() {
            AlexMaxBannerAdapter.this.postOnMainThread(new a());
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
        try {
            if (map.containsKey("unit_type")) {
                this.mUnitType = map.get("unit_type").toString();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerImpressionListener() {
        MaxAdView maxAdView = this.mMaxAdView;
        if (maxAdView == null) {
            return;
        }
        if (!maxAdView.isShown()) {
            this.mMaxAdView.stopAutoRefresh();
            this.mMaxAdView.getViewTreeObserver().addOnPreDrawListener(new c());
        } else {
            CustomBannerEventListener customBannerEventListener = this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdShow();
            }
        }
    }

    private void registerListener(boolean z) {
        this.mMaxAdView.setListener(new b(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void startLoadAd(android.content.Context r7, java.util.Map<java.lang.String, java.lang.Object> r8, boolean r9) {
        /*
            r6 = this;
            java.lang.String r0 = r6.mUnitType
            java.lang.String r1 = "1"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L16
            com.applovin.mediation.ads.MaxAdView r0 = new com.applovin.mediation.ads.MaxAdView
            java.lang.String r2 = r6.mAdUnitId
            com.applovin.mediation.MaxAdFormat r3 = com.applovin.mediation.MaxAdFormat.MREC
            r0.<init>(r2, r3)
        L13:
            r6.mMaxAdView = r0
            goto L1e
        L16:
            com.applovin.mediation.ads.MaxAdView r0 = new com.applovin.mediation.ads.MaxAdView
            java.lang.String r2 = r6.mAdUnitId
            r0.<init>(r2)
            goto L13
        L1e:
            com.applovin.mediation.ads.MaxAdView r0 = r6.mMaxAdView
            java.lang.String r2 = "allow_pause_auto_refresh_immediately"
            java.lang.String r3 = "true"
            r0.setExtraParameter(r2, r3)
            com.alex.AlexMaxInitManager r0 = com.alex.AlexMaxInitManager.getInstance()
            java.lang.String r4 = r6.mAdUnitId
            java.lang.String r5 = r6.getAdCustomExt()
            r0.handleAutoLoad(r4, r5)
            boolean r0 = r6.isDynamicePrice
            if (r0 == 0) goto L56
            com.applovin.mediation.ads.MaxAdView r0 = r6.mMaxAdView
            java.lang.String r4 = "disable_precache"
            r0.setExtraParameter(r4, r3)
            com.applovin.mediation.ads.MaxAdView r0 = r6.mMaxAdView
            double r4 = r6.dynamicPrice
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = "jC7Fp"
            r0.setExtraParameter(r5, r4)
            com.applovin.mediation.ads.MaxAdView r0 = r6.mMaxAdView
            r0.setExtraParameter(r2, r3)
            com.applovin.mediation.ads.MaxAdView r0 = r6.mMaxAdView
            r0.stopAutoRefresh()
        L56:
            r6.registerListener(r9)
            boolean r9 = com.applovin.sdk.AppLovinSdkUtils.isTablet(r7)
            if (r9 == 0) goto L62
            r9 = 90
            goto L64
        L62:
            r9 = 50
        L64:
            int r9 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r7, r9)
            java.lang.String r0 = r6.mUnitType
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            r1 = -1
            if (r0 == 0) goto L7e
            r8 = 300(0x12c, float:4.2E-43)
            int r8 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r7, r8)
            r0 = 250(0xfa, float:3.5E-43)
            int r7 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r7, r0)
            goto Lab
        L7e:
            java.lang.String r0 = "is_adaptive"
            boolean r2 = r8.containsKey(r0)
            r3 = 0
            if (r2 == 0) goto La9
            java.lang.Object r8 = r8.get(r0)     // Catch: java.lang.Throwable -> La9
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> La9
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> La9
            if (r8 == 0) goto La9
            com.applovin.mediation.MaxAdFormat r8 = com.applovin.mediation.MaxAdFormat.BANNER     // Catch: java.lang.Throwable -> La6
            r0 = r7
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> La6
            com.applovin.sdk.AppLovinSdkUtils$Size r8 = r8.getAdaptiveSize(r0)     // Catch: java.lang.Throwable -> La6
            int r8 = r8.getHeight()     // Catch: java.lang.Throwable -> La6
            int r7 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r7, r8)     // Catch: java.lang.Throwable -> La6
            r8 = r1
            goto Lab
        La6:
            r8 = r1
            r7 = r3
            goto Lab
        La9:
            r7 = r3
            r8 = r7
        Lab:
            if (r8 != 0) goto Lae
            goto Laf
        Lae:
            r1 = r8
        Laf:
            if (r7 != 0) goto Lb2
            goto Lb3
        Lb2:
            r9 = r7
        Lb3:
            com.applovin.mediation.ads.MaxAdView r7 = r6.mMaxAdView
            android.widget.FrameLayout$LayoutParams r8 = new android.widget.FrameLayout$LayoutParams
            r8.<init>(r1, r9)
            r7.setLayoutParams(r8)
            com.applovin.mediation.ads.MaxAdView r7 = r6.mMaxAdView
            r7.stopAutoRefresh()
            com.applovin.mediation.ads.MaxAdView r7 = r6.mMaxAdView
            r7.loadAd()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alex.AlexMaxBannerAdapter.startLoadAd(android.content.Context, java.util.Map, boolean):void");
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        MaxAdView maxAdView = this.mMaxAdView;
        if (maxAdView != null) {
            maxAdView.setListener(null);
            this.mMaxAdView.destroy();
            this.mMaxAdView = null;
        }
    }

    @Override // com.thinkup.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        return this.mMaxAdView;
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
        initRequestParams(map);
        if (!TextUtils.isEmpty(this.mSdkKey) && !TextUtils.isEmpty(this.mAdUnitId)) {
            runOnNetworkRequestThread(new a(context, map, map2));
            return;
        }
        TUCustomLoadListener tUCustomLoadListener = this.mLoadListener;
        if (tUCustomLoadListener != null) {
            tUCustomLoadListener.onAdLoadError("", "Max: sdk_key、unit_id could not be null.");
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return AlexMaxInitManager.getInstance().setUserDataConsent(context, z, z2);
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, TUBiddingListener tUBiddingListener) {
        initRequestParams(map);
        if (context instanceof Activity) {
            this.mBiddingListener = tUBiddingListener;
            AlexMaxInitManager.getInstance().initSDK(context, map, new d(context, map2));
            return true;
        }
        if (tUBiddingListener != null) {
            tUBiddingListener.onC2SBidResult(TUBiddingResult.fail("Max: context must be activity"));
        }
        return true;
    }
}
