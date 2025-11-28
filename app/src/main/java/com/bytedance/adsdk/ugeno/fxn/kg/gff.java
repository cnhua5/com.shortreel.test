package com.bytedance.adsdk.ugeno.fxn.kg;

import android.animation.ArgbEvaluator;
import android.animation.IntEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.fxn.rb;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public class gff extends fxn {
    public gff(Context context, com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, TreeMap<Float, String> treeMap) {
        super(context, gffVar, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg.fxn
    public TypeEvaluator bh() {
        return this.hm == rb.BACKGROUND_COLOR ? new ArgbEvaluator() : new IntEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg.fxn
    public void fxn(float f, String str) {
        this.rb.add(this.hm == rb.BACKGROUND_COLOR ? Keyframe.ofInt(f, com.bytedance.adsdk.ugeno.sg.fxn.fxn(str)) : Keyframe.ofInt(f, com.bytedance.adsdk.ugeno.sg.gff.fxn(str, 0)));
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg.fxn
    public void kg() {
        if (this.hm == rb.BACKGROUND_COLOR) {
            this.rb.add(Keyframe.ofInt(0.0f, this.f19925sg.wc()));
        }
    }
}
