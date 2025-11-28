package p177o000o000;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import p305oo0oo0.oOoOoOoO;

/* renamed from: o000ˊo000ນˊ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes6.dex */
public class O0OOoO0OOo extends oOoOoOoO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float f16164O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f16165O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float f16166O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public float f16167O0Oo0O0Oo0;

    /* renamed from: o000ˊo000ນˊ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f16168oOooOoOooO;

        static {
            int[] iArr = new int[oOoOoOoO.values().length];
            f16168oOooOoOooO = iArr;
            try {
                iArr[oOoOoOoO.TranslateFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16168oOooOoOooO[oOoOoOoO.TranslateFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16168oOooOoOooO[oOoOoOoO.TranslateFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16168oOooOoOooO[oOoOoOoO.TranslateFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public O0OOoO0OOo(View view, int i, oOoOoOoO oooooooo) {
        super(view, i, oooooooo);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    private void m16077O00ooO00oo() {
        int i = oOooOoOooO.f16168oOooOoOooO[this.f16173O000oO000o.ordinal()];
        if (i == 1) {
            this.f16175oOoOoOoO.setTranslationX((-r0.getRight()) + this.f16175oOoOoOoO.getTranslationX());
            return;
        }
        if (i == 2) {
            this.f16175oOoOoOoO.setTranslationY((-r0.getBottom()) + this.f16175oOoOoOoO.getTranslationY());
        } else if (i == 3) {
            this.f16175oOoOoOoO.setTranslationX((((View) r0.getParent()).getMeasuredWidth() - this.f16175oOoOoOoO.getLeft()) + this.f16175oOoOoOoO.getTranslationX());
        } else {
            if (i != 4) {
                return;
            }
            this.f16175oOoOoOoO.setTranslationY((((View) r0.getParent()).getMeasuredHeight() - this.f16175oOoOoOoO.getTop()) + this.f16175oOoOoOoO.getTranslationY());
        }
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo16071oOoOoOoO() {
        if (this.f16177oOooooOooo) {
            return;
        }
        this.f16166O0OOoO0OOo = this.f16175oOoOoOoO.getTranslationX();
        this.f16167O0Oo0O0Oo0 = this.f16175oOoOoOoO.getTranslationY();
        m16077O00ooO00oo();
        this.f16164O00ooO00oo = this.f16175oOoOoOoO.getTranslationX();
        this.f16165O0O0oO0O0o = this.f16175oOoOoOoO.getTranslationY();
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo16072oOooOoOooO() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        if (this.f16176oOooOoOooO) {
            return;
        }
        int i = oOooOoOooO.f16168oOooOoOooO[this.f16173O000oO000o.ordinal()];
        if (i == 1) {
            this.f16164O00ooO00oo = -this.f16175oOoOoOoO.getRight();
            viewPropertyAnimatorTranslationX = this.f16175oOoOoOoO.animate().translationX(this.f16164O00ooO00oo);
        } else if (i == 2) {
            this.f16165O0O0oO0O0o = -this.f16175oOoOoOoO.getBottom();
            viewPropertyAnimatorTranslationX = this.f16175oOoOoOoO.animate().translationY(this.f16165O0O0oO0O0o);
        } else if (i == 3) {
            this.f16164O00ooO00oo = ((View) this.f16175oOoOoOoO.getParent()).getMeasuredWidth() - this.f16175oOoOoOoO.getLeft();
            viewPropertyAnimatorTranslationX = this.f16175oOoOoOoO.animate().translationX(this.f16164O00ooO00oo);
        } else if (i != 4) {
            viewPropertyAnimatorTranslationX = null;
        } else {
            this.f16165O0O0oO0O0o = ((View) this.f16175oOoOoOoO.getParent()).getMeasuredHeight() - this.f16175oOoOoOoO.getTop();
            viewPropertyAnimatorTranslationX = this.f16175oOoOoOoO.animate().translationY(this.f16165O0O0oO0O0o);
        }
        if (viewPropertyAnimatorTranslationX != null) {
            m16080O000oO000o(viewPropertyAnimatorTranslationX.setInterpolator(new FastOutSlowInInterpolator()).setDuration((long) (this.f16174oOOoooOOoo * 0.8d)).withLayer()).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo16073oOooooOooo() {
        /*
            r3 = this;
            int[] r0 = p177o000o000.O0OOoO0OOo.oOooOoOooO.f16168oOooOoOooO
            oo0ˎoo0ଆˎ.oOoOŞoOoO๓Ş r1 = r3.f16173O000oO000o
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L25
            r1 = 2
            if (r0 == r1) goto L18
            r1 = 3
            if (r0 == r1) goto L25
            r1 = 4
            if (r0 == r1) goto L18
            r0 = 0
            goto L31
        L18:
            android.view.View r0 = r3.f16175oOoOoOoO
            android.view.ViewPropertyAnimator r0 = r0.animate()
            float r1 = r3.f16167O0Oo0O0Oo0
            android.view.ViewPropertyAnimator r0 = r0.translationY(r1)
            goto L31
        L25:
            android.view.View r0 = r3.f16175oOoOoOoO
            android.view.ViewPropertyAnimator r0 = r0.animate()
            float r1 = r3.f16166O0OOoO0OOo
            android.view.ViewPropertyAnimator r0 = r0.translationX(r1)
        L31:
            if (r0 == 0) goto L4a
            androidx.interpolator.view.animation.FastOutSlowInInterpolator r1 = new androidx.interpolator.view.animation.FastOutSlowInInterpolator
            r1.<init>()
            android.view.ViewPropertyAnimator r0 = r0.setInterpolator(r1)
            int r1 = r3.f16174oOOoooOOoo
            long r1 = (long) r1
            android.view.ViewPropertyAnimator r0 = r0.setDuration(r1)
            android.view.ViewPropertyAnimator r0 = r0.withLayer()
            r0.start()
        L4a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "start: "
            r0.append(r1)
            android.view.View r1 = r3.f16175oOoOoOoO
            float r1 = r1.getTranslationY()
            r0.append(r1)
            java.lang.String r1 = "  endy: "
            r0.append(r1)
            float r1 = r3.f16167O0Oo0O0Oo0
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "part"
            android.util.Log.e(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p177o000o000.O0OOoO0OOo.mo16073oOooooOooo():void");
    }
}
