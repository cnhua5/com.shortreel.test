package com.bytedance.adsdk.ugeno.fxn;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.bytedance.adsdk.ugeno.fxn.fxn.fxn;
import com.bytedance.adsdk.ugeno.fxn.gff;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class fxn extends AnimatorListenerAdapter {
    private int bh = 1;
    private com.bytedance.adsdk.ugeno.kg.gff fxn;
    private ValueAnimator gff;
    private Context hm;
    private kg jq;
    private gff kg;
    private int rb;

    /* renamed from: sg, reason: collision with root package name */
    private com.bytedance.adsdk.ugeno.fxn.fxn.fxn f19920sg;
    private String tw;

    public fxn(Context context, com.bytedance.adsdk.ugeno.kg.gff gffVar, gff gffVar2) {
        this.fxn = gffVar;
        this.kg = gffVar2;
        this.hm = context;
    }

    public void fxn() {
        ValueAnimator valueAnimator = this.gff;
        if (valueAnimator == null || this.bh == 0 || this.rb == Integer.MIN_VALUE) {
            return;
        }
        valueAnimator.start();
    }

    public void gff() {
        ValueAnimator valueAnimator = this.gff;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public ValueAnimator hm() {
        String key;
        com.bytedance.adsdk.ugeno.fxn.kg.fxn gffVar;
        gff gffVar2 = this.kg;
        if (gffVar2 == null || this.fxn == null) {
            return null;
        }
        Map<String, TreeMap<Float, String>> mapKg = gffVar2.kg();
        ArrayList arrayList = new ArrayList();
        if (mapKg != null && !mapKg.isEmpty()) {
            for (Map.Entry<String, TreeMap<Float, String>> entry : mapKg.entrySet()) {
                if (entry != null) {
                    key = entry.getKey();
                    String strGff = rb.fxn(key).gff();
                    strGff.getClass();
                    switch (strGff) {
                        case "int":
                            gffVar = new com.bytedance.adsdk.ugeno.fxn.kg.gff(this.hm, this.fxn, key, entry.getValue());
                            break;
                        case "float":
                            gffVar = new com.bytedance.adsdk.ugeno.fxn.kg.kg(this.hm, this.fxn, key, entry.getValue());
                            break;
                        case "point":
                            gffVar = new com.bytedance.adsdk.ugeno.fxn.kg.hm(this.hm, this.fxn, key, entry.getValue());
                            break;
                        default:
                            gffVar = null;
                            break;
                    }
                    if (gffVar != null) {
                        arrayList.addAll(gffVar.rb());
                    }
                }
            }
        }
        JSONObject jSONObjectFxn = this.kg.fxn();
        if (jSONObjectFxn != null) {
            com.bytedance.adsdk.ugeno.fxn.fxn.fxn fxnVarFxn = fxn.C0135fxn.fxn(this.fxn, jSONObjectFxn);
            this.f19920sg = fxnVarFxn;
            if (fxnVarFxn != null) {
                arrayList.addAll(fxnVarFxn.gff());
            }
        }
        final View viewDgx = this.fxn.dgx();
        if (viewDgx == null) {
            return null;
        }
        final gff.fxn fxnVarSg = this.kg.sg();
        if (fxnVarSg != null) {
            viewDgx.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.fxn.fxn.1
                @Override // java.lang.Runnable
                public void run() {
                    int width = viewDgx.getWidth();
                    int height = viewDgx.getHeight();
                    viewDgx.setPivotX(hm.fxn(fxnVarSg.fxn, width));
                    viewDgx.setPivotY(hm.fxn(fxnVarSg.kg, height));
                }
            });
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(viewDgx, (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[0]));
        this.rb = hm.fxn(this.kg.hm());
        objectAnimatorOfPropertyValuesHolder.setDuration(this.kg.gff());
        int i = this.rb;
        if (i != Integer.MIN_VALUE) {
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(i);
        }
        this.bh = this.kg.hie();
        this.tw = this.kg.jq();
        objectAnimatorOfPropertyValuesHolder.setStartDelay(this.kg.bh());
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(hm.fxn(this.kg.rb()));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(hm.kg(this.kg.tw()));
        objectAnimatorOfPropertyValuesHolder.addListener(this);
        this.gff = objectAnimatorOfPropertyValuesHolder;
        return objectAnimatorOfPropertyValuesHolder;
    }

    public void kg() {
        ValueAnimator valueAnimator = this.gff;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        kg kgVar = this.jq;
        if (kgVar != null) {
            kgVar.kg();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        kg kgVar = this.jq;
        if (kgVar != null) {
            kgVar.fxn();
        }
    }

    public String rb() {
        return this.tw;
    }

    public void kg(Canvas canvas) {
        com.bytedance.adsdk.ugeno.fxn.fxn.fxn fxnVar = this.f19920sg;
        if (fxnVar != null) {
            fxnVar.kg(canvas);
        }
    }

    public void fxn(kg kgVar) {
        this.jq = kgVar;
    }

    public void fxn(Canvas canvas) {
        com.bytedance.adsdk.ugeno.fxn.fxn.fxn fxnVar = this.f19920sg;
        if (fxnVar != null) {
            fxnVar.fxn(canvas);
        }
    }

    public void fxn(int i, int i2) {
        com.bytedance.adsdk.ugeno.fxn.fxn.fxn fxnVar = this.f19920sg;
        if (fxnVar != null) {
            fxnVar.fxn(i, i2);
        }
    }
}
