package p242oO0OOoO0OO;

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
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

/* renamed from: oO0OOǎoO0OOĚǎ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6495oOooOoOooO extends Drawable implements Drawable.Callback, TransformCallback, TransformAwareDrawable {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Drawable[] f18002O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final DrawableParent[] f18003O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public TransformCallback f18008oOOoooOOoo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final DrawableProperties f18001O000oO000o = new DrawableProperties();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final Rect f18004O0OOoO0OOo = new Rect();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f18005O0Oo0O0Oo0 = false;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f18006O0OooO0Ooo = false;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f18007O0o00O0o00 = false;

    public AbstractC6495oOooOoOooO(Drawable[] drawableArr) {
        int i = 0;
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(drawableArr);
        this.f18002O00ooO00oo = drawableArr;
        while (true) {
            Drawable[] drawableArr2 = this.f18002O00ooO00oo;
            if (i >= drawableArr2.length) {
                this.f18003O0O0oO0O0o = new DrawableParent[drawableArr2.length];
                return;
            } else {
                DrawableUtils.m7225oOOoooOOoo(drawableArr2[i], this, this);
                i++;
            }
        }
    }

    @Override // com.facebook.drawee.drawable.TransformAwareDrawable
    /* renamed from: O000oŠO000o͗Š */
    public void mo7245O000oO000o(TransformCallback transformCallback) {
        this.f18008oOOoooOOoo = transformCallback;
    }

    @Override // com.facebook.drawee.drawable.TransformCallback
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo7246O0O0oO0O0o(RectF rectF) {
        TransformCallback transformCallback = this.f18008oOOoooOOoo;
        if (transformCallback != null) {
            transformCallback.mo7246O0O0oO0O0o(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // com.facebook.drawee.drawable.TransformCallback
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo7230O0Oo0O0Oo0(Matrix matrix) {
        TransformCallback transformCallback = this.f18008oOOoooOOoo;
        if (transformCallback != null) {
            transformCallback.mo7230O0Oo0O0Oo0(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicHeight());
            }
            i++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicWidth());
            }
            i++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f18002O00ooO00oo.length == 0) {
            return -2;
        }
        int i = 1;
        int iResolveOpacity = -1;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                return iResolveOpacity;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, drawable.getOpacity());
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int i = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        Rect rect2 = this.f18004O0OOoO0OOo;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!this.f18006O0OooO0Ooo) {
            this.f18005O0Oo0O0Oo0 = false;
            int i = 0;
            while (true) {
                Drawable[] drawableArr = this.f18002O00ooO00oo;
                boolean z = true;
                if (i >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i];
                boolean z2 = this.f18005O0Oo0O0Oo0;
                if (drawable == null || !drawable.isStateful()) {
                    z = false;
                }
                this.f18005O0Oo0O0Oo0 = z2 | z;
                i++;
            }
            this.f18006O0OooO0Ooo = true;
        }
        return this.f18005O0Oo0O0Oo0;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                this.f18007O0o00O0o00 = true;
                return this;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.mutate();
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        int i2 = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i2 >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null && drawable.setLevel(i)) {
                z = true;
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null && drawable.setState(iArr)) {
                z = true;
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f18001O000oO000o.m7221oOoOoOoO(colorFilter);
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f18001O000oO000o.m7220oOOoooOOoo(z);
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setDither(z);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f18001O000oO000o.m7219O000oO000o(z);
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setFilterBitmap(z);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setHotspot(f, f2);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f18002O00ooO00oo;
            if (i >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setVisible(z, z2);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
