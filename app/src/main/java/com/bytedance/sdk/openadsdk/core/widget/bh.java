package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class bh extends com.bytedance.sdk.openadsdk.core.bh.hm {
    private float fxn;
    private int kg;

    public bh(Context context) {
        super(context);
        this.fxn = 2.25f;
        this.kg = 12;
        fxn();
    }

    private void fxn() {
        setBackground(hm.fxn());
        setImageResource(jz.hm(getContext(), "tt_close_btn"));
        int iKg = wc.kg(getContext(), this.fxn);
        setPadding(iKg, iKg, iKg, iKg);
        setScaleType(ImageView.ScaleType.FIT_XY);
    }

    public static com.bytedance.sdk.openadsdk.core.bh.hm kg(Context context) {
        return new bh(context, 28, 5.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bh.hm, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            int iKg = wc.kg(getContext(), this.kg);
            layoutParams.width = iKg;
            layoutParams.height = iKg;
        }
        super.setLayoutParams(layoutParams);
    }

    public bh(Context context, int i, float f) {
        super(context);
        this.fxn = f;
        this.kg = i;
        fxn();
    }

    public static com.bytedance.sdk.openadsdk.core.bh.hm fxn(Context context) {
        return new bh(context);
    }
}
