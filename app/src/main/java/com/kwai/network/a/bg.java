package com.kwai.network.a;

import android.graphics.PointF;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public class bg implements jg<PointF, PointF> {
    public final List<fi<PointF>> a;

    public bg() {
        this.a = Collections.singletonList(new fi(new PointF(0.0f, 0.0f)));
    }

    @Override // com.kwai.network.a.jg
    public xe<PointF, PointF> a() {
        return this.a.get(0).c() ? new gf(this.a) : new ff(this.a);
    }

    public bg(List<fi<PointF>> list) {
        this.a = list;
    }
}
