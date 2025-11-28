package com.bytedance.adsdk.kg.gff;

import android.annotation.SuppressLint;
import android.graphics.PointF;

/* loaded from: classes3.dex */
public class fxn {
    private final PointF fxn;
    private final PointF gff;
    private final PointF kg;

    public fxn() {
        this.fxn = new PointF();
        this.kg = new PointF();
        this.gff = new PointF();
    }

    public void fxn(float f, float f2) {
        this.fxn.set(f, f2);
    }

    public void gff(float f, float f2) {
        this.gff.set(f, f2);
    }

    public void kg(float f, float f2) {
        this.kg.set(f, f2);
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.gff.x), Float.valueOf(this.gff.y), Float.valueOf(this.fxn.x), Float.valueOf(this.fxn.y), Float.valueOf(this.kg.x), Float.valueOf(this.kg.y));
    }

    public PointF fxn() {
        return this.fxn;
    }

    public PointF gff() {
        return this.gff;
    }

    public PointF kg() {
        return this.kg;
    }

    public fxn(PointF pointF, PointF pointF2, PointF pointF3) {
        this.fxn = pointF;
        this.kg = pointF2;
        this.gff = pointF3;
    }
}
