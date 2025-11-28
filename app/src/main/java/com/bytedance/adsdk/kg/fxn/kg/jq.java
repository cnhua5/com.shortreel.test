package com.bytedance.adsdk.kg.fxn.kg;

import android.graphics.Path;
import android.graphics.PointF;

/* loaded from: classes3.dex */
public class jq extends com.bytedance.adsdk.kg.sg.fxn<PointF> {
    private final com.bytedance.adsdk.kg.sg.fxn<PointF> dgx;
    private Path hie;

    public jq(com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.sg.fxn<PointF> fxnVar) {
        super(sgVar, fxnVar.fxn, fxnVar.kg, fxnVar.gff, fxnVar.hm, fxnVar.rb, fxnVar.bh, fxnVar.f19906sg);
        this.dgx = fxnVar;
        fxn();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void fxn() {
        T t;
        T t2;
        T t3 = this.kg;
        boolean z = (t3 == 0 || (t2 = this.fxn) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.fxn;
        if (t4 == 0 || (t = this.kg) == 0 || z) {
            return;
        }
        com.bytedance.adsdk.kg.sg.fxn<PointF> fxnVar = this.dgx;
        this.hie = com.bytedance.adsdk.kg.bh.bh.fxn((PointF) t4, (PointF) t, fxnVar.tw, fxnVar.jq);
    }

    public Path kg() {
        return this.hie;
    }
}
