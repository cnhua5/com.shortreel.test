package com.bytedance.adsdk.kg.fxn.fxn;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.bytedance.adsdk.kg.fxn.kg.fxn;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class fxn implements dgx, rb, fxn.InterfaceC0131fxn {
    private com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> ckl;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> dgx;
    protected final com.bytedance.adsdk.kg.gff.gff.fxn fxn;
    float gff;
    private final float[] hie;
    final Paint kg;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Integer> mvp;
    private final List<com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float>> rlu;
    private com.bytedance.adsdk.kg.fxn.kg.gff rmu;
    private final com.bytedance.adsdk.kg.jq tw;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> xdg;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> zu;
    private final PathMeasure hm = new PathMeasure();
    private final Path rb = new Path();
    private final Path bh = new Path();

    /* renamed from: sg, reason: collision with root package name */
    private final RectF f19872sg = new RectF();
    private final List<C0130fxn> jq = new ArrayList();

    /* renamed from: com.bytedance.adsdk.kg.fxn.fxn.fxn$fxn, reason: collision with other inner class name */
    public static final class C0130fxn {
        private final List<rlu> fxn;
        private final ums kg;

        private C0130fxn(ums umsVar) {
            this.fxn = new ArrayList();
            this.kg = umsVar;
        }
    }

    public fxn(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, Paint.Cap cap, Paint.Join join, float f, com.bytedance.adsdk.kg.gff.fxn.hm hmVar, com.bytedance.adsdk.kg.gff.fxn.kg kgVar, List<com.bytedance.adsdk.kg.gff.fxn.kg> list, com.bytedance.adsdk.kg.gff.fxn.kg kgVar2) {
        com.bytedance.adsdk.kg.fxn.fxn fxnVar2 = new com.bytedance.adsdk.kg.fxn.fxn(1);
        this.kg = fxnVar2;
        this.gff = 0.0f;
        this.tw = jqVar;
        this.fxn = fxnVar;
        fxnVar2.setStyle(Paint.Style.STROKE);
        fxnVar2.setStrokeCap(cap);
        fxnVar2.setStrokeJoin(join);
        fxnVar2.setStrokeMiter(f);
        this.mvp = hmVar.fxn();
        this.dgx = kgVar.fxn();
        if (kgVar2 == null) {
            this.zu = null;
        } else {
            this.zu = kgVar2.fxn();
        }
        this.rlu = new ArrayList(list.size());
        this.hie = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.rlu.add(list.get(i).fxn());
        }
        fxnVar.fxn(this.mvp);
        fxnVar.fxn(this.dgx);
        for (int i2 = 0; i2 < this.rlu.size(); i2++) {
            fxnVar.fxn(this.rlu.get(i2));
        }
        com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> fxnVar3 = this.zu;
        if (fxnVar3 != null) {
            fxnVar.fxn(fxnVar3);
        }
        this.mvp.fxn(this);
        this.dgx.fxn(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.rlu.get(i3).fxn(this);
        }
        com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> fxnVar4 = this.zu;
        if (fxnVar4 != null) {
            fxnVar4.fxn(this);
        }
        if (fxnVar.hie() != null) {
            com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn = fxnVar.hie().fxn().fxn();
            this.xdg = fxnVarFxn;
            fxnVarFxn.fxn(this);
            fxnVar.fxn(this.xdg);
        }
        if (fxnVar.dgx() != null) {
            this.rmu = new com.bytedance.adsdk.kg.fxn.kg.gff(this, fxnVar, fxnVar.dgx());
        }
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        this.tw.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.bytedance.adsdk.kg.fxn.fxn.gff
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(java.util.List<com.bytedance.adsdk.kg.fxn.fxn.gff> r8, java.util.List<com.bytedance.adsdk.kg.fxn.fxn.gff> r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L22
            java.lang.Object r3 = r8.get(r0)
            com.bytedance.adsdk.kg.fxn.fxn.gff r3 = (com.bytedance.adsdk.kg.fxn.fxn.gff) r3
            boolean r4 = r3 instanceof com.bytedance.adsdk.kg.fxn.fxn.ums
            if (r4 == 0) goto L1f
            com.bytedance.adsdk.kg.fxn.fxn.ums r3 = (com.bytedance.adsdk.kg.fxn.fxn.ums) r3
            com.bytedance.adsdk.kg.gff.kg.ud$fxn r4 = r3.kg()
            com.bytedance.adsdk.kg.gff.kg.ud$fxn r5 = com.bytedance.adsdk.kg.gff.kg.ud.fxn.INDIVIDUALLY
            if (r4 != r5) goto L1f
            r2 = r3
        L1f:
            int r0 = r0 + (-1)
            goto L8
        L22:
            if (r2 == 0) goto L27
            r2.fxn(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
            r0 = r1
        L2e:
            if (r8 < 0) goto L6c
            java.lang.Object r3 = r9.get(r8)
            com.bytedance.adsdk.kg.fxn.fxn.gff r3 = (com.bytedance.adsdk.kg.fxn.fxn.gff) r3
            boolean r4 = r3 instanceof com.bytedance.adsdk.kg.fxn.fxn.ums
            if (r4 == 0) goto L55
            r4 = r3
            com.bytedance.adsdk.kg.fxn.fxn.ums r4 = (com.bytedance.adsdk.kg.fxn.fxn.ums) r4
            com.bytedance.adsdk.kg.gff.kg.ud$fxn r5 = r4.kg()
            com.bytedance.adsdk.kg.gff.kg.ud$fxn r6 = com.bytedance.adsdk.kg.gff.kg.ud.fxn.INDIVIDUALLY
            if (r5 != r6) goto L55
            if (r0 == 0) goto L4c
            java.util.List<com.bytedance.adsdk.kg.fxn.fxn.fxn$fxn> r3 = r7.jq
            r3.add(r0)
        L4c:
            com.bytedance.adsdk.kg.fxn.fxn.fxn$fxn r0 = new com.bytedance.adsdk.kg.fxn.fxn.fxn$fxn
            r0.<init>(r4)
            r4.fxn(r7)
            goto L69
        L55:
            boolean r4 = r3 instanceof com.bytedance.adsdk.kg.fxn.fxn.rlu
            if (r4 == 0) goto L69
            if (r0 != 0) goto L60
            com.bytedance.adsdk.kg.fxn.fxn.fxn$fxn r0 = new com.bytedance.adsdk.kg.fxn.fxn.fxn$fxn
            r0.<init>(r2)
        L60:
            java.util.List r4 = com.bytedance.adsdk.kg.fxn.fxn.fxn.C0130fxn.fxn(r0)
            com.bytedance.adsdk.kg.fxn.fxn.rlu r3 = (com.bytedance.adsdk.kg.fxn.fxn.rlu) r3
            r4.add(r3)
        L69:
            int r8 = r8 + (-1)
            goto L2e
        L6c:
            if (r0 == 0) goto L73
            java.util.List<com.bytedance.adsdk.kg.fxn.fxn.fxn$fxn> r8 = r7.jq
            r8.add(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.kg.fxn.fxn.fxn.fxn(java.util.List, java.util.List):void");
    }

    public void fxn(Canvas canvas, Matrix matrix, int i) {
        com.bytedance.adsdk.kg.rb.fxn("StrokeContent#draw");
        if (com.bytedance.adsdk.kg.bh.bh.kg(matrix)) {
            com.bytedance.adsdk.kg.rb.kg("StrokeContent#draw");
            return;
        }
        this.kg.setAlpha(com.bytedance.adsdk.kg.bh.rb.fxn((int) ((((i / 255.0f) * ((com.bytedance.adsdk.kg.fxn.kg.bh) this.mvp).jq()) / 100.0f) * 255.0f), 0, 255));
        this.kg.setStrokeWidth(((com.bytedance.adsdk.kg.fxn.kg.hm) this.dgx).jq() * com.bytedance.adsdk.kg.bh.bh.fxn(matrix));
        if (this.kg.getStrokeWidth() <= 0.0f) {
            com.bytedance.adsdk.kg.rb.kg("StrokeContent#draw");
            return;
        }
        fxn(matrix);
        com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> fxnVar = this.ckl;
        if (fxnVar != null) {
            this.kg.setColorFilter(fxnVar.sg());
        }
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVar2 = this.xdg;
        if (fxnVar2 != null) {
            float fFloatValue = fxnVar2.sg().floatValue();
            if (fFloatValue == 0.0f) {
                this.kg.setMaskFilter(null);
            } else if (fFloatValue != this.gff) {
                this.kg.setMaskFilter(this.fxn.kg(fFloatValue));
            }
            this.gff = fFloatValue;
        }
        com.bytedance.adsdk.kg.fxn.kg.gff gffVar = this.rmu;
        if (gffVar != null) {
            gffVar.fxn(this.kg);
        }
        for (int i2 = 0; i2 < this.jq.size(); i2++) {
            C0130fxn c0130fxn = this.jq.get(i2);
            if (c0130fxn.kg != null) {
                fxn(canvas, c0130fxn, matrix);
            } else {
                com.bytedance.adsdk.kg.rb.fxn("StrokeContent#buildPath");
                this.rb.reset();
                for (int size = c0130fxn.fxn.size() - 1; size >= 0; size--) {
                    this.rb.addPath(((rlu) c0130fxn.fxn.get(size)).hm(), matrix);
                }
                com.bytedance.adsdk.kg.rb.kg("StrokeContent#buildPath");
                com.bytedance.adsdk.kg.rb.fxn("StrokeContent#drawPath");
                canvas.drawPath(this.rb, this.kg);
                com.bytedance.adsdk.kg.rb.kg("StrokeContent#drawPath");
            }
        }
        com.bytedance.adsdk.kg.rb.kg("StrokeContent#draw");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(android.graphics.Canvas r17, com.bytedance.adsdk.kg.fxn.fxn.fxn.C0130fxn r18, android.graphics.Matrix r19) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.kg.fxn.fxn.fxn.fxn(android.graphics.Canvas, com.bytedance.adsdk.kg.fxn.fxn.fxn$fxn, android.graphics.Matrix):void");
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(RectF rectF, Matrix matrix, boolean z) {
        com.bytedance.adsdk.kg.rb.fxn("StrokeContent#getBounds");
        this.rb.reset();
        for (int i = 0; i < this.jq.size(); i++) {
            C0130fxn c0130fxn = this.jq.get(i);
            for (int i2 = 0; i2 < c0130fxn.fxn.size(); i2++) {
                this.rb.addPath(((rlu) c0130fxn.fxn.get(i2)).hm(), matrix);
            }
        }
        this.rb.computeBounds(this.f19872sg, false);
        float fJq = ((com.bytedance.adsdk.kg.fxn.kg.hm) this.dgx).jq();
        RectF rectF2 = this.f19872sg;
        float f = fJq / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.f19872sg);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.bytedance.adsdk.kg.rb.kg("StrokeContent#getBounds");
    }

    private void fxn(Matrix matrix) {
        com.bytedance.adsdk.kg.rb.fxn("StrokeContent#applyDashPattern");
        if (this.rlu.isEmpty()) {
            com.bytedance.adsdk.kg.rb.kg("StrokeContent#applyDashPattern");
            return;
        }
        float fFxn = com.bytedance.adsdk.kg.bh.bh.fxn(matrix);
        for (int i = 0; i < this.rlu.size(); i++) {
            this.hie[i] = this.rlu.get(i).sg().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.hie;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.hie;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.hie;
            fArr3[i] = fArr3[i] * fFxn;
        }
        com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> fxnVar = this.zu;
        this.kg.setPathEffect(new DashPathEffect(this.hie, fxnVar == null ? 0.0f : fFxn * fxnVar.sg().floatValue()));
        com.bytedance.adsdk.kg.rb.kg("StrokeContent#applyDashPattern");
    }
}
