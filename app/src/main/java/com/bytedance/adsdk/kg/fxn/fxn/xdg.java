package com.bytedance.adsdk.kg.fxn.fxn;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.kg.fxn.kg.fxn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes3.dex */
public class xdg implements dgx, hie, rb, rlu, fxn.InterfaceC0131fxn {
    private final boolean bh;
    private final com.bytedance.adsdk.kg.jq gff;
    private hm hie;
    private final com.bytedance.adsdk.kg.gff.gff.fxn hm;
    private final com.bytedance.adsdk.kg.fxn.kg.xdg jq;
    private final String rb;

    /* renamed from: sg, reason: collision with root package name */
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> f19879sg;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> tw;
    private final Matrix fxn = new Matrix();
    private final Path kg = new Path();

    public xdg(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.gff.kg.mvp mvpVar) {
        this.gff = jqVar;
        this.hm = fxnVar;
        this.rb = mvpVar.fxn();
        this.bh = mvpVar.rb();
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn = mvpVar.kg().fxn();
        this.f19879sg = fxnVarFxn;
        fxnVar.fxn(fxnVarFxn);
        fxnVarFxn.fxn(this);
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn2 = mvpVar.gff().fxn();
        this.tw = fxnVarFxn2;
        fxnVar.fxn(fxnVarFxn2);
        fxnVarFxn2.fxn(this);
        com.bytedance.adsdk.kg.fxn.kg.xdg xdgVarHie = mvpVar.hm().hie();
        this.jq = xdgVarHie;
        xdgVarHie.fxn(fxnVar);
        xdgVarHie.fxn(this);
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.hie
    public void fxn(ListIterator<gff> listIterator) {
        if (this.hie != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.hie = new hm(this.gff, this.hm, "Repeater", this.bh, arrayList, null);
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rlu
    public Path hm() {
        Path pathHm = this.hie.hm();
        this.kg.reset();
        float fFloatValue = this.f19879sg.sg().floatValue();
        float fFloatValue2 = this.tw.sg().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.fxn.set(this.jq.kg(i + fFloatValue2));
            this.kg.addPath(pathHm, this.fxn);
        }
        return this.kg;
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.gff
    public void fxn(List<gff> list, List<gff> list2) {
        this.hie.fxn(list, list2);
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.f19879sg.sg().floatValue();
        float fFloatValue2 = this.tw.sg().floatValue();
        float fFloatValue3 = this.jq.kg().sg().floatValue() / 100.0f;
        float fFloatValue4 = this.jq.gff().sg().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.fxn.set(matrix);
            float f = i2;
            this.fxn.preConcat(this.jq.kg(f + fFloatValue2));
            this.hie.fxn(canvas, this.fxn, (int) (i * com.bytedance.adsdk.kg.bh.rb.fxn(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(RectF rectF, Matrix matrix, boolean z) {
        this.hie.fxn(rectF, matrix, z);
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        this.gff.invalidateSelf();
    }
}
