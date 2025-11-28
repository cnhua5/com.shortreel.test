package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class ve extends ge {
    public final ch o;
    public final String p;
    public final xe<Integer, Integer> q;

    @Nullable
    public xe<ColorFilter, ColorFilter> r;

    public ve(wd wdVar, ch chVar, ah ahVar) {
        super(wdVar, chVar, ahVar.a().a(), ahVar.d().a(), ahVar.f(), ahVar.h(), ahVar.i(), ahVar.e(), ahVar.c());
        this.o = chVar;
        this.p = ahVar.g();
        xe<Integer, Integer> xeVarA = ahVar.b().a();
        this.q = xeVarA;
        xeVarA.a(this);
        chVar.a(xeVarA);
    }

    @Override // com.kwai.network.a.ge, com.kwai.network.a.je
    public void a(Canvas canvas, Matrix matrix, int i) {
        this.i.setColor(this.q.f().intValue());
        xe<ColorFilter, ColorFilter> xeVar = this.r;
        if (xeVar != null) {
            this.i.setColorFilter(xeVar.f());
        }
        super.a(canvas, matrix, i);
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.p;
    }

    @Override // com.kwai.network.a.ge, com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        super.a((ve) t, (hi<ve>) hiVar);
        if (t == ae.b) {
            this.q.a((hi<Integer>) hiVar);
            return;
        }
        if (t == ae.x) {
            if (hiVar == null) {
                this.r = null;
                return;
            }
            mf mfVar = new mf(hiVar);
            this.r = mfVar;
            mfVar.a.add(this);
            ch chVar = this.o;
            chVar.t.add(this.q);
        }
    }
}
