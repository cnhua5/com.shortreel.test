package com.bytedance.adsdk.kg.gff.gff;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.kg.fxn.kg.fxn;
import com.bytedance.adsdk.kg.fxn.kg.xdg;
import com.bytedance.adsdk.kg.gff.gff.rb;
import com.bytedance.adsdk.kg.gff.kg.tw;
import com.bytedance.adsdk.kg.gff.kg.zu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public abstract class fxn implements com.bytedance.adsdk.kg.fxn.fxn.rb, fxn.InterfaceC0131fxn {
    private final Matrix ax;
    BlurMaskFilter bh;
    private fxn bx;
    private float ci;
    private final RectF ckl;
    private final Paint dgx;
    private final String dx;
    final Matrix fxn;
    final rb gff;
    private Paint ggo;
    final xdg hm;
    private com.bytedance.adsdk.kg.fxn.kg.hm iwp;
    private final RectF je;
    private fxn jz;
    private final List<com.bytedance.adsdk.kg.fxn.kg.fxn<?, ?>> ke;
    final com.bytedance.adsdk.kg.jq kg;
    private boolean mve;
    private final Paint mvp;
    float rb;
    private final Paint rlu;
    private final RectF rmu;
    private final RectF ud;
    private List<fxn> uhw;
    private com.bytedance.adsdk.kg.fxn.kg.tw ums;
    private final RectF xdg;
    private boolean zn;
    private final Paint zu;

    /* renamed from: sg */
    private final Path f19887sg = new Path();
    private final Matrix tw = new Matrix();
    private final Matrix jq = new Matrix();
    private final Paint hie = new com.bytedance.adsdk.kg.fxn.fxn(1);

    /* renamed from: com.bytedance.adsdk.kg.gff.gff.fxn$1 */
    public class AnonymousClass1 implements fxn.InterfaceC0131fxn {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
        public void fxn() {
            fxn fxnVar = fxn.this;
            fxnVar.kg(fxnVar.iwp.jq() == 1.0f);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.gff.gff.fxn$2 */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] fxn;
        static final /* synthetic */ int[] kg;

        static {
            int[] iArr = new int[tw.fxn.values().length];
            kg = iArr;
            try {
                iArr[tw.fxn.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                kg[tw.fxn.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                kg[tw.fxn.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                kg[tw.fxn.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[rb.fxn.values().length];
            fxn = iArr2;
            try {
                iArr2[rb.fxn.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                fxn[rb.fxn.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                fxn[rb.fxn.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                fxn[rb.fxn.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                fxn[rb.fxn.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                fxn[rb.fxn.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                fxn[rb.fxn.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public fxn(com.bytedance.adsdk.kg.jq jqVar, rb rbVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.dgx = new com.bytedance.adsdk.kg.fxn.fxn(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.mvp = new com.bytedance.adsdk.kg.fxn.fxn(1, mode2);
        com.bytedance.adsdk.kg.fxn.fxn fxnVar = new com.bytedance.adsdk.kg.fxn.fxn(1);
        this.rlu = fxnVar;
        this.zu = new com.bytedance.adsdk.kg.fxn.fxn(PorterDuff.Mode.CLEAR);
        this.ckl = new RectF();
        this.xdg = new RectF();
        this.rmu = new RectF();
        this.je = new RectF();
        this.ud = new RectF();
        this.fxn = new Matrix();
        this.ke = new ArrayList();
        this.mve = true;
        this.rb = 0.0f;
        this.ax = new Matrix();
        this.ci = 1.0f;
        this.kg = jqVar;
        this.gff = rbVar;
        this.dx = rbVar.bh() + "#draw";
        if (rbVar.mvp() == rb.kg.INVERT) {
            fxnVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            fxnVar.setXfermode(new PorterDuffXfermode(mode));
        }
        xdg xdgVarHie = rbVar.ckl().hie();
        this.hm = xdgVarHie;
        xdgVarHie.fxn((fxn.InterfaceC0131fxn) this);
        if (rbVar.hie() != null && !rbVar.hie().isEmpty()) {
            com.bytedance.adsdk.kg.fxn.kg.tw twVar = new com.bytedance.adsdk.kg.fxn.kg.tw(rbVar.hie());
            this.ums = twVar;
            Iterator<com.bytedance.adsdk.kg.fxn.kg.fxn<zu, Path>> it = twVar.kg().iterator();
            while (it.hasNext()) {
                it.next().fxn(this);
            }
            for (com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVar2 : this.ums.gff()) {
                fxn(fxnVar2);
                fxnVar2.fxn(this);
            }
        }
        mvp();
    }

    private void ckl() {
        if (this.uhw != null) {
            return;
        }
        if (this.bx == null) {
            this.uhw = Collections.EMPTY_LIST;
            return;
        }
        this.uhw = new ArrayList();
        for (fxn fxnVar = this.bx; fxnVar != null; fxnVar = fxnVar.bx) {
            this.uhw.add(fxnVar);
        }
    }

    private void mvp() {
        if (this.gff.hm().isEmpty()) {
            kg(true);
            return;
        }
        com.bytedance.adsdk.kg.fxn.kg.hm hmVar = new com.bytedance.adsdk.kg.fxn.kg.hm(this.gff.hm());
        this.iwp = hmVar;
        hmVar.fxn();
        this.iwp.fxn(new fxn.InterfaceC0131fxn() { // from class: com.bytedance.adsdk.kg.gff.gff.fxn.1
            public AnonymousClass1() {
            }

            @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
            public void fxn() {
                fxn fxnVar = fxn.this;
                fxnVar.kg(fxnVar.iwp.jq() == 1.0f);
            }
        });
        kg(this.iwp.sg().floatValue() == 1.0f);
        fxn(this.iwp);
    }

    private void rlu() {
        this.kg.invalidateSelf();
    }

    private boolean zu() {
        if (this.ums.kg().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.ums.fxn().size(); i++) {
            if (this.ums.fxn().get(i).fxn() != tw.fxn.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    public float bh() {
        return this.ci;
    }

    public com.bytedance.adsdk.kg.rb.hie dgx() {
        return this.gff.bx();
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.gff
    public void fxn(List<com.bytedance.adsdk.kg.fxn.fxn.gff> list, List<com.bytedance.adsdk.kg.fxn.fxn.gff> list2) {
    }

    public com.bytedance.adsdk.kg.gff.kg.fxn hie() {
        return this.gff.jz();
    }

    public Matrix hm() {
        return this.ax;
    }

    public String jq() {
        return this.gff.bh();
    }

    public rb kg() {
        return this.gff;
    }

    public String rb() {
        rb rbVar = this.gff;
        if (rbVar != null) {
            return rbVar.sg();
        }
        return null;
    }

    public boolean sg() {
        com.bytedance.adsdk.kg.fxn.kg.tw twVar = this.ums;
        return (twVar == null || twVar.kg().isEmpty()) ? false : true;
    }

    public boolean tw() {
        return this.mve;
    }

    private void hm(Canvas canvas, Matrix matrix, com.bytedance.adsdk.kg.fxn.kg.fxn<zu, Path> fxnVar, com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVar2) {
        com.bytedance.adsdk.kg.bh.bh.fxn(canvas, this.ckl, this.dgx);
        this.f19887sg.set(fxnVar.sg());
        this.f19887sg.transform(matrix);
        this.hie.setAlpha((int) (fxnVar2.sg().intValue() * 2.55f));
        canvas.drawPath(this.f19887sg, this.hie);
        canvas.restore();
    }

    public boolean gff() {
        return this.jz != null;
    }

    public void kg(fxn fxnVar) {
        this.bx = fxnVar;
    }

    public static fxn fxn(kg kgVar, rb rbVar, com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, Context context) {
        switch (AnonymousClass2.fxn[rbVar.dgx().ordinal()]) {
            case 1:
                return new sg(jqVar, rbVar, kgVar, sgVar);
            case 2:
                return new kg(jqVar, rbVar, sgVar.kg(rbVar.sg()), sgVar, context);
            case 3:
                return new tw(jqVar, rbVar);
            case 4:
                if (fxn(jqVar, rbVar, "text:")) {
                    return new gff(jqVar, rbVar, context);
                }
                if (fxn(jqVar, rbVar, "videoview:")) {
                    return new hie(jqVar, rbVar, context);
                }
                return new hm(jqVar, rbVar);
            case 5:
                return new bh(jqVar, rbVar);
            case 6:
                return new jq(jqVar, rbVar);
            default:
                Objects.toString(rbVar.dgx());
                return null;
        }
    }

    private void gff(float f) {
        this.kg.ke().gff().fxn(this.gff.bh(), f);
    }

    private void kg(RectF rectF, Matrix matrix) {
        if (gff() && this.gff.mvp() != rb.kg.INVERT) {
            this.je.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.jz.fxn(this.je, matrix, true);
            if (rectF.intersect(this.je)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void rb(Canvas canvas, Matrix matrix, com.bytedance.adsdk.kg.fxn.kg.fxn<zu, Path> fxnVar, com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVar2) {
        com.bytedance.adsdk.kg.bh.bh.fxn(canvas, this.ckl, this.dgx);
        canvas.drawRect(this.ckl, this.hie);
        this.mvp.setAlpha((int) (fxnVar2.sg().intValue() * 2.55f));
        this.f19887sg.set(fxnVar.sg());
        this.f19887sg.transform(matrix);
        canvas.drawPath(this.f19887sg, this.mvp);
        canvas.restore();
    }

    private void gff(Canvas canvas, Matrix matrix, com.bytedance.adsdk.kg.fxn.kg.fxn<zu, Path> fxnVar, com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVar2) {
        com.bytedance.adsdk.kg.bh.bh.fxn(canvas, this.ckl, this.mvp);
        canvas.drawRect(this.ckl, this.hie);
        this.mvp.setAlpha((int) (fxnVar2.sg().intValue() * 2.55f));
        this.f19887sg.set(fxnVar.sg());
        this.f19887sg.transform(matrix);
        canvas.drawPath(this.f19887sg, this.mvp);
        canvas.restore();
    }

    public void kg(Canvas canvas, Matrix matrix, int i) {
        fxn(i);
    }

    private void kg(Canvas canvas, Matrix matrix, com.bytedance.adsdk.kg.fxn.kg.fxn<zu, Path> fxnVar, com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVar2) {
        com.bytedance.adsdk.kg.bh.bh.fxn(canvas, this.ckl, this.hie);
        canvas.drawRect(this.ckl, this.hie);
        this.f19887sg.set(fxnVar.sg());
        this.f19887sg.transform(matrix);
        this.hie.setAlpha((int) (fxnVar2.sg().intValue() * 2.55f));
        canvas.drawPath(this.f19887sg, this.mvp);
        canvas.restore();
    }

    private static boolean fxn(com.bytedance.adsdk.kg.jq jqVar, rb rbVar, String str) {
        com.bytedance.adsdk.kg.hie hieVarBh;
        if (jqVar == null || rbVar == null || str == null || (hieVarBh = jqVar.bh(rbVar.sg())) == null) {
            return false;
        }
        return str.equals(hieVarBh.hie());
    }

    public void kg(boolean z) {
        if (z != this.mve) {
            this.mve = z;
            rlu();
        }
    }

    public void fxn(boolean z) {
        if (z && this.ggo == null) {
            this.ggo = new com.bytedance.adsdk.kg.fxn.fxn();
        }
        this.zn = z;
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        rlu();
    }

    public BlurMaskFilter kg(float f) {
        if (this.rb == f) {
            return this.bh;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.bh = blurMaskFilter;
        this.rb = f;
        return blurMaskFilter;
    }

    public void fxn(fxn fxnVar) {
        this.jz = fxnVar;
    }

    public void fxn(com.bytedance.adsdk.kg.fxn.kg.fxn<?, ?> fxnVar) {
        if (fxnVar == null) {
            return;
        }
        this.ke.add(fxnVar);
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(RectF rectF, Matrix matrix, boolean z) {
        this.ckl.set(0.0f, 0.0f, 0.0f, 0.0f);
        ckl();
        this.fxn.set(matrix);
        if (z) {
            List<fxn> list = this.uhw;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.fxn.preConcat(this.uhw.get(size).hm.hm());
                }
            } else {
                fxn fxnVar = this.bx;
                if (fxnVar != null) {
                    this.fxn.preConcat(fxnVar.hm.hm());
                }
            }
        }
        this.fxn.preConcat(this.hm.hm());
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        Integer numSg;
        com.bytedance.adsdk.kg.rb.fxn(this.dx);
        if (this.mve && !this.gff.iwp()) {
            ckl();
            com.bytedance.adsdk.kg.rb.fxn("Layer#parentMatrix");
            this.ax.set(matrix);
            this.tw.reset();
            this.tw.set(matrix);
            for (int size = this.uhw.size() - 1; size >= 0; size--) {
                this.tw.preConcat(this.uhw.get(size).hm.hm());
            }
            com.bytedance.adsdk.kg.rb.kg("Layer#parentMatrix");
            com.bytedance.adsdk.kg.fxn.kg.fxn<?, Integer> fxnVarFxn = this.hm.fxn();
            int iIntValue = (int) ((((i / 255.0f) * ((fxnVarFxn == null || (numSg = fxnVarFxn.sg()) == null) ? 100 : numSg.intValue())) / 100.0f) * 255.0f);
            if (!gff() && !sg()) {
                this.tw.preConcat(this.hm.hm());
                com.bytedance.adsdk.kg.rb.fxn("Layer#drawLayer");
                kg(canvas, this.tw, iIntValue);
                com.bytedance.adsdk.kg.rb.kg("Layer#drawLayer");
                gff(com.bytedance.adsdk.kg.rb.kg(this.dx));
                return;
            }
            com.bytedance.adsdk.kg.rb.fxn("Layer#computeBounds");
            fxn(this.ckl, this.tw, false);
            kg(this.ckl, matrix);
            this.tw.preConcat(this.hm.hm());
            fxn(this.ckl, this.tw);
            this.xdg.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            canvas.getMatrix(this.jq);
            if (!this.jq.isIdentity()) {
                Matrix matrix2 = this.jq;
                matrix2.invert(matrix2);
                this.jq.mapRect(this.xdg);
            }
            if (!this.ckl.intersect(this.xdg)) {
                this.ckl.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            com.bytedance.adsdk.kg.rb.kg("Layer#computeBounds");
            if (this.ckl.width() >= 1.0f && this.ckl.height() >= 1.0f) {
                com.bytedance.adsdk.kg.rb.fxn("Layer#saveLayer");
                this.hie.setAlpha(255);
                com.bytedance.adsdk.kg.bh.bh.fxn(canvas, this.ckl, this.hie);
                com.bytedance.adsdk.kg.rb.kg("Layer#saveLayer");
                fxn(canvas);
                com.bytedance.adsdk.kg.rb.fxn("Layer#drawLayer");
                kg(canvas, this.tw, iIntValue);
                com.bytedance.adsdk.kg.rb.kg("Layer#drawLayer");
                if (sg()) {
                    fxn(canvas, this.tw);
                }
                if (gff()) {
                    com.bytedance.adsdk.kg.rb.fxn("Layer#drawMatte");
                    com.bytedance.adsdk.kg.rb.fxn("Layer#saveLayer");
                    com.bytedance.adsdk.kg.bh.bh.fxn(canvas, this.ckl, this.rlu, 19);
                    com.bytedance.adsdk.kg.rb.kg("Layer#saveLayer");
                    fxn(canvas);
                    this.jz.fxn(canvas, matrix, iIntValue);
                    com.bytedance.adsdk.kg.rb.fxn("Layer#restoreLayer");
                    canvas.restore();
                    com.bytedance.adsdk.kg.rb.kg("Layer#restoreLayer");
                    com.bytedance.adsdk.kg.rb.kg("Layer#drawMatte");
                }
                com.bytedance.adsdk.kg.rb.fxn("Layer#restoreLayer");
                canvas.restore();
                com.bytedance.adsdk.kg.rb.kg("Layer#restoreLayer");
            }
            if (this.zn && (paint = this.ggo) != null) {
                paint.setStyle(Paint.Style.STROKE);
                this.ggo.setColor(-251901);
                this.ggo.setStrokeWidth(4.0f);
                canvas.drawRect(this.ckl, this.ggo);
                this.ggo.setStyle(Paint.Style.FILL);
                this.ggo.setColor(1357638635);
                canvas.drawRect(this.ckl, this.ggo);
            }
            gff(com.bytedance.adsdk.kg.rb.kg(this.dx));
            return;
        }
        com.bytedance.adsdk.kg.rb.kg(this.dx);
    }

    private void fxn(Canvas canvas) {
        com.bytedance.adsdk.kg.rb.fxn("Layer#clearLayer");
        RectF rectF = this.ckl;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.zu);
        com.bytedance.adsdk.kg.rb.kg("Layer#clearLayer");
    }

    private void fxn(RectF rectF, Matrix matrix) {
        this.rmu.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (sg()) {
            int size = this.ums.fxn().size();
            for (int i = 0; i < size; i++) {
                com.bytedance.adsdk.kg.gff.kg.tw twVar = this.ums.fxn().get(i);
                Path pathSg = this.ums.kg().get(i).sg();
                if (pathSg != null) {
                    this.f19887sg.set(pathSg);
                    this.f19887sg.transform(matrix);
                    int i2 = AnonymousClass2.kg[twVar.fxn().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        return;
                    }
                    if ((i2 == 3 || i2 == 4) && twVar.hm()) {
                        return;
                    }
                    this.f19887sg.computeBounds(this.ud, false);
                    if (i == 0) {
                        this.rmu.set(this.ud);
                    } else {
                        RectF rectF2 = this.rmu;
                        rectF2.set(Math.min(rectF2.left, this.ud.left), Math.min(this.rmu.top, this.ud.top), Math.max(this.rmu.right, this.ud.right), Math.max(this.rmu.bottom, this.ud.bottom));
                    }
                }
            }
            if (rectF.intersect(this.rmu)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public void fxn(int i) {
        this.ci = ((this.hm.fxn() != null ? this.hm.fxn().sg().intValue() : 100) / 100.0f) * (i / 255.0f);
    }

    private void fxn(Canvas canvas, Matrix matrix) {
        com.bytedance.adsdk.kg.rb.fxn("Layer#saveLayer");
        com.bytedance.adsdk.kg.bh.bh.fxn(canvas, this.ckl, this.dgx, 19);
        if (Build.VERSION.SDK_INT < 28) {
            fxn(canvas);
        }
        com.bytedance.adsdk.kg.rb.kg("Layer#saveLayer");
        for (int i = 0; i < this.ums.fxn().size(); i++) {
            com.bytedance.adsdk.kg.gff.kg.tw twVar = this.ums.fxn().get(i);
            com.bytedance.adsdk.kg.fxn.kg.fxn<zu, Path> fxnVar = this.ums.kg().get(i);
            com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVar2 = this.ums.gff().get(i);
            int i2 = AnonymousClass2.kg[twVar.fxn().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.hie.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.hie.setAlpha(255);
                        canvas.drawRect(this.ckl, this.hie);
                    }
                    if (twVar.hm()) {
                        gff(canvas, matrix, fxnVar, fxnVar2);
                    } else {
                        fxn(canvas, matrix, fxnVar);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (twVar.hm()) {
                            kg(canvas, matrix, fxnVar, fxnVar2);
                        } else {
                            fxn(canvas, matrix, fxnVar, fxnVar2);
                        }
                    }
                } else if (twVar.hm()) {
                    rb(canvas, matrix, fxnVar, fxnVar2);
                } else {
                    hm(canvas, matrix, fxnVar, fxnVar2);
                }
            } else if (zu()) {
                this.hie.setAlpha(255);
                canvas.drawRect(this.ckl, this.hie);
            }
        }
        com.bytedance.adsdk.kg.rb.fxn("Layer#restoreLayer");
        canvas.restore();
        com.bytedance.adsdk.kg.rb.kg("Layer#restoreLayer");
    }

    private void fxn(Canvas canvas, Matrix matrix, com.bytedance.adsdk.kg.fxn.kg.fxn<zu, Path> fxnVar, com.bytedance.adsdk.kg.fxn.kg.fxn<Integer, Integer> fxnVar2) {
        this.f19887sg.set(fxnVar.sg());
        this.f19887sg.transform(matrix);
        this.hie.setAlpha((int) (fxnVar2.sg().intValue() * 2.55f));
        canvas.drawPath(this.f19887sg, this.hie);
    }

    private void fxn(Canvas canvas, Matrix matrix, com.bytedance.adsdk.kg.fxn.kg.fxn<zu, Path> fxnVar) {
        this.f19887sg.set(fxnVar.sg());
        this.f19887sg.transform(matrix);
        canvas.drawPath(this.f19887sg, this.mvp);
    }

    public void fxn(float f) {
        this.hm.fxn(f);
        if (this.ums != null) {
            for (int i = 0; i < this.ums.kg().size(); i++) {
                this.ums.kg().get(i).fxn(f);
            }
        }
        com.bytedance.adsdk.kg.fxn.kg.hm hmVar = this.iwp;
        if (hmVar != null) {
            hmVar.fxn(f);
        }
        fxn fxnVar = this.jz;
        if (fxnVar != null) {
            fxnVar.fxn(f);
        }
        for (int i2 = 0; i2 < this.ke.size(); i2++) {
            this.ke.get(i2).fxn(f);
        }
    }
}
