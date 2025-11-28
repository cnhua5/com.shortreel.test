package com.bytedance.adsdk.kg.fxn.kg;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes3.dex */
public class dgx extends sg<PointF> {
    private final PointF hm;

    public dgx(List<com.bytedance.adsdk.kg.sg.fxn<PointF>> list) {
        super(list);
        this.hm = new PointF();
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn
    /* renamed from: kg, reason: merged with bridge method [inline-methods] */
    public PointF fxn(com.bytedance.adsdk.kg.sg.fxn<PointF> fxnVar, float f) {
        return fxn(fxnVar, f, f, f);
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn
    /* renamed from: kg, reason: merged with bridge method [inline-methods] */
    public PointF fxn(com.bytedance.adsdk.kg.sg.fxn<PointF> fxnVar, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2 = fxnVar.fxn;
        if (pointF2 == null || (pointF = fxnVar.kg) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF3 = pointF2;
        PointF pointF4 = pointF;
        if (this.gff != null) {
            fxnVar.f19906sg.getClass();
            hm();
            tw();
            throw null;
        }
        PointF pointF5 = this.hm;
        float f4 = pointF3.x;
        float f5 = f4 + (f2 * (pointF4.x - f4));
        float f6 = pointF3.y;
        pointF5.set(f5, f6 + (f3 * (pointF4.y - f6)));
        return this.hm;
    }
}
