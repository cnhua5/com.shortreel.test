package com.bytedance.sdk.openadsdk.fxn.kg;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public class hm implements PAGNativeAdData {
    private final fxn fxn;

    public hm(fxn fxnVar) {
        this.fxn = fxnVar;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdChoicesView() {
        fxn fxnVar = this.fxn;
        if (fxnVar != null) {
            return fxnVar.dgx();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdLogoView() {
        fxn fxnVar = this.fxn;
        if (fxnVar != null) {
            return fxnVar.hie();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getButtonText() {
        fxn fxnVar = this.fxn;
        if (fxnVar != null) {
            return fxnVar.bh();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getDescription() {
        fxn fxnVar = this.fxn;
        if (fxnVar != null) {
            return fxnVar.rb();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGImageItem getIcon() {
        fxn fxnVar = this.fxn;
        if (fxnVar != null) {
            return fxnVar.gff();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGNativeAdData.PAGNativeMediaType getMediaType() {
        return jz.rb(this.fxn.fxn) ? PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo : PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGMediaView getMediaView() {
        fxn fxnVar = this.fxn;
        if (fxnVar != null) {
            return fxnVar.sg();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getTitle() {
        fxn fxnVar = this.fxn;
        if (fxnVar != null) {
            return fxnVar.hm();
        }
        return null;
    }
}
