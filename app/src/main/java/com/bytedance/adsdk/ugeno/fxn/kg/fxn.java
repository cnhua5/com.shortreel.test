package com.bytedance.adsdk.ugeno.fxn.kg;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.fxn.rb;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public abstract class fxn {
    protected Context fxn;
    protected Map<Float, String> gff;
    protected rb hm;
    protected String kg;

    /* renamed from: sg, reason: collision with root package name */
    protected com.bytedance.adsdk.ugeno.kg.gff f19925sg;
    protected List<PropertyValuesHolder> bh = new ArrayList();
    protected List<Keyframe> rb = new ArrayList();

    public fxn(Context context, com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, Map<Float, String> map) {
        this.fxn = context;
        this.kg = str;
        this.gff = map;
        this.hm = rb.fxn(this.kg);
        this.f19925sg = gffVar;
    }

    public abstract TypeEvaluator bh();

    public abstract void fxn(float f, String str);

    public boolean fxn() {
        Map<Float, String> map = this.gff;
        if (map == null || map.size() <= 0) {
            return false;
        }
        return this.gff.containsKey(Float.valueOf(0.0f));
    }

    public void gff() {
        Map<Float, String> map = this.gff;
        if (map == null || map.size() <= 0) {
            return;
        }
        Map<Float, String> map2 = this.gff;
        if (map2 instanceof TreeMap) {
            Float f = (Float) ((TreeMap) map2).lastKey();
            if (f.floatValue() != 100.0f) {
                fxn(100.0f, this.gff.get(f));
            }
        }
    }

    public void hm() {
        Map<Float, String> map = this.gff;
        if (map == null || map.size() <= 0) {
            return;
        }
        if (!fxn()) {
            kg();
        }
        for (Map.Entry<Float, String> entry : this.gff.entrySet()) {
            if (entry != null) {
                fxn(entry.getKey().floatValue() / 100.0f, entry.getValue());
            }
        }
        gff();
    }

    public abstract void kg();

    public List<PropertyValuesHolder> rb() {
        String strKg = this.hm.kg();
        hm();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strKg, (Keyframe[]) this.rb.toArray(new Keyframe[0]));
        TypeEvaluator typeEvaluatorBh = bh();
        if (typeEvaluatorBh != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorBh);
        }
        this.bh.add(propertyValuesHolderOfKeyframe);
        return this.bh;
    }
}
