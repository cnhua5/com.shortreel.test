package com.kwai.network.a;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.kwai.network.a.xe;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class ge implements xe.a, pe, je {
    public final wd e;
    public final ch f;
    public final float[] h;
    public final Paint i;
    public final xe<?, Float> j;
    public final xe<?, Integer> k;
    public final List<xe<?, Float>> l;

    @Nullable
    public final xe<?, Float> m;

    @Nullable
    public xe<ColorFilter, ColorFilter> n;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final List<a> g = new ArrayList();

    public static final class a {
        public final List<qe> a = new ArrayList();

        @Nullable
        public final we b;

        public a(@Nullable we weVar) {
            this.b = weVar;
        }
    }

    public ge(wd wdVar, ch chVar, Paint.Cap cap, Paint.Join join, float f, ag agVar, yf yfVar, List<yf> list, yf yfVar2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.e = wdVar;
        this.f = chVar;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(cap);
        paint.setStrokeJoin(join);
        paint.setStrokeMiter(f);
        this.k = agVar.a();
        this.j = yfVar.a();
        this.m = yfVar2 == null ? null : yfVar2.a();
        this.l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.l.add(list.get(i).a());
        }
        chVar.a(this.k);
        chVar.a(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            chVar.a(this.l.get(i2));
        }
        xe<?, Float> xeVar = this.m;
        if (xeVar != null) {
            chVar.a(xeVar);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.l.get(i3).a(this);
        }
        xe<?, Float> xeVar2 = this.m;
        if (xeVar2 != null) {
            xeVar2.a(this);
        }
    }

    @Override // com.kwai.network.a.xe.a
    public void a() {
        this.e.invalidateSelf();
    }

    @Override // com.kwai.network.a.uf
    public void a(tf tfVar, int i, List<tf> list, tf tfVar2) {
        aa.a(tfVar, i, list, tfVar2, this);
    }

    @Override // com.kwai.network.a.uf
    @CallSuper
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        if (t == ae.d) {
            this.k.a((hi<Integer>) hiVar);
            return;
        }
        if (t == ae.k) {
            this.j.a((hi<Float>) hiVar);
            return;
        }
        if (t == ae.x) {
            if (hiVar == null) {
                this.n = null;
                return;
            }
            mf mfVar = new mf(hiVar);
            this.n = mfVar;
            mfVar.a.add(this);
            ch chVar = this.f;
            chVar.t.add(this.n);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x01d8  */
    @Override // com.kwai.network.a.je
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.graphics.Canvas r19, android.graphics.Matrix r20, int r21) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ge.a(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    @Override // com.kwai.network.a.je
    public void a(RectF rectF, Matrix matrix) {
        rd.a("StrokeContent#getBounds");
        this.b.reset();
        for (int i = 0; i < this.g.size(); i++) {
            a aVar = this.g.get(i);
            for (int i2 = 0; i2 < aVar.a.size(); i2++) {
                this.b.addPath(aVar.a.get(i2).b(), matrix);
            }
        }
        this.b.computeBounds(this.d, false);
        float fFloatValue = this.j.f().floatValue();
        RectF rectF2 = this.d;
        float f = fFloatValue / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        rd.c("StrokeContent#getBounds");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0055  */
    @Override // com.kwai.network.a.he
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.util.List<com.kwai.network.a.he> r7, java.util.List<com.kwai.network.a.he> r8) {
        /*
            r6 = this;
            int r0 = r7.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L20
            java.lang.Object r3 = r7.get(r0)
            com.kwai.network.a.he r3 = (com.kwai.network.a.he) r3
            boolean r4 = r3 instanceof com.kwai.network.a.we
            if (r4 == 0) goto L1d
            com.kwai.network.a.we r3 = (com.kwai.network.a.we) r3
            com.kwai.network.a.bh$a r4 = r3.c
            com.kwai.network.a.bh$a r5 = com.kwai.network.a.bh.a.Individually
            if (r4 != r5) goto L1d
            r2 = r3
        L1d:
            int r0 = r0 + (-1)
            goto L8
        L20:
            if (r2 == 0) goto L27
            java.util.List<com.kwai.network.a.xe$a> r7 = r2.b
            r7.add(r6)
        L27:
            int r7 = r8.size()
            int r7 = r7 + (-1)
        L2d:
            if (r7 < 0) goto L6a
            java.lang.Object r0 = r8.get(r7)
            com.kwai.network.a.he r0 = (com.kwai.network.a.he) r0
            boolean r3 = r0 instanceof com.kwai.network.a.we
            if (r3 == 0) goto L55
            r3 = r0
            com.kwai.network.a.we r3 = (com.kwai.network.a.we) r3
            com.kwai.network.a.bh$a r4 = r3.c
            com.kwai.network.a.bh$a r5 = com.kwai.network.a.bh.a.Individually
            if (r4 != r5) goto L55
            if (r1 == 0) goto L49
            java.util.List<com.kwai.network.a.ge$a> r0 = r6.g
            r0.add(r1)
        L49:
            com.kwai.network.a.ge$a r0 = new com.kwai.network.a.ge$a
            r0.<init>(r3)
            java.util.List<com.kwai.network.a.xe$a> r1 = r3.b
            r1.add(r6)
            r1 = r0
            goto L67
        L55:
            boolean r3 = r0 instanceof com.kwai.network.a.qe
            if (r3 == 0) goto L67
            if (r1 != 0) goto L60
            com.kwai.network.a.ge$a r1 = new com.kwai.network.a.ge$a
            r1.<init>(r2)
        L60:
            java.util.List<com.kwai.network.a.qe> r3 = r1.a
            com.kwai.network.a.qe r0 = (com.kwai.network.a.qe) r0
            r3.add(r0)
        L67:
            int r7 = r7 + (-1)
            goto L2d
        L6a:
            if (r1 == 0) goto L71
            java.util.List<com.kwai.network.a.ge$a> r7 = r6.g
            r7.add(r1)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ge.a(java.util.List, java.util.List):void");
    }
}
