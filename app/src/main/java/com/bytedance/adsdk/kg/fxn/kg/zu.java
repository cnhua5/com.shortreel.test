package com.bytedance.adsdk.kg.fxn.kg;

import android.graphics.PointF;
import java.util.Collections;

/* loaded from: classes3.dex */
public class zu extends fxn<PointF, PointF> {
    private final PointF bh;
    protected com.bytedance.adsdk.kg.sg.kg<Float> hm;
    private final fxn<Float, Float> jq;
    protected com.bytedance.adsdk.kg.sg.kg<Float> rb;

    /* renamed from: sg, reason: collision with root package name */
    private final PointF f19885sg;
    private final fxn<Float, Float> tw;

    public zu(fxn<Float, Float> fxnVar, fxn<Float, Float> fxnVar2) {
        super(Collections.EMPTY_LIST);
        this.bh = new PointF();
        this.f19885sg = new PointF();
        this.tw = fxnVar;
        this.jq = fxnVar2;
        fxn(tw());
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn
    /* renamed from: jq, reason: merged with bridge method [inline-methods] */
    public PointF sg() {
        return fxn(null, 0.0f);
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn
    /* renamed from: kg, reason: merged with bridge method [inline-methods] */
    public PointF fxn(com.bytedance.adsdk.kg.sg.fxn<PointF> fxnVar, float f) {
        if (this.hm != null && this.tw.gff() != null) {
            this.tw.rb();
            throw null;
        }
        if (this.rb != null && this.jq.gff() != null) {
            this.jq.rb();
            throw null;
        }
        this.f19885sg.set(this.bh.x, 0.0f);
        PointF pointF = this.f19885sg;
        pointF.set(pointF.x, this.bh.y);
        return this.f19885sg;
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn
    public void fxn(float f) {
        this.tw.fxn(f);
        this.jq.fxn(f);
        this.bh.set(this.tw.sg().floatValue(), this.jq.sg().floatValue());
        for (int i = 0; i < this.fxn.size(); i++) {
            this.fxn.get(i).fxn();
        }
    }
}
