package com.bytedance.adsdk.kg.fxn.fxn;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* loaded from: classes3.dex */
public class dx extends fxn {
    private final boolean bh;
    private final com.bytedance.adsdk.kg.gff.gff.fxn hm;
    private final String rb;

    /* renamed from: sg, reason: collision with root package name */
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> f19871sg;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> tw;

    public dx(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.gff.kg.je jeVar) {
        super(jqVar, fxnVar, jeVar.sg().fxn(), jeVar.tw().fxn(), jeVar.jq(), jeVar.gff(), jeVar.hm(), jeVar.rb(), jeVar.bh());
        this.hm = fxnVar;
        this.rb = jeVar.fxn();
        this.bh = jeVar.hie();
        com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVarFxn = jeVar.kg().fxn();
        this.f19871sg = fxnVarFxn;
        fxnVarFxn.fxn(this);
        fxnVar.fxn(fxnVarFxn);
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.fxn, com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(Canvas canvas, Matrix matrix, int i) {
        if (this.bh) {
            return;
        }
        this.kg.setColor(((com.bytedance.adsdk.kg.fxn.kg.kg) this.f19871sg).jq());
        com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> fxnVar = this.tw;
        if (fxnVar != null) {
            this.kg.setColorFilter(fxnVar.sg());
        }
        super.fxn(canvas, matrix, i);
    }
}
