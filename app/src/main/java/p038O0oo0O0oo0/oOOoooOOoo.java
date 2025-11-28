package p038O0oo0O0oo0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import com.airbnb.lottie.C2446Oooo0Oooo0;
import com.airbnb.lottie.o0000o0000;
import p019O0Oo0O0Oo0.oOooOoOooO;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.C0886O0oo0O0oo0;
import p024O0o00O0o00.oOoOoOoO;
import p081OOo0OOo0.AbstractC1103O0o0oO0o0o;
import p081OOo0OOo0.C1101O0o0OO0o0O;
import p081OOo0OOo0.C1107oOooooOooo;

/* renamed from: O0oo0ŴO0oo0ဉŴ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOOoooOOoo extends AbstractC0969oOooooOooo {

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final Paint f926OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final Rect f927OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final RectF f928OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final Rect f929OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public final C2446Oooo0Oooo0 f930Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public AbstractC0887oOooOoOooO f931Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public AbstractC0887oOooOoOooO f932Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public oOoOoOoO f933OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public C1101O0o0OO0o0O f934Oooo0Oooo0;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public C1101O0o0OO0o0O.oOooOoOooO f935OoooOooo;

    public oOOoooOOoo(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, O000oO000o o000oO000o) {
        super(c2442Ooo0OOoo0O, o000oO000o);
        this.f926OoOO0OoOO0 = new oOooOoOooO(3);
        this.f929OoOoOoOo = new Rect();
        this.f927OoOoOOoOoO = new Rect();
        this.f928OoOooOoOoo = new RectF();
        this.f930Ooo00Ooo00 = c2442Ooo0OOoo0O.m6045OooooOoooo(o000oO000o.m706O0oO0O0oO0());
        if (m771Oo0o0Oo0o0() != null) {
            this.f933OooOoOooOo = new oOoOoOoO(this, this, m771Oo0o0Oo0o0());
        }
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo, p020O0OooO0Ooo.O000oO000o
    /* renamed from: O000oŠO000o͗Š */
    public void mo134O000oO000o(RectF rectF, Matrix matrix, boolean z) {
        Bitmap bitmapM751OoooOOoooO;
        super.mo134O000oO000o(rectF, matrix, z);
        if (this.f930Ooo00Ooo00 != null) {
            float fM1687O000oO000o = AbstractC1103O0o0oO0o0o.m1687O000oO000o();
            if (this.f959O0oOoO0oOo.m6044OoooOOoooO() || (bitmapM751OoooOOoooO = m751OoooOOoooO()) == null) {
                rectF.set(0.0f, 0.0f, this.f930Ooo00Ooo00.m6109O00ooO00oo() * fM1687O000oO000o, this.f930Ooo00Ooo00.m6111oOOoooOOoo() * fM1687O000oO000o);
            } else {
                rectF.set(0.0f, 0.0f, bitmapM751OoooOOoooO.getWidth() * fM1687O000oO000o, bitmapM751OoooOOoooO.getHeight() * fM1687O000oO000o);
            }
            this.f958O0oOOO0oOO.mapRect(rectF);
        }
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo
    /* renamed from: OOo0ŻOOo0૭Ż */
    public void mo725OOo0OOo0(Canvas canvas, Matrix matrix, int i, C1107oOooooOooo c1107oOooooOooo) {
        Bitmap bitmapM751OoooOOoooO = m751OoooOOoooO();
        if (bitmapM751OoooOOoooO == null || bitmapM751OoooOOoooO.isRecycled() || this.f930Ooo00Ooo00 == null) {
            return;
        }
        float fM1687O000oO000o = AbstractC1103O0o0oO0o0o.m1687O000oO000o();
        this.f926OoOO0OoOO0.setAlpha(i);
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f931Ooo0OOoo0O;
        if (abstractC0887oOooOoOooO != null) {
            this.f926OoOO0OoOO0.setColorFilter((ColorFilter) abstractC0887oOooOoOooO.mo227O0OOoO0OOo());
        }
        oOoOoOoO oooooooo = this.f933OooOoOooOo;
        if (oooooooo != null) {
            c1107oOooooOooo = oooooooo.m256oOooOoOooO(matrix, i);
        }
        this.f929OoOoOoOo.set(0, 0, bitmapM751OoooOOoooO.getWidth(), bitmapM751OoooOOoooO.getHeight());
        if (this.f959O0oOoO0oOo.m6044OoooOOoooO()) {
            this.f927OoOoOOoOoO.set(0, 0, (int) (this.f930Ooo00Ooo00.m6109O00ooO00oo() * fM1687O000oO000o), (int) (this.f930Ooo00Ooo00.m6111oOOoooOOoo() * fM1687O000oO000o));
        } else {
            this.f927OoOoOOoOoO.set(0, 0, (int) (bitmapM751OoooOOoooO.getWidth() * fM1687O000oO000o), (int) (bitmapM751OoooOOoooO.getHeight() * fM1687O000oO000o));
        }
        boolean z = c1107oOooooOooo != null;
        if (z) {
            if (this.f934Oooo0Oooo0 == null) {
                this.f934Oooo0Oooo0 = new C1101O0o0OO0o0O();
            }
            if (this.f935OoooOooo == null) {
                this.f935OoooOooo = new C1101O0o0OO0o0O.oOooOoOooO();
            }
            this.f935OoooOooo.m1681O00ooO00oo();
            c1107oOooooOooo.m1728oOoOoOoO(i, this.f935OoooOooo);
            RectF rectF = this.f928OoOooOoOoo;
            Rect rect = this.f927OoOoOOoOoO;
            rectF.set(rect.left, rect.top, rect.right, rect.bottom);
            matrix.mapRect(this.f928OoOooOoOoo);
            canvas = this.f934Oooo0Oooo0.m1675O0OooO0Ooo(canvas, this.f928OoOooOoOoo, this.f935OoooOooo);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapM751OoooOOoooO, this.f929OoOoOoOo, this.f927OoOoOOoOoO, this.f926OoOO0OoOO0);
        if (z) {
            this.f934Oooo0Oooo0.m1670O000oO000o();
            if (this.f934Oooo0Oooo0.m1671O00ooO00oo()) {
                return;
            }
        }
        canvas.restore();
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final Bitmap m751OoooOOoooO() {
        Bitmap bitmap;
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f932Ooo0oOoo0o;
        if (abstractC0887oOooOoOooO != null && (bitmap = (Bitmap) abstractC0887oOooOoOooO.mo227O0OOoO0OOo()) != null) {
            return bitmap;
        }
        Bitmap bitmapM6038OoOoOoOo = this.f959O0oOoO0oOo.m6038OoOoOoOo(this.f960O0oo0O0oo0.m706O0oO0O0oO0());
        if (bitmapM6038OoOoOoOo != null) {
            return bitmapM6038OoOoOoOo;
        }
        C2446Oooo0Oooo0 c2446Oooo0Oooo0 = this.f930Ooo00Ooo00;
        if (c2446Oooo0Oooo0 != null) {
            return c2446Oooo0Oooo0.m6114oOooooOooo();
        }
        return null;
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo, p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo139oOoOoOoO(Object obj, p085OOoOOOoO.oOoOoOoO oooooooo) {
        oOoOoOoO oooooooo2;
        oOoOoOoO oooooooo3;
        oOoOoOoO oooooooo4;
        oOoOoOoO oooooooo5;
        oOoOoOoO oooooooo6;
        super.mo139oOoOoOoO(obj, oooooooo);
        if (obj == o0000o0000.f7157Ooo0oOoo0o) {
            if (oooooooo == null) {
                this.f931Ooo0OOoo0O = null;
                return;
            } else {
                this.f931Ooo0OOoo0O = new C0886O0oo0O0oo0(oooooooo);
                return;
            }
        }
        if (obj == o0000o0000.f7162OoooOooo) {
            if (oooooooo == null) {
                this.f932Ooo0oOoo0o = null;
                return;
            } else {
                this.f932Ooo0oOoo0o = new C0886O0oo0O0oo0(oooooooo);
                return;
            }
        }
        if (obj == o0000o0000.f7125O000oO000o && (oooooooo6 = this.f933OooOoOooOo) != null) {
            oooooooo6.m257oOooooOooo(oooooooo);
            return;
        }
        if (obj == o0000o0000.f7152OoOoOOoOoO && (oooooooo5 = this.f933OooOoOooOo) != null) {
            oooooooo5.m252O000oO000o(oooooooo);
            return;
        }
        if (obj == o0000o0000.f7153OoOooOoOoo && (oooooooo4 = this.f933OooOoOooOo) != null) {
            oooooooo4.m255oOoOoOoO(oooooooo);
            return;
        }
        if (obj == o0000o0000.f7155Ooo00Ooo00 && (oooooooo3 = this.f933OooOoOooOo) != null) {
            oooooooo3.m254oOOoooOOoo(oooooooo);
        } else {
            if (obj != o0000o0000.f7156Ooo0OOoo0O || (oooooooo2 = this.f933OooOoOooOo) == null) {
                return;
            }
            oooooooo2.m253O00ooO00oo(oooooooo);
        }
    }
}
