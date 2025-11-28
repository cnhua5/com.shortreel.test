package p177o000o000;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;

/* renamed from: o000ˊo000ນˊ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes6.dex */
public class O00ooO00oo extends oOoOoOoO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public ArgbEvaluator f16153O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f16154O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f16155O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f16156O0Oo0O0Oo0;

    /* renamed from: o000ˊo000ນˊ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements ValueAnimator.AnimatorUpdateListener {
        public oOooOoOooO() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            O00ooO00oo.this.f16175oOoOoOoO.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: o000ˊo000ນˊ.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C6152oOooooOooo implements ValueAnimator.AnimatorUpdateListener {
        public C6152oOooooOooo() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            O00ooO00oo.this.f16175oOoOoOoO.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public O00ooO00oo(View view, int i, int i2) {
        super(view, i);
        this.f16153O00ooO00oo = new ArgbEvaluator();
        this.f16154O0O0oO0O0o = 0;
        this.f16155O0OOoO0OOo = false;
        this.f16156O0Oo0O0Oo0 = i2;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m16074O00ooO00oo(float f) {
        this.f16175oOoOoOoO.setBackgroundColor(m16075O0O0oO0O0o(f));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int m16075O0O0oO0O0o(float f) {
        return ((Integer) this.f16153O00ooO00oo.evaluate(f, Integer.valueOf(this.f16154O0O0oO0O0o), Integer.valueOf(this.f16156O0Oo0O0Oo0))).intValue();
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo16071oOoOoOoO() {
        this.f16175oOoOoOoO.setBackgroundColor(this.f16154O0O0oO0O0o);
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo16072oOooOoOooO() {
        if (this.f16176oOooOoOooO) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.f16153O00ooO00oo, Integer.valueOf(this.f16156O0Oo0O0Oo0), Integer.valueOf(this.f16154O0O0oO0O0o));
        valueAnimatorOfObject.addUpdateListener(new C6152oOooooOooo());
        m16081oOOoooOOoo(valueAnimatorOfObject);
        valueAnimatorOfObject.setInterpolator(new FastOutSlowInInterpolator());
        valueAnimatorOfObject.setDuration(this.f16155O0OOoO0OOo ? 0L : this.f16174oOOoooOOoo).start();
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo16073oOooooOooo() {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.f16153O00ooO00oo, Integer.valueOf(this.f16154O0O0oO0O0o), Integer.valueOf(this.f16156O0Oo0O0Oo0));
        valueAnimatorOfObject.addUpdateListener(new oOooOoOooO());
        valueAnimatorOfObject.setInterpolator(new FastOutSlowInInterpolator());
        valueAnimatorOfObject.setDuration(this.f16155O0OOoO0OOo ? 0L : this.f16174oOOoooOOoo).start();
    }
}
