package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.kwai.network.a.ee;
import com.kwai.network.a.fh;
import com.kwai.network.a.rg;
import com.kwai.network.a.xe;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class ch implements je, xe.a, uf {
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Paint c = new Paint(1);
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final RectF h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final String l;
    public final Matrix m;
    public final wd n;
    public final fh o;

    @Nullable
    public df p;

    @Nullable
    public ch q;

    @Nullable
    public ch r;
    public List<ch> s;
    public final List<xe<?, ?>> t;
    public final lf u;
    public boolean v;

    public class a implements xe.a {
        public final /* synthetic */ ze a;

        public a(ze zeVar) {
            this.a = zeVar;
        }

        @Override // com.kwai.network.a.xe.a
        public void a() {
            ch chVar = ch.this;
            boolean z = this.a.f().floatValue() == 1.0f;
            if (z != chVar.v) {
                chVar.v = z;
                chVar.n.invalidateSelf();
            }
        }
    }

    public ch(wd wdVar, fh fhVar) {
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        Paint paint4 = new Paint();
        this.g = paint4;
        this.h = new RectF();
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.m = new Matrix();
        this.t = new ArrayList();
        this.v = true;
        this.n = wdVar;
        this.o = fhVar;
        this.l = fhVar.e() + "#draw";
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        paint.setXfermode(new PorterDuffXfermode(mode));
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode2));
        paint3.setXfermode(fhVar.d() == fh.b.Invert ? new PorterDuffXfermode(mode2) : new PorterDuffXfermode(mode));
        lf lfVarA = fhVar.l().a();
        this.u = lfVarA;
        lfVarA.a((xe.a) this);
        if (fhVar.c() != null && !fhVar.c().isEmpty()) {
            df dfVar = new df(fhVar.c());
            this.p = dfVar;
            Iterator<xe<wg, Path>> it = dfVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (xe<Integer, Integer> xeVar : this.p.b()) {
                a(xeVar);
                xeVar.a(this);
            }
        }
        f();
    }

    public final void a(Canvas canvas) {
        rd.a("Layer#clearLayer");
        RectF rectF = this.h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.g);
        rd.c("Layer#clearLayer");
    }

    public abstract void b(Canvas canvas, Matrix matrix, int i);

    public void b(@Nullable ch chVar) {
        this.r = chVar;
    }

    public fh c() {
        return this.o;
    }

    public boolean d() {
        df dfVar = this.p;
        return (dfVar == null || dfVar.a.isEmpty()) ? false : true;
    }

    public boolean e() {
        return this.q != null;
    }

    public final void f() {
        if (this.o.t.isEmpty()) {
            a(true);
            return;
        }
        ze zeVar = new ze(this.o.t);
        zeVar.b = true;
        zeVar.a.add(new a(zeVar));
        a(zeVar.f().floatValue() == 1.0f);
        this.t.add(zeVar);
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.o.c;
    }

    @SuppressLint({"WrongConstant"})
    public final void a(Canvas canvas, RectF rectF, Paint paint, boolean z) {
        canvas.saveLayer(rectF, paint);
    }

    public void b(tf tfVar, int i, List<tf> list, tf tfVar2) {
    }

    @Override // com.kwai.network.a.je
    @CallSuper
    public void a(RectF rectF, Matrix matrix) {
        this.m.set(matrix);
        this.m.preConcat(this.u.a());
    }

    public void b(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        lf lfVar = this.u;
        lfVar.b.a(f);
        lfVar.c.a(f);
        lfVar.d.a(f);
        lfVar.e.a(f);
        lfVar.f.a(f);
        xe<?, Float> xeVar = lfVar.g;
        if (xeVar != null) {
            xeVar.a(f);
        }
        xe<?, Float> xeVar2 = lfVar.h;
        if (xeVar2 != null) {
            xeVar2.a(f);
        }
        if (this.p != null) {
            for (int i = 0; i < this.p.a.size(); i++) {
                this.p.a.get(i).a(f);
            }
        }
        float f2 = this.o.m;
        if (f2 != 0.0f) {
            f /= f2;
        }
        ch chVar = this.q;
        if (chVar != null) {
            chVar.b(chVar.o.m * f);
        }
        for (int i2 = 0; i2 < this.t.size(); i2++) {
            this.t.get(i2).a(f);
        }
    }

    public void a(@Nullable ch chVar) {
        this.q = chVar;
    }

    public void a(xe<?, ?> xeVar) {
        this.t.add(xeVar);
    }

    @Override // com.kwai.network.a.uf
    @CallSuper
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        this.u.a(t, hiVar);
    }

    @Override // com.kwai.network.a.he
    public void a(List<he> list, List<he> list2) {
    }

    public final void a(Canvas canvas, Matrix matrix, rg.a aVar) {
        Paint paint = aVar.ordinal() != 1 ? this.d : this.e;
        df dfVar = this.p;
        if (dfVar == null) {
            return;
        }
        int size = dfVar.c.size();
        for (int i = 0; i < size; i++) {
            if (this.p.c.get(i).a == aVar) {
                rd.a("Layer#drawMask");
                rd.a("Layer#saveLayer");
                a(canvas, this.h, paint, false);
                rd.c("Layer#saveLayer");
                a(canvas);
                for (int i2 = 0; i2 < size; i2++) {
                    if (this.p.c.get(i2).a == aVar) {
                        this.a.set(this.p.a.get(i2).f());
                        this.a.transform(matrix);
                        xe<Integer, Integer> xeVar = this.p.b.get(i2);
                        int alpha = this.c.getAlpha();
                        this.c.setAlpha((int) (xeVar.f().intValue() * 2.55f));
                        canvas.drawPath(this.a, this.c);
                        this.c.setAlpha(alpha);
                    }
                }
                rd.a("Layer#restoreLayer");
                canvas.restore();
                rd.c("Layer#restoreLayer");
                rd.c("Layer#drawMask");
                return;
            }
        }
    }

    @Override // com.kwai.network.a.je
    public void a(Canvas canvas, Matrix matrix, int i) {
        df dfVar;
        ch chVar;
        rd.a(this.l);
        if (!this.v) {
            rd.c(this.l);
            return;
        }
        if (this.s == null) {
            if (this.r == null) {
                this.s = Collections.EMPTY_LIST;
            } else {
                this.s = new ArrayList();
                for (ch chVar2 = this.r; chVar2 != null; chVar2 = chVar2.r) {
                    this.s.add(chVar2);
                }
            }
        }
        rd.a("Layer#parentMatrix");
        this.b.reset();
        this.b.set(matrix);
        int i2 = 1;
        for (int size = this.s.size() - 1; size >= 0; size--) {
            this.b.preConcat(this.s.get(size).u.a());
        }
        rd.c("Layer#parentMatrix");
        int iIntValue = (int) ((((i / 255.0f) * this.u.f.f().intValue()) / 100.0f) * 255.0f);
        if (!e() && !d()) {
            this.b.preConcat(this.u.a());
            rd.a("Layer#drawLayer");
            b(canvas, this.b, iIntValue);
            rd.c("Layer#drawLayer");
            a(rd.c(this.l));
            return;
        }
        rd.a("Layer#computeBounds");
        this.h.set(0.0f, 0.0f, 0.0f, 0.0f);
        a(this.h, this.b);
        RectF rectF = this.h;
        Matrix matrix2 = this.b;
        if (e() && this.o.u != fh.b.Invert && (chVar = this.q) != null) {
            chVar.a(this.j, matrix2);
            rectF.set(Math.max(rectF.left, this.j.left), Math.max(rectF.top, this.j.top), Math.min(rectF.right, this.j.right), Math.min(rectF.bottom, this.j.bottom));
        }
        this.b.preConcat(this.u.a());
        RectF rectF2 = this.h;
        Matrix matrix3 = this.b;
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        boolean z = false;
        if (d() && (dfVar = this.p) != null) {
            int size2 = dfVar.c.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    rectF2.set(Math.max(rectF2.left, this.i.left), Math.max(rectF2.top, this.i.top), Math.min(rectF2.right, this.i.right), Math.min(rectF2.bottom, this.i.bottom));
                    break;
                }
                rg rgVar = this.p.c.get(i3);
                this.a.set(this.p.a.get(i3).f());
                this.a.transform(matrix3);
                int iOrdinal = rgVar.a.ordinal();
                if (iOrdinal == i2 || iOrdinal == 2) {
                    break;
                }
                this.a.computeBounds(this.k, z);
                RectF rectF3 = this.i;
                if (i3 == 0) {
                    rectF3.set(this.k);
                } else {
                    rectF3.set(Math.min(rectF3.left, this.k.left), Math.min(this.i.top, this.k.top), Math.max(this.i.right, this.k.right), Math.max(this.i.bottom, this.k.bottom));
                }
                i3++;
                i2 = 1;
                z = false;
            }
        }
        this.h.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        rd.c("Layer#computeBounds");
        rd.a("Layer#saveLayer");
        a(canvas, this.h, this.c, true);
        rd.c("Layer#saveLayer");
        a(canvas);
        rd.a("Layer#drawLayer");
        b(canvas, this.b, iIntValue);
        rd.c("Layer#drawLayer");
        if (d()) {
            Matrix matrix4 = this.b;
            a(canvas, matrix4, rg.a.MaskModeAdd);
            a(canvas, matrix4, rg.a.MaskModeIntersect);
            a(canvas, matrix4, rg.a.MaskModeSubtract);
        }
        if (e()) {
            rd.a("Layer#drawMatte");
            rd.a("Layer#saveLayer");
            a(canvas, this.h, this.f, false);
            rd.c("Layer#saveLayer");
            a(canvas);
            ch chVar3 = this.q;
            if (chVar3 != null) {
                chVar3.a(canvas, matrix, iIntValue);
            }
            rd.a("Layer#restoreLayer");
            canvas.restore();
            rd.c("Layer#restoreLayer");
            rd.c("Layer#drawMatte");
        }
        rd.a("Layer#restoreLayer");
        canvas.restore();
        rd.c("Layer#restoreLayer");
        a(rd.c(this.l));
    }

    @Nullable
    public static ch a(fh fhVar, wd wdVar, ud udVar) {
        int iOrdinal = fhVar.e.ordinal();
        if (iOrdinal == 0) {
            return new dh(wdVar, fhVar, udVar.c.get(fhVar.g), udVar);
        }
        if (iOrdinal == 1) {
            return new ih(wdVar, fhVar);
        }
        if (iOrdinal == 2) {
            return new eh(wdVar, fhVar);
        }
        if (iOrdinal == 3) {
            return new gh(wdVar, fhVar);
        }
        if (iOrdinal == 4) {
            return new hh(wdVar, fhVar);
        }
        if (iOrdinal != 5) {
            rd.d("Unknown layer type " + fhVar.e);
            return null;
        }
        return new jh(wdVar, fhVar);
    }

    @Override // com.kwai.network.a.xe.a
    public void a() {
        this.n.invalidateSelf();
    }

    public final void a(float f) {
        ee eeVar = this.n.b.a;
        String str = this.o.c;
        if (eeVar.a) {
            di diVar = eeVar.c.get(str);
            if (diVar == null) {
                diVar = new di();
                eeVar.c.put(str, diVar);
            }
            float f2 = diVar.a + f;
            diVar.a = f2;
            int i = diVar.b + 1;
            diVar.b = i;
            if (i == Integer.MAX_VALUE) {
                diVar.a = f2 / 2.0f;
                diVar.b = i / 2;
            }
            if (str.equals("__container")) {
                Iterator<ee.a> it = eeVar.b.iterator();
                while (it.hasNext()) {
                    it.next().a(f);
                }
            }
        }
    }

    @Override // com.kwai.network.a.uf
    public void a(tf tfVar, int i, List<tf> list, tf tfVar2) {
        if (tfVar.c(this.o.c, i)) {
            if (!"__container".equals(this.o.c)) {
                tfVar2 = tfVar2.a(this.o.c);
                if (tfVar.a(this.o.c, i)) {
                    list.add(tfVar2.a(this));
                }
            }
            if (tfVar.d(this.o.c, i)) {
                b(tfVar, i + tfVar.b(this.o.c, i), list, tfVar2);
            }
        }
    }

    public final void a(boolean z) {
        if (z != this.v) {
            this.v = z;
            this.n.invalidateSelf();
        }
    }
}
