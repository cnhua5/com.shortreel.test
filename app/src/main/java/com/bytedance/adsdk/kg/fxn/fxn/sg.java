package com.bytedance.adsdk.kg.fxn.fxn;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.kg.fxn.kg.fxn;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class sg implements dgx, rb, fxn.InterfaceC0131fxn {
    private final boolean bh;
    private final com.bytedance.adsdk.kg.jq dgx;
    float fxn;
    private final Paint gff;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> hie;
    private final com.bytedance.adsdk.kg.gff.gff.fxn hm;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> jq;
    private final Path kg;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> mvp;
    private final String rb;
    private com.bytedance.adsdk.kg.fxn.kg.gff rlu;

    /* renamed from: sg, reason: collision with root package name */
    private final List<rlu> f19876sg;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> tw;

    public sg(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.gff.kg.ckl cklVar) {
        Path path = new Path();
        this.kg = path;
        this.gff = new com.bytedance.adsdk.kg.fxn.fxn(1);
        this.f19876sg = new ArrayList();
        this.hm = fxnVar;
        this.rb = cklVar.fxn();
        this.bh = cklVar.rb();
        this.dgx = jqVar;
        if (fxnVar.hie() != null) {
            com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn = fxnVar.hie().fxn().fxn();
            this.mvp = fxnVarFxn;
            fxnVarFxn.fxn(this);
            fxnVar.fxn(this.mvp);
        }
        if (fxnVar.dgx() != null) {
            this.rlu = new com.bytedance.adsdk.kg.fxn.kg.gff(this, fxnVar, fxnVar.dgx());
        }
        if (cklVar.kg() == null || cklVar.gff() == null) {
            this.tw = null;
            this.jq = null;
            return;
        }
        path.setFillType(cklVar.hm());
        com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVarFxn2 = cklVar.kg().fxn();
        this.tw = fxnVarFxn2;
        fxnVarFxn2.fxn(this);
        fxnVar.fxn(fxnVarFxn2);
        com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVarFxn3 = cklVar.gff().fxn();
        this.jq = fxnVarFxn3;
        fxnVarFxn3.fxn(this);
        fxnVar.fxn(fxnVarFxn3);
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        this.dgx.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.gff
    public void fxn(List<gff> list, List<gff> list2) {
        for (int i = 0; i < list2.size(); i++) {
            gff gffVar = list2.get(i);
            if (gffVar instanceof rlu) {
                this.f19876sg.add((rlu) gffVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(Canvas canvas, Matrix matrix, int i) {
        if (this.bh) {
            return;
        }
        com.bytedance.adsdk.kg.rb.fxn("FillContent#draw");
        this.gff.setColor((com.bytedance.adsdk.kg.bh.rb.fxn((int) ((((i / 255.0f) * this.jq.sg().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((com.bytedance.adsdk.kg.fxn.kg.kg) this.tw).jq() & ViewCompat.MEASURED_SIZE_MASK));
        com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> fxnVar = this.hie;
        if (fxnVar != null) {
            this.gff.setColorFilter(fxnVar.sg());
        }
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVar2 = this.mvp;
        if (fxnVar2 != null) {
            float fFloatValue = fxnVar2.sg().floatValue();
            if (fFloatValue == 0.0f) {
                this.gff.setMaskFilter(null);
            } else if (fFloatValue != this.fxn) {
                this.gff.setMaskFilter(this.hm.kg(fFloatValue));
            }
            this.fxn = fFloatValue;
        }
        com.bytedance.adsdk.kg.fxn.kg.gff gffVar = this.rlu;
        if (gffVar != null) {
            gffVar.fxn(this.gff);
        }
        this.kg.reset();
        for (int i2 = 0; i2 < this.f19876sg.size(); i2++) {
            this.kg.addPath(this.f19876sg.get(i2).hm(), matrix);
        }
        canvas.drawPath(this.kg, this.gff);
        com.bytedance.adsdk.kg.rb.kg("FillContent#draw");
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(RectF rectF, Matrix matrix, boolean z) {
        this.kg.reset();
        for (int i = 0; i < this.f19876sg.size(); i++) {
            this.kg.addPath(this.f19876sg.get(i).hm(), matrix);
        }
        this.kg.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }
}
