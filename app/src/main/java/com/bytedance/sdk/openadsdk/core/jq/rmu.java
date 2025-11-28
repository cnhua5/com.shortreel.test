package com.bytedance.sdk.openadsdk.core.jq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class rmu extends fxn {
    private FrameLayout fxn;
    private dx rlu;
    private FrameLayout zu;

    public rmu(@NonNull Context context) {
        super(context);
        this.kg = context;
    }

    private void gff() {
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(this.kg);
        this.fxn = gffVar;
        addView(gffVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar2 = new com.bytedance.sdk.openadsdk.core.bh.gff(this.kg);
        this.zu = gffVar2;
        this.fxn.addView(gffVar2, new FrameLayout.LayoutParams(-1, -1));
        this.zu.removeAllViews();
    }

    private void kg() {
        this.f20122sg = wc.kg(this.kg, this.rlu.getExpectExpressWidth());
        this.tw = wc.kg(this.kg, this.rlu.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.f20122sg, this.tw);
        }
        layoutParams.width = this.f20122sg;
        layoutParams.height = this.tw;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        this.gff.fa();
        gff();
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, dx dxVar, ViewGroup viewGroup) {
        if (jzVar == null) {
            return;
        }
        setBackgroundColor(-1);
        this.gff = jzVar;
        this.rlu = dxVar;
        if (jzVar.md() == 7) {
            this.bh = "rewarded_video";
        } else {
            this.bh = "fullscreen_interstitial_ad";
        }
        kg();
        if (com.bytedance.sdk.openadsdk.core.model.dx.gff(jzVar)) {
            this.rlu.addView(this, new ViewGroup.LayoutParams(-1, -1));
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.rlu.addView(this, layoutParams);
        }
        int i = com.bytedance.sdk.openadsdk.utils.xdg.jv;
        View viewFindViewById = viewGroup.findViewById(i);
        if (viewFindViewById != null) {
            Object tag = viewFindViewById.getTag(i);
            if (tag instanceof String) {
                String str = (String) tag;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.je.kg.kg().fxn(str, viewFindViewById);
            }
        }
    }

    public View getBackupContainerBackgroundView() {
        return this.fxn;
    }

    public FrameLayout getVideoContainer() {
        return this.zu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.fxn
    public void fxn(View view, int i, com.bytedance.sdk.openadsdk.core.model.xdg xdgVar) {
        dx dxVar = this.rlu;
        if (dxVar != null) {
            dxVar.fxn(view, i, xdgVar);
        }
    }
}
