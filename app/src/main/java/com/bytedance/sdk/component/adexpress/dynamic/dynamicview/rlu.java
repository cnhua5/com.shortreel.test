package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class rlu extends bh {
    public rlu(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        TextView textView = new TextView(context);
        this.ckl = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(this.ckl, getWidgetLayoutParams());
    }

    private boolean fxn() {
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.mvp.kg) && this.mvp.kg.contains("adx:")) || com.bytedance.sdk.component.adexpress.dynamic.rb.dgx.kg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb
    public void bh() {
        com.bytedance.sdk.component.adexpress.kg.rlu renderRequest = this.zu.getRenderRequest();
        if (renderRequest == null || !TextUtils.isEmpty(renderRequest.mve())) {
            super.bh();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f19960sg, this.tw);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0080  */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean jq() {
        /*
            r4 = this;
            super.jq()
            android.view.View r0 = r4.ckl
            com.bytedance.sdk.component.adexpress.dynamic.hm.sg r1 = r4.mvp
            int r1 = r1.tw()
            r0.setTextAlignment(r1)
            android.view.View r0 = r4.ckl
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.bytedance.sdk.component.adexpress.dynamic.hm.sg r1 = r4.mvp
            int r1 = r1.sg()
            r0.setTextColor(r1)
            android.view.View r0 = r4.ckl
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.bytedance.sdk.component.adexpress.dynamic.hm.sg r1 = r4.mvp
            float r1 = r1.rb()
            r0.setTextSize(r1)
            boolean r0 = com.bytedance.sdk.component.adexpress.hm.kg()
            if (r0 == 0) goto L8a
            android.view.View r0 = r4.ckl
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            r0.setIncludeFontPadding(r1)
            android.view.View r0 = r4.ckl
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.content.Context r2 = com.bytedance.sdk.component.adexpress.hm.fxn()
            int r3 = r4.tw
            float r3 = (float) r3
            int r2 = com.bytedance.sdk.component.adexpress.hm.sg.kg(r2, r3)
            com.bytedance.sdk.component.adexpress.dynamic.hm.sg r3 = r4.mvp
            int r3 = r3.kg()
            int r2 = r2 - r3
            com.bytedance.sdk.component.adexpress.dynamic.hm.sg r3 = r4.mvp
            int r3 = r3.fxn()
            int r2 = r2 - r3
            float r2 = (float) r2
            r3 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 - r3
            com.bytedance.sdk.component.adexpress.dynamic.hm.sg r3 = r4.mvp
            float r3 = r3.rb()
            float r2 = java.lang.Math.min(r2, r3)
            r0.setTextSize(r2)
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView r0 = r4.zu
            if (r0 == 0) goto L80
            com.bytedance.sdk.component.adexpress.kg.rlu r0 = r0.getRenderRequest()
            if (r0 == 0) goto L80
            java.lang.String r0 = r0.zn()
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L80
            android.view.View r2 = r4.ckl
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2.setText(r0)
            goto L82
        L80:
            r1 = 8
        L82:
            android.view.View r0 = r4.ckl
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setVisibility(r1)
            goto Lc4
        L8a:
            boolean r0 = r4.fxn()
            if (r0 == 0) goto Lb2
            boolean r0 = com.bytedance.sdk.component.adexpress.dynamic.rb.dgx.kg()
            if (r0 == 0) goto La2
            android.view.View r0 = r4.ckl
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = com.bytedance.sdk.component.adexpress.dynamic.rb.dgx.fxn()
            r0.setText(r1)
            goto Lc4
        La2:
            android.view.View r0 = r4.ckl
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.bytedance.sdk.component.adexpress.dynamic.hm.sg r1 = r4.mvp
            java.lang.String r1 = r1.kg
            java.lang.String r1 = com.bytedance.sdk.component.adexpress.dynamic.rb.dgx.fxn(r1)
            r0.setText(r1)
            goto Lc4
        Lb2:
            android.view.View r0 = r4.ckl
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "tt_logo_cn"
            int r1 = com.bytedance.sdk.component.utils.jz.kg(r1, r2)
            r0.setText(r1)
        Lc4:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rlu.jq():boolean");
    }
}
