package com.bytedance.adsdk.kg.gff.gff;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.bytedance.adsdk.kg.gff.gff.rb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class kg extends fxn {
    private final Paint dgx;
    private final RectF hie;
    private final RectF jq;
    private boolean mvp;

    /* renamed from: sg */
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> f19890sg;
    private final List<fxn> tw;

    /* renamed from: com.bytedance.adsdk.kg.gff.gff.kg$1 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] fxn;

        static {
            int[] iArr = new int[rb.kg.values().length];
            fxn = iArr;
            try {
                iArr[rb.kg.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                fxn[rb.kg.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public kg(com.bytedance.adsdk.kg.jq jqVar, rb rbVar, List<rb> list, com.bytedance.adsdk.kg.sg sgVar, Context context) {
        int i;
        fxn fxnVar;
        rb.kg kgVarMvp;
        int i2;
        super(jqVar, rbVar);
        this.tw = new ArrayList();
        this.jq = new RectF();
        this.hie = new RectF();
        this.dgx = new Paint();
        this.mvp = true;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarUms = rbVar.ums();
        if (kgVarUms != null) {
            com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn = kgVarUms.fxn();
            this.f19890sg = fxnVarFxn;
            fxn(fxnVarFxn);
            this.f19890sg.fxn(this);
        } else {
            this.f19890sg = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(sgVar.rlu().size());
        int size = list.size() - 1;
        fxn fxnVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            rb rbVar2 = list.get(size);
            fxn fxnVarFxn2 = fxn.fxn(this, rbVar2, jqVar, sgVar, context);
            if (fxnVarFxn2 != null) {
                longSparseArray.put(fxnVarFxn2.kg().rb(), fxnVarFxn2);
                if (fxnVar2 != null) {
                    fxnVar2.fxn(fxnVarFxn2);
                    fxnVar2 = null;
                } else {
                    this.tw.add(0, fxnVarFxn2);
                    if (rbVar2 != null && (kgVarMvp = rbVar2.mvp()) != null && ((i2 = AnonymousClass1.fxn[kgVarMvp.ordinal()]) == 1 || i2 == 2)) {
                        fxnVar2 = fxnVarFxn2;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            fxn fxnVar3 = (fxn) longSparseArray.get(longSparseArray.keyAt(i));
            if (fxnVar3 != null && (fxnVar = (fxn) longSparseArray.get(fxnVar3.kg().rlu())) != null) {
                fxnVar3.kg(fxnVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn
    public void fxn(boolean z) {
        super.fxn(z);
        Iterator<fxn> it = this.tw.iterator();
        while (it.hasNext()) {
            it.next().fxn(z);
        }
    }

    public void kg(boolean z) {
        this.mvp = z;
    }

    public List<fxn> mvp() {
        return this.tw;
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn
    public void kg(Canvas canvas, Matrix matrix, int i) {
        super.kg(canvas, matrix, i);
        com.bytedance.adsdk.kg.rb.fxn("CompositionLayer#draw");
        this.hie.set(0.0f, 0.0f, this.gff.tw(), this.gff.jq());
        matrix.mapRect(this.hie);
        boolean z = this.kg.jq() && this.tw.size() > 1 && i != 255;
        if (z) {
            this.dgx.setAlpha(i);
            com.bytedance.adsdk.kg.bh.bh.fxn(canvas, this.hie, this.dgx);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.tw.size() - 1; size >= 0; size--) {
            if (((this.mvp || !"__container".equals(this.gff.bh())) && !this.hie.isEmpty()) ? canvas.clipRect(this.hie) : true) {
                this.tw.get(size).fxn(canvas, matrix, i);
            }
        }
        canvas.restore();
        com.bytedance.adsdk.kg.rb.kg("CompositionLayer#draw");
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn, com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(RectF rectF, Matrix matrix, boolean z) {
        super.fxn(rectF, matrix, z);
        for (int size = this.tw.size() - 1; size >= 0; size--) {
            this.jq.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.tw.get(size).fxn(this.jq, this.fxn, true);
            rectF.union(this.jq);
        }
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn
    public void fxn(float f) {
        super.fxn(f);
        if (this.f19890sg != null) {
            f = ((this.f19890sg.sg().floatValue() * this.gff.fxn().mvp()) - this.gff.fxn().bh()) / (this.kg.ke().rmu() + 0.01f);
        }
        if (this.f19890sg == null) {
            f -= this.gff.gff();
        }
        if (this.gff.kg() != 0.0f && !"__container".equals(this.gff.bh())) {
            f /= this.gff.kg();
        }
        for (int size = this.tw.size() - 1; size >= 0; size--) {
            this.tw.get(size).fxn(f);
        }
    }
}
