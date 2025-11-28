package com.bytedance.adsdk.kg.gff.gff;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.kg.gff.kg.xdg;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class sg extends fxn {

    /* renamed from: sg, reason: collision with root package name */
    private final com.bytedance.adsdk.kg.fxn.fxn.hm f19894sg;
    private final kg tw;

    public sg(com.bytedance.adsdk.kg.jq jqVar, rb rbVar, kg kgVar, com.bytedance.adsdk.kg.sg sgVar) {
        super(jqVar, rbVar);
        this.tw = kgVar;
        com.bytedance.adsdk.kg.fxn.fxn.hm hmVar = new com.bytedance.adsdk.kg.fxn.fxn.hm(jqVar, this, new xdg("__container", rbVar.zu(), false), sgVar);
        this.f19894sg = hmVar;
        List<com.bytedance.adsdk.kg.fxn.fxn.gff> list = Collections.EMPTY_LIST;
        hmVar.fxn(list, list);
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn
    public com.bytedance.adsdk.kg.rb.hie dgx() {
        com.bytedance.adsdk.kg.rb.hie hieVarDgx = super.dgx();
        return hieVarDgx != null ? hieVarDgx : this.tw.dgx();
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn, com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(RectF rectF, Matrix matrix, boolean z) {
        super.fxn(rectF, matrix, z);
        this.f19894sg.fxn(rectF, this.fxn, z);
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn
    public com.bytedance.adsdk.kg.gff.kg.fxn hie() {
        com.bytedance.adsdk.kg.gff.kg.fxn fxnVarHie = super.hie();
        return fxnVarHie != null ? fxnVarHie : this.tw.hie();
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn
    public void kg(Canvas canvas, Matrix matrix, int i) {
        super.kg(canvas, matrix, i);
        this.f19894sg.fxn(canvas, matrix, i);
    }
}
