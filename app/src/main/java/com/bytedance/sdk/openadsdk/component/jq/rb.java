package com.bytedance.sdk.openadsdk.component.jq;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.jq.rb;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.xdg;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class rb extends gff {
    fxn rlu;

    public interface fxn {
        void fxn(View view, int i);
    }

    public rb(Context context, jz jzVar) {
        super(context);
        fxn(context, jzVar);
    }

    private void fxn(Context context, jz jzVar) {
        com.bytedance.sdk.openadsdk.core.jq.rb rbVar = new com.bytedance.sdk.openadsdk.core.jq.rb(context);
        com.bytedance.sdk.openadsdk.core.jq.hm.fxn().gff(rbVar);
        rbVar.fxn(jzVar, new rb.kg() { // from class: com.bytedance.sdk.openadsdk.component.jq.rb.1
            @Override // com.bytedance.sdk.openadsdk.core.jq.rb.kg
            public void fxn(int i, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.rb.kg
            public void kg() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.rb.kg
            public View fxn() {
                return rb.this;
            }

            @Override // com.bytedance.sdk.openadsdk.core.jq.rb.kg
            public void fxn(View view, int i) {
                fxn fxnVar = rb.this.rlu;
                if (fxnVar != null) {
                    fxnVar.fxn(view, i);
                }
            }
        }, "open_ad");
        addView(rbVar, new ViewGroup.LayoutParams(-1, -1));
        rbVar.dx();
        int iKg = wc.kg(context, 9.0f);
        int iKg2 = wc.kg(context, 10.0f);
        this.hm = PAGLogoView.createPAGLogoViewByMaterial(context, jzVar);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, wc.kg(context, 14.0f));
        layoutParams.leftMargin = iKg2;
        layoutParams.bottomMargin = iKg2;
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        addView(this.hm, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.gff gffVar = new com.bytedance.sdk.openadsdk.core.widget.gff(context);
        this.mvp = gffVar;
        gffVar.setPadding(iKg, 0, iKg, 0);
        this.mvp.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(wc.kg(context, 32.0f), wc.kg(context, 14.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, iKg2, iKg2);
        addView(this.mvp, layoutParams2);
        View view = this.tw;
        if (view != null) {
            addView(view);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public com.bytedance.sdk.openadsdk.core.bh.hm getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public com.bytedance.sdk.openadsdk.core.bh.tw getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public xdg getScoreBar() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public View getUserInfo() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.rlu = null;
    }

    public void setRenderListener(fxn fxnVar) {
        this.rlu = fxnVar;
    }
}
