package com.bytedance.sdk.openadsdk.component.reward.kg;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.kg.kg;
import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public class tw extends kg {
    private com.bytedance.sdk.openadsdk.component.reward.view.gff ckl;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.kg.tw$1 */
    public class AnonymousClass1 implements kg.fxn {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg.fxn
        public void fxn(boolean z) {
            if (tw.this.ckl != null) {
                tw.this.ckl.setIsMute(z);
            }
        }
    }

    public tw(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        super(fxnVar);
    }

    private boolean ax() {
        return jz.rb(this.kg);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public boolean bh() {
        return ax();
    }

    public FrameLayout ggo() {
        com.bytedance.sdk.openadsdk.component.reward.view.gff gffVar = this.ckl;
        if (gffVar != null) {
            return gffVar.getVideoContainer();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public kg.fxn hm() {
        return new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.kg.tw.1
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg.fxn
            public void fxn(boolean z) {
                if (tw.this.ckl != null) {
                    tw.this.ckl.setIsMute(z);
                }
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public boolean rb() {
        return ax();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void sg() {
        this.bh.hm(8);
        this.bh.kg(8);
        if (this.kg.qn() == 2) {
            this.tw.fxn(false);
            this.tw.gff(false);
            this.tw.hm(false);
            this.bh.bh(8);
            return;
        }
        this.tw.fxn(this.kg.ly());
        this.tw.gff(ax());
        this.tw.hm(ax());
        if (ax()) {
            this.bh.bh(8);
        } else {
            this.tw.rb();
            this.bh.bh(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.kg
    public void fxn(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.view.gff gffVar = new com.bytedance.sdk.openadsdk.component.reward.view.gff(this.fxn.zk, this.dgx);
        this.ckl = gffVar;
        gffVar.setDownloadListener(this.mvp);
        com.bytedance.sdk.openadsdk.component.reward.view.gff gffVar2 = this.ckl;
        jz jzVar = this.kg;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        gffVar2.fxn(jzVar, fxnVar.fe, fxnVar.fqt, this.gff, this.hm);
        frameLayout.addView(this.ckl.getInteractionStyleRootView());
    }

    public static boolean fxn(jz jzVar) {
        return (jzVar.xap() || jzVar.tj() == 100.0f) ? false : true;
    }
}
