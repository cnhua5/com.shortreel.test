package com.kwai.network.a;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.kwai.network.a.bh;
import com.kwai.network.a.tg;
import com.kwai.network.a.xe;
import java.util.List;

/* loaded from: classes6.dex */
public class re implements qe, xe.a, pe {
    public final Path a = new Path();
    public final String b;
    public final wd c;
    public final tg.a d;
    public final xe<?, Float> e;
    public final xe<?, PointF> f;
    public final xe<?, Float> g;

    @Nullable
    public final xe<?, Float> h;
    public final xe<?, Float> i;

    @Nullable
    public final xe<?, Float> j;
    public final xe<?, Float> k;

    @Nullable
    public we l;
    public boolean m;

    public re(wd wdVar, ch chVar, tg tgVar) {
        xe<Float, Float> xeVarA;
        this.c = wdVar;
        this.b = tgVar.c();
        tg.a aVarI = tgVar.i();
        this.d = aVarI;
        xe<Float, Float> xeVarA2 = tgVar.f().a();
        this.e = xeVarA2;
        xe<PointF, PointF> xeVarA3 = tgVar.g().a();
        this.f = xeVarA3;
        xe<Float, Float> xeVarA4 = tgVar.h().a();
        this.g = xeVarA4;
        xe<Float, Float> xeVarA5 = tgVar.d().a();
        this.i = xeVarA5;
        xe<Float, Float> xeVarA6 = tgVar.e().a();
        this.k = xeVarA6;
        tg.a aVar = tg.a.Star;
        if (aVarI == aVar) {
            this.h = tgVar.a().a();
            xeVarA = tgVar.b().a();
        } else {
            xeVarA = null;
            this.h = null;
        }
        this.j = xeVarA;
        chVar.a(xeVarA2);
        chVar.a(xeVarA3);
        chVar.a(xeVarA4);
        chVar.a(xeVarA5);
        chVar.a(xeVarA6);
        if (aVarI == aVar) {
            chVar.a(this.h);
            chVar.a(this.j);
        }
        xeVarA2.a(this);
        xeVarA3.a(this);
        xeVarA4.a(this);
        xeVarA5.a(this);
        xeVarA6.a(this);
        if (aVarI == aVar) {
            this.h.a(this);
            this.j.a(this);
        }
    }

    @Override // com.kwai.network.a.uf
    public void a(tf tfVar, int i, List<tf> list, tf tfVar2) {
        aa.a(tfVar, i, list, tfVar2, this);
    }

    @Override // com.kwai.network.a.qe
    public Path b() {
        float f;
        float f2;
        float f3;
        float f4;
        float fCos;
        float fSin;
        double d;
        double d2;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        double d3;
        float f12;
        if (this.m) {
            return this.a;
        }
        this.a.reset();
        int iOrdinal = this.d.ordinal();
        double dFloatValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (iOrdinal == 0) {
            float fFloatValue = this.e.f().floatValue();
            xe<?, Float> xeVar = this.g;
            if (xeVar != null) {
                dFloatValue = xeVar.f().floatValue();
            }
            double radians = Math.toRadians(dFloatValue - 90.0d);
            double d4 = fFloatValue;
            float f13 = (float) (6.283185307179586d / d4);
            float f14 = f13 / 2.0f;
            float f15 = fFloatValue - ((int) fFloatValue);
            if (f15 != 0.0f) {
                radians += (1.0f - f15) * f14;
            }
            float fFloatValue2 = this.i.f().floatValue();
            xe<?, Float> xeVar2 = this.h;
            float fFloatValue3 = xeVar2 != null ? xeVar2.f().floatValue() : 0.0f;
            xe<?, Float> xeVar3 = this.j;
            float fFloatValue4 = xeVar3 != null ? xeVar3.f().floatValue() / 100.0f : 0.0f;
            xe<?, Float> xeVar4 = this.k;
            float fFloatValue5 = xeVar4 != null ? xeVar4.f().floatValue() / 100.0f : 0.0f;
            if (f15 != 0.0f) {
                f4 = ((fFloatValue2 - fFloatValue3) * f15) + fFloatValue3;
                f2 = 2.0f;
                double d5 = radians;
                double d6 = f4;
                f = f15;
                f3 = f13;
                fCos = (float) (d6 * Math.cos(d5));
                fSin = (float) (d6 * Math.sin(d5));
                this.a.moveTo(fCos, fSin);
                d = d5 + ((f3 * f) / 2.0f);
            } else {
                f = f15;
                f2 = 2.0f;
                double d7 = radians;
                f3 = f13;
                double d8 = fFloatValue2;
                float fCos2 = (float) (Math.cos(d7) * d8);
                float fSin2 = (float) (d8 * Math.sin(d7));
                this.a.moveTo(fCos2, fSin2);
                f4 = 0.0f;
                fCos = fCos2;
                fSin = fSin2;
                d = d7 + f14;
            }
            double dCeil = Math.ceil(d4) * 2.0d;
            double d9 = d;
            float f16 = f2;
            int i = 0;
            boolean z = false;
            while (true) {
                double d10 = i;
                if (d10 >= dCeil) {
                    break;
                }
                float f17 = z ? fFloatValue2 : fFloatValue3;
                if (f4 == 0.0f || d10 != dCeil - 2.0d) {
                    d2 = d10;
                    f5 = f14;
                } else {
                    f5 = (f3 * f) / f16;
                    d2 = d10;
                }
                float f18 = (f4 == 0.0f || d2 != dCeil - 1.0d) ? f17 : f4;
                float f19 = f3;
                double d11 = f18;
                float fCos3 = (float) (d11 * Math.cos(d9));
                double d12 = dCeil;
                float fSin3 = (float) (d11 * Math.sin(d9));
                if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                    this.a.lineTo(fCos3, fSin3);
                    f9 = fCos3;
                    f8 = fSin3;
                    f6 = f14;
                    f7 = f4;
                } else {
                    f6 = f14;
                    f7 = f4;
                    double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    float f20 = fCos;
                    float f21 = fSin;
                    f8 = fSin3;
                    double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan22);
                    float fSin5 = (float) Math.sin(dAtan22);
                    float f22 = z ? fFloatValue4 : fFloatValue5;
                    float f23 = z ? fFloatValue5 : fFloatValue4;
                    float f24 = (z ? fFloatValue3 : fFloatValue2) * f22 * 0.47829f;
                    float f25 = fCos4 * f24;
                    float f26 = f24 * fSin4;
                    float f27 = (z ? fFloatValue2 : fFloatValue3) * f23 * 0.47829f;
                    float f28 = fCos5 * f27;
                    float f29 = f27 * fSin5;
                    if (f15 != 0.0f) {
                        if (i == 0) {
                            f25 *= f;
                            f26 *= f;
                        } else if (d2 == d12 - 1.0d) {
                            f28 *= f;
                            f29 *= f;
                        }
                    }
                    f9 = fCos3;
                    this.a.cubicTo(f20 - f25, f21 - f26, fCos3 + f28, f8 + f29, f9, f8);
                }
                d9 += f5;
                z = !z;
                i++;
                f3 = f19;
                f14 = f6;
                f4 = f7;
                fCos = f9;
                fSin = f8;
                dCeil = d12;
            }
            PointF pointFF = this.f.f();
            this.a.offset(pointFF.x, pointFF.y);
            this.a.close();
        } else if (iOrdinal == 1) {
            int iFloor = (int) Math.floor(this.e.f().floatValue());
            xe<?, Float> xeVar5 = this.g;
            if (xeVar5 != null) {
                dFloatValue = xeVar5.f().floatValue();
            }
            double radians2 = Math.toRadians(dFloatValue - 90.0d);
            double d13 = iFloor;
            float fFloatValue6 = this.k.f().floatValue() / 100.0f;
            float fFloatValue7 = this.i.f().floatValue();
            double d14 = fFloatValue7;
            float fCos6 = (float) (d14 * Math.cos(radians2));
            float fSin6 = (float) (d14 * Math.sin(radians2));
            this.a.moveTo(fCos6, fSin6);
            double d15 = (float) (6.283185307179586d / d13);
            double d16 = radians2 + d15;
            double dCeil2 = Math.ceil(d13);
            float f30 = fCos6;
            int i2 = 0;
            while (i2 < dCeil2) {
                float fCos7 = (float) (d14 * Math.cos(d16));
                float fSin7 = (float) (Math.sin(d16) * d14);
                if (fFloatValue6 != 0.0f) {
                    f10 = fFloatValue6;
                    f11 = fFloatValue7;
                    double dAtan23 = (float) (Math.atan2(fSin6, f30) - 1.5707963267948966d);
                    float fCos8 = (float) Math.cos(dAtan23);
                    float fSin8 = (float) Math.sin(dAtan23);
                    float f31 = f30;
                    d3 = d16;
                    f12 = fCos7;
                    double dAtan24 = (float) (Math.atan2(fSin7, f12) - 1.5707963267948966d);
                    float f32 = f11 * f10 * 0.25f;
                    this.a.cubicTo(f31 - (fCos8 * f32), fSin6 - (f32 * fSin8), f12 + (((float) Math.cos(dAtan24)) * f32), fSin7 + (f32 * ((float) Math.sin(dAtan24))), fCos7, fSin7);
                    fSin6 = fSin7;
                } else {
                    f10 = fFloatValue6;
                    f11 = fFloatValue7;
                    d3 = d16;
                    f12 = fCos7;
                    fSin6 = fSin7;
                    this.a.lineTo(f12, fSin6);
                }
                d16 = d3 + d15;
                i2++;
                f30 = f12;
                fFloatValue6 = f10;
                fFloatValue7 = f11;
            }
            PointF pointFF2 = this.f.f();
            this.a.offset(pointFF2.x, pointFF2.y);
            this.a.close();
        }
        this.a.close();
        ei.a(this.a, this.l);
        this.m = true;
        return this.a;
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.b;
    }

    @Override // com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        xe xeVar;
        xe<?, Float> xeVar2;
        if (t == ae.o) {
            xeVar = this.e;
        } else if (t == ae.p) {
            xeVar = this.g;
        } else {
            if (t != ae.h) {
                if (t != ae.q || (xeVar2 = this.h) == null) {
                    if (t == ae.r) {
                        xeVar = this.i;
                    } else if (t != ae.s || (xeVar2 = this.j) == null) {
                        if (t != ae.t) {
                            return;
                        } else {
                            xeVar = this.k;
                        }
                    }
                }
                xeVar2.a((hi<Float>) hiVar);
                return;
            }
            xeVar = this.f;
        }
        xeVar.a(hiVar);
    }

    @Override // com.kwai.network.a.xe.a
    public void a() {
        this.m = false;
        this.c.invalidateSelf();
    }

    @Override // com.kwai.network.a.he
    public void a(List<he> list, List<he> list2) {
        for (int i = 0; i < list.size(); i++) {
            he heVar = list.get(i);
            if (heVar instanceof we) {
                we weVar = (we) heVar;
                if (weVar.c == bh.a.Simultaneously) {
                    this.l = weVar;
                    weVar.b.add(this);
                }
            }
        }
    }
}
