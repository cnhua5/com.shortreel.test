package com.bytedance.adsdk.kg;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.kg.rb.iwp;
import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class jq extends Drawable implements Animatable, Drawable.Callback {
    private Rect ax;
    private boolean bh;
    private boolean bx;
    private RectF ci;
    private com.bytedance.adsdk.kg.kg.fxn ckl;
    private final ValueAnimator.AnimatorUpdateListener dgx;
    private com.bytedance.adsdk.kg.gff.gff.kg dx;
    private boolean ei;
    String fxn;
    dx gff;
    private Canvas ggo;
    private final ArrayList<fxn> hie;
    private sg hm;
    private Rect ij;
    private Rect ils;
    private boolean iwp;
    private boolean je;
    private kg jq;
    private boolean jz;
    private boolean ke;
    gff kg;
    private final Matrix mve;
    private com.bytedance.adsdk.kg.kg.kg mvp;
    private Matrix qhf;
    private final com.bytedance.adsdk.kg.bh.gff rb;
    private String rlu;
    private boolean rmu;
    private Paint rz;

    /* renamed from: sg */
    private boolean f19903sg;
    private RectF swx;
    private boolean tw;
    private boolean ud;
    private ud uhw;
    private int ums;
    private Matrix wc;
    private Map<String, Typeface> xdg;
    private RectF yws;
    private View zk;
    private Bitmap zn;
    private hm zu;

    /* renamed from: com.bytedance.adsdk.kg.jq$1 */
    public class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass1() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (jq.this.dx != null) {
                jq.this.dx.fxn(jq.this.rb.bh());
            }
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$10 */
    public class AnonymousClass10 implements fxn {
        final /* synthetic */ int fxn;

        public AnonymousClass10(int i) {
            i = i;
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.kg(i);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$11 */
    public class AnonymousClass11 implements fxn {
        final /* synthetic */ float fxn;

        public AnonymousClass11(float f) {
            f = f;
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.kg(f);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$12 */
    public class AnonymousClass12 implements fxn {
        final /* synthetic */ String fxn;

        public AnonymousClass12(String str) {
            str = str;
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.kg(str);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$13 */
    public class AnonymousClass13 implements fxn {
        final /* synthetic */ String fxn;

        public AnonymousClass13(String str) {
            str = str;
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.gff(str);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$2 */
    public class AnonymousClass2 implements fxn {
        final /* synthetic */ String fxn;

        public AnonymousClass2(String str) {
            str = str;
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.hm(str);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$3 */
    public class AnonymousClass3 implements fxn {
        final /* synthetic */ int fxn;
        final /* synthetic */ int kg;

        public AnonymousClass3(int i, int i2) {
            i = i;
            i = i2;
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.fxn(i, i);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$4 */
    public class AnonymousClass4 implements fxn {
        final /* synthetic */ int fxn;

        public AnonymousClass4(int i) {
            i = i;
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.gff(i);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$5 */
    public class AnonymousClass5 implements fxn {
        final /* synthetic */ float fxn;

        public AnonymousClass5(float f) {
            f = f;
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.hm(f);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$6 */
    public class AnonymousClass6 implements fxn {
        public AnonymousClass6() {
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.dgx();
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$7 */
    public class AnonymousClass7 implements fxn {
        public AnonymousClass7() {
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.rlu();
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$8 */
    public class AnonymousClass8 implements fxn {
        final /* synthetic */ int fxn;

        public AnonymousClass8(int i) {
            i = i;
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.fxn(i);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.jq$9 */
    public class AnonymousClass9 implements fxn {
        final /* synthetic */ float fxn;

        public AnonymousClass9(float f) {
            f = f;
        }

        @Override // com.bytedance.adsdk.kg.jq.fxn
        public void fxn(sg sgVar) {
            jq.this.fxn(f);
        }
    }

    public interface fxn {
        void fxn(sg sgVar);
    }

    public enum kg {
        NONE,
        PLAY,
        RESUME
    }

    public jq() {
        com.bytedance.adsdk.kg.bh.gff gffVar = new com.bytedance.adsdk.kg.bh.gff();
        this.rb = gffVar;
        this.bh = true;
        this.f19903sg = false;
        this.tw = false;
        this.jq = kg.NONE;
        this.hie = new ArrayList<>();
        AnonymousClass1 anonymousClass1 = new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.kg.jq.1
            public AnonymousClass1() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (jq.this.dx != null) {
                    jq.this.dx.fxn(jq.this.rb.bh());
                }
            }
        };
        this.dgx = anonymousClass1;
        this.je = false;
        this.ud = true;
        this.ums = 255;
        this.uhw = ud.AUTOMATIC;
        this.ke = false;
        this.mve = new Matrix();
        this.ei = false;
        gffVar.addUpdateListener(anonymousClass1);
    }

    private void ci() {
        sg sgVar = this.hm;
        if (sgVar == null) {
            return;
        }
        this.ke = this.uhw.fxn(Build.VERSION.SDK_INT, sgVar.fxn(), sgVar.kg());
    }

    private com.bytedance.adsdk.kg.kg.fxn ij() {
        if (getCallback() == null) {
            return null;
        }
        if (this.ckl == null) {
            com.bytedance.adsdk.kg.kg.fxn fxnVar = new com.bytedance.adsdk.kg.kg.fxn(getCallback(), this.kg);
            this.ckl = fxnVar;
            String str = this.fxn;
            if (str != null) {
                fxnVar.fxn(str);
            }
        }
        return this.ckl;
    }

    private com.bytedance.adsdk.kg.kg.kg ils() {
        com.bytedance.adsdk.kg.kg.kg kgVar = this.mvp;
        if (kgVar != null && !kgVar.fxn(yws())) {
            this.mvp = null;
        }
        if (this.mvp == null) {
            this.mvp = new com.bytedance.adsdk.kg.kg.kg(getCallback(), this.rlu, this.zu, this.hm.xdg());
        }
        return this.mvp;
    }

    private boolean qhf() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        return (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren();
    }

    private boolean rz() {
        return this.bh || this.f19903sg;
    }

    private void swx() {
        if (this.ggo != null) {
            return;
        }
        this.ggo = new Canvas();
        this.swx = new RectF();
        this.qhf = new Matrix();
        this.wc = new Matrix();
        this.ax = new Rect();
        this.ci = new RectF();
        this.rz = new com.bytedance.adsdk.kg.fxn.fxn();
        this.ils = new Rect();
        this.ij = new Rect();
        this.yws = new RectF();
    }

    private Context yws() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public RectF ax() {
        return this.swx;
    }

    public ud bh() {
        return this.ke ? ud.SOFTWARE : ud.HARDWARE;
    }

    public dx bx() {
        return this.gff;
    }

    public float ckl() {
        return this.rb.xdg();
    }

    public void dgx() {
        if (this.dx == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.6
                public AnonymousClass6() {
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar) {
                    jq.this.dgx();
                }
            });
            return;
        }
        ci();
        if (rz() || ums() == 0) {
            if (isVisible()) {
                this.rb.dgx();
                this.jq = kg.NONE;
            } else {
                this.jq = kg.PLAY;
            }
        }
        if (rz()) {
            return;
        }
        gff((int) (xdg() < 0.0f ? zu() : ckl()));
        this.rb.mvp();
        if (isVisible()) {
            return;
        }
        this.jq = kg.NONE;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        rb.fxn("Drawable#draw");
        try {
            if (this.ke) {
                fxn(canvas, this.dx);
            } else {
                fxn(canvas);
            }
        } catch (Throwable unused) {
        }
        this.ei = false;
        rb.kg("Drawable#draw");
    }

    @SuppressLint({"WrongConstant"})
    public int dx() {
        return this.rb.getRepeatMode();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.ums;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        sg sgVar = this.hm;
        if (sgVar == null) {
            return -1;
        }
        return sgVar.hm().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        sg sgVar = this.hm;
        if (sgVar == null) {
            return -1;
        }
        return sgVar.hm().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean gff() {
        return this.ud;
    }

    public float ggo() {
        return this.rb.bh();
    }

    public void hie() {
        if (this.rb.isRunning()) {
            this.rb.cancel();
            if (!isVisible()) {
                this.jq = kg.NONE;
            }
        }
        this.hm = null;
        this.dx = null;
        this.mvp = null;
        this.rb.tw();
        invalidateSelf();
    }

    public String hm() {
        return this.rlu;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.ei) {
            return;
        }
        this.ei = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return iwp();
    }

    public boolean iwp() {
        com.bytedance.adsdk.kg.bh.gff gffVar = this.rb;
        if (gffVar == null) {
            return false;
        }
        return gffVar.isRunning();
    }

    public void je() {
        this.rb.removeAllListeners();
    }

    public boolean jq() {
        return this.bx;
    }

    public boolean jz() {
        if (isVisible()) {
            return this.rb.isRunning();
        }
        kg kgVar = this.jq;
        return kgVar == kg.PLAY || kgVar == kg.RESUME;
    }

    public sg ke() {
        return this.hm;
    }

    public void mve() {
        this.hie.clear();
        this.rb.cancel();
        if (isVisible()) {
            return;
        }
        this.jq = kg.NONE;
    }

    public void mvp() {
        this.hie.clear();
        this.rb.mvp();
        if (isVisible()) {
            return;
        }
        this.jq = kg.NONE;
    }

    public boolean rb() {
        return this.je;
    }

    public void rlu() {
        if (this.dx == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.7
                public AnonymousClass7() {
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar) {
                    jq.this.rlu();
                }
            });
            return;
        }
        ci();
        if (rz() || ums() == 0) {
            if (isVisible()) {
                this.rb.zu();
                this.jq = kg.NONE;
            } else {
                this.jq = kg.RESUME;
            }
        }
        if (rz()) {
            return;
        }
        gff((int) (xdg() < 0.0f ? zu() : ckl()));
        this.rb.mvp();
        if (isVisible()) {
            return;
        }
        this.jq = kg.NONE;
    }

    public void rmu() {
        this.rb.removeAllUpdateListeners();
        this.rb.addUpdateListener(this.dgx);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.ums = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            kg kgVar = this.jq;
            if (kgVar == kg.PLAY) {
                dgx();
                return visible;
            }
            if (kgVar == kg.RESUME) {
                rlu();
                return visible;
            }
        } else {
            if (this.rb.isRunning()) {
                zn();
                this.jq = kg.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.jq = kg.NONE;
            }
        }
        return visible;
    }

    public boolean sg() {
        return this.ke;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        dgx();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        mvp();
    }

    public je tw() {
        sg sgVar = this.hm;
        if (sgVar != null) {
            return sgVar.gff();
        }
        return null;
    }

    public int ud() {
        return (int) this.rb.sg();
    }

    public boolean uhw() {
        return this.xdg == null && this.gff == null && this.hm.zu().size() > 0;
    }

    public int ums() {
        return this.rb.getRepeatCount();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public float xdg() {
        return this.rb.hie();
    }

    public void zn() {
        this.hie.clear();
        this.rb.rlu();
        if (isVisible()) {
            return;
        }
        this.jq = kg.NONE;
    }

    public float zu() {
        return this.rb.ckl();
    }

    public void bh(boolean z) {
        this.tw = z;
    }

    public void fxn(View view) {
        this.zk = view;
    }

    public void gff(boolean z) {
        this.iwp = z;
        sg sgVar = this.hm;
        if (sgVar != null) {
            sgVar.kg(z);
        }
    }

    public void hm(boolean z) {
        if (this.jz == z) {
            return;
        }
        this.jz = z;
        com.bytedance.adsdk.kg.gff.gff.kg kgVar = this.dx;
        if (kgVar != null) {
            kgVar.fxn(z);
        }
    }

    public com.bytedance.adsdk.kg.gff.gff.kg kg() {
        return this.dx;
    }

    public void rb(boolean z) {
        this.bx = z;
    }

    public void sg(boolean z) {
        this.f19903sg = z;
    }

    public hie bh(String str) {
        sg sgVar = this.hm;
        if (sgVar == null) {
            return null;
        }
        return sgVar.xdg().get(str);
    }

    public View fxn() {
        return this.zk;
    }

    public void kg(boolean z) {
        this.je = z;
    }

    public void rb(int i) {
        this.rb.setRepeatCount(i);
    }

    public void sg(String str) {
        this.fxn = str;
        com.bytedance.adsdk.kg.kg.fxn fxnVarIj = ij();
        if (fxnVarIj != null) {
            fxnVarIj.fxn(str);
        }
    }

    public void tw(boolean z) {
        this.rb.gff(z);
    }

    public void fxn(boolean z, Context context) {
        if (this.rmu == z) {
            return;
        }
        this.rmu = z;
        if (this.hm != null) {
            fxn(context);
        }
    }

    public void kg(int i) {
        if (this.hm == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.10
                final /* synthetic */ int fxn;

                public AnonymousClass10(int i2) {
                    i = i2;
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar) {
                    jq.this.kg(i);
                }
            });
        } else {
            this.rb.kg(i2 + 0.99f);
        }
    }

    public Bitmap rb(String str) {
        com.bytedance.adsdk.kg.kg.kg kgVarIls = ils();
        if (kgVarIls != null) {
            return kgVarIls.fxn(str);
        }
        return null;
    }

    public void gff(String str) {
        sg sgVar = this.hm;
        if (sgVar == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.13
                final /* synthetic */ String fxn;

                public AnonymousClass13(String str2) {
                    str = str2;
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar2) {
                    jq.this.gff(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.kg.gff.bh bhVarGff = sgVar.gff(str2);
        if (bhVarGff != null) {
            kg((int) (bhVarGff.fxn + bhVarGff.kg));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str2 + mo.on0);
    }

    public void hm(String str) {
        sg sgVar = this.hm;
        if (sgVar == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.2
                final /* synthetic */ String fxn;

                public AnonymousClass2(String str2) {
                    str = str2;
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar2) {
                    jq.this.hm(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.kg.gff.bh bhVarGff = sgVar.gff(str2);
        if (bhVarGff != null) {
            int i = (int) bhVarGff.fxn;
            fxn(i, ((int) bhVarGff.kg) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str2 + mo.on0);
        }
    }

    public void kg(float f) {
        sg sgVar = this.hm;
        if (sgVar == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.11
                final /* synthetic */ float fxn;

                public AnonymousClass11(float f2) {
                    f = f2;
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar2) {
                    jq.this.kg(f);
                }
            });
        } else {
            this.rb.kg(com.bytedance.adsdk.kg.bh.rb.fxn(sgVar.bh(), this.hm.sg(), f2));
        }
    }

    public void fxn(boolean z) {
        if (z != this.ud) {
            this.ud = z;
            com.bytedance.adsdk.kg.gff.gff.kg kgVar = this.dx;
            if (kgVar != null) {
                kgVar.kg(z);
            }
            invalidateSelf();
        }
    }

    public void gff(float f) {
        this.rb.gff(f);
    }

    public void kg(String str) {
        sg sgVar = this.hm;
        if (sgVar == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.12
                final /* synthetic */ String fxn;

                public AnonymousClass12(String str2) {
                    str = str2;
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar2) {
                    jq.this.kg(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.kg.gff.bh bhVarGff = sgVar.gff(str2);
        if (bhVarGff != null) {
            fxn((int) bhVarGff.fxn);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str2 + mo.on0);
    }

    public void gff(int i) {
        if (this.hm == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.4
                final /* synthetic */ int fxn;

                public AnonymousClass4(int i2) {
                    i = i2;
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar) {
                    jq.this.gff(i);
                }
            });
        } else {
            this.rb.fxn(i2);
        }
    }

    public void hm(float f) {
        if (this.hm == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.5
                final /* synthetic */ float fxn;

                public AnonymousClass5(float f2) {
                    f = f2;
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar) {
                    jq.this.hm(f);
                }
            });
            return;
        }
        rb.fxn("Drawable#setProgress");
        this.rb.fxn(this.hm.fxn(f2));
        rb.kg("Drawable#setProgress");
    }

    public void fxn(String str) {
        this.rlu = str;
    }

    public boolean fxn(sg sgVar, Context context) {
        if (this.hm == sgVar) {
            return false;
        }
        this.ei = true;
        hie();
        this.hm = sgVar;
        fxn(context);
        this.rb.fxn(sgVar);
        hm(this.rb.getAnimatedFraction());
        Iterator it = new ArrayList(this.hie).iterator();
        while (it.hasNext()) {
            fxn fxnVar = (fxn) it.next();
            if (fxnVar != null) {
                fxnVar.fxn(sgVar);
            }
            it.remove();
        }
        this.hie.clear();
        sgVar.kg(this.iwp);
        ci();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void kg(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.rb.removeUpdateListener(animatorUpdateListener);
    }

    public void kg(Animator.AnimatorListener animatorListener) {
        this.rb.removeListener(animatorListener);
    }

    private void kg(int i, int i2) {
        Bitmap bitmap = this.zn;
        if (bitmap != null && bitmap.getWidth() >= i && this.zn.getHeight() >= i2) {
            if (this.zn.getWidth() > i || this.zn.getHeight() > i2) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.zn, 0, 0, i, i2);
                this.zn = bitmapCreateBitmap;
                this.ggo.setBitmap(bitmapCreateBitmap);
                this.ei = true;
                return;
            }
            return;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.zn = bitmapCreateBitmap2;
        this.ggo.setBitmap(bitmapCreateBitmap2);
        this.ei = true;
    }

    public void hm(int i) {
        this.rb.setRepeatMode(i);
    }

    public void fxn(ud udVar) {
        this.uhw = udVar;
        ci();
    }

    private void fxn(Context context) {
        sg sgVar = this.hm;
        if (sgVar == null) {
            return;
        }
        com.bytedance.adsdk.kg.gff.gff.kg kgVar = new com.bytedance.adsdk.kg.gff.gff.kg(this, iwp.fxn(sgVar), sgVar.rlu(), sgVar, context);
        this.dx = kgVar;
        if (this.jz) {
            kgVar.fxn(true);
        }
        this.dx.kg(this.ud);
    }

    public void fxn(int i) {
        if (this.hm == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.8
                final /* synthetic */ int fxn;

                public AnonymousClass8(int i2) {
                    i = i2;
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar) {
                    jq.this.fxn(i);
                }
            });
        } else {
            this.rb.fxn(i2);
        }
    }

    public void fxn(float f) {
        sg sgVar = this.hm;
        if (sgVar == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.9
                final /* synthetic */ float fxn;

                public AnonymousClass9(float f2) {
                    f = f2;
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar2) {
                    jq.this.fxn(f);
                }
            });
        } else {
            fxn((int) com.bytedance.adsdk.kg.bh.rb.fxn(sgVar.bh(), this.hm.sg(), f2));
        }
    }

    public void fxn(int i, int i2) {
        if (this.hm == null) {
            this.hie.add(new fxn() { // from class: com.bytedance.adsdk.kg.jq.3
                final /* synthetic */ int fxn;
                final /* synthetic */ int kg;

                public AnonymousClass3(int i3, int i22) {
                    i = i3;
                    i = i22;
                }

                @Override // com.bytedance.adsdk.kg.jq.fxn
                public void fxn(sg sgVar) {
                    jq.this.fxn(i, i);
                }
            });
        } else {
            this.rb.fxn(i3, i22 + 0.99f);
        }
    }

    public void fxn(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.rb.addUpdateListener(animatorUpdateListener);
    }

    public void fxn(Animator.AnimatorListener animatorListener) {
        this.rb.addListener(animatorListener);
    }

    public void fxn(Boolean bool) {
        this.bh = bool.booleanValue();
    }

    public void fxn(hm hmVar) {
        this.zu = hmVar;
        com.bytedance.adsdk.kg.kg.kg kgVar = this.mvp;
        if (kgVar != null) {
            kgVar.fxn(hmVar);
        }
    }

    public void fxn(gff gffVar) {
        this.kg = gffVar;
        com.bytedance.adsdk.kg.kg.fxn fxnVar = this.ckl;
        if (fxnVar != null) {
            fxnVar.fxn(gffVar);
        }
    }

    public void fxn(Map<String, Typeface> map) {
        if (map == this.xdg) {
            return;
        }
        this.xdg = map;
        invalidateSelf();
    }

    public void fxn(dx dxVar) {
        this.gff = dxVar;
    }

    public Bitmap fxn(String str, Bitmap bitmap) {
        com.bytedance.adsdk.kg.kg.kg kgVarIls = ils();
        if (kgVarIls == null) {
            return null;
        }
        Bitmap bitmapFxn = kgVarIls.fxn(str, bitmap);
        invalidateSelf();
        return bitmapFxn;
    }

    public Typeface fxn(com.bytedance.adsdk.kg.gff.gff gffVar) {
        Map<String, Typeface> map = this.xdg;
        if (map != null) {
            String strFxn = gffVar.fxn();
            if (map.containsKey(strFxn)) {
                return map.get(strFxn);
            }
            String strKg = gffVar.kg();
            if (map.containsKey(strKg)) {
                return map.get(strKg);
            }
            String str = gffVar.fxn() + "-" + gffVar.gff();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.bytedance.adsdk.kg.kg.fxn fxnVarIj = ij();
        if (fxnVarIj != null) {
            return fxnVarIj.fxn(gffVar);
        }
        return null;
    }

    private void fxn(Canvas canvas) {
        com.bytedance.adsdk.kg.gff.gff.kg kgVar = this.dx;
        sg sgVar = this.hm;
        if (kgVar == null || sgVar == null) {
            return;
        }
        this.mve.reset();
        if (!getBounds().isEmpty()) {
            this.mve.preScale(r2.width() / sgVar.hm().width(), r2.height() / sgVar.hm().height());
            this.mve.preTranslate(r2.left, r2.top);
        }
        kgVar.fxn(canvas, this.mve, this.ums);
    }

    private void fxn(Canvas canvas, com.bytedance.adsdk.kg.gff.gff.kg kgVar) {
        if (this.hm == null || kgVar == null) {
            return;
        }
        swx();
        canvas.getMatrix(this.qhf);
        canvas.getClipBounds(this.ax);
        fxn(this.ax, this.ci);
        this.qhf.mapRect(this.ci);
        fxn(this.ci, this.ax);
        if (this.ud) {
            this.swx.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            kgVar.fxn(this.swx, (Matrix) null, false);
        }
        this.qhf.mapRect(this.swx);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        fxn(this.swx, fWidth, fHeight);
        if (!qhf()) {
            RectF rectF = this.swx;
            Rect rect = this.ax;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.swx.width());
        int iCeil2 = (int) Math.ceil(this.swx.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        kg(iCeil, iCeil2);
        if (this.ei) {
            this.mve.set(this.qhf);
            this.mve.preScale(fWidth, fHeight);
            Matrix matrix = this.mve;
            RectF rectF2 = this.swx;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.zn.eraseColor(0);
            kgVar.fxn(this.ggo, this.mve, this.ums);
            this.qhf.invert(this.wc);
            this.wc.mapRect(this.yws, this.swx);
            fxn(this.yws, this.ij);
        }
        this.ils.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.zn, this.ils, this.ij, this.rz);
    }

    private void fxn(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void fxn(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void fxn(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }
}
