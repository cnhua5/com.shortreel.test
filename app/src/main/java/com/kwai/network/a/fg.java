package com.kwai.network.a;

import android.graphics.PointF;

/* loaded from: classes6.dex */
public class fg implements jg<PointF, PointF> {
    public final yf a;
    public final yf b;

    public fg(yf yfVar, yf yfVar2) {
        this.a = yfVar;
        this.b = yfVar2;
    }

    @Override // com.kwai.network.a.jg
    public xe<PointF, PointF> a() {
        return new jf(this.a.a(), this.b.a());
    }
}
