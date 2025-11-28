package p177o000o000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: o000ˊo000ນˊ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public p305oo0oo0.oOoOoOoO f16173O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f16174oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public View f16175oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean f16176oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f16177oOooooOooo;

    /* renamed from: o000ˊo000ນˊ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends AnimatorListenerAdapter {
        public oOooOoOooO() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            oOoOoOoO.this.f16176oOooOoOooO = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            oOoOoOoO.this.f16176oOooOoOooO = true;
        }
    }

    /* renamed from: o000ˊo000ນˊ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C6154oOooooOooo extends AnimatorListenerAdapter {
        public C6154oOooooOooo() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            oOoOoOoO.this.f16176oOooOoOooO = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            oOoOoOoO.this.f16176oOooOoOooO = true;
        }
    }

    public oOoOoOoO(View view, int i) {
        this(view, i, null);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public ViewPropertyAnimator m16080O000oO000o(ViewPropertyAnimator viewPropertyAnimator) {
        viewPropertyAnimator.setListener(new C6154oOooooOooo());
        return viewPropertyAnimator;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public ValueAnimator m16081oOOoooOOoo(ValueAnimator valueAnimator) {
        valueAnimator.removeAllListeners();
        valueAnimator.addListener(new oOooOoOooO());
        return valueAnimator;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract void mo16071oOoOoOoO();

    /* renamed from: oOooOęoOooOၑę */
    public abstract void mo16072oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract void mo16073oOooooOooo();

    public oOoOoOoO(View view, int i, p305oo0oo0.oOoOoOoO oooooooo) {
        this.f16176oOooOoOooO = false;
        this.f16177oOooooOooo = false;
        this.f16175oOoOoOoO = view;
        this.f16174oOOoooOOoo = i;
        this.f16173O000oO000o = oooooooo;
    }
}
