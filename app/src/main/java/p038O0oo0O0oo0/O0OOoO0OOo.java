package p038O0oo0O0oo0;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import com.airbnb.lottie.o0000o0000;
import p019O0Oo0O0Oo0.oOooOoOooO;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.C0886O0oo0O0oo0;
import p081OOo0OOo0.C1107oOooooOooo;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0oo0ŴO0oo0ဉŴ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0OOoO0OOo extends AbstractC0969oOooooOooo {

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final RectF f884OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final float[] f885OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final Path f886OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final Paint f887OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public final O000oO000o f888Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public AbstractC0887oOooOoOooO f889Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public AbstractC0887oOooOoOooO f890Ooo0oOoo0o;

    public O0OOoO0OOo(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, O000oO000o o000oO000o) {
        super(c2442Ooo0OOoo0O, o000oO000o);
        this.f884OoOO0OoOO0 = new RectF();
        oOooOoOooO oooooooooo = new oOooOoOooO();
        this.f887OoOoOoOo = oooooooooo;
        this.f885OoOoOOoOoO = new float[8];
        this.f886OoOooOoOoo = new Path();
        this.f888Ooo00Ooo00 = o000oO000o;
        oooooooooo.setAlpha(0);
        oooooooooo.setStyle(Paint.Style.FILL);
        oooooooooo.setColor(o000oO000o.m708O0oOoO0oOo());
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo, p020O0OooO0Ooo.O000oO000o
    /* renamed from: O000oŠO000o͗Š */
    public void mo134O000oO000o(RectF rectF, Matrix matrix, boolean z) {
        super.mo134O000oO000o(rectF, matrix, z);
        this.f884OoOO0OoOO0.set(0.0f, 0.0f, this.f888Ooo00Ooo00.m711O0ooO0oo(), this.f888Ooo00Ooo00.m709O0oo0O0oo0());
        this.f958O0oOOO0oOO.mapRect(this.f884OoOO0OoOO0);
        rectF.set(this.f884OoOO0OoOO0);
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo
    /* renamed from: OOo0ŻOOo0૭Ż */
    public void mo725OOo0OOo0(Canvas canvas, Matrix matrix, int i, C1107oOooooOooo c1107oOooooOooo) {
        int iAlpha = Color.alpha(this.f888Ooo00Ooo00.m708O0oOoO0oOo());
        if (iAlpha == 0) {
            return;
        }
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f890Ooo0oOoo0o;
        Integer num = abstractC0887oOooOoOooO == null ? null : (Integer) abstractC0887oOooOoOooO.mo227O0OOoO0OOo();
        if (num != null) {
            this.f887OoOoOoOo.setColor(num.intValue());
        } else {
            this.f887OoOoOoOo.setColor(this.f888Ooo00Ooo00.m708O0oOoO0oOo());
        }
        int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * (this.f967Oo0OOOo0OO.m240O0OOoO0OOo() == null ? 100 : ((Integer) this.f967Oo0OOOo0OO.m240O0OOoO0OOo().mo227O0OOoO0OOo()).intValue())) / 100.0f) * 255.0f);
        this.f887OoOoOoOo.setAlpha(iIntValue);
        if (c1107oOooooOooo != null) {
            c1107oOooooOooo.m1730oOooooOooo(this.f887OoOoOoOo);
        } else {
            this.f887OoOoOoOo.clearShadowLayer();
        }
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO2 = this.f889Ooo0OOoo0O;
        if (abstractC0887oOooOoOooO2 != null) {
            this.f887OoOoOoOo.setColorFilter((ColorFilter) abstractC0887oOooOoOooO2.mo227O0OOoO0OOo());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f885OoOoOOoOoO;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f888Ooo00Ooo00.m711O0ooO0oo();
            float[] fArr2 = this.f885OoOoOOoOoO;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f888Ooo00Ooo00.m711O0ooO0oo();
            this.f885OoOoOOoOoO[5] = this.f888Ooo00Ooo00.m709O0oo0O0oo0();
            float[] fArr3 = this.f885OoOoOOoOoO;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f888Ooo00Ooo00.m709O0oo0O0oo0();
            matrix.mapPoints(this.f885OoOoOOoOoO);
            this.f886OoOooOoOoo.reset();
            Path path = this.f886OoOooOoOoo;
            float[] fArr4 = this.f885OoOoOOoOoO;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f886OoOooOoOoo;
            float[] fArr5 = this.f885OoOoOOoOoO;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f886OoOooOoOoo;
            float[] fArr6 = this.f885OoOoOOoOoO;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f886OoOooOoOoo;
            float[] fArr7 = this.f885OoOoOOoOoO;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f886OoOooOoOoo;
            float[] fArr8 = this.f885OoOoOOoOoO;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f886OoOooOoOoo.close();
            canvas.drawPath(this.f886OoOooOoOoo, this.f887OoOoOoOo);
        }
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo, p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo139oOoOoOoO(Object obj, oOoOoOoO oooooooo) {
        super.mo139oOoOoOoO(obj, oooooooo);
        if (obj == o0000o0000.f7157Ooo0oOoo0o) {
            if (oooooooo == null) {
                this.f889Ooo0OOoo0O = null;
                return;
            } else {
                this.f889Ooo0OOoo0O = new C0886O0oo0O0oo0(oooooooo);
                return;
            }
        }
        if (obj == o0000o0000.f7165oOooOoOooO) {
            if (oooooooo != null) {
                this.f890Ooo0oOoo0o = new C0886O0oo0O0oo0(oooooooo);
            } else {
                this.f890Ooo0oOoo0o = null;
                this.f887OoOoOoOo.setColor(this.f888Ooo00Ooo00.m708O0oOoO0oOo());
            }
        }
    }
}
