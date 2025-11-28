package com.bytedance.sdk.openadsdk.fxn.kg.fxn;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.core.dgx.hm;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.jq.ud;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.fxn.kg.tw;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class gff extends tw {
    protected String dgx;
    protected dx hie;
    protected AdSlot jq;
    private boolean mvp;
    protected final Context tw;

    /* renamed from: com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.component.adexpress.kg.gff {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.component.adexpress.kg.gff
        public boolean fxn(ViewGroup viewGroup, int i) {
            fxn fxnVar = new fxn(gff.this.hie.getContext());
            fxnVar.setExtraFuncationHelper(((tw) gff.this).hm);
            fxnVar.fxn(gff.this.hie);
            return true;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff$2 */
    public class AnonymousClass2 implements PAGExpressAdWrapperListener {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
        public void onAdClicked() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onAdDismissed() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onAdShow(View view, int i) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onRenderFail(View view, String str, int i) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onRenderSuccess(View view, float f, float f2) {
            if (!gff.this.hie.ums()) {
                gff.this.fxn(f, f2);
                if (gff.this.mvp) {
                    gff.this.hie.je();
                    return;
                }
                return;
            }
            gff gffVar = gff.this;
            Context context = gffVar.tw;
            jz jzVar = ((tw) gffVar).kg;
            gff gffVar2 = gff.this;
            com.bytedance.sdk.openadsdk.fxn.kg.kg kgVar = new com.bytedance.sdk.openadsdk.fxn.kg.kg(context, jzVar, 5, gffVar2.jq, ((tw) gffVar2).hm, ((tw) gff.this).fxn);
            gff gffVar3 = gff.this;
            if (gffVar3 instanceof kg) {
                kgVar.fxn(((ud) gffVar3.hm()).getVideoAdListener());
            }
            ((tw) gff.this).hm.fxn((com.bytedance.sdk.openadsdk.core.gff.fxn) gff.this.hie.getClickCreativeListener());
            PAGMediaView pAGMediaViewJq = ((tw) gff.this).hm.jq();
            if (pAGMediaViewJq == null) {
                pAGMediaViewJq = new PAGMediaView(gff.this.tw);
            }
            gff.this.hie.addView(pAGMediaViewJq);
        }
    }

    public gff(@NonNull Context context, jz jzVar, AdSlot adSlot) {
        super(context, jzVar, 5, true);
        this.dgx = "embeded_ad";
        this.mvp = false;
        this.kg.ckl(1);
        this.hm.fxn(this);
        this.tw = context;
        this.jq = adSlot;
        fxn();
        kg();
    }

    private void kg() {
        dx dxVar = this.hie;
        if (dxVar != null) {
            dxVar.setBackupListener(new com.bytedance.sdk.component.adexpress.kg.gff() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.component.adexpress.kg.gff
                public boolean fxn(ViewGroup viewGroup, int i) {
                    fxn fxnVar = new fxn(gff.this.hie.getContext());
                    fxnVar.setExtraFuncationHelper(((tw) gff.this).hm);
                    fxnVar.fxn(gff.this.hie);
                    return true;
                }
            });
        }
    }

    public void gff() {
        dx dxVar = this.hie;
        if (dxVar != null) {
            dxVar.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff.2
                public AnonymousClass2() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    if (!gff.this.hie.ums()) {
                        gff.this.fxn(f, f2);
                        if (gff.this.mvp) {
                            gff.this.hie.je();
                            return;
                        }
                        return;
                    }
                    gff gffVar = gff.this;
                    Context context = gffVar.tw;
                    jz jzVar = ((tw) gffVar).kg;
                    gff gffVar2 = gff.this;
                    com.bytedance.sdk.openadsdk.fxn.kg.kg kgVar = new com.bytedance.sdk.openadsdk.fxn.kg.kg(context, jzVar, 5, gffVar2.jq, ((tw) gffVar2).hm, ((tw) gff.this).fxn);
                    gff gffVar3 = gff.this;
                    if (gffVar3 instanceof kg) {
                        kgVar.fxn(((ud) gffVar3.hm()).getVideoAdListener());
                    }
                    ((tw) gff.this).hm.fxn((com.bytedance.sdk.openadsdk.core.gff.fxn) gff.this.hie.getClickCreativeListener());
                    PAGMediaView pAGMediaViewJq = ((tw) gff.this).hm.jq();
                    if (pAGMediaViewJq == null) {
                        pAGMediaViewJq = new PAGMediaView(gff.this.tw);
                    }
                    gff.this.hie.addView(pAGMediaViewJq);
                }
            });
        }
    }

    public dx hm() {
        return this.hie;
    }

    public void rb() {
        dx dxVar = this.hie;
        if (dxVar != null) {
            dxVar.ud();
        }
    }

    public void fxn() {
        this.hie = new dx(this.tw, this.kg, this.jq, this.dgx);
        gff();
    }

    public void fxn(float f, float f2) {
        dx dxVar = this.hie;
        if (dxVar != null && hm.fxn(dxVar.getDynamicShowType())) {
            ViewGroup.LayoutParams layoutParams = this.hie.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            this.hie.setLayoutParams(layoutParams);
            return;
        }
        int iKg = wc.kg(this.tw, f);
        int iKg2 = wc.kg(this.tw, f2);
        ViewGroup.LayoutParams layoutParams2 = this.hie.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(iKg, iKg2);
        } else {
            layoutParams2.width = iKg;
            layoutParams2.height = iKg2;
        }
        this.hie.setLayoutParams(layoutParams2);
    }

    public void fxn(boolean z) {
        this.mvp = z;
    }
}
