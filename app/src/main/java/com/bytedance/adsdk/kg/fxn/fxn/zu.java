package com.bytedance.adsdk.kg.fxn.fxn;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.camera.video.AudioStats;
import com.bytedance.adsdk.kg.fxn.kg.fxn;
import com.bytedance.adsdk.kg.gff.kg.hie;
import com.bytedance.adsdk.kg.gff.kg.ud;
import java.util.List;

/* loaded from: classes3.dex */
public class zu implements dgx, rlu, fxn.InterfaceC0131fxn {
    private final boolean bh;
    private boolean ckl;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> dgx;
    private final com.bytedance.adsdk.kg.jq gff;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> hie;
    private final hie.fxn hm;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> jq;
    private final String kg;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> mvp;
    private final boolean rb;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> rlu;

    /* renamed from: sg, reason: collision with root package name */
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> f19880sg;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, PointF> tw;
    private final Path fxn = new Path();
    private final kg zu = new kg();

    /* renamed from: com.bytedance.adsdk.kg.fxn.fxn.zu$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] fxn;

        static {
            int[] iArr = new int[hie.fxn.values().length];
            fxn = iArr;
            try {
                iArr[hie.fxn.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                fxn[hie.fxn.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public zu(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.gff.kg.hie hieVar) {
        this.gff = jqVar;
        this.kg = hieVar.fxn();
        hie.fxn fxnVarKg = hieVar.kg();
        this.hm = fxnVarKg;
        this.rb = hieVar.hie();
        this.bh = hieVar.dgx();
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn = hieVar.gff().fxn();
        this.f19880sg = fxnVarFxn;
        com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> fxnVarFxn2 = hieVar.hm().fxn();
        this.tw = fxnVarFxn2;
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn3 = hieVar.rb().fxn();
        this.jq = fxnVarFxn3;
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn4 = hieVar.sg().fxn();
        this.dgx = fxnVarFxn4;
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn5 = hieVar.jq().fxn();
        this.rlu = fxnVarFxn5;
        hie.fxn fxnVar2 = hie.fxn.STAR;
        if (fxnVarKg == fxnVar2) {
            this.hie = hieVar.bh().fxn();
            this.mvp = hieVar.tw().fxn();
        } else {
            this.hie = null;
            this.mvp = null;
        }
        fxnVar.fxn(fxnVarFxn);
        fxnVar.fxn(fxnVarFxn2);
        fxnVar.fxn(fxnVarFxn3);
        fxnVar.fxn(fxnVarFxn4);
        fxnVar.fxn(fxnVarFxn5);
        if (fxnVarKg == fxnVar2) {
            fxnVar.fxn(this.hie);
            fxnVar.fxn(this.mvp);
        }
        fxnVarFxn.fxn(this);
        fxnVarFxn2.fxn(this);
        fxnVarFxn3.fxn(this);
        fxnVarFxn4.fxn(this);
        fxnVarFxn5.fxn(this);
        if (fxnVarKg == fxnVar2) {
            this.hie.fxn(this);
            this.mvp.fxn(this);
        }
    }

    private void gff() {
        float f;
        float f2;
        int i;
        float fCos;
        float fSin;
        float f3;
        float f4;
        double d;
        float f5;
        int i2;
        float f6;
        double d2;
        float f7;
        float f8;
        double d3;
        float f9;
        float f10;
        float fFloatValue = this.f19880sg.sg().floatValue();
        double radians = Math.toRadians((this.jq == null ? AudioStats.AUDIO_AMPLITUDE_NONE : r2.sg().floatValue()) - 90.0d);
        double d4 = fFloatValue;
        float f11 = (float) (6.283185307179586d / d4);
        if (this.bh) {
            f11 *= -1.0f;
        }
        float f12 = f11 / 2.0f;
        float f13 = fFloatValue - ((int) fFloatValue);
        int i3 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
        if (i3 != 0) {
            radians += (1.0f - f13) * f12;
        }
        float fFloatValue2 = this.dgx.sg().floatValue();
        float fFloatValue3 = this.hie.sg().floatValue();
        com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> fxnVar = this.mvp;
        float fFloatValue4 = fxnVar != null ? fxnVar.sg().floatValue() / 100.0f : 0.0f;
        com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> fxnVar2 = this.rlu;
        float fFloatValue5 = fxnVar2 != null ? fxnVar2.sg().floatValue() / 100.0f : 0.0f;
        if (i3 != 0) {
            f5 = ((fFloatValue2 - fFloatValue3) * f13) + fFloatValue3;
            f2 = 0.0f;
            i = i3;
            double d5 = f5;
            f = 2.0f;
            float fCos2 = (float) (d5 * Math.cos(radians));
            fSin = (float) (d5 * Math.sin(radians));
            this.fxn.moveTo(fCos2, fSin);
            d = radians + ((f11 * f13) / 2.0f);
            f3 = f13;
            fCos = fCos2;
            f4 = f12;
        } else {
            f = 2.0f;
            f2 = 0.0f;
            i = i3;
            double d6 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d6);
            fSin = (float) (d6 * Math.sin(radians));
            this.fxn.moveTo(fCos, fSin);
            f3 = f13;
            f4 = f12;
            d = radians + f4;
            f5 = 0.0f;
        }
        double dCeil = Math.ceil(d4) * 2.0d;
        int i4 = 0;
        boolean z = false;
        double d7 = d;
        float f14 = fSin;
        float f15 = fCos;
        double d8 = d7;
        while (true) {
            double d9 = i4;
            if (d9 >= dCeil) {
                PointF pointFSg = this.tw.sg();
                this.fxn.offset(pointFSg.x, pointFSg.y);
                this.fxn.close();
                return;
            }
            float f16 = z ? fFloatValue2 : fFloatValue3;
            if (f5 == f2 || d9 != dCeil - 2.0d) {
                i2 = i4;
                f6 = f4;
            } else {
                i2 = i4;
                f6 = (f11 * f3) / f;
            }
            if (f5 == f2 || d9 != dCeil - 1.0d) {
                d2 = d9;
                f7 = f16;
            } else {
                d2 = d9;
                f7 = f5;
            }
            double d10 = f7;
            float fCos3 = (float) (d10 * Math.cos(d8));
            float f17 = f11;
            float fSin2 = (float) (d10 * Math.sin(d8));
            if (fFloatValue4 == f2 && fFloatValue5 == f2) {
                this.fxn.lineTo(fCos3, fSin2);
                f10 = fCos3;
                f9 = fSin2;
                f8 = f4;
                d3 = d8;
            } else {
                f8 = f4;
                d3 = d8;
                double dAtan2 = (float) (Math.atan2(f14, f15) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f18 = f15;
                float f19 = f14;
                f9 = fSin2;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin4 = (float) Math.sin(dAtan22);
                float f20 = z ? fFloatValue4 : fFloatValue5;
                float f21 = z ? fFloatValue5 : fFloatValue4;
                float f22 = (z ? fFloatValue3 : fFloatValue2) * f20 * 0.47829f;
                float f23 = fCos4 * f22;
                float f24 = f22 * fSin3;
                float f25 = (z ? fFloatValue2 : fFloatValue3) * f21 * 0.47829f;
                float f26 = fCos5 * f25;
                float f27 = f25 * fSin4;
                if (i != 0) {
                    if (i2 == 0) {
                        f23 *= f3;
                        f24 *= f3;
                    } else if (d2 == dCeil - 1.0d) {
                        f26 *= f3;
                        f27 *= f3;
                    }
                }
                f10 = fCos3;
                this.fxn.cubicTo(f18 - f23, f19 - f24, fCos3 + f26, f9 + f27, f10, f9);
            }
            d8 = d3 + f6;
            z = !z;
            i4 = i2 + 1;
            f4 = f8;
            f15 = f10;
            f14 = f9;
            f11 = f17;
        }
    }

    private void kg() {
        this.ckl = false;
        this.gff.invalidateSelf();
    }

    private void rb() {
        double d;
        int iFloor = (int) Math.floor(this.f19880sg.sg().floatValue());
        double radians = Math.toRadians((this.jq == null ? AudioStats.AUDIO_AMPLITUDE_NONE : r2.sg().floatValue()) - 90.0d);
        double d2 = iFloor;
        float fFloatValue = this.rlu.sg().floatValue() / 100.0f;
        float fFloatValue2 = this.dgx.sg().floatValue();
        double d3 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d3);
        float fSin = (float) (Math.sin(radians) * d3);
        this.fxn.moveTo(fCos, fSin);
        double d4 = (float) (6.283185307179586d / d2);
        double d5 = radians + d4;
        double dCeil = Math.ceil(d2);
        int i = 0;
        while (i < dCeil) {
            float fCos2 = (float) (Math.cos(d5) * d3);
            int i2 = i;
            double d6 = d5;
            float fSin2 = (float) (d3 * Math.sin(d5));
            if (fFloatValue != 0.0f) {
                d = dCeil;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.fxn.cubicTo(fCos - (f * fCos3), fSin - (f * fSin3), fCos2 + (((float) Math.cos(dAtan22)) * f), fSin2 + (f * ((float) Math.sin(dAtan22))), fCos2, fSin2);
                fCos = fCos2;
                fSin = fSin2;
            } else {
                fSin = fSin2;
                d = dCeil;
                fCos = fCos2;
                this.fxn.lineTo(fCos, fSin);
            }
            d5 = d6 + d4;
            i = i2 + 1;
            dCeil = d;
        }
        PointF pointFSg = this.tw.sg();
        this.fxn.offset(pointFSg.x, pointFSg.y);
        this.fxn.close();
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        kg();
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rlu
    public Path hm() {
        if (this.ckl) {
            return this.fxn;
        }
        this.fxn.reset();
        if (this.rb) {
            this.ckl = true;
            return this.fxn;
        }
        int i = AnonymousClass1.fxn[this.hm.ordinal()];
        if (i == 1) {
            gff();
        } else if (i == 2) {
            rb();
        }
        this.fxn.close();
        this.zu.fxn(this.fxn);
        this.ckl = true;
        return this.fxn;
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.gff
    public void fxn(List<gff> list, List<gff> list2) {
        for (int i = 0; i < list.size(); i++) {
            gff gffVar = list.get(i);
            if (gffVar instanceof ums) {
                ums umsVar = (ums) gffVar;
                if (umsVar.kg() == ud.fxn.SIMULTANEOUSLY) {
                    this.zu.fxn(umsVar);
                    umsVar.fxn(this);
                }
            }
        }
    }
}
