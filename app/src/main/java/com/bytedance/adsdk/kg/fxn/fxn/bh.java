package com.bytedance.adsdk.kg.fxn.fxn;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.kg.fxn.kg.fxn;
import com.bytedance.adsdk.kg.gff.kg.ud;
import java.util.List;

/* loaded from: classes3.dex */
public class bh implements dgx, rlu, fxn.InterfaceC0131fxn {
    private final com.bytedance.adsdk.kg.gff.kg.kg bh;
    private final com.bytedance.adsdk.kg.jq gff;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, PointF> hm;
    private final String kg;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, PointF> rb;
    private boolean tw;
    private final Path fxn = new Path();

    /* renamed from: sg, reason: collision with root package name */
    private final kg f19869sg = new kg();

    public bh(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.gff.kg.kg kgVar) {
        this.kg = kgVar.fxn();
        this.gff = jqVar;
        com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> fxnVarFxn = kgVar.gff().fxn();
        this.hm = fxnVarFxn;
        com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> fxnVarFxn2 = kgVar.kg().fxn();
        this.rb = fxnVarFxn2;
        this.bh = kgVar;
        fxnVar.fxn(fxnVarFxn);
        fxnVar.fxn(fxnVarFxn2);
        fxnVarFxn.fxn(this);
        fxnVarFxn2.fxn(this);
    }

    private void kg() {
        this.tw = false;
        this.gff.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        kg();
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rlu
    public Path hm() {
        if (this.tw) {
            return this.fxn;
        }
        this.fxn.reset();
        if (this.bh.rb()) {
            this.tw = true;
            return this.fxn;
        }
        PointF pointFSg = this.hm.sg();
        float f = pointFSg.x / 2.0f;
        float f2 = pointFSg.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.fxn.reset();
        if (this.bh.hm()) {
            float f5 = -f2;
            this.fxn.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.fxn.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.fxn.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.fxn.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.fxn.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.fxn.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.fxn.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.fxn.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.fxn.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.fxn.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFSg2 = this.rb.sg();
        this.fxn.offset(pointFSg2.x, pointFSg2.y);
        this.fxn.close();
        this.f19869sg.fxn(this.fxn);
        this.tw = true;
        return this.fxn;
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.gff
    public void fxn(List<gff> list, List<gff> list2) {
        for (int i = 0; i < list.size(); i++) {
            gff gffVar = list.get(i);
            if (gffVar instanceof ums) {
                ums umsVar = (ums) gffVar;
                if (umsVar.kg() == ud.fxn.SIMULTANEOUSLY) {
                    this.f19869sg.fxn(umsVar);
                    umsVar.fxn(this);
                }
            }
        }
    }
}
