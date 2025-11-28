package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bh.dx;
import com.bytedance.sdk.component.adexpress.bh.iwp;
import com.bytedance.sdk.component.adexpress.bh.ud;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class bh extends rmu<com.bytedance.sdk.component.adexpress.bh.bh> {
    public bh(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar, int i, int i2, int i3, JSONObject jSONObject) {
        super(context, rbVar, sgVar);
        this.kg = context;
        this.hm = sgVar;
        this.gff = rbVar;
        fxn(i, i2, i3, jSONObject, sgVar);
    }

    private void fxn(int i, int i2, int i3, JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        this.fxn = new com.bytedance.sdk.component.adexpress.bh.bh(this.kg, i, i2, i3, jSONObject);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.kg, 300.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.kg, sgVar.np() > 0 ? sgVar.np() : com.bytedance.sdk.component.adexpress.hm.kg() ? 0 : 120);
        this.fxn.setLayoutParams(layoutParams);
        this.fxn.setClipChildren(false);
        this.fxn.setSlideText(this.hm.kwc());
        iwp iwpVar = this.fxn;
        if (iwpVar instanceof com.bytedance.sdk.component.adexpress.bh.bh) {
            ((com.bytedance.sdk.component.adexpress.bh.bh) iwpVar).setShakeText(this.hm.fe());
            final dx shakeView = ((com.bytedance.sdk.component.adexpress.bh.bh) this.fxn).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new ud.fxn() { // from class: com.bytedance.sdk.component.adexpress.dynamic.gff.bh.1
                });
                shakeView.setOnClickListener((View.OnClickListener) this.gff.getDynamicClickListener());
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.rmu
    public void hm() {
    }
}
