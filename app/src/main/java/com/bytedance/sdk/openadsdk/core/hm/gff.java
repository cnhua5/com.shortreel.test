package com.bytedance.sdk.openadsdk.core.hm;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.jq.ud;
import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public class gff extends hm {
    private int hie;
    private int jq;
    private com.bytedance.sdk.openadsdk.fxn.fxn.kg tw;

    public gff(@NonNull Context context, jz jzVar, AdSlot adSlot, boolean z) {
        super(context, jzVar, adSlot, z);
        this.jq = 1;
        this.hie = -1;
    }

    public com.bytedance.sdk.openadsdk.multipro.kg.fxn getVideoModel() {
        dx dxVar = this.kg;
        if (dxVar != null) {
            return ((ud) dxVar).getVideoModel();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.hm.hm
    public void gff() {
        ud udVar = new ud(this.fxn, this.gff, this.hm, this.bh, this.f20114sg) { // from class: com.bytedance.sdk.openadsdk.core.hm.gff.1
            @Override // com.bytedance.sdk.openadsdk.core.jq.dx
            public rb.fxn gff(int i) {
                return gff.this.fxn(super.gff(i));
            }
        };
        this.kg = udVar;
        com.bytedance.sdk.openadsdk.core.rlu.kg.gff videoController = udVar.getVideoController();
        if (videoController != null) {
            videoController.hm(this.jq);
        }
        addView(this.kg, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.rb;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
        dx dxVar = this.kg;
        if (dxVar != null) {
            ((ud) dxVar).setVideoAdListener(new com.bytedance.sdk.openadsdk.fxn.kg.gff() { // from class: com.bytedance.sdk.openadsdk.core.hm.gff.2
                @Override // com.bytedance.sdk.openadsdk.fxn.kg.gff
                public void fxn(int i, int i2) {
                }

                @Override // com.bytedance.sdk.openadsdk.fxn.kg.gff
                public void gff(PAGNativeAd pAGNativeAd) {
                    if (gff.this.tw != null) {
                        gff.this.tw.fxn();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.fxn.kg.gff
                public void kg(PAGNativeAd pAGNativeAd) {
                }

                @Override // com.bytedance.sdk.openadsdk.fxn.kg.gff
                public void fxn(PAGNativeAd pAGNativeAd) {
                    if (gff.this.hie == 3) {
                        gff gffVar = gff.this;
                        gffVar.fxn(gffVar.tw);
                    } else if (gff.this.hie == 2) {
                        gff.this.fxn();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.hm.hm
    public void hm() {
        com.bytedance.sdk.openadsdk.core.rlu.kg.gff videoController;
        dx dxVar = this.kg;
        if ((dxVar instanceof ud) && (videoController = ((ud) dxVar).getVideoController()) != null) {
            this.jq = videoController.wc();
        }
        super.hm();
    }

    public void fxn(com.bytedance.sdk.openadsdk.fxn.fxn.kg kgVar) {
        dx dxVar = this.kg;
        if (dxVar != null) {
            ((ud) dxVar).xdg();
            this.tw = kgVar;
            this.hie = 3;
        }
    }

    public void kg() {
        dx dxVar = this.kg;
        if (dxVar != null) {
            ((ud) dxVar).rmu();
        }
    }

    public void fxn() {
        dx dxVar = this.kg;
        if (dxVar != null) {
            ((ud) dxVar).ckl();
            this.hie = 2;
        }
    }
}
