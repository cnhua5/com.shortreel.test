package p242oO0OOoO0OO;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.Rounded;
import com.facebook.drawee.drawable.TransformAwareDrawable;
import com.facebook.drawee.drawable.TransformCallback;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import java.util.Arrays;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

/* renamed from: oO0OOǎoO0OOĚǎ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0OOoO0OOo extends Drawable implements Rounded, TransformAwareDrawable {

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public float[] f17939O0oO0O0oO0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public RectF f17943O0oooO0ooo;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public Matrix f17950Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public Matrix f17951Oo0o0Oo0o0;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public TransformCallback f17957OoOoOoOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Drawable f17958oOOoooOOoo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f17930O000oO000o = false;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f17931O00ooO00oo = false;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f17932O0O0oO0O0o = 0.0f;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final Path f17933O0OOoO0OOo = new Path();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f17934O0Oo0O0Oo0 = true;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f17935O0OooO0Ooo = 0;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final Path f17936O0o00O0o00 = new Path();

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final float[] f17937O0o0OO0o0O = new float[8];

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final float[] f17938O0o0oO0o0o = new float[8];

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final RectF f17940O0oOOO0oOO = new RectF();

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final RectF f17941O0oOoO0oOo = new RectF();

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final RectF f17942O0oo0O0oo0 = new RectF();

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final RectF f17944O0ooO0oo = new RectF();

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final Matrix f17945OOOoOOOo = new Matrix();

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final Matrix f17946OOo0OOo0 = new Matrix();

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final Matrix f17947OOoOOOoO = new Matrix();

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final Matrix f17948Oo00oOo00o = new Matrix();

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final Matrix f17949Oo0OOOo0OO = new Matrix();

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final Matrix f17952Oo0oOOo0oO = new Matrix();

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public float f17955OoO0OoO0 = 0.0f;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public boolean f17954OoO0oOoO0o = false;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public boolean f17953OoO0OOoO0O = false;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public boolean f17956OoOO0OoOO0 = true;

    public O0OOoO0OOo(Drawable drawable) {
        this.f17958oOOoooOOoo = drawable;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static Matrix m17890O0O0oO0O0o(Matrix matrix) {
        if (matrix == null) {
            return null;
        }
        return new Matrix(matrix);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m17891O0Oo0O0Oo0(Matrix matrix, Matrix matrix2) {
        if (matrix == null && matrix2 == null) {
            return true;
        }
        if (matrix == null || matrix2 == null) {
            return false;
        }
        return matrix.equals(matrix2);
    }

    @Override // com.facebook.drawee.drawable.TransformAwareDrawable
    /* renamed from: O000oŠO000o͗Š */
    public void mo7245O000oO000o(TransformCallback transformCallback) {
        this.f17957OoOoOoOo = transformCallback;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: O00ooťO00ooӂť */
    public void mo7234O00ooO00oo(boolean z) {
        if (this.f17953OoO0OOoO0O != z) {
            this.f17953OoO0OOoO0O = z;
            invalidateSelf();
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean m17892O0OOoO0OOo() {
        return this.f17953OoO0OOoO0O;
    }

    /* renamed from: O0OooūO0Oooېū */
    public boolean mo17880O0OooO0Ooo() {
        return this.f17930O000oO000o || this.f17931O00ooO00oo || this.f17932O0O0oO0O0o > 0.0f;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void mo7235O0o00O0o00(boolean z) {
        if (this.f17954OoO0oOoO0o != z) {
            this.f17954OoO0oOoO0o = z;
            this.f17956OoOO0OoOO0 = true;
            invalidateSelf();
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m17893O0o0OO0o0O() {
        float[] fArr;
        if (this.f17956OoOO0OoOO0) {
            this.f17936O0o00O0o00.reset();
            RectF rectF = this.f17940O0oOOO0oOO;
            float f = this.f17932O0O0oO0O0o;
            rectF.inset(f / 2.0f, f / 2.0f);
            if (this.f17930O000oO000o) {
                this.f17936O0o00O0o00.addCircle(this.f17940O0oOOO0oOO.centerX(), this.f17940O0oOOO0oOO.centerY(), Math.min(this.f17940O0oOOO0oOO.width(), this.f17940O0oOOO0oOO.height()) / 2.0f, Path.Direction.CW);
            } else {
                int i = 0;
                while (true) {
                    fArr = this.f17938O0o0oO0o0o;
                    if (i >= fArr.length) {
                        break;
                    }
                    fArr[i] = (this.f17937O0o0OO0o0O[i] + this.f17955OoO0OoO0) - (this.f17932O0O0oO0O0o / 2.0f);
                    i++;
                }
                this.f17936O0o00O0o00.addRoundRect(this.f17940O0oOOO0oOO, fArr, Path.Direction.CW);
            }
            RectF rectF2 = this.f17940O0oOOO0oOO;
            float f2 = this.f17932O0O0oO0O0o;
            rectF2.inset((-f2) / 2.0f, (-f2) / 2.0f);
            this.f17933O0OOoO0OOo.reset();
            float f3 = this.f17955OoO0OoO0 + (this.f17954OoO0oOoO0o ? this.f17932O0O0oO0O0o : 0.0f);
            this.f17940O0oOOO0oOO.inset(f3, f3);
            if (this.f17930O000oO000o) {
                this.f17933O0OOoO0OOo.addCircle(this.f17940O0oOOO0oOO.centerX(), this.f17940O0oOOO0oOO.centerY(), Math.min(this.f17940O0oOOO0oOO.width(), this.f17940O0oOOO0oOO.height()) / 2.0f, Path.Direction.CW);
            } else if (this.f17954OoO0oOoO0o) {
                if (this.f17939O0oO0O0oO0 == null) {
                    this.f17939O0oO0O0oO0 = new float[8];
                }
                for (int i2 = 0; i2 < this.f17938O0o0oO0o0o.length; i2++) {
                    this.f17939O0oO0O0oO0[i2] = this.f17937O0o0OO0o0O[i2] - this.f17932O0O0oO0O0o;
                }
                this.f17933O0OOoO0OOo.addRoundRect(this.f17940O0oOOO0oOO, this.f17939O0oO0O0oO0, Path.Direction.CW);
            } else {
                this.f17933O0OOoO0OOo.addRoundRect(this.f17940O0oOOO0oOO, this.f17937O0o0OO0o0O, Path.Direction.CW);
            }
            float f4 = -f3;
            this.f17940O0oOOO0oOO.inset(f4, f4);
            this.f17933O0OOoO0OOo.setFillType(Path.FillType.WINDING);
            this.f17956OoOO0OoOO0 = false;
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: O0o0oůO0o0oͻů */
    public void mo7236O0o0oO0o0o(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f17937O0o0OO0o0O, 0.0f);
            this.f17931O00ooO00oo = false;
        } else {
            AbstractC6389O0OooO0Ooo.m17032oOooooOooo(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f17937O0o0OO0o0O, 0, 8);
            this.f17931O00ooO00oo = false;
            for (int i = 0; i < 8; i++) {
                this.f17931O00ooO00oo |= fArr[i] > 0.0f;
            }
        }
        this.f17956OoOO0OoOO0 = true;
        invalidateSelf();
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public void mo17881O0oO0O0oO0() {
        Matrix matrix;
        Matrix matrix2;
        TransformCallback transformCallback = this.f17957OoOoOoOo;
        if (transformCallback != null) {
            transformCallback.mo7230O0Oo0O0Oo0(this.f17947OOoOOOoO);
            this.f17957OoOoOoOo.mo7246O0O0oO0O0o(this.f17940O0oOOO0oOO);
        } else {
            this.f17947OOoOOOoO.reset();
            this.f17940O0oOOO0oOO.set(getBounds());
        }
        this.f17942O0oo0O0oo0.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        this.f17944O0ooO0oo.set(this.f17958oOOoooOOoo.getBounds());
        Matrix matrix3 = this.f17945OOOoOOOo;
        RectF rectF = this.f17942O0oo0O0oo0;
        RectF rectF2 = this.f17944O0ooO0oo;
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        matrix3.setRectToRect(rectF, rectF2, scaleToFit);
        if (this.f17954OoO0oOoO0o) {
            RectF rectF3 = this.f17943O0oooO0ooo;
            if (rectF3 == null) {
                this.f17943O0oooO0ooo = new RectF(this.f17940O0oOOO0oOO);
            } else {
                rectF3.set(this.f17940O0oOOO0oOO);
            }
            RectF rectF4 = this.f17943O0oooO0ooo;
            float f = this.f17932O0O0oO0O0o;
            rectF4.inset(f, f);
            if (this.f17950Oo0OoOo0Oo == null) {
                this.f17950Oo0OoOo0Oo = new Matrix();
            }
            this.f17950Oo0OoOo0Oo.setRectToRect(this.f17940O0oOOO0oOO, this.f17943O0oooO0ooo, scaleToFit);
        } else {
            Matrix matrix4 = this.f17950Oo0OoOo0Oo;
            if (matrix4 != null) {
                matrix4.reset();
            }
        }
        if (!this.f17947OOoOOOoO.equals(this.f17948Oo00oOo00o) || !this.f17945OOOoOOOo.equals(this.f17946OOo0OOo0) || ((matrix2 = this.f17950Oo0OoOo0Oo) != null && !m17891O0Oo0O0Oo0(matrix2, this.f17951Oo0o0Oo0o0))) {
            this.f17934O0Oo0O0Oo0 = true;
            this.f17947OOoOOOoO.invert(this.f17949Oo0OOOo0OO);
            this.f17952Oo0oOOo0oO.set(this.f17947OOoOOOoO);
            if (this.f17954OoO0oOoO0o && (matrix = this.f17950Oo0OoOo0Oo) != null) {
                this.f17952Oo0oOOo0oO.postConcat(matrix);
            }
            this.f17952Oo0oOOo0oO.preConcat(this.f17945OOOoOOOo);
            this.f17948Oo00oOo00o.set(this.f17947OOoOOOoO);
            this.f17946OOo0OOo0.set(this.f17945OOOoOOOo);
            if (this.f17954OoO0oOoO0o) {
                Matrix matrix5 = this.f17951Oo0o0Oo0o0;
                if (matrix5 == null) {
                    this.f17951Oo0o0Oo0o0 = m17890O0O0oO0O0o(this.f17950Oo0OoOo0Oo);
                } else {
                    matrix5.set(this.f17950Oo0OoOo0Oo);
                }
            } else {
                Matrix matrix6 = this.f17951Oo0o0Oo0o0;
                if (matrix6 != null) {
                    matrix6.reset();
                }
            }
        }
        if (this.f17940O0oOOO0oOO.equals(this.f17941O0oOoO0oOo)) {
            return;
        }
        this.f17956OoOO0OoOO0 = true;
        this.f17941O0oOoO0oOo.set(this.f17940O0oOOO0oOO);
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.f17958oOOoooOOoo.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7846oOooOoOooO("RoundedDrawable#draw");
        }
        this.f17958oOOoooOOoo.draw(canvas);
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7847oOooooOooo();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f17958oOOoooOOoo.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f17958oOOoooOOoo.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f17958oOOoooOOoo.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f17958oOOoooOOoo.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f17958oOOoooOOoo.getOpacity();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo7238oOoOoOoO(float f) {
        if (this.f17955OoO0OoO0 != f) {
            this.f17955OoO0OoO0 = f;
            this.f17956OoOO0OoOO0 = true;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: oOooOęoOooOၑę */
    public void mo7239oOooOoOooO(int i, float f) {
        if (this.f17935O0OooO0Ooo == i && this.f17932O0O0oO0O0o == f) {
            return;
        }
        this.f17935O0OooO0Ooo = i;
        this.f17932O0O0oO0O0o = f;
        this.f17956OoOO0OoOO0 = true;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo7240oOooooOooo(boolean z) {
        this.f17930O000oO000o = z;
        this.f17956OoOO0OoOO0 = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f17958oOOoooOOoo.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f17958oOOoooOOoo.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i, PorterDuff.Mode mode) {
        this.f17958oOOoooOOoo.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17958oOOoooOOoo.setColorFilter(colorFilter);
    }

    /* renamed from: oOOooşoOOooವş */
    public void mo7237oOOoooOOoo(boolean z) {
    }
}
