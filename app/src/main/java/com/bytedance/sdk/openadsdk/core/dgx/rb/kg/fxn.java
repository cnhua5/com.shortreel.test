package com.bytedance.sdk.openadsdk.core.dgx.rb.kg;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes4.dex */
public class fxn extends com.bytedance.adsdk.ugeno.hm.hm.gff {
    private String dgx;

    public fxn(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.hm.gff
    public boolean fxn(Object... objArr) {
        com.bytedance.adsdk.ugeno.kg.gff gffVar;
        com.bytedance.adsdk.ugeno.kg.gff gffVarKg;
        Map<String, String> map = this.rb;
        if (map != null && map.size() > 0) {
            String str = this.rb.get("id");
            this.dgx = this.rb.get("state");
            if (TextUtils.isEmpty(str) || (gffVarKg = (gffVar = this.kg).kg(gffVar)) == null) {
                return false;
            }
            com.bytedance.adsdk.ugeno.kg.gff gffVarHm = gffVarKg.hm(str);
            if (gffVarHm instanceof com.bytedance.sdk.openadsdk.core.dgx.kg.fxn.fxn) {
                ((com.bytedance.sdk.openadsdk.core.dgx.kg.fxn.fxn) gffVarHm).fxn(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.dgx.rb.kg.fxn.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (!TextUtils.equals(fxn.this.dgx, "complete") || ((com.bytedance.adsdk.ugeno.hm.hm.gff) fxn.this).fxn == null) {
                            return;
                        }
                        ((com.bytedance.adsdk.ugeno.hm.hm.gff) fxn.this).fxn.fxn(((com.bytedance.adsdk.ugeno.hm.hm.gff) fxn.this).kg, ((com.bytedance.adsdk.ugeno.hm.hm.gff) fxn.this).bh, ((com.bytedance.adsdk.ugeno.hm.hm.gff) fxn.this).gff.kg());
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        if (!TextUtils.equals(fxn.this.dgx, "start") || ((com.bytedance.adsdk.ugeno.hm.hm.gff) fxn.this).fxn == null) {
                            return;
                        }
                        ((com.bytedance.adsdk.ugeno.hm.hm.gff) fxn.this).fxn.fxn(((com.bytedance.adsdk.ugeno.hm.hm.gff) fxn.this).kg, ((com.bytedance.adsdk.ugeno.hm.hm.gff) fxn.this).bh, ((com.bytedance.adsdk.ugeno.hm.hm.gff) fxn.this).gff.kg());
                    }
                });
            }
        }
        return false;
    }
}
