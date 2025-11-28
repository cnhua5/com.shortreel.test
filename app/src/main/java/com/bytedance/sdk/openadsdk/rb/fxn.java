package com.bytedance.sdk.openadsdk.rb;

import android.text.TextUtils;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.component.gff.kg;
import com.bytedance.sdk.openadsdk.component.reward.rb;
import com.bytedance.sdk.openadsdk.component.reward.rlu;
import com.bytedance.sdk.openadsdk.core.jq.sg;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class fxn implements IADTypeLoaderFactory {
    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.rb.fxn.2
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, final PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.fxn.fxn.fxn(str, pAGBannerRequest, pAGBannerAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                com.bytedance.sdk.openadsdk.fxn.fxn.fxn(codeId, pAGBannerRequest);
                if (!TextUtils.isEmpty(pAGBannerRequest.getAdString())) {
                    codeId.withBid(pAGBannerRequest.getAdString());
                }
                final PAGBannerSize adSize = pAGBannerRequest.getAdSize();
                if (adSize != null) {
                    if (adSize.getType() == 3) {
                        codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getMaxHeight());
                    } else {
                        codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getHeight());
                    }
                    codeId.setBannerType(adSize.getType());
                }
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGBannerRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.fxn.fxn.fxn fxnVar = new com.bytedance.sdk.openadsdk.fxn.fxn.fxn(pAGBannerAdLoadListener);
                com.bytedance.sdk.openadsdk.fxn.fxn.fxn(new tw("loadBannerExpressAd") { // from class: com.bytedance.sdk.openadsdk.rb.fxn.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!rmu.hm().zu() && qhf.mve()) {
                            fxnVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.fxn.fxn.fxn(fxnVar)) {
                            return;
                        }
                        PAGBannerSize pAGBannerSize = adSize;
                        if (pAGBannerSize != null && ((pAGBannerSize.getType() == 2 || adSize.getType() == 3) && TextUtils.isEmpty(pAGBannerRequest.getAdString()))) {
                            int iHm = wc.hm(rmu.fxn());
                            int iSg = wc.sg(rmu.fxn());
                            int height = adSize.getType() == 2 ? adSize.getHeight() : adSize.getMaxHeight();
                            if (adSize.getWidth() > iHm || adSize.getWidth() <= 0 || height > iSg || height < 0) {
                                fxnVar.onError(-19, "The banner size invalid width=" + adSize.getWidth() + ",height=" + height);
                                return;
                            }
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            fxnVar.onError(-4, "adslot is null");
                        } else {
                            adSlot.setDurationSlotType(1);
                            sg.fxn(rmu.fxn()).fxn(adSlotBuild, 1, fxnVar);
                        }
                    }
                }, fxnVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.rb.fxn.5
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.fxn.fxn.fxn(str, pAGInterstitialRequest, pAGInterstitialAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setRequestExtraMap(pAGInterstitialRequest.getExtraInfo()).setCodeId(str);
                com.bytedance.sdk.openadsdk.fxn.fxn.fxn(codeId, pAGInterstitialRequest);
                if (!TextUtils.isEmpty(pAGInterstitialRequest.getAdString())) {
                    codeId.withBid(pAGInterstitialRequest.getAdString());
                }
                final AdSlot adSlotBuild = codeId.build();
                final com.bytedance.sdk.openadsdk.fxn.gff.fxn fxnVar = new com.bytedance.sdk.openadsdk.fxn.gff.fxn(pAGInterstitialAdLoadListener);
                com.bytedance.sdk.openadsdk.fxn.fxn.fxn(new tw("loadInterstitialAd") { // from class: com.bytedance.sdk.openadsdk.rb.fxn.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!rmu.hm().zu() && qhf.mve()) {
                            fxnVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.fxn.fxn.fxn(fxnVar)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            fxnVar.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(8);
                            rb.fxn(rmu.fxn()).fxn(adSlotBuild, new kg(fxnVar));
                        } catch (Throwable unused) {
                        }
                    }
                }, fxnVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.rb.fxn.3
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.fxn.fxn.fxn(str, pAGNativeRequest, pAGNativeAdLoadListener)) {
                    return;
                }
                final com.bytedance.sdk.openadsdk.fxn.kg.rb rbVar = new com.bytedance.sdk.openadsdk.fxn.kg.rb(pAGNativeAdLoadListener);
                AdSlot.Builder builderWithBid = new AdSlot.Builder().setCodeId(str).withBid(pAGNativeRequest != null ? pAGNativeRequest.getAdString() : null);
                com.bytedance.sdk.openadsdk.fxn.fxn.fxn(builderWithBid, pAGNativeRequest);
                final AdSlot adSlotBuild = builderWithBid.setRequestExtraMap(pAGNativeRequest.getExtraInfo()).build();
                com.bytedance.sdk.openadsdk.fxn.fxn.fxn(new tw("loadFeedAd") { // from class: com.bytedance.sdk.openadsdk.rb.fxn.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!rmu.hm().zu() && qhf.mve()) {
                            rbVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.fxn.fxn.fxn(rbVar)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            rbVar.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(5);
                            com.bytedance.sdk.openadsdk.component.kg.fxn.fxn().fxn(rmu.fxn(), adSlotBuild, rbVar);
                        } catch (Throwable unused) {
                        }
                    }
                }, rbVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.rb.fxn.1
            private int kg;

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.fxn.fxn.fxn(str, pAGAppOpenRequest, pAGAppOpenAdLoadListener)) {
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder();
                com.bytedance.sdk.openadsdk.fxn.fxn.fxn(builder, pAGAppOpenRequest);
                if (!TextUtils.isEmpty(pAGAppOpenRequest.getAdString())) {
                    builder.withBid(pAGAppOpenRequest.getAdString());
                }
                final AdSlot adSlotBuild = builder.setCodeId(str).setRequestExtraMap(pAGAppOpenRequest.getExtraInfo()).build();
                this.kg = pAGAppOpenRequest.getTimeout();
                final com.bytedance.sdk.openadsdk.fxn.hm.fxn fxnVar = new com.bytedance.sdk.openadsdk.fxn.hm.fxn(pAGAppOpenAdLoadListener);
                com.bytedance.sdk.openadsdk.fxn.fxn.fxn(new tw("loadSplashAd") { // from class: com.bytedance.sdk.openadsdk.rb.fxn.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!rmu.hm().zu() && qhf.mve()) {
                                fxnVar.onError(-18, "Blind mode does not allow requesting ads");
                                return;
                            }
                            if (com.bytedance.sdk.openadsdk.fxn.fxn.fxn(fxnVar)) {
                                return;
                            }
                            AdSlot adSlot = adSlotBuild;
                            if (adSlot == null) {
                                fxnVar.onError(-4, "adslot is null");
                            } else {
                                adSlot.setDurationSlotType(3);
                                com.bytedance.sdk.openadsdk.component.sg.fxn(rmu.fxn()).fxn(adSlotBuild, fxnVar, AnonymousClass1.this.kg);
                            }
                        } catch (Throwable th) {
                            dx.fxn("ADNFactory", "open component maybe not exist, please check", th);
                        }
                    }
                }, fxnVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.rb.fxn.4
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.fxn.fxn.fxn(str, pAGRewardedRequest, pAGRewardedAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (!TextUtils.isEmpty(pAGRewardedRequest.getAdString())) {
                    codeId.withBid(pAGRewardedRequest.getAdString());
                }
                com.bytedance.sdk.openadsdk.fxn.fxn.fxn(codeId, pAGRewardedRequest);
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGRewardedRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.fxn.rb.kg kgVar = new com.bytedance.sdk.openadsdk.fxn.rb.kg(pAGRewardedAdLoadListener);
                com.bytedance.sdk.openadsdk.fxn.fxn.fxn(new tw("loadRewardVideoAd") { // from class: com.bytedance.sdk.openadsdk.rb.fxn.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!rmu.hm().zu() && qhf.mve()) {
                            kgVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.fxn.fxn.fxn(kgVar)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            kgVar.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(7);
                            rlu.fxn(rmu.fxn()).fxn(adSlotBuild, new com.bytedance.sdk.openadsdk.component.reward.sg(kgVar));
                        } catch (Throwable unused) {
                        }
                    }
                }, kgVar, adSlotBuild);
            }
        };
    }
}
