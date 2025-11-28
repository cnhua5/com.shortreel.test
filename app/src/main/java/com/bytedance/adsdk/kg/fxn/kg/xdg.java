package com.bytedance.adsdk.kg.fxn.kg;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.bytedance.adsdk.kg.fxn.kg.fxn;

/* loaded from: classes3.dex */
public class xdg {
    private fxn<PointF, PointF> bh;
    private hm dgx;
    private final Matrix fxn = new Matrix();
    private final Matrix gff;
    private fxn<Integer, Integer> hie;
    private final Matrix hm;
    private fxn<Float, Float> jq;
    private final Matrix kg;
    private hm mvp;
    private final float[] rb;
    private fxn<?, Float> rlu;

    /* renamed from: sg */
    private fxn<?, PointF> f19884sg;
    private fxn<com.bytedance.adsdk.kg.sg.gff, com.bytedance.adsdk.kg.sg.gff> tw;
    private fxn<?, Float> zu;

    public xdg(com.bytedance.adsdk.kg.gff.fxn.mvp mvpVar) {
        this.bh = mvpVar.fxn() == null ? null : mvpVar.fxn().fxn();
        this.f19884sg = mvpVar.kg() == null ? null : mvpVar.kg().fxn();
        this.tw = mvpVar.gff() == null ? null : mvpVar.gff().fxn();
        this.jq = mvpVar.hm() == null ? null : mvpVar.hm().fxn();
        hm hmVar = mvpVar.tw() == null ? null : (hm) mvpVar.tw().fxn();
        this.dgx = hmVar;
        if (hmVar != null) {
            this.kg = new Matrix();
            this.gff = new Matrix();
            this.hm = new Matrix();
            this.rb = new float[9];
        } else {
            this.kg = null;
            this.gff = null;
            this.hm = null;
            this.rb = null;
        }
        this.mvp = mvpVar.jq() == null ? null : (hm) mvpVar.jq().fxn();
        if (mvpVar.rb() != null) {
            this.hie = mvpVar.rb().fxn();
        }
        if (mvpVar.bh() != null) {
            this.rlu = mvpVar.bh().fxn();
        } else {
            this.rlu = null;
        }
        if (mvpVar.sg() != null) {
            this.zu = mvpVar.sg().fxn();
        } else {
            this.zu = null;
        }
    }

    private void rb() {
        for (int i = 0; i < 9; i++) {
            this.rb[i] = 0.0f;
        }
    }

    public void fxn(com.bytedance.adsdk.kg.gff.gff.fxn fxnVar) {
        fxnVar.fxn(this.hie);
        fxnVar.fxn(this.rlu);
        fxnVar.fxn(this.zu);
        fxnVar.fxn(this.bh);
        fxnVar.fxn(this.f19884sg);
        fxnVar.fxn(this.tw);
        fxnVar.fxn(this.jq);
        fxnVar.fxn(this.dgx);
        fxnVar.fxn(this.mvp);
    }

    public fxn<?, Float> gff() {
        return this.zu;
    }

    public Matrix hm() {
        PointF pointFSg;
        PointF pointFSg2;
        this.fxn.reset();
        fxn<?, PointF> fxnVar = this.f19884sg;
        if (fxnVar != null && (pointFSg2 = fxnVar.sg()) != null) {
            float f = pointFSg2.x;
            if (f != 0.0f || pointFSg2.y != 0.0f) {
                this.fxn.preTranslate(f, pointFSg2.y);
            }
        }
        fxn<Float, Float> fxnVar2 = this.jq;
        if (fxnVar2 != null) {
            float fFloatValue = fxnVar2 instanceof rmu ? fxnVar2.sg().floatValue() : ((hm) fxnVar2).jq();
            if (fFloatValue != 0.0f) {
                this.fxn.preRotate(fFloatValue);
            }
        }
        if (this.dgx != null) {
            float fCos = this.mvp == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.jq()) + 90.0f));
            float fSin = this.mvp == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.jq()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.jq()));
            rb();
            float[] fArr = this.rb;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.kg.setValues(fArr);
            rb();
            float[] fArr2 = this.rb;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.gff.setValues(fArr2);
            rb();
            float[] fArr3 = this.rb;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.hm.setValues(fArr3);
            this.gff.preConcat(this.kg);
            this.hm.preConcat(this.gff);
            this.fxn.preConcat(this.hm);
        }
        fxn<com.bytedance.adsdk.kg.sg.gff, com.bytedance.adsdk.kg.sg.gff> fxnVar3 = this.tw;
        if (fxnVar3 != null) {
            com.bytedance.adsdk.kg.sg.gff gffVarSg = fxnVar3.sg();
            if (gffVarSg.fxn() != 1.0f || gffVarSg.kg() != 1.0f) {
                this.fxn.preScale(gffVarSg.fxn(), gffVarSg.kg());
            }
        }
        fxn<PointF, PointF> fxnVar4 = this.bh;
        if (fxnVar4 != null && (((pointFSg = fxnVar4.sg()) != null && pointFSg.x != 0.0f) || pointFSg.y != 0.0f)) {
            this.fxn.preTranslate(-pointFSg.x, -pointFSg.y);
        }
        return this.fxn;
    }

    public fxn<?, Float> kg() {
        return this.rlu;
    }

    public Matrix kg(float f) {
        fxn<?, PointF> fxnVar = this.f19884sg;
        PointF pointFSg = fxnVar == null ? null : fxnVar.sg();
        fxn<com.bytedance.adsdk.kg.sg.gff, com.bytedance.adsdk.kg.sg.gff> fxnVar2 = this.tw;
        com.bytedance.adsdk.kg.sg.gff gffVarSg = fxnVar2 == null ? null : fxnVar2.sg();
        this.fxn.reset();
        if (pointFSg != null) {
            this.fxn.preTranslate(pointFSg.x * f, pointFSg.y * f);
        }
        if (gffVarSg != null) {
            double d = f;
            this.fxn.preScale((float) Math.pow(gffVarSg.fxn(), d), (float) Math.pow(gffVarSg.kg(), d));
        }
        fxn<Float, Float> fxnVar3 = this.jq;
        if (fxnVar3 != null) {
            float fFloatValue = fxnVar3.sg().floatValue();
            fxn<PointF, PointF> fxnVar4 = this.bh;
            PointF pointFSg2 = fxnVar4 != null ? fxnVar4.sg() : null;
            this.fxn.preRotate(fFloatValue * f, pointFSg2 == null ? 0.0f : pointFSg2.x, pointFSg2 != null ? pointFSg2.y : 0.0f);
        }
        return this.fxn;
    }

    public void fxn(fxn.InterfaceC0131fxn interfaceC0131fxn) {
        fxn<Integer, Integer> fxnVar = this.hie;
        if (fxnVar != null) {
            fxnVar.fxn(interfaceC0131fxn);
        }
        fxn<?, Float> fxnVar2 = this.rlu;
        if (fxnVar2 != null) {
            fxnVar2.fxn(interfaceC0131fxn);
        }
        fxn<?, Float> fxnVar3 = this.zu;
        if (fxnVar3 != null) {
            fxnVar3.fxn(interfaceC0131fxn);
        }
        fxn<PointF, PointF> fxnVar4 = this.bh;
        if (fxnVar4 != null) {
            fxnVar4.fxn(interfaceC0131fxn);
        }
        fxn<?, PointF> fxnVar5 = this.f19884sg;
        if (fxnVar5 != null) {
            fxnVar5.fxn(interfaceC0131fxn);
        }
        fxn<com.bytedance.adsdk.kg.sg.gff, com.bytedance.adsdk.kg.sg.gff> fxnVar6 = this.tw;
        if (fxnVar6 != null) {
            fxnVar6.fxn(interfaceC0131fxn);
        }
        fxn<Float, Float> fxnVar7 = this.jq;
        if (fxnVar7 != null) {
            fxnVar7.fxn(interfaceC0131fxn);
        }
        hm hmVar = this.dgx;
        if (hmVar != null) {
            hmVar.fxn(interfaceC0131fxn);
        }
        hm hmVar2 = this.mvp;
        if (hmVar2 != null) {
            hmVar2.fxn(interfaceC0131fxn);
        }
    }

    public void fxn(float f) {
        fxn<Integer, Integer> fxnVar = this.hie;
        if (fxnVar != null) {
            fxnVar.fxn(f);
        }
        fxn<?, Float> fxnVar2 = this.rlu;
        if (fxnVar2 != null) {
            fxnVar2.fxn(f);
        }
        fxn<?, Float> fxnVar3 = this.zu;
        if (fxnVar3 != null) {
            fxnVar3.fxn(f);
        }
        fxn<PointF, PointF> fxnVar4 = this.bh;
        if (fxnVar4 != null) {
            fxnVar4.fxn(f);
        }
        fxn<?, PointF> fxnVar5 = this.f19884sg;
        if (fxnVar5 != null) {
            fxnVar5.fxn(f);
        }
        fxn<com.bytedance.adsdk.kg.sg.gff, com.bytedance.adsdk.kg.sg.gff> fxnVar6 = this.tw;
        if (fxnVar6 != null) {
            fxnVar6.fxn(f);
        }
        fxn<Float, Float> fxnVar7 = this.jq;
        if (fxnVar7 != null) {
            fxnVar7.fxn(f);
        }
        hm hmVar = this.dgx;
        if (hmVar != null) {
            hmVar.fxn(f);
        }
        hm hmVar2 = this.mvp;
        if (hmVar2 != null) {
            hmVar2.fxn(f);
        }
    }

    public fxn<?, Integer> fxn() {
        return this.hie;
    }
}
