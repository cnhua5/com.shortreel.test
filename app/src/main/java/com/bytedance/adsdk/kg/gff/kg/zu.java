package com.bytedance.adsdk.kg.gff.kg;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class zu {
    private final List<com.bytedance.adsdk.kg.gff.fxn> fxn;
    private boolean gff;
    private PointF kg;

    public zu(PointF pointF, boolean z, List<com.bytedance.adsdk.kg.gff.fxn> list) {
        this.kg = pointF;
        this.gff = z;
        this.fxn = new ArrayList(list);
    }

    public void fxn(float f, float f2) {
        if (this.kg == null) {
            this.kg = new PointF();
        }
        this.kg.set(f, f2);
    }

    public List<com.bytedance.adsdk.kg.gff.fxn> gff() {
        return this.fxn;
    }

    public boolean kg() {
        return this.gff;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.fxn.size() + "closed=" + this.gff + AbstractJsonLexerKt.END_OBJ;
    }

    public PointF fxn() {
        return this.kg;
    }

    public zu() {
        this.fxn = new ArrayList();
    }

    public void fxn(boolean z) {
        this.gff = z;
    }

    public void fxn(zu zuVar, zu zuVar2, float f) {
        if (this.kg == null) {
            this.kg = new PointF();
        }
        this.gff = zuVar.kg() || zuVar2.kg();
        if (zuVar.gff().size() != zuVar2.gff().size()) {
            zuVar.gff().size();
            zuVar2.gff().size();
        }
        int iMin = Math.min(zuVar.gff().size(), zuVar2.gff().size());
        if (this.fxn.size() < iMin) {
            for (int size = this.fxn.size(); size < iMin; size++) {
                this.fxn.add(new com.bytedance.adsdk.kg.gff.fxn());
            }
        } else if (this.fxn.size() > iMin) {
            for (int size2 = this.fxn.size() - 1; size2 >= iMin; size2--) {
                List<com.bytedance.adsdk.kg.gff.fxn> list = this.fxn;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFFxn = zuVar.fxn();
        PointF pointFFxn2 = zuVar2.fxn();
        fxn(com.bytedance.adsdk.kg.bh.rb.fxn(pointFFxn.x, pointFFxn2.x, f), com.bytedance.adsdk.kg.bh.rb.fxn(pointFFxn.y, pointFFxn2.y, f));
        for (int size3 = this.fxn.size() - 1; size3 >= 0; size3--) {
            com.bytedance.adsdk.kg.gff.fxn fxnVar = zuVar.gff().get(size3);
            com.bytedance.adsdk.kg.gff.fxn fxnVar2 = zuVar2.gff().get(size3);
            PointF pointFFxn3 = fxnVar.fxn();
            PointF pointFKg = fxnVar.kg();
            PointF pointFGff = fxnVar.gff();
            PointF pointFFxn4 = fxnVar2.fxn();
            PointF pointFKg2 = fxnVar2.kg();
            PointF pointFGff2 = fxnVar2.gff();
            this.fxn.get(size3).fxn(com.bytedance.adsdk.kg.bh.rb.fxn(pointFFxn3.x, pointFFxn4.x, f), com.bytedance.adsdk.kg.bh.rb.fxn(pointFFxn3.y, pointFFxn4.y, f));
            this.fxn.get(size3).kg(com.bytedance.adsdk.kg.bh.rb.fxn(pointFKg.x, pointFKg2.x, f), com.bytedance.adsdk.kg.bh.rb.fxn(pointFKg.y, pointFKg2.y, f));
            this.fxn.get(size3).gff(com.bytedance.adsdk.kg.bh.rb.fxn(pointFGff.x, pointFGff2.x, f), com.bytedance.adsdk.kg.bh.rb.fxn(pointFGff.y, pointFGff2.y, f));
        }
    }
}
