package com.bytedance.sdk.openadsdk.gff;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class sg extends LinearLayout {
    private final FilterWord fxn;
    private final hie gff;
    private tw kg;

    public sg(Context context, FilterWord filterWord, hie hieVar) {
        super(context);
        setOrientation(1);
        this.fxn = filterWord;
        this.gff = hieVar;
        fxn();
    }

    private void fxn() {
        gff();
        kg();
    }

    private void gff() {
        String name = this.fxn.getName();
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = wc.kg(getContext(), 12.0f);
        layoutParams.gravity = 17;
        twVar.setGravity(17);
        twVar.setText(name);
        twVar.setTextColor(Color.argb(85, 22, 24, 35));
        twVar.setTextSize(this.gff.jq() ? 14 : 10);
        addView(twVar, layoutParams);
    }

    private void kg() {
        this.kg = new tw(getContext(), this.gff);
        new LinearLayout.LayoutParams(-1, -2);
        this.kg.fxn(this.fxn.getOptions());
        addView(this.kg);
    }
}
