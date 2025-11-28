package p177o000o000;

import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import p305oo0oo0.oOoOoOoO;

/* renamed from: o000ˊo000ນˊ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes6.dex */
public class O0O0oO0O0o extends oOoOoOoO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float f16159O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f16160O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float f16161O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public float f16162O0Oo0O0Oo0;

    /* renamed from: o000ˊo000ນˊ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f16163oOooOoOooO;

        static {
            int[] iArr = new int[oOoOoOoO.values().length];
            f16163oOooOoOooO = iArr;
            try {
                iArr[oOoOoOoO.TranslateAlphaFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16163oOooOoOooO[oOoOoOoO.TranslateAlphaFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16163oOooOoOooO[oOoOoOoO.TranslateAlphaFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16163oOooOoOooO[oOoOoOoO.TranslateAlphaFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public O0O0oO0O0o(View view, int i, oOoOoOoO oooooooo) {
        super(view, i, oooooooo);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m16076O00ooO00oo() {
        int i = oOooOoOooO.f16163oOooOoOooO[this.f16173O000oO000o.ordinal()];
        if (i == 1) {
            this.f16175oOoOoOoO.setTranslationX(-r0.getMeasuredWidth());
            return;
        }
        if (i == 2) {
            this.f16175oOoOoOoO.setTranslationY(-r0.getMeasuredHeight());
        } else if (i == 3) {
            this.f16175oOoOoOoO.setTranslationX(r0.getMeasuredWidth());
        } else {
            if (i != 4) {
                return;
            }
            this.f16175oOoOoOoO.setTranslationY(r0.getMeasuredHeight());
        }
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo16071oOoOoOoO() {
        this.f16161O0OOoO0OOo = this.f16175oOoOoOoO.getTranslationX();
        this.f16162O0Oo0O0Oo0 = this.f16175oOoOoOoO.getTranslationY();
        this.f16175oOoOoOoO.setAlpha(0.0f);
        m16076O00ooO00oo();
        this.f16159O00ooO00oo = this.f16175oOoOoOoO.getTranslationX();
        this.f16160O0O0oO0O0o = this.f16175oOoOoOoO.getTranslationY();
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo16072oOooOoOooO() {
        if (this.f16176oOooOoOooO) {
            return;
        }
        m16080O000oO000o(this.f16175oOoOoOoO.animate().translationX(this.f16159O00ooO00oo).translationY(this.f16160O0O0oO0O0o).alpha(0.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(this.f16174oOOoooOOoo).withLayer()).start();
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo16073oOooooOooo() {
        this.f16175oOoOoOoO.animate().translationX(this.f16161O0OOoO0OOo).translationY(this.f16162O0Oo0O0Oo0).alpha(1.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(this.f16174oOOoooOOoo).withLayer().start();
    }
}
