package com.bytedance.sdk.openadsdk.component.reward.view;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes4.dex */
public class jq extends com.bytedance.sdk.openadsdk.core.bh.gff {
    private final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxn;

    public jq(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        super(fxnVar.kee);
        this.fxn = fxnVar;
        if (fxnVar.gs != null || Build.VERSION.SDK_INT < 35) {
            return;
        }
        setFitsSystemWindows(true);
    }

    public void fxn(com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar) {
        RFEndCardBackUpLayout rFEndCardBackUpLayoutTw;
        kgVar.fxn(this);
        if (this.fxn.fxn != 1 && (rFEndCardBackUpLayoutTw = kgVar.tw()) != null) {
            addView(rFEndCardBackUpLayoutTw, new FrameLayout.LayoutParams(-1, -1));
        }
        fxn(kgVar.jq(), this);
        fxn(kgVar.hie(), this);
    }

    private void fxn(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
