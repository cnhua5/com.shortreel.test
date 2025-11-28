package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bh.ud;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ckl implements sg<com.bytedance.sdk.component.adexpress.bh.ud> {
    private int bh;
    private com.bytedance.sdk.component.adexpress.bh.ud fxn;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb gff;
    private com.bytedance.sdk.component.adexpress.dynamic.hm.sg hm;
    private JSONObject jq;
    private Context kg;
    private String rb;

    /* renamed from: sg, reason: collision with root package name */
    private int f19963sg;
    private int tw;

    public ckl(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar, String str, int i, int i2, int i3, JSONObject jSONObject) {
        this.kg = context;
        this.gff = rbVar;
        this.hm = sgVar;
        this.rb = str;
        this.bh = i;
        this.f19963sg = i2;
        this.tw = i3;
        this.jq = jSONObject;
        rb();
    }

    private void rb() {
        final com.bytedance.sdk.component.adexpress.dynamic.bh.fxn dynamicClickListener = this.gff.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 1);
        } catch (Throwable unused) {
        }
        if ("16".equals(this.rb)) {
            Context context = this.kg;
            com.bytedance.sdk.component.adexpress.bh.ud udVar = new com.bytedance.sdk.component.adexpress.bh.ud(context, com.bytedance.sdk.component.adexpress.gff.fxn.tw(context), this.bh, this.f19963sg, this.tw, this.jq);
            this.fxn = udVar;
            if (udVar.getShakeLayout() != null) {
                this.fxn.getShakeLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
        } else {
            Context context2 = this.kg;
            this.fxn = new com.bytedance.sdk.component.adexpress.bh.ud(context2, com.bytedance.sdk.component.adexpress.gff.fxn.sg(context2), this.bh, this.f19963sg, this.tw, this.jq);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.fxn.setGravity(17);
        layoutParams.gravity = 17;
        this.fxn.setLayoutParams(layoutParams);
        this.fxn.setTranslationY(com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.kg, this.hm.vts()));
        this.fxn.setShakeText(this.hm.kwc());
        this.fxn.setClipChildren(false);
        this.fxn.setOnShakeViewListener(new ud.fxn() { // from class: com.bytedance.sdk.component.adexpress.dynamic.gff.ckl.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void fxn() {
        this.fxn.fxn();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    /* renamed from: hm, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.adexpress.bh.ud gff() {
        return this.fxn;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void kg() {
        this.fxn.clearAnimation();
    }
}
