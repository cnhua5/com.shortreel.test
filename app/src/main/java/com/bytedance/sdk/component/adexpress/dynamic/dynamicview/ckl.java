package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public class ckl extends bh {
    String fxn;
    com.bytedance.sdk.component.adexpress.dynamic.hm.tw kg;

    public ckl(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar, String str) {
        super(context, dynamicRootView, twVar);
        this.fxn = str;
        this.kg = twVar;
        com.bytedance.sdk.component.adexpress.bh.hie lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private com.bytedance.sdk.component.adexpress.bh.hie getLottieView() {
        com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar = this.rlu;
        if (twVar == null || twVar.hie() == null || this.dgx == null || TextUtils.isEmpty(this.fxn)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVarRb = this.rlu.hie().rb();
        String strVts = bhVarRb != null ? bhVarRb.vts() : "";
        if (TextUtils.isEmpty(strVts)) {
            return null;
        }
        String str = this.fxn + "static/lotties/" + strVts + ".json";
        com.bytedance.sdk.component.adexpress.bh.hie hieVar = new com.bytedance.sdk.component.adexpress.bh.hie(this.dgx);
        hieVar.setImageLottieTosPath(str);
        hieVar.tw();
        return hieVar;
    }
}
