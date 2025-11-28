package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.camera.video.AudioStats;

/* loaded from: classes3.dex */
public class fxn implements sg {
    private com.bytedance.sdk.component.adexpress.bh.kg fxn;

    public fxn(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        double dQn = sgVar.qn();
        dQn = dQn == AudioStats.AUDIO_AMPLITUDE_NONE ? 1.0d : dQn;
        double dGaw = sgVar.gaw();
        int dynamicWidth = (int) (rbVar.getDynamicWidth() * 0.32d * dQn);
        int dynamicWidth2 = (int) (rbVar.getDynamicWidth() * 0.32d * (dGaw != AudioStats.AUDIO_AMPLITUDE_NONE ? dGaw : 1.0d));
        this.fxn = new com.bytedance.sdk.component.adexpress.bh.kg(context, dynamicWidth, dynamicWidth2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicWidth, dynamicWidth2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, sgVar.zz() - 7);
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, sgVar.uws() - 3);
        this.fxn.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void fxn() {
        this.fxn.fxn();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public ViewGroup gff() {
        return this.fxn;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void kg() {
        this.fxn.kg();
    }
}
