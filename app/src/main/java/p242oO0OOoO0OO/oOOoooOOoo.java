package p242oO0OOoO0OO;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.DrawableParent;
import com.facebook.drawee.drawable.DrawableProperties;
import com.facebook.drawee.drawable.DrawableUtils;
import com.facebook.drawee.drawable.TransformAwareDrawable;
import com.facebook.drawee.drawable.TransformCallback;

/* renamed from: oO0OOǎoO0OOĚǎ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOOoooOOoo extends Drawable implements Drawable.Callback, TransformCallback, TransformAwareDrawable, DrawableParent {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final Matrix f17981O0O0oO0O0o = new Matrix();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final DrawableProperties f17982O000oO000o = new DrawableProperties();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public TransformCallback f17983O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Drawable f17984oOOoooOOoo;

    public oOOoooOOoo(Drawable drawable) {
        this.f17984oOOoooOOoo = drawable;
        DrawableUtils.m7225oOOoooOOoo(drawable, this, this);
    }

    @Override // com.facebook.drawee.drawable.TransformAwareDrawable
    /* renamed from: O000oŠO000o͗Š */
    public void mo7245O000oO000o(TransformCallback transformCallback) {
        this.f17983O00ooO00oo = transformCallback;
    }

    @Override // com.facebook.drawee.drawable.TransformCallback
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo7246O0O0oO0O0o(RectF rectF) {
        TransformCallback transformCallback = this.f17983O00ooO00oo;
        if (transformCallback != null) {
            transformCallback.mo7246O0O0oO0O0o(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // com.facebook.drawee.drawable.DrawableParent
    /* renamed from: O0OOoŨO0OOoચŨ */
    public Drawable mo7217O0OOoO0OOo() {
        return getCurrent();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo7230O0Oo0O0Oo0(Matrix matrix) {
        m17896O0oO0O0oO0(matrix);
    }

    @Override // com.facebook.drawee.drawable.DrawableParent
    /* renamed from: O0OooūO0Oooېū */
    public Drawable mo7218O0OooO0Ooo(Drawable drawable) {
        return mo7241O0oOoO0oOo(drawable);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void m17896O0oO0O0oO0(Matrix matrix) {
        TransformCallback transformCallback = this.f17983O00ooO00oo;
        if (transformCallback != null) {
            transformCallback.mo7230O0Oo0O0Oo0(matrix);
        } else {
            matrix.reset();
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m17897O0oOOO0oOO(RectF rectF) {
        Matrix matrix = f17981O0O0oO0O0o;
        m17896O0oO0O0oO0(matrix);
        rectF.set(getBounds());
        matrix.mapRect(rectF);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public Drawable mo7241O0oOoO0oOo(Drawable drawable) {
        Drawable drawableM17898O0oo0O0oo0 = m17898O0oo0O0oo0(drawable);
        invalidateSelf();
        return drawableM17898O0oo0O0oo0;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public Drawable m17898O0oo0O0oo0(Drawable drawable) {
        Drawable drawable2 = this.f17984oOOoooOOoo;
        DrawableUtils.m7225oOOoooOOoo(drawable2, null, null);
        DrawableUtils.m7225oOOoooOOoo(drawable, null, null);
        DrawableUtils.m7224O000oO000o(drawable, this.f17982O000oO000o);
        DrawableUtils.m7227oOooOoOooO(drawable, this);
        DrawableUtils.m7225oOOoooOOoo(drawable, this, this);
        this.f17984oOOoooOOoo = drawable;
        return drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f17984oOOoooOOoo;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable drawable = this.f17984oOOoooOOoo;
        return drawable == null ? super.getConstantState() : drawable.getConstantState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f17984oOOoooOOoo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f17984oOOoooOOoo;
        return drawable == null ? super.getIntrinsicHeight() : drawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f17984oOOoooOOoo;
        return drawable == null ? super.getIntrinsicWidth() : drawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f17984oOOoooOOoo;
        if (drawable == null) {
            return 0;
        }
        return drawable.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Drawable drawable = this.f17984oOOoooOOoo;
        return drawable == null ? super.getPadding(rect) : drawable.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f17984oOOoooOOoo;
        if (drawable == null) {
            return false;
        }
        return drawable.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f17984oOOoooOOoo;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f17984oOOoooOOoo;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f17984oOOoooOOoo;
        return drawable == null ? super.onLevelChange(i) : drawable.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f17984oOOoooOOoo;
        return drawable == null ? super.onStateChange(iArr) : drawable.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f17982O000oO000o.m7223oOooooOooo(i);
        Drawable drawable = this.f17984oOOoooOOoo;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17982O000oO000o.m7221oOoOoOoO(colorFilter);
        Drawable drawable = this.f17984oOOoooOOoo;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f17982O000oO000o.m7220oOOoooOOoo(z);
        Drawable drawable = this.f17984oOOoooOOoo;
        if (drawable != null) {
            drawable.setDither(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f17982O000oO000o.m7219O000oO000o(z);
        Drawable drawable = this.f17984oOOoooOOoo;
        if (drawable != null) {
            drawable.setFilterBitmap(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f17984oOOoooOOoo;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f17984oOOoooOOoo;
        return drawable == null ? visible : drawable.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
