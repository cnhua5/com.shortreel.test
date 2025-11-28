package com.kwai.network.a;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.kwai.network.a.bh;
import com.kwai.network.a.xe;
import java.util.List;

/* loaded from: classes6.dex */
public class ke implements qe, xe.a, pe {
    public final Path a = new Path();
    public final String b;
    public final wd c;
    public final xe<?, PointF> d;
    public final xe<?, PointF> e;
    public final lg f;

    @Nullable
    public we g;
    public boolean h;

    public ke(wd wdVar, ch chVar, lg lgVar) {
        this.b = lgVar.a();
        this.c = wdVar;
        xe<PointF, PointF> xeVarA = lgVar.c().a();
        this.d = xeVarA;
        xe<PointF, PointF> xeVarA2 = lgVar.b().a();
        this.e = xeVarA2;
        this.f = lgVar;
        chVar.a(xeVarA);
        chVar.a(xeVarA2);
        xeVarA.a(this);
        xeVarA2.a(this);
    }

    @Override // com.kwai.network.a.uf
    public void a(tf tfVar, int i, List<tf> list, tf tfVar2) {
        aa.a(tfVar, i, list, tfVar2, this);
    }

    @Override // com.kwai.network.a.qe
    public Path b() {
        if (this.h) {
            return this.a;
        }
        this.a.reset();
        PointF pointFF = this.d.f();
        float f = pointFF.x / 2.0f;
        float f2 = pointFF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.a.reset();
        if (this.f.d) {
            float f5 = -f2;
            this.a.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.a.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.a.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.a.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.a.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.a.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.a.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.a.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.a.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.a.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFF2 = this.e.f();
        this.a.offset(pointFF2.x, pointFF2.y);
        this.a.close();
        ei.a(this.a, this.g);
        this.h = true;
        return this.a;
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.b;
    }

    @Override // com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        xe<?, PointF> xeVar;
        if (t == ae.g) {
            xeVar = this.d;
        } else if (t != ae.h) {
            return;
        } else {
            xeVar = this.e;
        }
        xeVar.a((hi<PointF>) hiVar);
    }

    @Override // com.kwai.network.a.xe.a
    public void a() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // com.kwai.network.a.he
    public void a(List<he> list, List<he> list2) {
        for (int i = 0; i < list.size(); i++) {
            he heVar = list.get(i);
            if (heVar instanceof we) {
                we weVar = (we) heVar;
                if (weVar.c == bh.a.Simultaneously) {
                    this.g = weVar;
                    weVar.b.add(this);
                }
            }
        }
    }
}
