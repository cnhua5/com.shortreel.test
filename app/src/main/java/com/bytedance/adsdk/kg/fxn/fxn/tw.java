package com.bytedance.adsdk.kg.fxn.fxn;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.bytedance.adsdk.kg.fxn.kg.fxn;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class tw implements dgx, rb, fxn.InterfaceC0131fxn {
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> ckl;
    private final com.bytedance.adsdk.kg.gff.kg.sg dgx;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> dx;
    float fxn;
    private final boolean gff;
    private final List<rlu> hie;
    private final com.bytedance.adsdk.kg.gff.gff.fxn hm;
    private final com.bytedance.adsdk.kg.jq je;
    private final RectF jq;
    private final String kg;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<com.bytedance.adsdk.kg.gff.kg.hm, com.bytedance.adsdk.kg.gff.kg.hm> mvp;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> rlu;
    private com.bytedance.adsdk.kg.fxn.kg.rmu rmu;

    /* renamed from: sg, reason: collision with root package name */
    private final Path f19877sg;
    private final Paint tw;
    private final int ud;
    private com.bytedance.adsdk.kg.fxn.kg.gff ums;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> xdg;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> zu;
    private final LongSparseArray<LinearGradient> rb = new LongSparseArray<>();
    private final LongSparseArray<RadialGradient> bh = new LongSparseArray<>();

    public tw(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.gff.kg.rb rbVar) {
        Path path = new Path();
        this.f19877sg = path;
        this.tw = new com.bytedance.adsdk.kg.fxn.fxn(1);
        this.jq = new RectF();
        this.hie = new ArrayList();
        this.fxn = 0.0f;
        this.hm = fxnVar;
        this.kg = rbVar.fxn();
        this.gff = rbVar.tw();
        this.je = jqVar;
        this.dgx = rbVar.kg();
        path.setFillType(rbVar.gff());
        this.ud = (int) (sgVar.rb() / 32.0f);
        com.bytedance.adsdk.kg.fxn.kg.fxn<com.bytedance.adsdk.kg.gff.kg.hm, com.bytedance.adsdk.kg.gff.kg.hm> fxnVarFxn = rbVar.hm().fxn();
        this.mvp = fxnVarFxn;
        fxnVarFxn.fxn(this);
        fxnVar.fxn(fxnVarFxn);
        com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVarFxn2 = rbVar.rb().fxn();
        this.rlu = fxnVarFxn2;
        fxnVarFxn2.fxn(this);
        fxnVar.fxn(fxnVarFxn2);
        com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> fxnVarFxn3 = rbVar.bh().fxn();
        this.zu = fxnVarFxn3;
        fxnVarFxn3.fxn(this);
        fxnVar.fxn(fxnVarFxn3);
        com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> fxnVarFxn4 = rbVar.sg().fxn();
        this.ckl = fxnVarFxn4;
        fxnVarFxn4.fxn(this);
        fxnVar.fxn(fxnVarFxn4);
        if (fxnVar.hie() != null) {
            com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn5 = fxnVar.hie().fxn().fxn();
            this.dx = fxnVarFxn5;
            fxnVarFxn5.fxn(this);
            fxnVar.fxn(this.dx);
        }
        if (fxnVar.dgx() != null) {
            this.ums = new com.bytedance.adsdk.kg.fxn.kg.gff(this, fxnVar, fxnVar.dgx());
        }
    }

    private RadialGradient gff() {
        long jHm = hm();
        RadialGradient radialGradient = this.bh.get(jHm);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFSg = this.zu.sg();
        PointF pointFSg2 = this.ckl.sg();
        com.bytedance.adsdk.kg.gff.kg.hm hmVarSg = this.mvp.sg();
        int[] iArrFxn = fxn(hmVarSg.kg());
        float[] fArrFxn = hmVarSg.fxn();
        float f = pointFSg.x;
        float f2 = pointFSg.y;
        float fHypot = (float) Math.hypot(pointFSg2.x - f, pointFSg2.y - f2);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArrFxn, fArrFxn, Shader.TileMode.CLAMP);
        this.bh.put(jHm, radialGradient2);
        return radialGradient2;
    }

    private int hm() {
        int iRound = Math.round(this.zu.tw() * this.ud);
        int iRound2 = Math.round(this.ckl.tw() * this.ud);
        int iRound3 = Math.round(this.mvp.tw() * this.ud);
        int i = iRound != 0 ? iRound * TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient kg() {
        long jHm = hm();
        LinearGradient linearGradient = this.rb.get(jHm);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFSg = this.zu.sg();
        PointF pointFSg2 = this.ckl.sg();
        com.bytedance.adsdk.kg.gff.kg.hm hmVarSg = this.mvp.sg();
        LinearGradient linearGradient2 = new LinearGradient(pointFSg.x, pointFSg.y, pointFSg2.x, pointFSg2.y, fxn(hmVarSg.kg()), hmVarSg.fxn(), Shader.TileMode.CLAMP);
        this.rb.put(jHm, linearGradient2);
        return linearGradient2;
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        this.je.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.gff
    public void fxn(List<gff> list, List<gff> list2) {
        for (int i = 0; i < list2.size(); i++) {
            gff gffVar = list2.get(i);
            if (gffVar instanceof rlu) {
                this.hie.add((rlu) gffVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(Canvas canvas, Matrix matrix, int i) {
        Shader shaderGff;
        if (this.gff) {
            return;
        }
        com.bytedance.adsdk.kg.rb.fxn("GradientFillContent#draw");
        this.f19877sg.reset();
        for (int i2 = 0; i2 < this.hie.size(); i2++) {
            this.f19877sg.addPath(this.hie.get(i2).hm(), matrix);
        }
        this.f19877sg.computeBounds(this.jq, false);
        if (this.dgx == com.bytedance.adsdk.kg.gff.kg.sg.LINEAR) {
            shaderGff = kg();
        } else {
            shaderGff = gff();
        }
        shaderGff.setLocalMatrix(matrix);
        this.tw.setShader(shaderGff);
        com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> fxnVar = this.xdg;
        if (fxnVar != null) {
            this.tw.setColorFilter(fxnVar.sg());
        }
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVar2 = this.dx;
        if (fxnVar2 != null) {
            float fFloatValue = fxnVar2.sg().floatValue();
            if (fFloatValue == 0.0f) {
                this.tw.setMaskFilter(null);
            } else if (fFloatValue != this.fxn) {
                this.tw.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.fxn = fFloatValue;
        }
        com.bytedance.adsdk.kg.fxn.kg.gff gffVar = this.ums;
        if (gffVar != null) {
            gffVar.fxn(this.tw);
        }
        this.tw.setAlpha(com.bytedance.adsdk.kg.bh.rb.fxn((int) ((((i / 255.0f) * this.rlu.sg().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f19877sg, this.tw);
        com.bytedance.adsdk.kg.rb.kg("GradientFillContent#draw");
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(RectF rectF, Matrix matrix, boolean z) {
        this.f19877sg.reset();
        for (int i = 0; i < this.hie.size(); i++) {
            this.f19877sg.addPath(this.hie.get(i).hm(), matrix);
        }
        this.f19877sg.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    private int[] fxn(int[] iArr) {
        if (this.rmu == null) {
            return iArr;
        }
        throw null;
    }
}
