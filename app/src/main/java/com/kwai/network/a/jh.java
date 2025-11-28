package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class jh extends ch {
    public final Paint A;
    public final Map<sf, List<ie>> B;
    public final kf C;
    public final wd D;
    public final ud E;

    @Nullable
    public xe<Integer, Integer> F;

    @Nullable
    public xe<Integer, Integer> G;

    @Nullable
    public xe<Float, Float> H;

    @Nullable
    public xe<Float, Float> I;
    public final char[] w;
    public final RectF x;
    public final Matrix y;
    public final Paint z;

    public class a extends Paint {
        public a(jh jhVar, int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    public class b extends Paint {
        public b(jh jhVar, int i) {
            super(i);
            setStyle(Paint.Style.STROKE);
        }
    }

    public jh(wd wdVar, fh fhVar) {
        yf yfVar;
        yf yfVar2;
        xf xfVar;
        xf xfVar2;
        super(wdVar, fhVar);
        this.w = new char[1];
        this.x = new RectF();
        this.y = new Matrix();
        this.z = new a(this, 1);
        this.A = new b(this, 1);
        this.B = new HashMap();
        this.D = wdVar;
        this.E = fhVar.a();
        kf kfVarA = fhVar.i().a();
        this.C = kfVarA;
        kfVarA.a(this);
        a(kfVarA);
        hg hgVarJ = fhVar.j();
        if (hgVarJ != null && (xfVar2 = hgVarJ.a) != null) {
            xe<Integer, Integer> xeVarA = xfVar2.a();
            this.F = xeVarA;
            xeVarA.a(this);
            a(this.F);
        }
        if (hgVarJ != null && (xfVar = hgVarJ.b) != null) {
            xe<Integer, Integer> xeVarA2 = xfVar.a();
            this.G = xeVarA2;
            xeVarA2.a(this);
            a(this.G);
        }
        if (hgVarJ != null && (yfVar2 = hgVarJ.c) != null) {
            xe<Float, Float> xeVarA3 = yfVar2.a();
            this.H = xeVarA3;
            xeVarA3.a(this);
            a(this.H);
        }
        if (hgVarJ == null || (yfVar = hgVarJ.d) == null) {
            return;
        }
        xe<Float, Float> xeVarA4 = yfVar.a();
        this.I = xeVarA4;
        xeVarA4.a(this);
        a(this.I);
    }

    public final void a(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object, java.lang.String] */
    @Override // com.kwai.network.a.ch
    public void b(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        float fA;
        nf nfVar;
        String strB;
        float f;
        List<ie> list;
        Paint paint2;
        canvas.save();
        wd wdVar = this.D;
        if (wdVar.k != null || wdVar.b.f.size() <= 0) {
            canvas.setMatrix(matrix);
        }
        qf qfVarF = this.C.f();
        rf rfVar = this.E.e.get(qfVarF.b);
        if (rfVar == null) {
            canvas.restore();
            return;
        }
        xe<Integer, Integer> xeVar = this.F;
        if (xeVar != null) {
            this.z.setColor(xeVar.f().intValue());
        } else {
            this.z.setColor(qfVarF.h);
        }
        xe<Integer, Integer> xeVar2 = this.G;
        if (xeVar2 != null) {
            this.A.setColor(xeVar2.f().intValue());
        } else {
            this.A.setColor(qfVarF.i);
        }
        int iIntValue = (this.u.f.f().intValue() * 255) / 100;
        this.z.setAlpha(iIntValue);
        this.A.setAlpha(iIntValue);
        xe<Float, Float> xeVar3 = this.H;
        if (xeVar3 != null) {
            paint = this.A;
            fA = xeVar3.f().floatValue();
        } else {
            float fA2 = ei.a(matrix);
            paint = this.A;
            fA = (float) (qfVarF.j * ei.a() * fA2);
        }
        paint.setStrokeWidth(fA);
        wd wdVar2 = this.D;
        if (wdVar2.k != null || wdVar2.b.f.size() <= 0) {
            float fA3 = ei.a(matrix);
            wd wdVar3 = this.D;
            ?? r6 = rfVar.a;
            ?? r3 = rfVar.c;
            if (wdVar3.getCallback() == null) {
                nfVar = null;
            } else {
                if (wdVar3.i == null) {
                    wdVar3.i = new nf(wdVar3.getCallback(), wdVar3.j);
                }
                nfVar = wdVar3.i;
            }
            if (nfVar != null) {
                wf<String> wfVar = nfVar.a;
                wfVar.a = r6;
                wfVar.b = r3;
                Typeface typeface = nfVar.b.get(wfVar);
                if (typeface != null) {
                    typefaceCreate = typeface;
                } else {
                    Typeface typeface2 = nfVar.c.get(r6);
                    if (typeface2 == null) {
                        pd pdVar = nfVar.e;
                        typefaceCreate = pdVar != 0 ? pdVar.a(r6) : null;
                        pd pdVar2 = nfVar.e;
                        if (pdVar2 != 0 && typefaceCreate == null && (strB = pdVar2.b(r6)) != null) {
                            typefaceCreate = Typeface.createFromAsset(nfVar.d, strB);
                        }
                        if (typefaceCreate == null) {
                            typefaceCreate = Typeface.createFromAsset(nfVar.d, "fonts/" + ((String) r6) + nfVar.f);
                        }
                        typeface2 = typefaceCreate;
                        nfVar.c.put(r6, typeface2);
                    }
                    boolean zContains = r3.contains("Italic");
                    boolean zContains2 = r3.contains("Bold");
                    int i2 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
                    typefaceCreate = typeface2.getStyle() == i2 ? typeface2 : Typeface.create(typeface2, i2);
                    nfVar.b.put(nfVar.a, typefaceCreate);
                }
            }
            if (typefaceCreate != null) {
                String str = qfVarF.a;
                fe feVar = this.D.k;
                if (feVar != null) {
                    if (feVar.d && feVar.a.containsKey(str)) {
                        str = feVar.a.get(str);
                    } else if (feVar.d) {
                        feVar.a.put(str, str);
                    }
                }
                this.z.setTypeface(typefaceCreate);
                this.z.setTextSize((float) (qfVarF.c * ei.a()));
                this.A.setTypeface(this.z.getTypeface());
                this.A.setTextSize(this.z.getTextSize());
                for (int i3 = 0; i3 < str.length(); i3++) {
                    char cCharAt = str.charAt(i3);
                    char[] cArr = this.w;
                    cArr[0] = cCharAt;
                    if (qfVarF.k) {
                        a(cArr, this.z, canvas);
                        a(this.w, this.A, canvas);
                    } else {
                        a(cArr, this.A, canvas);
                        a(this.w, this.z, canvas);
                    }
                    char[] cArr2 = this.w;
                    cArr2[0] = cCharAt;
                    float fMeasureText = this.z.measureText(cArr2, 0, 1);
                    float fFloatValue = qfVarF.e / 10.0f;
                    xe<Float, Float> xeVar4 = this.I;
                    if (xeVar4 != null) {
                        fFloatValue += xeVar4.f().floatValue();
                    }
                    canvas.translate(fMeasureText + (fFloatValue * fA3), 0.0f);
                }
            }
        } else {
            float f2 = ((float) qfVarF.c) / 100.0f;
            float fA4 = ei.a(matrix);
            String str2 = qfVarF.a;
            for (int i4 = 0; i4 < str2.length(); i4++) {
                sf sfVar = this.E.f.get(sf.a(str2.charAt(i4), rfVar.a, rfVar.c));
                if (sfVar != null) {
                    if (this.B.containsKey(sfVar)) {
                        list = this.B.get(sfVar);
                        f = 10.0f;
                    } else {
                        List<yg> list2 = sfVar.a;
                        int size = list2.size();
                        ArrayList arrayList = new ArrayList(size);
                        for (int i5 = 0; i5 < size; i5++) {
                            arrayList.add(new ie(this.D, this, list2.get(i5)));
                        }
                        f = 10.0f;
                        this.B.put(sfVar, arrayList);
                        list = arrayList;
                    }
                    for (int i6 = 0; i6 < list.size(); i6++) {
                        Path pathB = list.get(i6).b();
                        pathB.computeBounds(this.x, false);
                        this.y.set(matrix);
                        this.y.preTranslate(0.0f, ((float) (-qfVarF.g)) * ei.a());
                        this.y.preScale(f2, f2);
                        pathB.transform(this.y);
                        if (qfVarF.k) {
                            a(pathB, this.z, canvas);
                            paint2 = this.A;
                        } else {
                            a(pathB, this.A, canvas);
                            paint2 = this.z;
                        }
                        a(pathB, paint2, canvas);
                    }
                    float fA5 = ((float) sfVar.c) * f2 * ei.a() * fA4;
                    float fFloatValue2 = qfVarF.e / f;
                    xe<Float, Float> xeVar5 = this.I;
                    if (xeVar5 != null) {
                        fFloatValue2 += xeVar5.f().floatValue();
                    }
                    canvas.translate(fA5 + (fFloatValue2 * fA4), 0.0f);
                }
            }
        }
        canvas.restore();
    }

    public final void a(char[] cArr, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(cArr, 0, 1, 0.0f, 0.0f, paint);
    }

    @Override // com.kwai.network.a.ch, com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        xe<Float, Float> xeVar;
        xe xeVar2;
        this.u.a(t, hiVar);
        if ((t == ae.a && (xeVar2 = this.F) != null) || ((t == ae.b && (xeVar2 = this.G) != null) || (t == ae.k && (xeVar2 = this.H) != null))) {
            xeVar2.a(hiVar);
        } else {
            if (t != ae.l || (xeVar = this.I) == null) {
                return;
            }
            xeVar.a((hi<Float>) hiVar);
        }
    }
}
