package com.bytedance.adsdk.kg.gff.gff;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.bytedance.adsdk.kg.fxn.kg.ckl;
import com.bytedance.adsdk.kg.gff.fxn.dgx;
import com.bytedance.adsdk.kg.gff.kg;
import com.bytedance.adsdk.kg.gff.kg.xdg;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class jq extends com.bytedance.adsdk.kg.gff.gff.fxn {
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> bx;
    private final ckl ckl;
    private final Paint dgx;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> dx;
    private final Paint hie;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> iwp;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> je;
    private final Matrix jq;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> jz;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> ke;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Typeface, Typeface> mve;
    private final Map<com.bytedance.adsdk.kg.gff.hm, List<com.bytedance.adsdk.kg.fxn.fxn.hm>> mvp;
    private final LongSparseArray<String> rlu;
    private final com.bytedance.adsdk.kg.sg rmu;

    /* renamed from: sg, reason: collision with root package name */
    private final StringBuilder f19889sg;
    private final RectF tw;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> ud;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> uhw;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> ums;
    private final com.bytedance.adsdk.kg.jq xdg;
    private final List<fxn> zu;

    /* renamed from: com.bytedance.adsdk.kg.gff.gff.jq$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] fxn;

        static {
            int[] iArr = new int[kg.fxn.values().length];
            fxn = iArr;
            try {
                iArr[kg.fxn.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                fxn[kg.fxn.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                fxn[kg.fxn.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class fxn {
        private String fxn;
        private float kg;

        private fxn() {
            this.fxn = "";
            this.kg = 0.0f;
        }

        public void fxn(String str, float f) {
            this.fxn = str;
            this.kg = f;
        }
    }

    public jq(com.bytedance.adsdk.kg.jq jqVar, rb rbVar) {
        com.bytedance.adsdk.kg.gff.fxn.kg kgVar;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVar2;
        com.bytedance.adsdk.kg.gff.fxn.fxn fxnVar;
        com.bytedance.adsdk.kg.gff.fxn.fxn fxnVar2;
        super(jqVar, rbVar);
        this.f19889sg = new StringBuilder(2);
        this.tw = new RectF();
        this.jq = new Matrix();
        int i = 1;
        this.hie = new Paint(i) { // from class: com.bytedance.adsdk.kg.gff.gff.jq.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.dgx = new Paint(i) { // from class: com.bytedance.adsdk.kg.gff.gff.jq.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.mvp = new HashMap();
        this.rlu = new LongSparseArray<>();
        this.zu = new ArrayList();
        this.xdg = jqVar;
        this.rmu = rbVar.fxn();
        ckl cklVarFxn = rbVar.ud().fxn();
        this.ckl = cklVarFxn;
        cklVarFxn.fxn(this);
        fxn(cklVarFxn);
        dgx dgxVarDx = rbVar.dx();
        if (dgxVarDx != null && (fxnVar2 = dgxVarDx.fxn) != null) {
            com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVarFxn = fxnVar2.fxn();
            this.je = fxnVarFxn;
            fxnVarFxn.fxn(this);
            fxn(this.je);
        }
        if (dgxVarDx != null && (fxnVar = dgxVarDx.kg) != null) {
            com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVarFxn2 = fxnVar.fxn();
            this.dx = fxnVarFxn2;
            fxnVarFxn2.fxn(this);
            fxn(this.dx);
        }
        if (dgxVarDx != null && (kgVar2 = dgxVarDx.gff) != null) {
            com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn3 = kgVar2.fxn();
            this.iwp = fxnVarFxn3;
            fxnVarFxn3.fxn(this);
            fxn(this.iwp);
        }
        if (dgxVarDx == null || (kgVar = dgxVarDx.hm) == null) {
            return;
        }
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn4 = kgVar.fxn();
        this.bx = fxnVarFxn4;
        fxnVarFxn4.fxn(this);
        fxn(this.bx);
    }

    private boolean gff(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn, com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(RectF rectF, Matrix matrix, boolean z) {
        super.fxn(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.rmu.hm().width(), this.rmu.hm().height());
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn
    public void kg(Canvas canvas, Matrix matrix, int i) {
        super.kg(canvas, matrix, i);
        com.bytedance.adsdk.kg.gff.kg kgVarSg = this.ckl.sg();
        com.bytedance.adsdk.kg.gff.gff gffVar = this.rmu.ckl().get(kgVarSg.kg);
        if (gffVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        fxn(kgVarSg, matrix);
        if (this.xdg.uhw()) {
            fxn(kgVarSg, matrix, gffVar, canvas);
        } else {
            fxn(kgVarSg, gffVar, canvas);
        }
        canvas.restore();
    }

    private void fxn(com.bytedance.adsdk.kg.gff.kg kgVar, Matrix matrix) {
        com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVar = this.ud;
        if (fxnVar != null) {
            this.hie.setColor(fxnVar.sg().intValue());
        } else {
            com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVar2 = this.je;
            if (fxnVar2 != null) {
                this.hie.setColor(fxnVar2.sg().intValue());
            } else {
                this.hie.setColor(kgVar.tw);
            }
        }
        com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVar3 = this.ums;
        if (fxnVar3 != null) {
            this.dgx.setColor(fxnVar3.sg().intValue());
        } else {
            com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVar4 = this.dx;
            if (fxnVar4 != null) {
                this.dgx.setColor(fxnVar4.sg().intValue());
            } else {
                this.dgx.setColor(kgVar.jq);
            }
        }
        int iIntValue = ((this.hm.fxn() == null ? 100 : this.hm.fxn().sg().intValue()) * 255) / 100;
        this.hie.setAlpha(iIntValue);
        this.dgx.setAlpha(iIntValue);
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVar5 = this.jz;
        if (fxnVar5 != null) {
            this.dgx.setStrokeWidth(fxnVar5.sg().floatValue());
            return;
        }
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVar6 = this.iwp;
        if (fxnVar6 != null) {
            this.dgx.setStrokeWidth(fxnVar6.sg().floatValue());
        } else {
            this.dgx.setStrokeWidth(kgVar.hie * com.bytedance.adsdk.kg.bh.bh.fxn());
        }
    }

    private fxn kg(int i) {
        for (int size = this.zu.size(); size < i; size++) {
            this.zu.add(new fxn());
        }
        return this.zu.get(i - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(com.bytedance.adsdk.kg.gff.kg r17, android.graphics.Matrix r18, com.bytedance.adsdk.kg.gff.gff r19, android.graphics.Canvas r20) {
        /*
            r16 = this;
            r0 = r16
            r7 = r17
            com.bytedance.adsdk.kg.fxn.kg.fxn<java.lang.Float, java.lang.Float> r1 = r0.ke
            if (r1 == 0) goto L13
            java.lang.Object r1 = r1.sg()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L15
        L13:
            float r1 = r7.gff
        L15:
            r2 = 1120403456(0x42c80000, float:100.0)
            float r4 = r1 / r2
            float r8 = com.bytedance.adsdk.kg.bh.bh.fxn(r18)
            java.lang.String r1 = r7.fxn
            java.util.List r9 = r0.fxn(r1)
            int r10 = r9.size()
            int r1 = r7.rb
            float r1 = (float) r1
            r2 = 1092616192(0x41200000, float:10.0)
            float r1 = r1 / r2
            com.bytedance.adsdk.kg.fxn.kg.fxn<java.lang.Float, java.lang.Float> r2 = r0.uhw
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r2.sg()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
        L3b:
            float r1 = r1 + r2
        L3c:
            r5 = r1
            goto L4d
        L3e:
            com.bytedance.adsdk.kg.fxn.kg.fxn<java.lang.Float, java.lang.Float> r2 = r0.bx
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r2.sg()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            goto L3b
        L4d:
            r11 = 0
            r1 = -1
            r12 = r1
            r13 = r11
        L51:
            if (r13 >= r10) goto La7
            java.lang.Object r1 = r9.get(r13)
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r2 = r7.rlu
            if (r2 != 0) goto L5f
            r2 = 0
            goto L61
        L5f:
            float r2 = r2.x
        L61:
            r6 = 1
            r3 = r19
            java.util.List r14 = r0.fxn(r1, r2, r3, r4, r5, r6)
            r15 = r11
        L69:
            int r1 = r14.size()
            if (r15 >= r1) goto L9d
            java.lang.Object r1 = r14.get(r15)
            com.bytedance.adsdk.kg.gff.gff.jq$fxn r1 = (com.bytedance.adsdk.kg.gff.gff.jq.fxn) r1
            int r12 = r12 + 1
            r20.save()
            float r2 = com.bytedance.adsdk.kg.gff.gff.jq.fxn.fxn(r1)
            r3 = r20
            r0.fxn(r3, r7, r12, r2)
            java.lang.String r1 = com.bytedance.adsdk.kg.gff.gff.jq.fxn.kg(r1)
            r6 = r4
            r2 = r7
            r4 = r3
            r7 = r5
            r5 = r8
            r3 = r19
            r0.fxn(r1, r2, r3, r4, r5, r6, r7)
            r4 = r6
            r20.restore()
            int r15 = r15 + 1
            r0 = r16
            r5 = r7
            r7 = r17
            goto L69
        L9d:
            r7 = r5
            r5 = r8
            int r13 = r13 + 1
            r0 = r16
            r5 = r7
            r7 = r17
            goto L51
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.kg.gff.gff.jq.fxn(com.bytedance.adsdk.kg.gff.kg, android.graphics.Matrix, com.bytedance.adsdk.kg.gff.gff, android.graphics.Canvas):void");
    }

    private void fxn(String str, com.bytedance.adsdk.kg.gff.kg kgVar, com.bytedance.adsdk.kg.gff.gff gffVar, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            com.bytedance.adsdk.kg.gff.hm hmVar = this.rmu.zu().get(com.bytedance.adsdk.kg.gff.hm.fxn(str.charAt(i), gffVar.fxn(), gffVar.gff()));
            if (hmVar != null) {
                fxn(hmVar, f2, kgVar, canvas);
                canvas.translate((((float) hmVar.kg()) * f2 * com.bytedance.adsdk.kg.bh.bh.fxn()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(com.bytedance.adsdk.kg.gff.kg r13, com.bytedance.adsdk.kg.gff.gff r14, android.graphics.Canvas r15) {
        /*
            r12 = this;
            android.graphics.Typeface r0 = r12.fxn(r14)
            if (r0 != 0) goto L9
        L6:
            r3 = r12
            goto Ld1
        L9:
            java.lang.String r1 = r13.fxn
            com.bytedance.adsdk.kg.jq r2 = r12.xdg
            com.bytedance.adsdk.kg.dx r2 = r2.bx()
            if (r2 == 0) goto L1b
            java.lang.String r3 = r12.jq()
            java.lang.String r1 = r2.kg(r3, r1)
        L1b:
            android.graphics.Paint r2 = r12.hie
            r2.setTypeface(r0)
            com.bytedance.adsdk.kg.fxn.kg.fxn<java.lang.Float, java.lang.Float> r0 = r12.ke
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r0.sg()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L31
        L2f:
            float r0 = r13.gff
        L31:
            android.graphics.Paint r2 = r12.hie
            float r3 = com.bytedance.adsdk.kg.bh.bh.fxn()
            float r3 = r3 * r0
            r2.setTextSize(r3)
            android.graphics.Paint r2 = r12.dgx
            android.graphics.Paint r3 = r12.hie
            android.graphics.Typeface r3 = r3.getTypeface()
            r2.setTypeface(r3)
            android.graphics.Paint r2 = r12.dgx
            android.graphics.Paint r3 = r12.hie
            float r3 = r3.getTextSize()
            r2.setTextSize(r3)
            int r2 = r13.rb
            float r2 = (float) r2
            r3 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r3
            com.bytedance.adsdk.kg.fxn.kg.fxn<java.lang.Float, java.lang.Float> r3 = r12.uhw
            if (r3 == 0) goto L67
            java.lang.Object r3 = r3.sg()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
        L65:
            float r2 = r2 + r3
            goto L76
        L67:
            com.bytedance.adsdk.kg.fxn.kg.fxn<java.lang.Float, java.lang.Float> r3 = r12.bx
            if (r3 == 0) goto L76
            java.lang.Object r3 = r3.sg()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L65
        L76:
            float r3 = com.bytedance.adsdk.kg.bh.bh.fxn()
            float r2 = r2 * r3
            float r2 = r2 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r8 = r2 / r0
            java.util.List r0 = r12.fxn(r1)
            int r1 = r0.size()
            r2 = 0
            r3 = -1
            r11 = r2
            r10 = r3
        L8c:
            if (r11 >= r1) goto L6
            java.lang.Object r3 = r0.get(r11)
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            android.graphics.PointF r3 = r13.rlu
            if (r3 != 0) goto L9c
            r3 = 0
        L9a:
            r5 = r3
            goto L9f
        L9c:
            float r3 = r3.x
            goto L9a
        L9f:
            r7 = 0
            r9 = 0
            r3 = r12
            r6 = r14
            java.util.List r14 = r3.fxn(r4, r5, r6, r7, r8, r9)
            r4 = r2
        La8:
            int r5 = r14.size()
            if (r4 >= r5) goto Lcd
            java.lang.Object r5 = r14.get(r4)
            com.bytedance.adsdk.kg.gff.gff.jq$fxn r5 = (com.bytedance.adsdk.kg.gff.gff.jq.fxn) r5
            int r10 = r10 + 1
            r15.save()
            float r7 = com.bytedance.adsdk.kg.gff.gff.jq.fxn.fxn(r5)
            r12.fxn(r15, r13, r10, r7)
            java.lang.String r5 = com.bytedance.adsdk.kg.gff.gff.jq.fxn.kg(r5)
            r12.fxn(r5, r13, r15, r8)
            r15.restore()
            int r4 = r4 + 1
            goto La8
        Lcd:
            int r11 = r11 + 1
            r14 = r6
            goto L8c
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.kg.gff.gff.jq.fxn(com.bytedance.adsdk.kg.gff.kg, com.bytedance.adsdk.kg.gff.gff, android.graphics.Canvas):void");
    }

    private void fxn(Canvas canvas, com.bytedance.adsdk.kg.gff.kg kgVar, int i, float f) {
        PointF pointF = kgVar.mvp;
        PointF pointF2 = kgVar.rlu;
        float fFxn = com.bytedance.adsdk.kg.bh.bh.fxn();
        float f2 = (i * kgVar.bh * fFxn) + (pointF == null ? 0.0f : (kgVar.bh * 0.6f * fFxn) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = AnonymousClass3.fxn[kgVar.hm.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else {
            if (i2 != 3) {
                return;
            }
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    private Typeface fxn(com.bytedance.adsdk.kg.gff.gff gffVar) {
        Typeface typefaceSg;
        com.bytedance.adsdk.kg.fxn.kg.fxn<Typeface, Typeface> fxnVar = this.mve;
        if (fxnVar != null && (typefaceSg = fxnVar.sg()) != null) {
            return typefaceSg;
        }
        Typeface typefaceFxn = this.xdg.fxn(gffVar);
        return typefaceFxn != null ? typefaceFxn : gffVar.hm();
    }

    private List<String> fxn(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private void fxn(String str, com.bytedance.adsdk.kg.gff.kg kgVar, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strFxn = fxn(str, length);
            length += strFxn.length();
            fxn(strFxn, kgVar, canvas);
            canvas.translate(this.hie.measureText(strFxn) + f, 0.0f);
        }
    }

    private List<fxn> fxn(String str, float f, com.bytedance.adsdk.kg.gff.gff gffVar, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                com.bytedance.adsdk.kg.gff.hm hmVar = this.rmu.zu().get(com.bytedance.adsdk.kg.gff.hm.fxn(cCharAt, gffVar.fxn(), gffVar.gff()));
                if (hmVar != null) {
                    fMeasureText = ((float) hmVar.kg()) * f2 * com.bytedance.adsdk.kg.bh.bh.fxn();
                }
            } else {
                fMeasureText = this.hie.measureText(str.substring(i4, i4 + 1));
            }
            float f7 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = f7;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                fxn fxnVarKg = kg(i);
                if (i3 == i2) {
                    fxnVarKg.fxn(str.substring(i2, i4).trim(), (f4 - f7) - ((r9.length() - r7.length()) * f6));
                    i2 = i4;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    fxnVarKg.fxn(str.substring(i2, i3 - 1).trim(), ((f4 - f5) - ((r7.length() - r13.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            kg(i).fxn(str.substring(i2), f4);
        }
        return this.zu.subList(0, i);
    }

    private void fxn(com.bytedance.adsdk.kg.gff.hm hmVar, float f, com.bytedance.adsdk.kg.gff.kg kgVar, Canvas canvas) {
        List<com.bytedance.adsdk.kg.fxn.fxn.hm> listFxn = fxn(hmVar);
        for (int i = 0; i < listFxn.size(); i++) {
            Path pathHm = listFxn.get(i).hm();
            pathHm.computeBounds(this.tw, false);
            this.jq.reset();
            this.jq.preTranslate(0.0f, (-kgVar.f19896sg) * com.bytedance.adsdk.kg.bh.bh.fxn());
            this.jq.preScale(f, f);
            pathHm.transform(this.jq);
            if (kgVar.dgx) {
                fxn(pathHm, this.hie, canvas);
                fxn(pathHm, this.dgx, canvas);
            } else {
                fxn(pathHm, this.dgx, canvas);
                fxn(pathHm, this.hie, canvas);
            }
        }
    }

    private void fxn(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void fxn(String str, com.bytedance.adsdk.kg.gff.kg kgVar, Canvas canvas) {
        if (kgVar.dgx) {
            fxn(str, this.hie, canvas);
            fxn(str, this.dgx, canvas);
        } else {
            fxn(str, this.dgx, canvas);
            fxn(str, this.hie, canvas);
        }
    }

    private void fxn(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private List<com.bytedance.adsdk.kg.fxn.fxn.hm> fxn(com.bytedance.adsdk.kg.gff.hm hmVar) {
        if (this.mvp.containsKey(hmVar)) {
            return this.mvp.get(hmVar);
        }
        List<xdg> listFxn = hmVar.fxn();
        int size = listFxn.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new com.bytedance.adsdk.kg.fxn.fxn.hm(this.xdg, this, listFxn.get(i), this.rmu));
        }
        this.mvp.put(hmVar, arrayList);
        return arrayList;
    }

    private String fxn(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!gff(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.rlu.indexOfKey(j) >= 0) {
            return this.rlu.get(j);
        }
        this.f19889sg.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.f19889sg.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.f19889sg.toString();
        this.rlu.put(j, string);
        return string;
    }
}
