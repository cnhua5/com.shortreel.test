package com.bytedance.sdk.openadsdk.core.dgx.rb.fxn;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.hm.bh;
import com.bytedance.adsdk.ugeno.kg.gff;
import java.util.Map;

/* loaded from: classes4.dex */
public class fxn extends com.bytedance.adsdk.ugeno.hm.kg.fxn {
    public fxn(gff gffVar, String str, bh.fxn fxnVar) {
        super(gffVar, str, fxnVar);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.kg.fxn
    public void fxn() {
        gff gffVar;
        gff gffVarKg;
        Map<String, String> map = this.bh;
        if (map == null || map.isEmpty()) {
            return;
        }
        String str = this.bh.get("id");
        if (TextUtils.isEmpty(str) || (gffVarKg = (gffVar = this.gff).kg(gffVar)) == null) {
            return;
        }
        gff gffVarHm = gffVarKg.hm(str);
        if (gffVarHm instanceof com.bytedance.sdk.openadsdk.core.dgx.kg.fxn.fxn) {
            com.bytedance.sdk.openadsdk.core.dgx.kg.fxn.fxn fxnVar = (com.bytedance.sdk.openadsdk.core.dgx.kg.fxn.fxn) gffVarHm;
            fxnVar.hm();
            fxnVar.fxn(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.dgx.rb.fxn.fxn.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    fxn.this.gff();
                }
            });
        }
    }

    @Override // com.bytedance.adsdk.ugeno.hm.kg.fxn
    public void kg() {
    }
}
