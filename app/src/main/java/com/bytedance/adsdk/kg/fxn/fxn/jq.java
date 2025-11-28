package com.bytedance.adsdk.kg.fxn.fxn;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* loaded from: classes3.dex */
public class jq extends fxn {
    private final LongSparseArray<LinearGradient> bh;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<com.bytedance.adsdk.kg.gff.kg.hm, com.bytedance.adsdk.kg.gff.kg.hm> dgx;
    private final int hie;
    private final String hm;
    private final com.bytedance.adsdk.kg.gff.kg.sg jq;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> mvp;
    private final boolean rb;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> rlu;

    /* renamed from: sg, reason: collision with root package name */
    private final LongSparseArray<RadialGradient> f19875sg;
    private final RectF tw;
    private com.bytedance.adsdk.kg.fxn.kg.rmu zu;

    public jq(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.gff.kg.bh bhVar) {
        super(jqVar, fxnVar, bhVar.tw().fxn(), bhVar.jq().fxn(), bhVar.mvp(), bhVar.hm(), bhVar.sg(), bhVar.hie(), bhVar.dgx());
        this.bh = new LongSparseArray<>();
        this.f19875sg = new LongSparseArray<>();
        this.tw = new RectF();
        this.hm = bhVar.fxn();
        this.jq = bhVar.kg();
        this.rb = bhVar.rlu();
        this.hie = (int) (jqVar.ke().rb() / 32.0f);
        com.bytedance.adsdk.kg.fxn.kg.fxn<com.bytedance.adsdk.kg.gff.kg.hm, com.bytedance.adsdk.kg.gff.kg.hm> fxnVarFxn = bhVar.gff().fxn();
        this.dgx = fxnVarFxn;
        fxnVarFxn.fxn(this);
        fxnVar.fxn(fxnVarFxn);
        com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> fxnVarFxn2 = bhVar.rb().fxn();
        this.mvp = fxnVarFxn2;
        fxnVarFxn2.fxn(this);
        fxnVar.fxn(fxnVarFxn2);
        com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> fxnVarFxn3 = bhVar.bh().fxn();
        this.rlu = fxnVarFxn3;
        fxnVarFxn3.fxn(this);
        fxnVar.fxn(fxnVarFxn3);
    }

    private RadialGradient gff() {
        long jHm = hm();
        RadialGradient radialGradient = this.f19875sg.get(jHm);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFSg = this.mvp.sg();
        PointF pointFSg2 = this.rlu.sg();
        com.bytedance.adsdk.kg.gff.kg.hm hmVarSg = this.dgx.sg();
        int[] iArrFxn = fxn(hmVarSg.kg());
        float[] fArrFxn = hmVarSg.fxn();
        RadialGradient radialGradient2 = new RadialGradient(pointFSg.x, pointFSg.y, (float) Math.hypot(pointFSg2.x - r7, pointFSg2.y - r8), iArrFxn, fArrFxn, Shader.TileMode.CLAMP);
        this.f19875sg.put(jHm, radialGradient2);
        return radialGradient2;
    }

    private int hm() {
        int iRound = Math.round(this.mvp.tw() * this.hie);
        int iRound2 = Math.round(this.rlu.tw() * this.hie);
        int iRound3 = Math.round(this.dgx.tw() * this.hie);
        int i = iRound != 0 ? iRound * TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient kg() {
        long jHm = hm();
        LinearGradient linearGradient = this.bh.get(jHm);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFSg = this.mvp.sg();
        PointF pointFSg2 = this.rlu.sg();
        com.bytedance.adsdk.kg.gff.kg.hm hmVarSg = this.dgx.sg();
        LinearGradient linearGradient2 = new LinearGradient(pointFSg.x, pointFSg.y, pointFSg2.x, pointFSg2.y, fxn(hmVarSg.kg()), hmVarSg.fxn(), Shader.TileMode.CLAMP);
        this.bh.put(jHm, linearGradient2);
        return linearGradient2;
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.fxn, com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(Canvas canvas, Matrix matrix, int i) {
        if (this.rb) {
            return;
        }
        fxn(this.tw, matrix, false);
        Shader shaderKg = this.jq == com.bytedance.adsdk.kg.gff.kg.sg.LINEAR ? kg() : gff();
        shaderKg.setLocalMatrix(matrix);
        this.kg.setShader(shaderKg);
        super.fxn(canvas, matrix, i);
    }

    private int[] fxn(int[] iArr) {
        if (this.zu == null) {
            return iArr;
        }
        throw null;
    }
}
