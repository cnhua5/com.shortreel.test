package com.bytedance.sdk.component.adexpress.dynamic.animation.fxn;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class ckl extends hm {
    public ckl(View view, com.bytedance.sdk.component.adexpress.dynamic.hm.fxn fxnVar) {
        super(view, fxnVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.fxn.hm
    public List<ObjectAnimator> fxn() {
        float f;
        float fFxn = com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.kg.bh());
        float fFxn2 = com.bytedance.sdk.component.adexpress.hm.sg.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), this.kg.sg());
        float f2 = 0.0f;
        if ("reverse".equals(this.kg.xdg())) {
            f = fFxn2;
            fFxn2 = 0.0f;
            f2 = fFxn;
            fFxn = 0.0f;
        } else {
            f = 0.0f;
        }
        if (com.bytedance.sdk.component.adexpress.hm.kg.fxn(this.gff.getContext())) {
            fFxn = -fFxn;
            f2 = -f2;
        }
        this.gff.setTranslationX(fFxn);
        this.gff.setTranslationY(fFxn2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.gff, "translationX", fFxn, f2).setDuration((int) (this.kg.hie() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.gff, "translationY", fFxn2, f).setDuration((int) (this.kg.hie() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(fxn(duration));
        arrayList.add(fxn(duration2));
        return arrayList;
    }
}
