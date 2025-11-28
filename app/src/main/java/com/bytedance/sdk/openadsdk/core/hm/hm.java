package com.bytedance.sdk.openadsdk.core.hm;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class hm extends com.bytedance.sdk.openadsdk.core.bh.gff {
    protected String bh;
    protected final Context fxn;
    protected jz gff;
    protected AdSlot hm;
    private boolean jq;
    protected dx kg;
    protected PAGBannerAdWrapperListener rb;

    /* renamed from: sg */
    protected boolean f20114sg;
    private int tw;

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.hm$1 */
    public class AnonymousClass1 extends dx {
        public AnonymousClass1(Context context, jz jzVar, AdSlot adSlot, String str) {
            super(context, jzVar, adSlot, str);
        }

        @Override // com.bytedance.sdk.openadsdk.core.jq.dx
        public rb.fxn gff(int i) {
            return hm.this.fxn(super.gff(i));
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.hm$2 */
    public class AnonymousClass2 implements com.bytedance.sdk.openadsdk.core.widget.rb {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.rb
        public void fxn() {
            hm.this.rb.onAdClicked();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.hm$3 */
    public class AnonymousClass3 implements PAGExpressAdWrapperListener {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
        public void onAdClicked() {
            PAGBannerAdWrapperListener pAGBannerAdWrapperListener;
            jz jzVar = hm.this.gff;
            if (jzVar == null || !jzVar.xa() || (pAGBannerAdWrapperListener = hm.this.rb) == null) {
                return;
            }
            pAGBannerAdWrapperListener.onAdClicked();
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onAdDismissed() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onAdShow(View view, int i) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onRenderFail(View view, String str, int i) {
            hm hmVar = hm.this;
            PAGBannerAdWrapperListener pAGBannerAdWrapperListener = hmVar.rb;
            if (pAGBannerAdWrapperListener != null) {
                pAGBannerAdWrapperListener.onRenderFail(hmVar, str, i);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onRenderSuccess(View view, float f, float f2) {
            dx dxVar = hm.this.kg;
            if (dxVar != null) {
                dxVar.setSoundMute(true);
            }
            dx dxVar2 = hm.this.kg;
            if (dxVar2 != null && !com.bytedance.sdk.openadsdk.core.dgx.hm.fxn(dxVar2.getDynamicShowType())) {
                hm.this.fxn(f, f2);
            }
            if (hm.this.jq) {
                hm.this.kg.je();
            }
            hm hmVar = hm.this;
            PAGBannerAdWrapperListener pAGBannerAdWrapperListener = hmVar.rb;
            if (pAGBannerAdWrapperListener != null) {
                pAGBannerAdWrapperListener.onRenderSuccess(hmVar, f, f2);
            }
        }
    }

    public hm(@NonNull Context context, jz jzVar, AdSlot adSlot, boolean z) {
        super(context);
        this.bh = "banner_ad";
        this.f20114sg = false;
        this.tw = -1;
        this.jq = false;
        if (jzVar != null && jzVar.qn() != 2) {
            jzVar.ckl(1);
        }
        this.f20114sg = z;
        this.fxn = context;
        this.gff = jzVar;
        this.hm = adSlot;
        gff();
        AdSlot adSlot2 = this.hm;
        if (adSlot2 != null) {
            fxn(adSlot2.getExpressViewAcceptedWidth(), this.hm.getExpressViewAcceptedHeight());
        }
    }

    public dx getCurView() {
        return this.kg;
    }

    public void gff() {
        AnonymousClass1 anonymousClass1 = new dx(this.fxn, this.gff, this.hm, this.bh) { // from class: com.bytedance.sdk.openadsdk.core.hm.hm.1
            public AnonymousClass1(Context context, jz jzVar, AdSlot adSlot, String str) {
                super(context, jzVar, adSlot, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.dx
            public rb.fxn gff(int i) {
                return hm.this.fxn(super.gff(i));
            }
        };
        this.kg = anonymousClass1;
        addView(anonymousClass1, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.rb;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    public void hm() {
        if (this.kg != null) {
            com.bytedance.sdk.openadsdk.core.jq.kg().bh(this.kg.getClosedListenerKey());
            removeView(this.kg);
            this.kg.mvp();
            this.kg = null;
        }
        com.bytedance.sdk.openadsdk.core.jq.kg().ums();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.kg == null) {
            gff();
        }
        com.bytedance.sdk.openadsdk.utils.hm.fxn(this, this.gff);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void rb() {
        dx dxVar = this.kg;
        if (dxVar != null) {
            dxVar.ud();
        }
    }

    public void setCurrentIndex(int i) {
        this.tw = i;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.rb = pAGBannerAdWrapperListener;
        dx dxVar = this.kg;
        if (dxVar != null) {
            dxVar.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.rb() { // from class: com.bytedance.sdk.openadsdk.core.hm.hm.2
                public AnonymousClass2() {
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.rb
                public void fxn() {
                    hm.this.rb.onAdClicked();
                }
            });
            this.kg.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.hm.3
                public AnonymousClass3() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2;
                    jz jzVar = hm.this.gff;
                    if (jzVar == null || !jzVar.xa() || (pAGBannerAdWrapperListener2 = hm.this.rb) == null) {
                        return;
                    }
                    pAGBannerAdWrapperListener2.onAdClicked();
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i) {
                    hm hmVar = hm.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = hmVar.rb;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderFail(hmVar, str, i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    dx dxVar2 = hm.this.kg;
                    if (dxVar2 != null) {
                        dxVar2.setSoundMute(true);
                    }
                    dx dxVar22 = hm.this.kg;
                    if (dxVar22 != null && !com.bytedance.sdk.openadsdk.core.dgx.hm.fxn(dxVar22.getDynamicShowType())) {
                        hm.this.fxn(f, f2);
                    }
                    if (hm.this.jq) {
                        hm.this.kg.je();
                    }
                    hm hmVar = hm.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = hmVar.rb;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderSuccess(hmVar, f, f2);
                    }
                }
            });
        }
    }

    public void setIsShow(boolean z) {
        this.jq = z;
    }

    public rb.fxn fxn(rb.fxn fxnVar) {
        int i;
        if (this.f20114sg && (i = this.tw) >= 0) {
            fxnVar.kg = i;
        }
        return fxnVar;
    }

    public void fxn(float f, float f2) {
        int iKg = wc.kg(this.fxn, f);
        int iKg2 = wc.kg(this.fxn, f2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iKg, iKg2);
        }
        layoutParams.width = iKg;
        layoutParams.height = iKg2;
        setLayoutParams(layoutParams);
    }
}
