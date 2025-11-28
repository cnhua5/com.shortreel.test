package com.bytedance.sdk.openadsdk.core.dgx.kg;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class rb extends com.bytedance.adsdk.ugeno.kg.gff<FrameLayout> {
    public rb(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    /* renamed from: gff, reason: merged with bridge method [inline-methods] */
    public FrameLayout fxn() {
        FrameLayout frameLayout = new FrameLayout(this.kg);
        com.bytedance.sdk.openadsdk.core.model.kg kgVar = new com.bytedance.sdk.openadsdk.core.model.kg();
        kgVar.fxn(true);
        PAGLogoView pAGLogoView = new PAGLogoView(this.kg);
        pAGLogoView.initData(kgVar);
        frameLayout.addView(pAGLogoView);
        return frameLayout;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException {
        super.kg();
    }
}
