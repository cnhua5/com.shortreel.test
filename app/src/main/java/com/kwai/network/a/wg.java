package com.kwai.network.a;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class wg {
    public final List<pf> a;
    public PointF b;
    public boolean c;

    public wg() {
        this.a = new ArrayList();
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.a.size() + "closed=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    public wg(PointF pointF, boolean z, List<pf> list) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = pointF;
        this.c = z;
        arrayList.addAll(list);
    }
}
