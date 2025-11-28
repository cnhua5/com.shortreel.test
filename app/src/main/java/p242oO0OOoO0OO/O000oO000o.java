package p242oO0OOoO0OO;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import com.facebook.drawee.drawable.DrawableUtils;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import java.lang.ref.WeakReference;

/* renamed from: oO0OOǎoO0OOĚǎ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public class O000oO000o extends O0OOoO0OOo {

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final Paint f17888OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final Paint f17889OoOooOoOoo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public final Bitmap f17890Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public WeakReference f17891Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public boolean f17892Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public RectF f17893OooOoOooOo;

    public O000oO000o(Resources resources, Bitmap bitmap, Paint paint, boolean z) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.f17888OoOoOOoOoO = paint2;
        Paint paint3 = new Paint(1);
        this.f17889OoOooOoOoo = paint3;
        this.f17893OooOoOooOo = null;
        this.f17890Ooo00Ooo00 = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
        this.f17892Ooo0oOoo0o = z;
    }

    @Override // p242oO0OOoO0OO.O0OOoO0OOo
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean mo17880O0OooO0Ooo() {
        return super.mo17880O0OooO0Ooo() && this.f17890Ooo00Ooo00 != null;
    }

    @Override // p242oO0OOoO0OO.O0OOoO0OOo
    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void mo17881O0oO0O0oO0() {
        super.mo17881O0oO0O0oO0();
        if (this.f17892Ooo0oOoo0o) {
            return;
        }
        if (this.f17893OooOoOooOo == null) {
            this.f17893OooOoOooOo = new RectF();
        }
        this.f17952Oo0oOOo0oO.mapRect(this.f17893OooOoOooOo, this.f17942O0oo0O0oo0);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m17882O0oOOO0oOO() {
        Shader shader;
        WeakReference weakReference = this.f17891Ooo0OOoo0O;
        if (weakReference == null || weakReference.get() != this.f17890Ooo00Ooo00) {
            this.f17891Ooo0OOoo0O = new WeakReference(this.f17890Ooo00Ooo00);
            if (this.f17890Ooo00Ooo00 != null) {
                Paint paint = this.f17888OoOoOOoOoO;
                Bitmap bitmap = this.f17890Ooo00Ooo00;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                this.f17934O0Oo0O0Oo0 = true;
            }
        }
        if (this.f17934O0Oo0O0Oo0 && (shader = this.f17888OoOoOOoOoO.getShader()) != null) {
            shader.setLocalMatrix(this.f17952Oo0oOOo0oO);
            this.f17934O0Oo0O0Oo0 = false;
        }
        this.f17888OoOoOOoOoO.setFilterBitmap(m17892O0OOoO0OOo());
    }

    @Override // p242oO0OOoO0OO.O0OOoO0OOo, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7846oOooOoOooO("RoundedBitmapDrawable#draw");
        }
        if (!mo17880O0OooO0Ooo()) {
            super.draw(canvas);
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
                return;
            }
            return;
        }
        mo17881O0oO0O0oO0();
        m17893O0o0OO0o0O();
        m17882O0oOOO0oOO();
        int iSave = canvas.save();
        canvas.concat(this.f17949Oo0OOOo0OO);
        if (this.f17892Ooo0oOoo0o || this.f17893OooOoOooOo == null) {
            canvas.drawPath(this.f17933O0OOoO0OOo, this.f17888OoOoOOoOoO);
        } else {
            int iSave2 = canvas.save();
            canvas.clipRect(this.f17893OooOoOooOo);
            canvas.drawPath(this.f17933O0OOoO0OOo, this.f17888OoOoOOoOoO);
            canvas.restoreToCount(iSave2);
        }
        float f = this.f17932O0O0oO0O0o;
        if (f > 0.0f) {
            this.f17889OoOooOoOoo.setStrokeWidth(f);
            this.f17889OoOooOoOoo.setColor(DrawableUtils.m7226oOoOoOoO(this.f17935O0OooO0Ooo, this.f17888OoOoOOoOoO.getAlpha()));
            canvas.drawPath(this.f17936O0o00O0o00, this.f17889OoOooOoOoo);
        }
        canvas.restoreToCount(iSave);
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7847oOooooOooo();
        }
    }

    @Override // p242oO0OOoO0OO.O0OOoO0OOo, com.facebook.drawee.drawable.Rounded
    /* renamed from: oOOooşoOOooವş */
    public void mo7237oOOoooOOoo(boolean z) {
        this.f17892Ooo0oOoo0o = z;
    }

    @Override // p242oO0OOoO0OO.O0OOoO0OOo, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        if (i != this.f17888OoOoOOoOoO.getAlpha()) {
            this.f17888OoOoOOoOoO.setAlpha(i);
            super.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // p242oO0OOoO0OO.O0OOoO0OOo, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f17888OoOoOOoOoO.setColorFilter(colorFilter);
    }
}
