package com.alex;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alex.AlexMaxNativeAdapter;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.thinkup.nativead.api.TUNativePrepareInfo;
import com.thinkup.nativead.unitgroup.api.CustomNativeAd;
import java.util.Map;

/* loaded from: classes3.dex */
public class AlexMaxManualNativeAd extends CustomNativeAd {
    private static final int ADCHOICES_BOTTOM_LEFT = 3;
    private static final int ADCHOICES_BOTTOM_RIGHT = 2;
    private static final int ADCHOICES_TOP_LEFT = 0;
    private static final int ADCHOICES_TOP_RIGHT = 1;
    FrameLayout frameLayout;
    View mAdIconView;
    View mAdMediaView;
    Context mContext;
    AlexMaxNativeAdapter.LoadCallbackListener mLoadCallbackListener;
    MaxAd mMaxAd;
    MaxNativeAd mMaxNativeAd;
    MaxNativeAdLoader mMaxNativeAdLoader;
    boolean useMaxAdView = false;
    private int admob_adchoices = 1;

    public class a extends MaxNativeAdListener {
        public a() {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd maxAd) {
            AlexMaxManualNativeAd.this.notifyAdClicked();
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdExpired(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            AlexMaxNativeAdapter.LoadCallbackListener loadCallbackListener = AlexMaxManualNativeAd.this.mLoadCallbackListener;
            if (loadCallbackListener != null) {
                loadCallbackListener.onFail("" + maxError.getCode(), maxError.getMessage());
            }
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            AlexMaxManualNativeAd alexMaxManualNativeAd = AlexMaxManualNativeAd.this;
            alexMaxManualNativeAd.mMaxAd = maxAd;
            alexMaxManualNativeAd.mMaxNativeAd = maxAd.getNativeAd();
            AlexMaxManualNativeAd alexMaxManualNativeAd2 = AlexMaxManualNativeAd.this;
            MaxNativeAd maxNativeAd = alexMaxManualNativeAd2.mMaxNativeAd;
            if (maxNativeAd == null) {
                AlexMaxNativeAdapter.LoadCallbackListener loadCallbackListener = alexMaxManualNativeAd2.mLoadCallbackListener;
                if (loadCallbackListener != null) {
                    loadCallbackListener.onFail("", "Max Manual Native Ad return empty.");
                    return;
                }
                return;
            }
            alexMaxManualNativeAd2.setData(maxNativeAd);
            Map<String, Object> mapHandleMaxAd = AlexMaxInitManager.getInstance().handleMaxAd(maxAd);
            AlexMaxManualNativeAd.this.setNetworkInfoMap(mapHandleMaxAd);
            AlexMaxManualNativeAd alexMaxManualNativeAd3 = AlexMaxManualNativeAd.this;
            AlexMaxNativeAdapter.LoadCallbackListener loadCallbackListener2 = alexMaxManualNativeAd3.mLoadCallbackListener;
            if (loadCallbackListener2 != null) {
                loadCallbackListener2.onSuccess(alexMaxManualNativeAd3, maxAd, mapHandleMaxAd);
            }
        }
    }

    public class b implements MaxAdRevenueListener {
        public b() {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            AlexMaxManualNativeAd.this.notifyAdImpression();
        }
    }

    public AlexMaxManualNativeAd(Context context, MaxNativeAdLoader maxNativeAdLoader, AlexMaxNativeAdapter.LoadCallbackListener loadCallbackListener) {
        this.mMaxNativeAdLoader = maxNativeAdLoader;
        this.mLoadCallbackListener = loadCallbackListener;
        this.mContext = context.getApplicationContext();
        this.mMaxNativeAdLoader.setNativeAdListener(new a());
        this.mMaxNativeAdLoader.setRevenueListener(new b());
    }

    private void prepareForInteraction(TUNativePrepareInfo tUNativePrepareInfo) {
        FrameLayout frameLayout = this.frameLayout;
        if (frameLayout instanceof AlexMaxNativeAdView) {
            ((AlexMaxNativeAdView) frameLayout).setClickableList(tUNativePrepareInfo.getClickViewList());
            this.mMaxNativeAdLoader.render((AlexMaxNativeAdView) this.frameLayout, this.mMaxAd);
            return;
        }
        try {
            this.mMaxNativeAdLoader.a(tUNativePrepareInfo.getClickViewList(), this.frameLayout, this.mMaxAd);
        } catch (Throwable th) {
            th.printStackTrace();
            Log.e("AlexMaxManualNativeAd", "prepare fail:" + th.getMessage());
            try {
                this.mMaxNativeAd.prepareForInteraction(tUNativePrepareInfo.getClickViewList(), this.frameLayout);
            } catch (Throwable th2) {
                th2.printStackTrace();
                Log.e("AlexMaxManualNativeAd", "prepare fail:" + th2.getMessage());
            }
        }
    }

    public void setData(MaxNativeAd maxNativeAd) {
        MaxNativeAd.MaxNativeAdImage icon;
        String networkName = this.mMaxAd.getNetworkName();
        if (networkName != null && networkName.toLowerCase().contains("applovin")) {
            this.useMaxAdView = true;
        }
        setTitle(maxNativeAd.getTitle());
        setDescriptionText(maxNativeAd.getBody());
        setCallToActionText(maxNativeAd.getCallToAction());
        setAdLogoView(maxNativeAd.getOptionsView());
        setAdvertiserName(maxNativeAd.getAdvertiser());
        setStarRating(maxNativeAd.getStarRating());
        View iconView = maxNativeAd.getIconView();
        this.mAdIconView = iconView;
        if (iconView == null && (icon = maxNativeAd.getIcon()) != null) {
            if (icon.getDrawable() != null) {
                ImageView imageView = new ImageView(this.mContext);
                imageView.setImageDrawable(icon.getDrawable());
                this.mAdIconView = imageView;
            }
            Uri uri = icon.getUri();
            if (uri != null) {
                String string = uri.toString();
                if (string.startsWith("file")) {
                    ImageView imageView2 = new ImageView(this.mContext);
                    imageView2.setImageURI(uri);
                    this.mAdIconView = imageView2;
                }
                setIconImageUrl(string);
            }
        }
        MaxNativeAd.MaxNativeAdImage mainImage = maxNativeAd.getMainImage();
        View mediaView = this.mMaxNativeAd.getMediaView();
        this.mAdMediaView = mediaView;
        if (mediaView != null || mainImage == null) {
            return;
        }
        Drawable drawable = mainImage.getDrawable();
        if (drawable != null) {
            ImageView imageView3 = new ImageView(this.mContext);
            imageView3.setImageDrawable(drawable);
            this.mAdMediaView = imageView3;
        } else if (mainImage.getUri() != null) {
            setMainImageUrl(mainImage.getUri().toString());
        }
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
    public View getAdIconView() {
        return this.mAdIconView;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        return this.mAdMediaView;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public ViewGroup getCustomAdContainer() {
        this.frameLayout = this.useMaxAdView ? new AlexMaxNativeAdView(this.mContext) : new FrameLayout(this.mContext);
        return this.frameLayout;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    public void prepare(View view, TUNativePrepareInfo tUNativePrepareInfo) {
        super.prepare(view, tUNativePrepareInfo);
        try {
            View iconView = tUNativePrepareInfo.getIconView();
            if (iconView != null) {
                iconView.setTag(3);
            }
            View titleView = tUNativePrepareInfo.getTitleView();
            if (titleView != null) {
                titleView.setTag(1);
            }
            View descView = tUNativePrepareInfo.getDescView();
            if (descView != null) {
                descView.setTag(4);
            }
            View ctaView = tUNativePrepareInfo.getCtaView();
            if (ctaView != null) {
                ctaView.setTag(5);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        prepareForInteraction(tUNativePrepareInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0020 A[Catch: all -> 0x0023, PHI: r0
  0x0020: PHI (r0v4 int) = (r0v3 int), (r0v5 int), (r0v6 int) binds: [B:33:0x0017, B:35:0x001a, B:37:0x001d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0023, blocks: (B:28:0x0002, B:30:0x0008, B:39:0x0020, B:42:0x0025), top: B:48:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void startLoad(java.util.Map<java.lang.String, java.lang.Object> r3) {
        /*
            r2 = this;
            java.lang.String r0 = "ad_choices_placement"
            boolean r1 = r3.containsKey(r0)     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L2c
            java.lang.Object r3 = r3.get(r0)     // Catch: java.lang.Throwable -> L23
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L23
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Throwable -> L23
            if (r3 == 0) goto L25
            r0 = 1
            if (r3 == r0) goto L20
            r0 = 2
            if (r3 == r0) goto L20
            r0 = 3
            if (r3 == r0) goto L20
            goto L2c
        L20:
            r2.admob_adchoices = r0     // Catch: java.lang.Throwable -> L23
            goto L2c
        L23:
            r3 = move-exception
            goto L29
        L25:
            r3 = 0
            r2.admob_adchoices = r3     // Catch: java.lang.Throwable -> L23
            goto L2c
        L29:
            r3.printStackTrace()
        L2c:
            com.applovin.mediation.nativeAds.MaxNativeAdLoader r3 = r2.mMaxNativeAdLoader
            int r0 = r2.admob_adchoices
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "admob_ad_choices_placement"
            r3.setLocalExtraParameter(r1, r0)
            com.applovin.mediation.nativeAds.MaxNativeAdLoader r3 = r2.mMaxNativeAdLoader
            r3.loadAd()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alex.AlexMaxManualNativeAd.startLoad(java.util.Map):void");
    }
}
