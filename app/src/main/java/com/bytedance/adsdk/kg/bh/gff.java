package com.bytedance.adsdk.kg.bh;

import android.view.Choreographer;
import com.bytedance.adsdk.kg.sg;

/* loaded from: classes3.dex */
public class gff extends fxn implements Choreographer.FrameCallback {
    private sg hie;
    private float kg = 1.0f;
    private boolean gff = false;
    private long hm = 0;
    private float rb = 0.0f;
    private float bh = 0.0f;

    /* renamed from: sg, reason: collision with root package name */
    private int f19865sg = 0;
    private float tw = -2.1474836E9f;
    private float jq = 2.1474836E9f;
    protected boolean fxn = false;
    private boolean dgx = false;

    private boolean dx() {
        return hie() < 0.0f;
    }

    private float ud() {
        sg sgVar = this.hie;
        if (sgVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / sgVar.mvp()) / Math.abs(this.kg);
    }

    private void ums() {
        if (this.hie == null) {
            return;
        }
        float f = this.bh;
        if (f < this.tw || f > this.jq) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.tw), Float.valueOf(this.jq), Float.valueOf(this.bh)));
        }
    }

    public float bh() {
        sg sgVar = this.hie;
        if (sgVar == null) {
            return 0.0f;
        }
        return (this.bh - sgVar.bh()) / (this.hie.sg() - this.hie.bh());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        kg();
        je();
    }

    public float ckl() {
        sg sgVar = this.hie;
        if (sgVar == null) {
            return 0.0f;
        }
        float f = this.tw;
        return f == -2.1474836E9f ? sgVar.bh() : f;
    }

    public void dgx() {
        this.fxn = true;
        fxn(dx());
        fxn((int) (dx() ? xdg() : ckl()));
        this.hm = 0L;
        this.f19865sg = 0;
        rmu();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        rmu();
        if (this.hie == null || !isRunning()) {
            return;
        }
        com.bytedance.adsdk.kg.rb.fxn("LottieValueAnimator#doFrame");
        float fUd = (this.hm != 0 ? j - r1 : 0L) / ud();
        float f = this.rb;
        if (dx()) {
            fUd = -fUd;
        }
        float f2 = f + fUd;
        boolean zGff = rb.gff(f2, ckl(), xdg());
        float f3 = this.rb;
        float fKg = rb.kg(f2, ckl(), xdg());
        this.rb = fKg;
        if (this.dgx) {
            fKg = (float) Math.floor(fKg);
        }
        this.bh = fKg;
        this.hm = j;
        if (!this.dgx || this.rb != f3) {
            gff();
        }
        if (!zGff) {
            if (getRepeatCount() == -1 || this.f19865sg < getRepeatCount()) {
                fxn();
                this.f19865sg++;
                if (getRepeatMode() == 2) {
                    this.gff = !this.gff;
                    jq();
                } else {
                    float fXdg = dx() ? xdg() : ckl();
                    this.rb = fXdg;
                    this.bh = fXdg;
                }
                this.hm = j;
            } else {
                float fCkl = this.kg < 0.0f ? ckl() : xdg();
                this.rb = fCkl;
                this.bh = fCkl;
                je();
                kg(dx());
            }
        }
        ums();
        com.bytedance.adsdk.kg.rb.kg("LottieValueAnimator#doFrame");
    }

    public void fxn(sg sgVar) {
        boolean z = this.hie == null;
        this.hie = sgVar;
        if (z) {
            fxn(Math.max(this.tw, sgVar.bh()), Math.min(this.jq, sgVar.sg()));
        } else {
            fxn((int) sgVar.bh(), (int) sgVar.sg());
        }
        float f = this.bh;
        this.bh = 0.0f;
        this.rb = 0.0f;
        fxn((int) f);
        gff();
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fCkl;
        float fXdg;
        float fCkl2;
        if (this.hie == null) {
            return 0.0f;
        }
        if (dx()) {
            fCkl = xdg() - this.bh;
            fXdg = xdg();
            fCkl2 = ckl();
        } else {
            fCkl = this.bh - ckl();
            fXdg = xdg();
            fCkl2 = ckl();
        }
        return fCkl / (fXdg - fCkl2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(bh());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        sg sgVar = this.hie;
        if (sgVar == null) {
            return 0L;
        }
        return (long) sgVar.rb();
    }

    public void gff(boolean z) {
        this.dgx = z;
    }

    public float hie() {
        return this.kg;
    }

    public void hm(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.fxn = false;
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.fxn;
    }

    public void je() {
        hm(true);
    }

    public void jq() {
        gff(-hie());
    }

    public void kg(float f) {
        fxn(this.tw, f);
    }

    public void mvp() {
        je();
        kg(dx());
    }

    public void rlu() {
        je();
        hm();
    }

    public void rmu() {
        if (isRunning()) {
            hm(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.gff) {
            return;
        }
        this.gff = false;
        jq();
    }

    public float sg() {
        return this.bh;
    }

    public void tw() {
        this.hie = null;
        this.tw = -2.1474836E9f;
        this.jq = 2.1474836E9f;
    }

    public float xdg() {
        sg sgVar = this.hie;
        if (sgVar == null) {
            return 0.0f;
        }
        float f = this.jq;
        return f == 2.1474836E9f ? sgVar.sg() : f;
    }

    public void zu() {
        this.fxn = true;
        rmu();
        this.hm = 0L;
        if (dx() && sg() == ckl()) {
            fxn(xdg());
        } else if (!dx() && sg() == xdg()) {
            fxn(ckl());
        }
        rb();
    }

    public void gff(float f) {
        this.kg = f;
    }

    @Override // com.bytedance.adsdk.kg.bh.fxn
    public void kg() {
        super.kg();
        kg(dx());
    }

    public void fxn(float f) {
        if (this.rb == f) {
            return;
        }
        float fKg = rb.kg(f, ckl(), xdg());
        this.rb = fKg;
        if (this.dgx) {
            fKg = (float) Math.floor(fKg);
        }
        this.bh = fKg;
        this.hm = 0L;
        gff();
    }

    public void fxn(int i) {
        fxn(i, (int) this.jq);
    }

    public void fxn(float f, float f2) {
        if (f <= f2) {
            sg sgVar = this.hie;
            float fBh = sgVar == null ? -3.4028235E38f : sgVar.bh();
            sg sgVar2 = this.hie;
            float fSg = sgVar2 == null ? Float.MAX_VALUE : sgVar2.sg();
            float fKg = rb.kg(f, fBh, fSg);
            float fKg2 = rb.kg(f2, fBh, fSg);
            if (fKg == this.tw && fKg2 == this.jq) {
                return;
            }
            this.tw = fKg;
            this.jq = fKg2;
            fxn((int) rb.kg(this.bh, fKg, fKg2));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
    }
}
