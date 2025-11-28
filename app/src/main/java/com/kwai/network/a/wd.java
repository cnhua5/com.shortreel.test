package com.kwai.network.a;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.collection.ScatterMapKt;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes6.dex */
public class wd extends Drawable implements Drawable.Callback, Animatable {
    public final Matrix a = new Matrix();
    public ud b;
    public final ci c;
    public float d;
    public final ArrayList<k> e;

    @Nullable
    public of f;

    @Nullable
    public String g;

    @Nullable
    public qd h;

    @Nullable
    public nf i;

    @Nullable
    public pd j;

    @Nullable
    public fe k;

    @Nullable
    public dh l;
    public int m;
    public boolean n;

    public class a implements k {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // com.kwai.network.a.wd.k
        public void a(ud udVar) {
            wd.this.a(this.a);
        }
    }

    public class b implements k {
        public final /* synthetic */ float a;

        public b(float f) {
            this.a = f;
        }

        @Override // com.kwai.network.a.wd.k
        public void a(ud udVar) {
            wd.this.c(this.a);
        }
    }

    public class c implements k {
        public final /* synthetic */ tf a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ hi c;

        public c(tf tfVar, Object obj, hi hiVar) {
            this.a = tfVar;
            this.b = obj;
            this.c = hiVar;
        }

        @Override // com.kwai.network.a.wd.k
        public void a(ud udVar) {
            wd.this.a(this.a, this.b, this.c);
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            wd wdVar = wd.this;
            dh dhVar = wdVar.l;
            if (dhVar != null) {
                dhVar.b(wdVar.c.a());
            }
        }
    }

    public class e implements k {
        public e() {
        }

        @Override // com.kwai.network.a.wd.k
        public void a(ud udVar) {
            wd.this.c();
        }
    }

    public class f implements k {
        public f() {
        }

        @Override // com.kwai.network.a.wd.k
        public void a(ud udVar) {
            wd.this.d();
        }
    }

    public class g implements k {
        public final /* synthetic */ int a;

        public g(int i) {
            this.a = i;
        }

        @Override // com.kwai.network.a.wd.k
        public void a(ud udVar) {
            wd.this.c(this.a);
        }
    }

    public class h implements k {
        public final /* synthetic */ float a;

        public h(float f) {
            this.a = f;
        }

        @Override // com.kwai.network.a.wd.k
        public void a(ud udVar) {
            wd.this.b(this.a);
        }
    }

    public class i implements k {
        public final /* synthetic */ int a;

        public i(int i) {
            this.a = i;
        }

        @Override // com.kwai.network.a.wd.k
        public void a(ud udVar) {
            wd.this.b(this.a);
        }
    }

    public class j implements k {
        public final /* synthetic */ float a;

        public j(float f) {
            this.a = f;
        }

        @Override // com.kwai.network.a.wd.k
        public void a(ud udVar) {
            wd.this.a(this.a);
        }
    }

    public interface k {
        void a(ud udVar);
    }

    public wd() {
        ci ciVar = new ci();
        this.c = ciVar;
        this.d = 1.0f;
        new HashSet();
        this.e = new ArrayList<>();
        this.m = 255;
        ciVar.addUpdateListener(new d());
    }

    public void a(int i2) {
        if (this.b == null) {
            this.e.add(new a(i2));
        } else {
            this.c.a(i2);
        }
    }

    public ud b() {
        return this.b;
    }

    @MainThread
    public void c() {
        if (this.l == null) {
            this.e.add(new e());
            return;
        }
        ci ciVar = this.c;
        ciVar.k = true;
        boolean zD = ciVar.d();
        for (Animator.AnimatorListener animatorListener : ciVar.b) {
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationStart(ciVar, zD);
            } else {
                animatorListener.onAnimationStart(ciVar);
            }
        }
        ciVar.a((int) (ciVar.d() ? ciVar.b() : ciVar.c()));
        ciVar.e = System.nanoTime();
        ciVar.g = 0;
        ciVar.e();
    }

    @MainThread
    public void d() {
        if (this.l == null) {
            this.e.add(new f());
            return;
        }
        ci ciVar = this.c;
        ciVar.k = true;
        ciVar.e();
        ciVar.e = System.nanoTime();
        if (ciVar.d() && ciVar.f == ciVar.c()) {
            ciVar.f = ciVar.b();
        } else {
            if (ciVar.d() || ciVar.f != ciVar.b()) {
                return;
            }
            ciVar.f = ciVar.c();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        float f2;
        rd.a("Drawable#draw");
        if (this.l == null) {
            return;
        }
        float f3 = this.d;
        float fMin = Math.min(canvas.getWidth() / this.b.i.width(), canvas.getHeight() / this.b.i.height());
        if (f3 > fMin) {
            f2 = this.d / fMin;
        } else {
            fMin = f3;
            f2 = 1.0f;
        }
        if (f2 > 1.0f) {
            canvas.save();
            float fWidth = this.b.i.width() / 2.0f;
            float fHeight = this.b.i.height() / 2.0f;
            float f4 = fWidth * fMin;
            float f5 = fHeight * fMin;
            float f6 = this.d;
            canvas.translate((fWidth * f6) - f4, (f6 * fHeight) - f5);
            canvas.scale(f2, f2, f4, f5);
        }
        this.a.reset();
        this.a.preScale(fMin, fMin);
        this.l.a(canvas, this.a, this.m);
        rd.c("Drawable#draw");
        if (f2 > 1.0f) {
            canvas.restore();
        }
    }

    public final void e() {
        if (this.b == null) {
            return;
        }
        float f2 = this.d;
        setBounds(0, 0, (int) (r0.i.width() * f2), (int) (this.b.i.height() * f2));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.b == null) {
            return -1;
        }
        return (int) (r0.i.height() * this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.b == null) {
            return -1;
        }
        return (int) (r0.i.width() * this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.c.k;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = ScatterMapKt.Sentinel) int i2) {
        this.m = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        Log.w("LOTTIE", "Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        c();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        this.e.clear();
        ci ciVar = this.c;
        ciVar.f();
        ciVar.a(ciVar.d());
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public <T> void a(tf tfVar, T t, hi<T> hiVar) {
        if (this.l == null) {
            this.e.add(new c(tfVar, t, hiVar));
            return;
        }
        uf ufVar = tfVar.b;
        boolean zIsEmpty = true;
        if (ufVar != null) {
            ufVar.a(t, hiVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.l.a(tfVar, 0, arrayList, new tf(new String[0]));
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((tf) arrayList.get(i2)).b.a(t, hiVar);
            }
            zIsEmpty = true ^ arrayList.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t == ae.w) {
                c(this.c.a());
            }
        }
    }

    public void b(int i2) {
        if (this.b == null) {
            this.e.add(new i(i2));
        } else {
            ci ciVar = this.c;
            ciVar.a((int) ciVar.h, i2);
        }
    }

    public void b(float f2) {
        ud udVar = this.b;
        if (udVar == null) {
            this.e.add(new h(f2));
        } else {
            c((int) aa.a(udVar.j, udVar.k, f2));
        }
    }

    public void c(int i2) {
        if (this.b == null) {
            this.e.add(new g(i2));
        } else {
            ci ciVar = this.c;
            ciVar.a(i2, (int) ciVar.i);
        }
    }

    public void c(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f2) {
        ud udVar = this.b;
        if (udVar == null) {
            this.e.add(new b(f2));
        } else {
            a((int) aa.a(udVar.j, udVar.k, f2));
        }
    }

    public void a() {
        of ofVar = this.f;
        if (ofVar != null) {
            ofVar.a();
        }
        ci ciVar = this.c;
        if (ciVar.k) {
            ciVar.cancel();
        }
        this.b = null;
        this.l = null;
        this.f = null;
        ci ciVar2 = this.c;
        ciVar2.j = null;
        ciVar2.h = -2.1474836E9f;
        ciVar2.i = 2.1474836E9f;
        invalidateSelf();
    }

    public void a(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f2) {
        ud udVar = this.b;
        if (udVar == null) {
            this.e.add(new j(f2));
        } else {
            b((int) aa.a(udVar.j, udVar.k, f2));
        }
    }
}
