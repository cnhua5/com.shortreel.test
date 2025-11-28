package p029O0o0O0o0;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import com.thinkup.expressad.om.o.m;

/* renamed from: O0o0̔O0o0ސ̔.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C0939oOooooOooo extends oOooOoOooO implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public ValueAnimator f620O0OOoO0OOo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f617O000oO000o = 0;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f618O00ooO00oo = 0;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f619O0O0oO0O0o = 0;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Path f621O0Oo0O0Oo0 = new Path();

    public C0939oOooooOooo() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(30, m.mmm0);
        this.f620O0OOoO0OOo = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(10000L);
        this.f620O0OOoO0OOo.setInterpolator(null);
        this.f620O0OOoO0OOo.setRepeatCount(-1);
        this.f620O0OOoO0OOo.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        float f = iWidth;
        float fMax = Math.max(1.0f, f / 22.0f);
        if (this.f617O000oO000o != iWidth || this.f618O00ooO00oo != iHeight) {
            this.f621O0Oo0O0Oo0.reset();
            Path path = this.f621O0Oo0O0Oo0;
            float f2 = f - fMax;
            float f3 = iHeight / 2.0f;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f2, f3, fMax, direction);
            float f4 = f - (5.0f * fMax);
            this.f621O0Oo0O0Oo0.addRect(f4, f3 - fMax, f2, f3 + fMax, direction);
            this.f621O0Oo0O0Oo0.addCircle(f4, f3, fMax, direction);
            this.f617O000oO000o = iWidth;
            this.f618O00ooO00oo = iHeight;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = iHeight / 2.0f;
        canvas.rotate(this.f619O0O0oO0O0o, f5, f6);
        for (int i = 0; i < 12; i++) {
            this.f616oOOoooOOoo.setAlpha((i + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f621O0Oo0O0Oo0, this.f616oOOoooOOoo);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f620O0OOoO0OOo.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f619O0O0oO0O0o = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f620O0OOoO0OOo.isRunning()) {
            return;
        }
        this.f620O0OOoO0OOo.addUpdateListener(this);
        this.f620O0OOoO0OOo.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f620O0OOoO0OOo.isRunning()) {
            this.f620O0OOoO0OOo.removeAllListeners();
            this.f620O0OOoO0OOo.removeAllUpdateListeners();
            this.f620O0OOoO0OOo.cancel();
        }
    }
}
