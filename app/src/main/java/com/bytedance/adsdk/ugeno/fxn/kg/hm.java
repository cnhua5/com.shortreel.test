package com.bytedance.adsdk.ugeno.fxn.kg;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.fxn.rb;
import com.bytedance.adsdk.ugeno.sg.tw;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class hm extends fxn {
    private List<Keyframe> tw;

    /* renamed from: com.bytedance.adsdk.ugeno.fxn.kg.hm$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] fxn;

        static {
            int[] iArr = new int[rb.values().length];
            fxn = iArr;
            try {
                iArr[rb.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                fxn[rb.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public hm(Context context, com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, Map<Float, String> map) {
        super(context, gffVar, str, map);
        this.tw = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg.fxn
    public TypeEvaluator bh() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg.fxn
    public void fxn(float f, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 2) {
                return;
            }
            float fOptDouble = (float) jSONArray.optDouble(0);
            float fOptDouble2 = (float) jSONArray.optDouble(1);
            if (this.hm == rb.TRANSLATE) {
                fOptDouble = tw.fxn(this.fxn, fOptDouble);
                fOptDouble2 = tw.fxn(this.fxn, fOptDouble2);
            }
            this.rb.add(Keyframe.ofFloat(f, fOptDouble));
            this.tw.add(Keyframe.ofFloat(f, fOptDouble2));
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg.fxn
    public void kg() {
        Keyframe keyframeOfFloat;
        Keyframe keyframeOfFloat2;
        int i = AnonymousClass1.fxn[this.hm.ordinal()];
        if (i == 1) {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.f19925sg.ckl());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.f19925sg.xdg());
        } else if (i != 2) {
            keyframeOfFloat = null;
            keyframeOfFloat2 = null;
        } else {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.f19925sg.rmu());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.f19925sg.je());
        }
        if (keyframeOfFloat != null) {
            this.rb.add(keyframeOfFloat);
        }
        if (keyframeOfFloat2 != null) {
            this.tw.add(keyframeOfFloat2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg.fxn
    public List<PropertyValuesHolder> rb() {
        String strKg = this.hm.kg();
        hm();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strKg + "X", (Keyframe[]) this.rb.toArray(new Keyframe[0]));
        this.bh.add(propertyValuesHolderOfKeyframe);
        PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe(strKg + "Y", (Keyframe[]) this.tw.toArray(new Keyframe[0]));
        this.bh.add(propertyValuesHolderOfKeyframe2);
        TypeEvaluator typeEvaluatorBh = bh();
        if (typeEvaluatorBh != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorBh);
            propertyValuesHolderOfKeyframe2.setEvaluator(typeEvaluatorBh);
        }
        return this.bh;
    }
}
