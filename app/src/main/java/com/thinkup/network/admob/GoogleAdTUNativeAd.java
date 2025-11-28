package com.thinkup.network.admob;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.thinkup.nativead.unitgroup.api.CustomNativeAd;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class GoogleAdTUNativeAd extends CustomNativeAd implements NativeAd.OnNativeAdLoadedListener {
    LoadCallbackListener m;
    boolean m0;
    boolean mm;
    boolean mn;
    boolean mo;
    String n;
    boolean n0;
    private Map<String, Object> nm;
    boolean no;
    Context o;
    MediaView o0;
    int om;
    NativeAdView on;
    NativeAd oo;

    public interface LoadCallbackListener {
        void onFail(String str, String str2);

        void onSuccess(CustomNativeAd customNativeAd);
    }

    public GoogleAdTUNativeAd(Context context, String str, LoadCallbackListener loadCallbackListener, Map<String, Object> map) {
        this.om = 0;
        this.nm = new HashMap();
        this.m0 = false;
        this.mo = false;
        this.mm = false;
        this.mn = false;
        this.n0 = false;
        this.o = context.getApplicationContext();
        this.m = loadCallbackListener;
        this.n = str;
    }

    private NativeAdView o() {
        NativeAdView nativeAdView = new NativeAdView(this.o);
        nativeAdView.setNativeAd(this.oo);
        return nativeAdView;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void clear(View view) {
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void destroy() {
        NativeAdView nativeAdView = this.on;
        if (nativeAdView != null) {
            nativeAdView.destroy();
            this.on = null;
        }
        this.o0 = null;
        this.m = null;
        this.o = null;
        NativeAd nativeAd = this.oo;
        if (nativeAd != null) {
            nativeAd.destroy();
            this.oo = null;
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        VideoController videoController;
        if (this.on == null) {
            this.on = o();
        }
        if (this.o0 == null) {
            MediaView mediaView = new MediaView(this.o);
            this.o0 = mediaView;
            mediaView.setImageScaleType(ImageView.ScaleType.FIT_CENTER);
            NativeAd nativeAd = this.oo;
            if (nativeAd != null) {
                MediaContent mediaContent = nativeAd.getMediaContent();
                this.o0.setMediaContent(mediaContent);
                if (mediaContent != null && (videoController = mediaContent.getVideoController()) != null) {
                    videoController.setVideoLifecycleCallbacks(new VideoController.VideoLifecycleCallbacks() { // from class: com.thinkup.network.admob.GoogleAdTUNativeAd.2
                        @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
                        public final void onVideoEnd() {
                            super.onVideoEnd();
                            GoogleAdTUNativeAd.this.notifyAdVideoEnd();
                        }

                        @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
                        public final void onVideoMute(boolean z) {
                            super.onVideoMute(z);
                        }

                        @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
                        public final void onVideoPause() {
                            super.onVideoPause();
                        }

                        @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
                        public final void onVideoPlay() {
                            super.onVideoPlay();
                        }

                        @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
                        public final void onVideoStart() {
                            super.onVideoStart();
                            GoogleAdTUNativeAd.this.notifyAdVideoStart();
                        }
                    });
                }
                this.on.setMediaView(this.o0);
                this.on.setNativeAd(this.oo);
            }
        }
        return this.o0;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public ViewGroup getCustomAdContainer() {
        NativeAdView nativeAdViewO = o();
        this.on = nativeAdViewO;
        return nativeAdViewO;
    }

    public void loadAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        new AdLoader.Builder(context, this.n).forNativeAd(this).withAdListener(new AdListener() { // from class: com.thinkup.network.admob.GoogleAdTUNativeAd.1
            @Override // com.google.android.gms.ads.AdListener
            public final void onAdClicked() {
                GoogleAdTUNativeAd.this.notifyAdClicked();
            }

            @Override // com.google.android.gms.ads.AdListener
            public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                LoadCallbackListener loadCallbackListener = GoogleAdTUNativeAd.this.m;
                if (loadCallbackListener != null) {
                    loadCallbackListener.onFail(String.valueOf(loadAdError.getCode()), loadAdError.getMessage());
                }
                GoogleAdTUNativeAd.this.m = null;
            }

            @Override // com.google.android.gms.ads.AdListener
            public final void onAdImpression() {
                try {
                    if (GoogleAdTUNativeAd.this.oo != null) {
                        AdMobTUInitManager.getInstance().o(GoogleAdTUNativeAd.this.getShowId(), GoogleAdTUNativeAd.this.oo);
                    }
                } catch (Throwable unused) {
                }
                GoogleAdTUNativeAd.this.notifyAdImpression();
            }
        }).withNativeAdOptions(new NativeAdOptions.Builder().setVideoOptions(new VideoOptions.Builder().setStartMuted(true).build()).setMediaAspectRatio(this.om).build()).build().loadAd(AdMobTUInitManager.getInstance().o(context, map, map2, AdFormat.NATIVE).build());
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
    public void onNativeAdLoaded(NativeAd nativeAd) {
        this.oo = nativeAd;
        ResponseInfo responseInfo = nativeAd.getResponseInfo();
        if (responseInfo != null) {
            this.nm.put("response_info", responseInfo);
            setNetworkInfoMap(this.nm);
        }
        setTitle(this.oo.getHeadline());
        setDescriptionText(this.oo.getBody());
        NativeAd nativeAd2 = this.oo;
        if (nativeAd2 != null && nativeAd2.getIcon() != null && this.oo.getIcon().getUri() != null) {
            setIconImageUrl(this.oo.getIcon().getUri().toString());
        }
        NativeAd nativeAd3 = this.oo;
        if (nativeAd3 != null && nativeAd3.getImages() != null && this.oo.getImages().size() > 0 && this.oo.getImages().get(0).getUri() != null) {
            NativeAd.Image image = this.oo.getImages().get(0);
            if (image.getDrawable() != null) {
                setMainImageUrl(image.getUri().toString());
                setMainImageWidth(image.getDrawable().getIntrinsicWidth());
                setMainImageHeight(image.getDrawable().getIntrinsicHeight());
            } else {
                setMainImageUrl(image.getUri().toString());
            }
        }
        setCallToActionText(this.oo.getCallToAction());
        setStarRating(Double.valueOf(this.oo.getStarRating() == null ? 5.0d : this.oo.getStarRating().doubleValue()));
        setAdFrom(this.oo.getStore());
        MediaContent mediaContent = this.oo.getMediaContent();
        if (mediaContent == null || !mediaContent.hasVideoContent()) {
            this.mAdSourceType = "2";
        } else {
            this.mAdSourceType = "1";
        }
        LoadCallbackListener loadCallbackListener = this.m;
        if (loadCallbackListener != null) {
            loadCallbackListener.onSuccess(this);
        }
        this.m = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x008b A[SYNTHETIC] */
    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void prepare(android.view.View r8, com.thinkup.nativead.api.TUNativePrepareInfo r9) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.admob.GoogleAdTUNativeAd.prepare(android.view.View, com.thinkup.nativead.api.TUNativePrepareInfo):void");
    }

    public void setIsAutoPlay(boolean z) {
        this.no = z;
    }

    private void o(List<View> list, View view) {
        if ((view instanceof ViewGroup) && view != this.o0) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                o(list, viewGroup.getChildAt(i));
            }
            return;
        }
        if (view instanceof ImageView) {
            if (this.n0 && this.mn) {
                return;
            }
            list.add(view);
            return;
        }
        if ((view instanceof Button) || (view instanceof TextView)) {
            String string = ((TextView) view).getText().toString();
            NativeAd nativeAd = this.oo;
            if (nativeAd == null || this.on == null) {
                return;
            }
            if (!this.m0 && string.equals(nativeAd.getHeadline())) {
                this.m0 = true;
                this.on.setHeadlineView(view);
            }
            if (!this.mo && string.equals(this.oo.getBody())) {
                this.mo = true;
                this.on.setBodyView(view);
            }
            if (this.mm || !string.equals(this.oo.getCallToAction())) {
                return;
            }
            this.mm = true;
            this.on.setCallToActionView(view);
        }
    }

    public GoogleAdTUNativeAd(Context context, String str, String str2, LoadCallbackListener loadCallbackListener, Map<String, Object> map) {
        this(context, str2, loadCallbackListener, map);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "1":
                this.om = 1;
                break;
            case "2":
                this.om = 2;
                break;
            case "3":
                this.om = 3;
                break;
            case "4":
                this.om = 4;
                break;
            default:
                this.om = 0;
                break;
        }
    }
}
