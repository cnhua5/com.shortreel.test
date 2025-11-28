package com.bytedance.adsdk.kg.rb;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
class dx {
    private static final Interpolator fxn = new LinearInterpolator();
    private static SparseArray<WeakReference<Interpolator>> kg;

    private static SparseArray<WeakReference<Interpolator>> fxn() {
        if (kg == null) {
            kg = new SparseArray<>();
        }
        return kg;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0265 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0278  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static <T> com.bytedance.adsdk.kg.sg.fxn<T> kg(com.bytedance.adsdk.kg.sg r24, android.util.JsonReader r25, float r26, com.bytedance.adsdk.kg.rb.ei<T> r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.kg.rb.dx.kg(com.bytedance.adsdk.kg.sg, android.util.JsonReader, float, com.bytedance.adsdk.kg.rb.ei):com.bytedance.adsdk.kg.sg.fxn");
    }

    private static WeakReference<Interpolator> fxn(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (dx.class) {
            weakReference = fxn().get(i);
        }
        return weakReference;
    }

    private static void fxn(int i, WeakReference<Interpolator> weakReference) {
        synchronized (dx.class) {
            kg.put(i, weakReference);
        }
    }

    public static <T> com.bytedance.adsdk.kg.sg.fxn<T> fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar, float f, ei<T> eiVar, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return kg(sgVar, jsonReader, f, eiVar);
        }
        if (z) {
            return fxn(sgVar, jsonReader, f, eiVar);
        }
        return fxn(jsonReader, f, eiVar);
    }

    private static <T> com.bytedance.adsdk.kg.sg.fxn<T> fxn(com.bytedance.adsdk.kg.sg sgVar, JsonReader jsonReader, float f, ei<T> eiVar) throws IOException {
        Interpolator interpolatorFxn;
        jsonReader.beginObject();
        PointF pointFKg = null;
        T tKg = null;
        T tKg2 = null;
        PointF pointFKg2 = null;
        PointF pointFKg3 = null;
        float fNextDouble = 0.0f;
        boolean z = false;
        PointF pointFKg4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "e":
                    tKg = eiVar.kg(jsonReader, f);
                    break;
                case "h":
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case "i":
                    pointFKg4 = ud.kg(jsonReader, 1.0f);
                    break;
                case "o":
                    pointFKg = ud.kg(jsonReader, 1.0f);
                    break;
                case "s":
                    tKg2 = eiVar.kg(jsonReader, f);
                    break;
                case "t":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "ti":
                    pointFKg3 = ud.kg(jsonReader, f);
                    break;
                case "to":
                    pointFKg2 = ud.kg(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (!z) {
            if (pointFKg != null && pointFKg4 != null) {
                interpolatorFxn = fxn(pointFKg, pointFKg4);
            }
            com.bytedance.adsdk.kg.sg.fxn<T> fxnVar = new com.bytedance.adsdk.kg.sg.fxn<>(sgVar, tKg2, tKg, interpolatorFxn, fNextDouble, null);
            fxnVar.tw = pointFKg2;
            fxnVar.jq = pointFKg3;
            return fxnVar;
        }
        tKg = tKg2;
        interpolatorFxn = fxn;
        com.bytedance.adsdk.kg.sg.fxn<T> fxnVar2 = new com.bytedance.adsdk.kg.sg.fxn<>(sgVar, tKg2, tKg, interpolatorFxn, fNextDouble, null);
        fxnVar2.tw = pointFKg2;
        fxnVar2.jq = pointFKg3;
        return fxnVar2;
    }

    private static Interpolator fxn(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = com.bytedance.adsdk.kg.bh.rb.kg(pointF.x, -1.0f, 1.0f);
        pointF.y = com.bytedance.adsdk.kg.bh.rb.kg(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.bytedance.adsdk.kg.bh.rb.kg(pointF2.x, -1.0f, 1.0f);
        float fKg = com.bytedance.adsdk.kg.bh.rb.kg(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fKg;
        int iFxn = com.bytedance.adsdk.kg.bh.bh.fxn(pointF.x, pointF.y, pointF2.x, fKg);
        WeakReference<Interpolator> weakReferenceFxn = com.bytedance.adsdk.kg.rb.fxn() ? null : fxn(iFxn);
        Interpolator interpolator = weakReferenceFxn != null ? weakReferenceFxn.get() : null;
        if (weakReferenceFxn != null && interpolator != null) {
            return interpolator;
        }
        try {
            linearInterpolator = com.bytedance.adsdk.kg.rmu.fxn(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                linearInterpolator = com.bytedance.adsdk.kg.rmu.fxn(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
            } else {
                linearInterpolator = new LinearInterpolator();
            }
        }
        if (!com.bytedance.adsdk.kg.rb.fxn()) {
            try {
                fxn(iFxn, (WeakReference<Interpolator>) new WeakReference(linearInterpolator));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return linearInterpolator;
    }

    private static <T> com.bytedance.adsdk.kg.sg.fxn<T> fxn(JsonReader jsonReader, float f, ei<T> eiVar) throws IOException {
        return new com.bytedance.adsdk.kg.sg.fxn<>(eiVar.kg(jsonReader, f));
    }
}
