package com.facebook.fresco.animation.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.facebook.drawable.base.DrawableWithCaches;
import com.facebook.drawee.drawable.DrawableProperties;
import com.facebook.fresco.animation.backend.oOooOoOooO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006*\u0001/\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00013J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u000eJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/facebook/fresco/animation/drawable/KAnimatedDrawable2;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Animatable;", "Lcom/facebook/drawable/base/DrawableWithCaches;", "", "alpha", "", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "start", "()V", "stop", "", "isRunning", "()Z", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "getIntrinsicWidth", "getIntrinsicHeight", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;", "oOOooşoOOooವş", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;", "animationBackend", "Lcom/facebook/fresco/animation/drawable/AnimationFrameScheduler;", "O000oŠO000o͗Š", "Lcom/facebook/fresco/animation/drawable/AnimationFrameScheduler;", "animatedFrameScheduler", "Lcom/facebook/fresco/animation/drawable/AnimationListener;", "O00ooťO00ooӂť", "Lcom/facebook/fresco/animation/drawable/AnimationListener;", "animationListener", "Lcom/facebook/drawee/drawable/DrawableProperties;", "O0O0oŦO0O0oࢼŦ", "Lcom/facebook/drawee/drawable/DrawableProperties;", "drawableProperties", "com/facebook/fresco/animation/drawable/KAnimatedDrawable2$invalidateRunnable$1", "O0OOoŨO0OOoચŨ", "Lcom/facebook/fresco/animation/drawable/KAnimatedDrawable2$invalidateRunnable$1;", "invalidateRunnable", "DrawListener", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKAnimatedDrawable2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KAnimatedDrawable2.kt\ncom/facebook/fresco/animation/drawable/KAnimatedDrawable2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n1#2:223\n*E\n"})
/* loaded from: classes4.dex */
public class KAnimatedDrawable2 extends Drawable implements Animatable, DrawableWithCaches {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final AnimationFrameScheduler animatedFrameScheduler;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public AnimationListener animationListener;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public final DrawableProperties drawableProperties;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public final KAnimatedDrawable2$invalidateRunnable$1 invalidateRunnable;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public oOooOoOooO animationBackend;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/fresco/animation/drawable/KAnimatedDrawable2$DrawListener;", "", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface DrawListener {
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iM7387oOooOoOooO = this.animatedFrameScheduler.m7387oOooOoOooO();
        if (iM7387oOooOoOooO == -1) {
            iM7387oOooOoOooO = this.animationBackend.mo7270oOoOoOoO() - 1;
            this.animatedFrameScheduler.m7381O0O0oO0O0o(false);
            this.animationListener.mo7389oOOoooOOoo(this);
        } else if (iM7387oOooOoOooO == 0 && this.animatedFrameScheduler.m7382O0OOoO0OOo()) {
            this.animationListener.mo7390oOoOoOoO(this);
        }
        if (this.animationBackend.mo7268O0o00O0o00(this, canvas, iM7387oOooOoOooO)) {
            this.animationListener.mo7392oOooooOooo(this, iM7387oOooOoOooO);
            this.animatedFrameScheduler.m7380O00ooO00oo(iM7387oOooOoOooO);
        } else {
            this.animatedFrameScheduler.m7379O000oO000o();
        }
        long jM7386oOoOoOoO = this.animatedFrameScheduler.m7386oOoOoOoO();
        if (jM7386oOoOoOoO != -1) {
            scheduleSelf(this.invalidateRunnable, jM7386oOoOoOoO);
        } else {
            this.animationListener.mo7389oOOoooOOoo(this);
            this.animatedFrameScheduler.m7381O0O0oO0O0o(false);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.animationBackend.mo7269oOOoooOOoo();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.animationBackend.mo7272oOooooOooo();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.animatedFrameScheduler.getRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.animationBackend.mo7262O000oO000o(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.drawableProperties.m7223oOooooOooo(alpha);
        this.animationBackend.mo7267O0OooO0Ooo(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.drawableProperties.m7221oOoOoOoO(colorFilter);
        this.animationBackend.mo7263O00ooO00oo(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.animationBackend.mo7270oOoOoOoO() <= 0) {
            return;
        }
        this.animatedFrameScheduler.m7383O0Oo0O0Oo0();
        this.animationListener.mo7391oOooOoOooO(this);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.animatedFrameScheduler.m7384O0OooO0Ooo();
        this.animationListener.mo7389oOOoooOOoo(this);
        unscheduleSelf(this.invalidateRunnable);
    }
}
