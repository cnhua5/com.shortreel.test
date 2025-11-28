package com.thinkup.network.unityads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.thinkup.banner.unitgroup.api.CustomBannerAdapter;
import com.thinkup.banner.unitgroup.api.CustomBannerEventListener;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUCustomLoadListener;
import com.thinkup.core.api.TUInitMediation;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* loaded from: classes7.dex */
public class UnityAdsTUBannerAdapter extends CustomBannerAdapter {
    BannerView m;
    String o = "";

    /* renamed from: com.thinkup.network.unityads.UnityAdsTUBannerAdapter$2, reason: invalid class name */
    public class AnonymousClass2 implements BannerView.IListener {
        public AnonymousClass2() {
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public final void onBannerClick(BannerView bannerView) {
            CustomBannerEventListener customBannerEventListener = UnityAdsTUBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClicked();
            }
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public final void onBannerFailedToLoad(BannerView bannerView, BannerErrorInfo bannerErrorInfo) {
            if (((TUBaseAdInternalAdapter) UnityAdsTUBannerAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) UnityAdsTUBannerAdapter.this).mLoadListener.onAdLoadError(bannerErrorInfo.errorCode.name(), bannerErrorInfo.errorMessage);
            }
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public final void onBannerLeftApplication(BannerView bannerView) {
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public final void onBannerLoaded(BannerView bannerView) {
            UnityAdsTUBannerAdapter unityAdsTUBannerAdapter = UnityAdsTUBannerAdapter.this;
            unityAdsTUBannerAdapter.m = bannerView;
            if (((TUBaseAdInternalAdapter) unityAdsTUBannerAdapter).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) UnityAdsTUBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
            }
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public final void onBannerShown(BannerView bannerView) {
            CustomBannerEventListener customBannerEventListener = UnityAdsTUBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdShow();
            }
        }
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        BannerView bannerView = this.m;
        if (bannerView != null) {
            bannerView.setListener(null);
            this.m.destroy();
            this.m = null;
        }
    }

    @Override // com.thinkup.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        return this.m;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return UnityAdsTUInitManager.getInstance().getNetworkName();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.o;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return UnityAdsTUInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(final Context context, final Map<String, Object> map, final Map<String, Object> map2) {
        String stringFromMap = TUInitMediation.getStringFromMap(map, "game_id");
        this.o = TUInitMediation.getStringFromMap(map, "placement_id");
        if (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(this.o)) {
            TUCustomLoadListener tUCustomLoadListener = this.mLoadListener;
            if (tUCustomLoadListener != null) {
                tUCustomLoadListener.onAdLoadError("", "unityads game_id, placement_id is empty!");
                return;
            }
            return;
        }
        if (context instanceof Activity) {
            UnityAdsTUInitManager.getInstance().initSDK(context, map, new MediationInitCallback() { // from class: com.thinkup.network.unityads.UnityAdsTUBannerAdapter.1
                @Override // com.thinkup.core.api.MediationInitCallback
                public final void onFail(String str) {
                    if (((TUBaseAdInternalAdapter) UnityAdsTUBannerAdapter.this).mLoadListener != null) {
                        ((TUBaseAdInternalAdapter) UnityAdsTUBannerAdapter.this).mLoadListener.onAdLoadError("", str);
                    }
                }

                @Override // com.thinkup.core.api.MediationInitCallback
                public final void onSuccess() {
                    UnityAdsTUBannerAdapter.o(UnityAdsTUBannerAdapter.this, (Activity) context, map, map2);
                }
            });
            return;
        }
        TUCustomLoadListener tUCustomLoadListener2 = this.mLoadListener;
        if (tUCustomLoadListener2 != null) {
            tUCustomLoadListener2.onAdLoadError("", "UnityAds context must be activity.");
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return UnityAdsTUInitManager.getInstance().setUserDataConsent(context, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(android.app.Activity r5, java.util.Map<java.lang.String, java.lang.Object> r6, java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r4 = this;
            java.lang.String r0 = "size"
            java.lang.String r6 = com.thinkup.core.api.TUInitMediation.getStringFromMap(r6, r0)
            android.content.res.Resources r0 = r5.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            float r0 = (float) r0
            int r0 = o(r5, r0)
            int r1 = r6.hashCode()
            r2 = 1507809730(0x59df59c2, float:7.858451E15)
            if (r1 == r2) goto L59
            r2 = 1540371324(0x5bd0337c, float:1.17206806E17)
            if (r1 == r2) goto L41
            r2 = 1622564786(0x60b65fb2, float:1.0513134E20)
            if (r1 == r2) goto L29
            goto L5f
        L29:
            java.lang.String r1 = "728x90"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L5f
            com.unity3d.services.banners.UnityBannerSize r6 = new com.unity3d.services.banners.UnityBannerSize
            r1 = 728(0x2d8, float:1.02E-42)
            if (r0 <= 0) goto L3b
            int r1 = java.lang.Math.min(r1, r0)
        L3b:
            r2 = 90
            r6.<init>(r1, r2)
            goto L6e
        L41:
            java.lang.String r1 = "468x60"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L5f
            com.unity3d.services.banners.UnityBannerSize r6 = new com.unity3d.services.banners.UnityBannerSize
            r1 = 468(0x1d4, float:6.56E-43)
            if (r0 <= 0) goto L53
            int r1 = java.lang.Math.min(r1, r0)
        L53:
            r2 = 60
            r6.<init>(r1, r2)
            goto L6e
        L59:
            java.lang.String r1 = "320x50"
            boolean r6 = r6.equals(r1)
        L5f:
            com.unity3d.services.banners.UnityBannerSize r6 = new com.unity3d.services.banners.UnityBannerSize
            r1 = 320(0x140, float:4.48E-43)
            if (r0 <= 0) goto L69
            int r1 = java.lang.Math.min(r1, r0)
        L69:
            r2 = 50
            r6.<init>(r1, r2)
        L6e:
            if (r7 == 0) goto L9c
            java.lang.String r1 = "key_width"
            r2 = -1
            int r1 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r7, r1, r2)
            java.lang.String r3 = "key_height"
            int r7 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r7, r3, r2)
            if (r1 <= 0) goto L9c
            if (r7 <= 0) goto L9c
            com.unity3d.services.banners.UnityBannerSize r6 = new com.unity3d.services.banners.UnityBannerSize
            if (r0 <= 0) goto L8f
            float r1 = (float) r1
            int r1 = o(r5, r1)
            int r0 = java.lang.Math.min(r1, r0)
            goto L94
        L8f:
            float r0 = (float) r1
            int r0 = o(r5, r0)
        L94:
            float r7 = (float) r7
            int r7 = o(r5, r7)
            r6.<init>(r0, r7)
        L9c:
            com.unity3d.services.banners.BannerView r7 = new com.unity3d.services.banners.BannerView
            java.lang.String r0 = r4.o
            r7.<init>(r5, r0, r6)
            com.thinkup.network.unityads.UnityAdsTUBannerAdapter$2 r5 = new com.thinkup.network.unityads.UnityAdsTUBannerAdapter$2
            r5.<init>()
            r7.setListener(r5)
            r7.load()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.unityads.UnityAdsTUBannerAdapter.o(android.app.Activity, java.util.Map, java.util.Map):void");
    }

    private static int o(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.network.unityads.UnityAdsTUBannerAdapter r4, android.app.Activity r5, java.util.Map r6, java.util.Map r7) {
        /*
            java.lang.String r0 = "size"
            java.lang.String r6 = com.thinkup.core.api.TUInitMediation.getStringFromMap(r6, r0)
            android.content.res.Resources r0 = r5.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            float r0 = (float) r0
            int r0 = o(r5, r0)
            int r1 = r6.hashCode()
            r2 = 1507809730(0x59df59c2, float:7.858451E15)
            if (r1 == r2) goto L59
            r2 = 1540371324(0x5bd0337c, float:1.17206806E17)
            if (r1 == r2) goto L41
            r2 = 1622564786(0x60b65fb2, float:1.0513134E20)
            if (r1 == r2) goto L29
            goto L5f
        L29:
            java.lang.String r1 = "728x90"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L5f
            com.unity3d.services.banners.UnityBannerSize r6 = new com.unity3d.services.banners.UnityBannerSize
            r1 = 728(0x2d8, float:1.02E-42)
            if (r0 <= 0) goto L3b
            int r1 = java.lang.Math.min(r1, r0)
        L3b:
            r2 = 90
            r6.<init>(r1, r2)
            goto L6e
        L41:
            java.lang.String r1 = "468x60"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L5f
            com.unity3d.services.banners.UnityBannerSize r6 = new com.unity3d.services.banners.UnityBannerSize
            r1 = 468(0x1d4, float:6.56E-43)
            if (r0 <= 0) goto L53
            int r1 = java.lang.Math.min(r1, r0)
        L53:
            r2 = 60
            r6.<init>(r1, r2)
            goto L6e
        L59:
            java.lang.String r1 = "320x50"
            boolean r6 = r6.equals(r1)
        L5f:
            com.unity3d.services.banners.UnityBannerSize r6 = new com.unity3d.services.banners.UnityBannerSize
            r1 = 320(0x140, float:4.48E-43)
            if (r0 <= 0) goto L69
            int r1 = java.lang.Math.min(r1, r0)
        L69:
            r2 = 50
            r6.<init>(r1, r2)
        L6e:
            if (r7 == 0) goto L9c
            java.lang.String r1 = "key_width"
            r2 = -1
            int r1 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r7, r1, r2)
            java.lang.String r3 = "key_height"
            int r7 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r7, r3, r2)
            if (r1 <= 0) goto L9c
            if (r7 <= 0) goto L9c
            com.unity3d.services.banners.UnityBannerSize r6 = new com.unity3d.services.banners.UnityBannerSize
            if (r0 <= 0) goto L8f
            float r1 = (float) r1
            int r1 = o(r5, r1)
            int r0 = java.lang.Math.min(r1, r0)
            goto L94
        L8f:
            float r0 = (float) r1
            int r0 = o(r5, r0)
        L94:
            float r7 = (float) r7
            int r7 = o(r5, r7)
            r6.<init>(r0, r7)
        L9c:
            com.unity3d.services.banners.BannerView r7 = new com.unity3d.services.banners.BannerView
            java.lang.String r0 = r4.o
            r7.<init>(r5, r0, r6)
            com.thinkup.network.unityads.UnityAdsTUBannerAdapter$2 r5 = new com.thinkup.network.unityads.UnityAdsTUBannerAdapter$2
            r5.<init>()
            r7.setListener(r5)
            r7.load()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.unityads.UnityAdsTUBannerAdapter.o(com.thinkup.network.unityads.UnityAdsTUBannerAdapter, android.app.Activity, java.util.Map, java.util.Map):void");
    }
}
