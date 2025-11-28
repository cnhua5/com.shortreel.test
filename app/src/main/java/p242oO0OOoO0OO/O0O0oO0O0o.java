package p242oO0OOoO0OO;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.Rounded;
import java.util.Arrays;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

/* renamed from: oO0OOǎoO0OOĚǎ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0O0oO0O0o extends oOOoooOOoo implements Rounded {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public EnumC6485oOooooOooo f17909O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final RectF f17910O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public RectF f17911O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public Matrix f17912O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final float[] f17913O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final float[] f17914O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final Paint f17915O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean f17916O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public float f17917O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f17918O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public float f17919O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f17920O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public boolean f17921OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public boolean f17922OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final Path f17923OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final Path f17924Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final RectF f17925Oo0OOOo0OO;

    /* renamed from: oO0OOǎoO0OOĚǎ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f17926oOooOoOooO;

        static {
            int[] iArr = new int[EnumC6485oOooooOooo.values().length];
            f17926oOooOoOooO = iArr;
            try {
                iArr[EnumC6485oOooooOooo.CLIPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17926oOooOoOooO[EnumC6485oOooooOooo.OVERLAY_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: oO0OOǎoO0OOĚǎ.O0O0oŦO0O0oࢼŦ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public enum EnumC6485oOooooOooo {
        OVERLAY_COLOR,
        CLIPPING
    }

    public O0O0oO0O0o(Drawable drawable) {
        super((Drawable) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(drawable));
        this.f17909O0OOoO0OOo = EnumC6485oOooooOooo.OVERLAY_COLOR;
        this.f17910O0Oo0O0Oo0 = new RectF();
        this.f17913O0o0OO0o0O = new float[8];
        this.f17914O0o0oO0o0o = new float[8];
        this.f17915O0oO0O0oO0 = new Paint(1);
        this.f17916O0oOOO0oOO = false;
        this.f17917O0oOoO0oOo = 0.0f;
        this.f17918O0oo0O0oo0 = 0;
        this.f17920O0ooO0oo = 0;
        this.f17919O0oooO0ooo = 0.0f;
        this.f17921OOOoOOOo = false;
        this.f17922OOo0OOo0 = false;
        this.f17923OOoOOOoO = new Path();
        this.f17924Oo00oOo00o = new Path();
        this.f17925Oo0OOOo0OO = new RectF();
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    private void m17887OOOoOOOo() {
        float[] fArr;
        this.f17923OOoOOOoO.reset();
        this.f17924Oo00oOo00o.reset();
        this.f17925Oo0OOOo0OO.set(getBounds());
        RectF rectF = this.f17925Oo0OOOo0OO;
        float f = this.f17919O0oooO0ooo;
        rectF.inset(f, f);
        if (this.f17909O0OOoO0OOo == EnumC6485oOooooOooo.OVERLAY_COLOR) {
            this.f17923OOoOOOoO.addRect(this.f17925Oo0OOOo0OO, Path.Direction.CW);
        }
        if (this.f17916O0oOOO0oOO) {
            this.f17923OOoOOOoO.addCircle(this.f17925Oo0OOOo0OO.centerX(), this.f17925Oo0OOOo0OO.centerY(), Math.min(this.f17925Oo0OOOo0OO.width(), this.f17925Oo0OOOo0OO.height()) / 2.0f, Path.Direction.CW);
        } else {
            this.f17923OOoOOOoO.addRoundRect(this.f17925Oo0OOOo0OO, this.f17913O0o0OO0o0O, Path.Direction.CW);
        }
        RectF rectF2 = this.f17925Oo0OOOo0OO;
        float f2 = this.f17919O0oooO0ooo;
        rectF2.inset(-f2, -f2);
        RectF rectF3 = this.f17925Oo0OOOo0OO;
        float f3 = this.f17917O0oOoO0oOo;
        rectF3.inset(f3 / 2.0f, f3 / 2.0f);
        if (this.f17916O0oOOO0oOO) {
            this.f17924Oo00oOo00o.addCircle(this.f17925Oo0OOOo0OO.centerX(), this.f17925Oo0OOOo0OO.centerY(), Math.min(this.f17925Oo0OOOo0OO.width(), this.f17925Oo0OOOo0OO.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i = 0;
            while (true) {
                fArr = this.f17914O0o0oO0o0o;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = (this.f17913O0o0OO0o0O[i] + this.f17919O0oooO0ooo) - (this.f17917O0oOoO0oOo / 2.0f);
                i++;
            }
            this.f17924Oo00oOo00o.addRoundRect(this.f17925Oo0OOOo0OO, fArr, Path.Direction.CW);
        }
        RectF rectF4 = this.f17925Oo0OOOo0OO;
        float f4 = this.f17917O0oOoO0oOo;
        rectF4.inset((-f4) / 2.0f, (-f4) / 2.0f);
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: O00ooťO00ooӂť */
    public void mo7234O00ooO00oo(boolean z) {
        if (this.f17922OOo0OOo0 != z) {
            this.f17922OOo0OOo0 = z;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void mo7235O0o00O0o00(boolean z) {
        this.f17921OOOoOOOo = z;
        m17887OOOoOOOo();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: O0o0oůO0o0oͻů */
    public void mo7236O0o0oO0o0o(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f17913O0o0OO0o0O, 0.0f);
        } else {
            AbstractC6389O0OooO0Ooo.m17032oOooooOooo(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f17913O0o0OO0o0O, 0, 8);
        }
        m17887OOOoOOOo();
        invalidateSelf();
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m17888O0oooO0ooo(int i) {
        this.f17920O0ooO0oo = i;
        invalidateSelf();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean m17889O0ooO0oo() {
        return this.f17922OOo0OOo0;
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f17910O0Oo0O0Oo0.set(getBounds());
        int i = oOooOoOooO.f17926oOooOoOooO[this.f17909O0OOoO0OOo.ordinal()];
        if (i == 1) {
            int iSave = canvas.save();
            canvas.clipPath(this.f17923OOoOOOoO);
            super.draw(canvas);
            canvas.restoreToCount(iSave);
        } else if (i == 2) {
            if (this.f17921OOOoOOOo) {
                RectF rectF = this.f17911O0OooO0Ooo;
                if (rectF == null) {
                    this.f17911O0OooO0Ooo = new RectF(this.f17910O0Oo0O0Oo0);
                    this.f17912O0o00O0o00 = new Matrix();
                } else {
                    rectF.set(this.f17910O0Oo0O0Oo0);
                }
                RectF rectF2 = this.f17911O0OooO0Ooo;
                float f = this.f17917O0oOoO0oOo;
                rectF2.inset(f, f);
                Matrix matrix = this.f17912O0o00O0o00;
                if (matrix != null) {
                    matrix.setRectToRect(this.f17910O0Oo0O0Oo0, this.f17911O0OooO0Ooo, Matrix.ScaleToFit.FILL);
                }
                int iSave2 = canvas.save();
                canvas.clipRect(this.f17910O0Oo0O0Oo0);
                canvas.concat(this.f17912O0o00O0o00);
                super.draw(canvas);
                canvas.restoreToCount(iSave2);
            } else {
                super.draw(canvas);
            }
            this.f17915O0oO0O0oO0.setStyle(Paint.Style.FILL);
            this.f17915O0oO0O0oO0.setColor(this.f17920O0ooO0oo);
            this.f17915O0oO0O0oO0.setStrokeWidth(0.0f);
            this.f17915O0oO0O0oO0.setFilterBitmap(m17889O0ooO0oo());
            this.f17923OOoOOOoO.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f17923OOoOOOoO, this.f17915O0oO0O0oO0);
            if (this.f17916O0oOOO0oOO) {
                float fWidth = ((this.f17910O0Oo0O0Oo0.width() - this.f17910O0Oo0O0Oo0.height()) + this.f17917O0oOoO0oOo) / 2.0f;
                float fHeight = ((this.f17910O0Oo0O0Oo0.height() - this.f17910O0Oo0O0Oo0.width()) + this.f17917O0oOoO0oOo) / 2.0f;
                if (fWidth > 0.0f) {
                    RectF rectF3 = this.f17910O0Oo0O0Oo0;
                    float f2 = rectF3.left;
                    canvas.drawRect(f2, rectF3.top, f2 + fWidth, rectF3.bottom, this.f17915O0oO0O0oO0);
                    RectF rectF4 = this.f17910O0Oo0O0Oo0;
                    float f3 = rectF4.right;
                    canvas.drawRect(f3 - fWidth, rectF4.top, f3, rectF4.bottom, this.f17915O0oO0O0oO0);
                }
                if (fHeight > 0.0f) {
                    RectF rectF5 = this.f17910O0Oo0O0Oo0;
                    float f4 = rectF5.left;
                    float f5 = rectF5.top;
                    canvas.drawRect(f4, f5, rectF5.right, f5 + fHeight, this.f17915O0oO0O0oO0);
                    RectF rectF6 = this.f17910O0Oo0O0Oo0;
                    float f6 = rectF6.left;
                    float f7 = rectF6.bottom;
                    canvas.drawRect(f6, f7 - fHeight, rectF6.right, f7, this.f17915O0oO0O0oO0);
                }
            }
        }
        if (this.f17918O0oo0O0oo0 != 0) {
            this.f17915O0oO0O0oO0.setStyle(Paint.Style.STROKE);
            this.f17915O0oO0O0oO0.setColor(this.f17918O0oo0O0oo0);
            this.f17915O0oO0O0oO0.setStrokeWidth(this.f17917O0oOoO0oOo);
            this.f17923OOoOOOoO.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f17924Oo00oOo00o, this.f17915O0oO0O0oO0);
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo7238oOoOoOoO(float f) {
        this.f17919O0oooO0ooo = f;
        m17887OOOoOOOo();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: oOooOęoOooOၑę */
    public void mo7239oOooOoOooO(int i, float f) {
        this.f17918O0oo0O0oo0 = i;
        this.f17917O0oOoO0oOo = f;
        m17887OOOoOOOo();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo7240oOooooOooo(boolean z) {
        this.f17916O0oOOO0oOO = z;
        m17887OOOoOOOo();
        invalidateSelf();
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m17887OOOoOOOo();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: oOOooşoOOooವş */
    public void mo7237oOOoooOOoo(boolean z) {
    }
}
