package com.bytedance.adsdk.kg.fxn.kg;

import android.graphics.Color;
import android.graphics.Paint;
import com.bytedance.adsdk.kg.fxn.kg.fxn;

/* loaded from: classes3.dex */
public class gff implements fxn.InterfaceC0131fxn {
    private final fxn<Float, Float> bh;
    private final fxn.InterfaceC0131fxn fxn;
    private final fxn<Float, Float> gff;
    private final fxn<Float, Float> hm;
    private final fxn<Integer, Integer> kg;
    private final fxn<Float, Float> rb;

    /* renamed from: sg, reason: collision with root package name */
    private boolean f19882sg = true;

    public gff(fxn.InterfaceC0131fxn interfaceC0131fxn, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.rb.hie hieVar) {
        this.fxn = interfaceC0131fxn;
        fxn<Integer, Integer> fxnVarFxn = hieVar.fxn().fxn();
        this.kg = fxnVarFxn;
        fxnVarFxn.fxn(this);
        fxnVar.fxn(fxnVarFxn);
        fxn<Float, Float> fxnVarFxn2 = hieVar.kg().fxn();
        this.gff = fxnVarFxn2;
        fxnVarFxn2.fxn(this);
        fxnVar.fxn(fxnVarFxn2);
        fxn<Float, Float> fxnVarFxn3 = hieVar.gff().fxn();
        this.hm = fxnVarFxn3;
        fxnVarFxn3.fxn(this);
        fxnVar.fxn(fxnVarFxn3);
        fxn<Float, Float> fxnVarFxn4 = hieVar.hm().fxn();
        this.rb = fxnVarFxn4;
        fxnVarFxn4.fxn(this);
        fxnVar.fxn(fxnVarFxn4);
        fxn<Float, Float> fxnVarFxn5 = hieVar.rb().fxn();
        this.bh = fxnVarFxn5;
        fxnVarFxn5.fxn(this);
        fxnVar.fxn(fxnVarFxn5);
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        this.f19882sg = true;
        this.fxn.fxn();
    }

    public void fxn(Paint paint) {
        if (this.f19882sg) {
            this.f19882sg = false;
            double dFloatValue = this.hm.sg().floatValue() * 0.017453292519943295d;
            float fFloatValue = this.rb.sg().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.kg.sg().intValue();
            paint.setShadowLayer(this.bh.sg().floatValue(), fSin, fCos, Color.argb(Math.round(this.gff.sg().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }
}
