package com.kwai.network.a;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.kwai.network.a.bh;
import com.kwai.network.a.xe;
import java.util.List;

/* loaded from: classes6.dex */
public class se implements xe.a, pe, qe {
    public final Path a = new Path();
    public final RectF b = new RectF();
    public final String c;
    public final wd d;
    public final xe<?, PointF> e;
    public final xe<?, PointF> f;
    public final xe<?, Float> g;

    @Nullable
    public we h;
    public boolean i;

    public se(wd wdVar, ch chVar, ug ugVar) {
        this.c = ugVar.b();
        this.d = wdVar;
        xe<PointF, PointF> xeVarA = ugVar.c().a();
        this.e = xeVarA;
        xe<PointF, PointF> xeVarA2 = ugVar.d().a();
        this.f = xeVarA2;
        xe<Float, Float> xeVarA3 = ugVar.a().a();
        this.g = xeVarA3;
        chVar.a(xeVarA);
        chVar.a(xeVarA2);
        chVar.a(xeVarA3);
        xeVarA.a(this);
        xeVarA2.a(this);
        xeVarA3.a(this);
    }

    @Override // com.kwai.network.a.uf
    public void a(tf tfVar, int i, List<tf> list, tf tfVar2) {
        aa.a(tfVar, i, list, tfVar2, this);
    }

    @Override // com.kwai.network.a.qe
    public Path b() {
        if (this.i) {
            return this.a;
        }
        this.a.reset();
        PointF pointFF = this.f.f();
        float f = pointFF.x / 2.0f;
        float f2 = pointFF.y / 2.0f;
        xe<?, Float> xeVar = this.g;
        float fFloatValue = xeVar == null ? 0.0f : xeVar.f().floatValue();
        float fMin = Math.min(f, f2);
        if (fFloatValue > fMin) {
            fFloatValue = fMin;
        }
        PointF pointFF2 = this.e.f();
        this.a.moveTo(pointFF2.x + f, (pointFF2.y - f2) + fFloatValue);
        this.a.lineTo(pointFF2.x + f, (pointFF2.y + f2) - fFloatValue);
        if (fFloatValue > 0.0f) {
            RectF rectF = this.b;
            float f3 = pointFF2.x + f;
            float f4 = fFloatValue * 2.0f;
            float f5 = pointFF2.y + f2;
            rectF.set(f3 - f4, f5 - f4, f3, f5);
            this.a.arcTo(this.b, 0.0f, 90.0f, false);
        }
        this.a.lineTo((pointFF2.x - f) + fFloatValue, pointFF2.y + f2);
        if (fFloatValue > 0.0f) {
            RectF rectF2 = this.b;
            float f6 = pointFF2.x - f;
            float f7 = pointFF2.y + f2;
            float f8 = fFloatValue * 2.0f;
            rectF2.set(f6, f7 - f8, f8 + f6, f7);
            this.a.arcTo(this.b, 90.0f, 90.0f, false);
        }
        this.a.lineTo(pointFF2.x - f, (pointFF2.y - f2) + fFloatValue);
        if (fFloatValue > 0.0f) {
            RectF rectF3 = this.b;
            float f9 = pointFF2.x - f;
            float f10 = pointFF2.y - f2;
            float f11 = fFloatValue * 2.0f;
            rectF3.set(f9, f10, f9 + f11, f11 + f10);
            this.a.arcTo(this.b, 180.0f, 90.0f, false);
        }
        this.a.lineTo((pointFF2.x + f) - fFloatValue, pointFF2.y - f2);
        if (fFloatValue > 0.0f) {
            RectF rectF4 = this.b;
            float f12 = pointFF2.x + f;
            float f13 = fFloatValue * 2.0f;
            float f14 = pointFF2.y - f2;
            rectF4.set(f12 - f13, f14, f12, f13 + f14);
            this.a.arcTo(this.b, 270.0f, 90.0f, false);
        }
        this.a.close();
        ei.a(this.a, this.h);
        this.i = true;
        return this.a;
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.c;
    }

    @Override // com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
    }

    @Override // com.kwai.network.a.xe.a
    public void a() {
        this.i = false;
        this.d.invalidateSelf();
    }

    @Override // com.kwai.network.a.he
    public void a(List<he> list, List<he> list2) {
        for (int i = 0; i < list.size(); i++) {
            he heVar = list.get(i);
            if (heVar instanceof we) {
                we weVar = (we) heVar;
                if (weVar.c == bh.a.Simultaneously) {
                    this.h = weVar;
                    weVar.b.add(this);
                }
            }
        }
    }
}
