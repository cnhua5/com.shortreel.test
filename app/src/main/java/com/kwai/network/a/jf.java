package com.kwai.network.a;

import android.graphics.PointF;
import java.util.Collections;

/* loaded from: classes6.dex */
public class jf extends xe<PointF, PointF> {
    public final PointF g;
    public final xe<Float, Float> h;
    public final xe<Float, Float> i;

    public jf(xe<Float, Float> xeVar, xe<Float, Float> xeVar2) {
        super(Collections.EMPTY_LIST);
        this.g = new PointF();
        this.h = xeVar;
        this.i = xeVar2;
        a(d());
    }

    @Override // com.kwai.network.a.xe
    public void a(float f) {
        this.h.a(f);
        this.i.a(f);
        this.g.set(this.h.f().floatValue(), this.i.f().floatValue());
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).a();
        }
    }

    @Override // com.kwai.network.a.xe
    public PointF f() {
        return this.g;
    }

    @Override // com.kwai.network.a.xe
    public PointF a(fi<PointF> fiVar, float f) {
        return this.g;
    }
}
