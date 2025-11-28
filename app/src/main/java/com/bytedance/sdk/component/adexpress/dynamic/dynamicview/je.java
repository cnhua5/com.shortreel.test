package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.ColorInt;

/* loaded from: classes3.dex */
public class je extends bh {
    public kg fxn;

    public je(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public kg fxn(Bitmap bitmap) {
        fxn fxnVar = new fxn(bitmap, this.fxn);
        this.fxn = fxnVar;
        return fxnVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public GradientDrawable getDrawable() {
        kg kgVar = new kg();
        this.fxn = kgVar;
        return kgVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        return super.jq();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public GradientDrawable fxn(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        kg kgVar = new kg(orientation, iArr);
        this.fxn = kgVar;
        return kgVar;
    }
}
