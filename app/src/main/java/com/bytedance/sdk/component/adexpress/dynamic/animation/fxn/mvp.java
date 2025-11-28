package com.bytedance.sdk.component.adexpress.dynamic.animation.fxn;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class mvp extends hm {
    public mvp(View view, com.bytedance.sdk.component.adexpress.dynamic.hm.fxn fxnVar) {
        super(view, fxnVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.fxn.hm
    @SuppressLint({"ObjectAnimatorBinding"})
    public List<ObjectAnimator> fxn() {
        int i;
        int i2;
        this.gff.setTag(2097610711, Integer.valueOf(this.kg.hm()));
        View view = this.gff;
        if (view == null || !com.bytedance.sdk.component.adexpress.hm.kg.fxn(view.getContext())) {
            i = 0;
            i2 = 1;
        } else {
            i2 = 0;
            i = 1;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.gff, "shineValue", i, i2).setDuration((int) (this.kg.hie() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(fxn(duration));
        return arrayList;
    }
}
