package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bh.ums;

/* loaded from: classes3.dex */
public class xdg implements sg {
    private ums fxn;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb gff;
    private com.bytedance.sdk.component.adexpress.dynamic.hm.sg hm;
    private Context kg;

    public xdg(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        this.kg = context;
        this.gff = rbVar;
        this.hm = sgVar;
        hm();
    }

    private void hm() {
        this.fxn = new ums(this.kg);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.kg, 120.0f));
        layoutParams.gravity = 17;
        this.fxn.setLayoutParams(layoutParams);
        this.fxn.setClipChildren(false);
        this.fxn.setGuideText(this.hm.kwc());
        com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar = this.gff;
        if (rbVar != null) {
            this.fxn.setOnClickListener((View.OnClickListener) rbVar.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void fxn() {
        ums umsVar = this.fxn;
        if (umsVar != null) {
            umsVar.fxn();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public ViewGroup gff() {
        return this.fxn;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void kg() {
        ums umsVar = this.fxn;
        if (umsVar != null) {
            umsVar.kg();
        }
    }
}
