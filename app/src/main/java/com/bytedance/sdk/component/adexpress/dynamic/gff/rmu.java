package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bh.iwp;

/* loaded from: classes3.dex */
public class rmu<E extends iwp> implements sg<E> {
    protected iwp fxn;
    protected com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb gff;
    protected com.bytedance.sdk.component.adexpress.dynamic.hm.sg hm;
    protected Context kg;
    protected int rb;

    public rmu(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar, int i) {
        this.rb = i;
        this.kg = context;
        this.gff = rbVar;
        this.hm = sgVar;
        hm();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void fxn() {
        this.fxn.fxn();
    }

    public void hm() {
        this.fxn = new iwp(this.kg, this.hm.ei());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.kg, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.kg, 100 - this.rb);
        this.fxn.setLayoutParams(layoutParams);
        try {
            this.fxn.setGuideText(this.hm.kwc());
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void kg() {
        this.fxn.kg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    /* renamed from: rb, reason: merged with bridge method [inline-methods] */
    public E gff() {
        return (E) this.fxn;
    }

    public rmu(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        this(context, rbVar, sgVar, 0);
    }
}
