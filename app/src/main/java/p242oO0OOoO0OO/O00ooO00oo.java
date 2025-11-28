package p242oO0OOoO0OO;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.DrawableUtils;
import com.facebook.drawee.drawable.Rounded;
import java.util.Arrays;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

/* renamed from: oO0OOǎoO0OOĚǎ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public class O00ooO00oo extends Drawable implements Rounded {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float[] f17895O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final float[] f17908oOOoooOOoo = new float[8];

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final float[] f17894O000oO000o = new float[8];

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final Paint f17896O0O0oO0O0o = new Paint(1);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f17897O0OOoO0OOo = false;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public float f17898O0Oo0O0Oo0 = 0.0f;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public float f17899O0OooO0Ooo = 0.0f;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f17900O0o00O0o00 = 0;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f17901O0o0OO0o0O = false;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f17902O0o0oO0o0o = false;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final Path f17903O0oO0O0oO0 = new Path();

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final Path f17904O0oOOO0oOO = new Path();

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f17905O0oOoO0oOo = 0;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final RectF f17906O0oo0O0oo0 = new RectF();

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f17907O0ooO0oo = 255;

    public O00ooO00oo(int i) {
        m17886O0OOoO0OOo(i);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static O00ooO00oo m17883O000oO000o(ColorDrawable colorDrawable) {
        return new O00ooO00oo(colorDrawable.getColor());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    private void m17884O0Oo0O0Oo0() {
        float[] fArr;
        float[] fArr2;
        this.f17903O0oO0O0oO0.reset();
        this.f17904O0oOOO0oOO.reset();
        this.f17906O0oo0O0oo0.set(getBounds());
        RectF rectF = this.f17906O0oo0O0oo0;
        float f = this.f17898O0Oo0O0Oo0;
        rectF.inset(f / 2.0f, f / 2.0f);
        int i = 0;
        if (this.f17897O0OOoO0OOo) {
            this.f17904O0oOOO0oOO.addCircle(this.f17906O0oo0O0oo0.centerX(), this.f17906O0oo0O0oo0.centerY(), Math.min(this.f17906O0oo0O0oo0.width(), this.f17906O0oo0O0oo0.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i2 = 0;
            while (true) {
                fArr = this.f17894O000oO000o;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = (this.f17908oOOoooOOoo[i2] + this.f17899O0OooO0Ooo) - (this.f17898O0Oo0O0Oo0 / 2.0f);
                i2++;
            }
            this.f17904O0oOOO0oOO.addRoundRect(this.f17906O0oo0O0oo0, fArr, Path.Direction.CW);
        }
        RectF rectF2 = this.f17906O0oo0O0oo0;
        float f2 = this.f17898O0Oo0O0Oo0;
        rectF2.inset((-f2) / 2.0f, (-f2) / 2.0f);
        float f3 = this.f17899O0OooO0Ooo + (this.f17901O0o0OO0o0O ? this.f17898O0Oo0O0Oo0 : 0.0f);
        this.f17906O0oo0O0oo0.inset(f3, f3);
        if (this.f17897O0OOoO0OOo) {
            this.f17903O0oO0O0oO0.addCircle(this.f17906O0oo0O0oo0.centerX(), this.f17906O0oo0O0oo0.centerY(), Math.min(this.f17906O0oo0O0oo0.width(), this.f17906O0oo0O0oo0.height()) / 2.0f, Path.Direction.CW);
        } else if (this.f17901O0o0OO0o0O) {
            if (this.f17895O00ooO00oo == null) {
                this.f17895O00ooO00oo = new float[8];
            }
            while (true) {
                fArr2 = this.f17895O00ooO00oo;
                if (i >= fArr2.length) {
                    break;
                }
                fArr2[i] = this.f17908oOOoooOOoo[i] - this.f17898O0Oo0O0Oo0;
                i++;
            }
            this.f17903O0oO0O0oO0.addRoundRect(this.f17906O0oo0O0oo0, fArr2, Path.Direction.CW);
        } else {
            this.f17903O0oO0O0oO0.addRoundRect(this.f17906O0oo0O0oo0, this.f17908oOOoooOOoo, Path.Direction.CW);
        }
        float f4 = -f3;
        this.f17906O0oo0O0oo0.inset(f4, f4);
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: O00ooťO00ooӂť */
    public void mo7234O00ooO00oo(boolean z) {
        if (this.f17902O0o0oO0o0o != z) {
            this.f17902O0o0oO0o0o = z;
            invalidateSelf();
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean m17885O0O0oO0O0o() {
        return this.f17902O0o0oO0o0o;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m17886O0OOoO0OOo(int i) {
        if (this.f17905O0oOoO0oOo != i) {
            this.f17905O0oOoO0oOo = i;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void mo7235O0o00O0o00(boolean z) {
        if (this.f17901O0o0OO0o0O != z) {
            this.f17901O0o0OO0o0O = z;
            m17884O0Oo0O0Oo0();
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: O0o0oůO0o0oͻů */
    public void mo7236O0o0oO0o0o(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f17908oOOoooOOoo, 0.0f);
        } else {
            AbstractC6389O0OooO0Ooo.m17032oOooooOooo(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f17908oOOoooOOoo, 0, 8);
        }
        m17884O0Oo0O0Oo0();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f17896O0O0oO0O0o.setColor(DrawableUtils.m7226oOoOoOoO(this.f17905O0oOoO0oOo, this.f17907O0ooO0oo));
        this.f17896O0O0oO0O0o.setStyle(Paint.Style.FILL);
        this.f17896O0O0oO0O0o.setFilterBitmap(m17885O0O0oO0O0o());
        canvas.drawPath(this.f17903O0oO0O0oO0, this.f17896O0O0oO0O0o);
        if (this.f17898O0Oo0O0Oo0 != 0.0f) {
            this.f17896O0O0oO0O0o.setColor(DrawableUtils.m7226oOoOoOoO(this.f17900O0o00O0o00, this.f17907O0ooO0oo));
            this.f17896O0O0oO0O0o.setStyle(Paint.Style.STROKE);
            this.f17896O0O0oO0O0o.setStrokeWidth(this.f17898O0Oo0O0Oo0);
            canvas.drawPath(this.f17904O0oOOO0oOO, this.f17896O0O0oO0O0o);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f17907O0ooO0oo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return DrawableUtils.m7228oOooooOooo(DrawableUtils.m7226oOoOoOoO(this.f17905O0oOoO0oOo, this.f17907O0ooO0oo));
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo7238oOoOoOoO(float f) {
        if (this.f17899O0OooO0Ooo != f) {
            this.f17899O0OooO0Ooo = f;
            m17884O0Oo0O0Oo0();
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: oOooOęoOooOၑę */
    public void mo7239oOooOoOooO(int i, float f) {
        if (this.f17900O0o00O0o00 != i) {
            this.f17900O0o00O0o00 = i;
            invalidateSelf();
        }
        if (this.f17898O0Oo0O0Oo0 != f) {
            this.f17898O0Oo0O0Oo0 = f;
            m17884O0Oo0O0Oo0();
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo7240oOooooOooo(boolean z) {
        this.f17897O0OOoO0OOo = z;
        m17884O0Oo0O0Oo0();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m17884O0Oo0O0Oo0();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f17907O0ooO0oo) {
            this.f17907O0ooO0oo = i;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    /* renamed from: oOOooşoOOooವş */
    public void mo7237oOOoooOOoo(boolean z) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
