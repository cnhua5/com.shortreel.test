package com.kwai.network.a;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.camera.video.AudioStats;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class ci extends bi implements Choreographer.FrameCallback {

    @Nullable
    public ud j;
    public float c = 1.0f;
    public boolean d = false;
    public long e = 0;
    public float f = 0.0f;
    public int g = 0;
    public float h = -2.1474836E9f;
    public float i = 2.1474836E9f;

    @VisibleForTesting
    public boolean k = false;

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float a() {
        ud udVar = this.j;
        if (udVar == null) {
            return 0.0f;
        }
        float f = this.f;
        float f2 = udVar.j;
        return (f - f2) / (udVar.k - f2);
    }

    public float b() {
        ud udVar = this.j;
        if (udVar == null) {
            return 0.0f;
        }
        float f = this.i;
        return f == 2.1474836E9f ? udVar.k : f;
    }

    public float c() {
        ud udVar = this.j;
        if (udVar == null) {
            return 0.0f;
        }
        float f = this.h;
        return f == -2.1474836E9f ? udVar.j : f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        Iterator<Animator.AnimatorListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
        f();
    }

    public final boolean d() {
        return this.c < 0.0f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        e();
        if (this.j == null || !this.k) {
            return;
        }
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime - this.e;
        ud udVar = this.j;
        float fAbs = j2 / (udVar == null ? Float.MAX_VALUE : (1.0E9f / udVar.l) / Math.abs(this.c));
        float f = this.f;
        if (d()) {
            fAbs = -fAbs;
        }
        float f2 = f + fAbs;
        this.f = f2;
        boolean z = f2 >= c() && f2 <= b();
        this.f = Math.max(c(), Math.min(b(), this.f));
        this.e = jNanoTime;
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
        if (!z) {
            if (getRepeatCount() == -1 || this.g < getRepeatCount()) {
                Iterator<Animator.AnimatorListener> it2 = this.b.iterator();
                while (it2.hasNext()) {
                    it2.next().onAnimationRepeat(this);
                }
                this.g++;
                if (getRepeatMode() == 2) {
                    this.d = !this.d;
                    this.c = -this.c;
                } else {
                    this.f = d() ? b() : c();
                }
                this.e = jNanoTime;
            } else {
                this.f = b();
                f();
                a(d());
            }
        }
        if (this.j == null) {
            return;
        }
        float f3 = this.f;
        if (f3 < this.h || f3 > this.i) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.h), Float.valueOf(this.i), Float.valueOf(this.f)));
        }
    }

    public void e() {
        if (this.k) {
            Choreographer.getInstance().removeFrameCallback(this);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    public void f() {
        Choreographer.getInstance().removeFrameCallback(this);
        this.k = false;
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float getAnimatedFraction() {
        float fB;
        float fC;
        if (this.j == null) {
            return 0.0f;
        }
        if (d()) {
            fB = b();
            fC = this.f;
        } else {
            fB = this.f;
            fC = c();
        }
        return (fB - fC) / (b() - c());
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(a());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        ud udVar = this.j;
        if (udVar == null) {
            return 0L;
        }
        return (long) udVar.a();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.k;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.d) {
            return;
        }
        this.d = false;
        this.c = -this.c;
    }

    public void a(int i) {
        float f = i;
        if (this.f == f) {
            return;
        }
        this.f = Math.max(c(), Math.min(b(), f));
        this.e = System.nanoTime();
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
    }

    public void a(int i, int i2) {
        ud udVar = this.j;
        float f = udVar == null ? -3.4028235E38f : udVar.j;
        float f2 = udVar == null ? Float.MAX_VALUE : udVar.k;
        float f3 = i;
        this.h = Math.max(f, Math.min(f2, f3));
        float f4 = i2;
        this.i = Math.max(f, Math.min(f2, f4));
        a((int) Math.max(f3, Math.min(f4, this.f)));
    }
}
