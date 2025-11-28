package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.component.utils.zn;

/* loaded from: classes3.dex */
public class dgx implements sg<ViewGroup> {
    private final com.bytedance.sdk.component.adexpress.bh.hie fxn;
    private final FrameLayout kg;

    public dgx(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar, String str, String str2) {
        com.bytedance.sdk.component.adexpress.bh.hie hieVar = new com.bytedance.sdk.component.adexpress.bh.hie(context);
        this.fxn = hieVar;
        hieVar.setImageLottieTosPath(str);
        FrameLayout frameLayout = new FrameLayout(context);
        this.kg = frameLayout;
        frameLayout.addView(hieVar, new FrameLayout.LayoutParams(-2, -2));
        double dQn = sgVar.qn();
        dQn = dQn == AudioStats.AUDIO_AMPLITUDE_NONE ? 1.0d : dQn;
        double dGaw = sgVar.gaw();
        double d = dGaw != AudioStats.AUDIO_AMPLITUDE_NONE ? dGaw : 1.0d;
        if ("22".equals(str2)) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, 250.0f));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, 120.0f);
            frameLayout.setLayoutParams(layoutParams);
            return;
        }
        if (!"20".equals(str2)) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (rbVar.getDynamicWidth() * 0.32d * dQn), (int) (rbVar.getDynamicWidth() * 0.32d * d));
            layoutParams2.gravity = 17;
            frameLayout.setLayoutParams(layoutParams2);
        } else {
            fxn(context, frameLayout, sgVar);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 81;
            layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(context, sgVar.np() > 0 ? sgVar.np() : com.bytedance.sdk.component.adexpress.hm.kg() ? 0 : 120);
            frameLayout.setLayoutParams(layoutParams3);
            frameLayout.setClipChildren(false);
        }
    }

    private void fxn(Context context, FrameLayout frameLayout, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, -zn.fxn(context, 5.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(context.getString(jz.kg(context, "tt_splash_brush_mask_title")));
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f);
        TextView textView2 = new TextView(context);
        textView2.setId(2097610738);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, zn.fxn(context, 5.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setText(context.getString(jz.kg(context, "tt_splash_brush_mask_hint")));
        if (sgVar != null && !TextUtils.isEmpty(sgVar.kwc())) {
            textView2.setText(sgVar.kwc());
        }
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        frameLayout.addView(linearLayout);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public ViewGroup gff() {
        return this.kg;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void kg() {
        this.fxn.bh();
        ViewParent parent = this.kg.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.kg);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void fxn() {
        this.fxn.tw();
    }
}
