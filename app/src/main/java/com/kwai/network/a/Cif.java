package com.kwai.network.a;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* renamed from: com.kwai.network.a.if */
/* loaded from: classes6.dex */
public class Cif extends xe<wg, Path> {
    public final wg g;
    public final Path h;

    public Cif(List<fi<wg>> list) {
        super(list);
        this.g = new wg();
        this.h = new Path();
    }

    @Override // com.kwai.network.a.xe
    public Path a(fi<wg> fiVar, float f) {
        wg wgVar = fiVar.b;
        wg wgVar2 = fiVar.c;
        wg wgVar3 = this.g;
        if (wgVar3.b == null) {
            wgVar3.b = new PointF();
        }
        wgVar3.c = wgVar.c || wgVar2.c;
        if (wgVar.a.size() != wgVar2.a.size()) {
            rd.d("Curves must have the same number of control points. Shape 1: " + wgVar.a.size() + "\tShape 2: " + wgVar2.a.size());
        }
        if (wgVar3.a.isEmpty()) {
            int iMin = Math.min(wgVar.a.size(), wgVar2.a.size());
            for (int i = 0; i < iMin; i++) {
                wgVar3.a.add(new pf());
            }
        }
        PointF pointF = wgVar.b;
        PointF pointF2 = wgVar2.b;
        float fA = aa.a(pointF.x, pointF2.x, f);
        float fA2 = aa.a(pointF.y, pointF2.y, f);
        if (wgVar3.b == null) {
            wgVar3.b = new PointF();
        }
        wgVar3.b.set(fA, fA2);
        for (int size = wgVar3.a.size() - 1; size >= 0; size--) {
            pf pfVar = wgVar.a.get(size);
            pf pfVar2 = wgVar2.a.get(size);
            PointF pointF3 = pfVar.a;
            PointF pointF4 = pfVar.b;
            PointF pointF5 = pfVar.c;
            PointF pointF6 = pfVar2.a;
            PointF pointF7 = pfVar2.b;
            PointF pointF8 = pfVar2.c;
            wgVar3.a.get(size).a.set(aa.a(pointF3.x, pointF6.x, f), aa.a(pointF3.y, pointF6.y, f));
            wgVar3.a.get(size).b.set(aa.a(pointF4.x, pointF7.x, f), aa.a(pointF4.y, pointF7.y, f));
            wgVar3.a.get(size).c.set(aa.a(pointF5.x, pointF8.x, f), aa.a(pointF5.y, pointF8.y, f));
        }
        wg wgVar4 = this.g;
        Path path = this.h;
        path.reset();
        PointF pointF9 = wgVar4.b;
        path.moveTo(pointF9.x, pointF9.y);
        PointF pointF10 = new PointF(pointF9.x, pointF9.y);
        for (int i2 = 0; i2 < wgVar4.a.size(); i2++) {
            pf pfVar3 = wgVar4.a.get(i2);
            PointF pointF11 = pfVar3.a;
            PointF pointF12 = pfVar3.b;
            PointF pointF13 = pfVar3.c;
            if (pointF11.equals(pointF10) && pointF12.equals(pointF13)) {
                path.lineTo(pointF13.x, pointF13.y);
            } else {
                path.cubicTo(pointF11.x, pointF11.y, pointF12.x, pointF12.y, pointF13.x, pointF13.y);
            }
            pointF10.set(pointF13.x, pointF13.y);
        }
        if (wgVar4.c) {
            path.close();
        }
        return this.h;
    }
}
