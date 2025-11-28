package p177o000o000;

import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;

/* renamed from: o000ˊo000ນˊ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes6.dex */
public class O000oO000o extends p177o000o000.oOoOoOoO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public IntEvaluator f16143O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f16144O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f16145O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public float f16146O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public float f16147O0OooO0Ooo;

    /* renamed from: o000ˊo000ນˊ.O000oŠO000o͗Š$oOOooşoOOooವş, reason: invalid class name */
    public static /* synthetic */ class oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f16148oOooOoOooO;

        static {
            int[] iArr = new int[p305oo0oo0.oOoOoOoO.values().length];
            f16148oOooOoOooO = iArr;
            try {
                iArr[p305oo0oo0.oOoOoOoO.ScrollAlphaFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16148oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16148oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16148oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromRightTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16148oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromRight.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16148oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromRightBottom.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16148oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromBottom.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f16148oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromLeftBottom.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: o000ˊo000ນˊ.O000oŠO000o͗Š$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements ValueAnimator.AnimatorUpdateListener {
        public oOoOoOoO() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            float f = 1.0f - animatedFraction;
            O000oO000o.this.f16175oOoOoOoO.setAlpha(f);
            O000oO000o o000oO000o = O000oO000o.this;
            o000oO000o.f16175oOoOoOoO.scrollTo(o000oO000o.f16143O00ooO00oo.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(O000oO000o.this.f16144O0O0oO0O0o)).intValue(), O000oO000o.this.f16143O00ooO00oo.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(O000oO000o.this.f16145O0OOoO0OOo)).intValue());
            O000oO000o.this.m16070O0o0OO0o0O(f);
        }
    }

    /* renamed from: o000ˊo000ນˊ.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class RunnableC6150oOooOoOooO implements Runnable {
        public RunnableC6150oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            O000oO000o.this.m16069O0o00O0o00();
            O000oO000o o000oO000o = O000oO000o.this;
            o000oO000o.f16175oOoOoOoO.scrollTo(o000oO000o.f16144O0O0oO0O0o, O000oO000o.this.f16145O0OOoO0OOo);
        }
    }

    /* renamed from: o000ˊo000ນˊ.O000oŠO000o͗Š$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class RunnableC6151oOooooOooo implements Runnable {

        /* renamed from: o000ˊo000ນˊ.O000oŠO000o͗Š$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements ValueAnimator.AnimatorUpdateListener {
            public oOooOoOooO() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                O000oO000o.this.f16175oOoOoOoO.setAlpha(animatedFraction);
                O000oO000o o000oO000o = O000oO000o.this;
                o000oO000o.f16175oOoOoOoO.scrollTo(o000oO000o.f16143O00ooO00oo.evaluate(animatedFraction, Integer.valueOf(O000oO000o.this.f16144O0O0oO0O0o), (Integer) 0).intValue(), O000oO000o.this.f16143O00ooO00oo.evaluate(animatedFraction, Integer.valueOf(O000oO000o.this.f16145O0OOoO0OOo), (Integer) 0).intValue());
                O000oO000o.this.m16070O0o0OO0o0O(animatedFraction);
            }
        }

        public RunnableC6151oOooooOooo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new oOooOoOooO());
            valueAnimatorOfFloat.setDuration(O000oO000o.this.f16174oOOoooOOoo).setInterpolator(new FastOutSlowInInterpolator());
            valueAnimatorOfFloat.start();
        }
    }

    public O000oO000o(View view, int i, p305oo0oo0.oOoOoOoO oooooooo) {
        super(view, i, oooooooo);
        this.f16143O00ooO00oo = new IntEvaluator();
        this.f16146O0Oo0O0Oo0 = 0.0f;
        this.f16147O0OooO0Ooo = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m16069O0o00O0o00() {
        switch (oOOoooOOoo.f16148oOooOoOooO[this.f16173O000oO000o.ordinal()]) {
            case 1:
                this.f16175oOoOoOoO.setPivotX(0.0f);
                this.f16175oOoOoOoO.setPivotY(r0.getMeasuredHeight() / 2);
                this.f16144O0O0oO0O0o = this.f16175oOoOoOoO.getMeasuredWidth();
                this.f16145O0OOoO0OOo = 0;
                this.f16175oOoOoOoO.setScaleX(this.f16147O0OooO0Ooo);
                break;
            case 2:
                this.f16175oOoOoOoO.setPivotX(0.0f);
                this.f16175oOoOoOoO.setPivotY(0.0f);
                this.f16144O0O0oO0O0o = this.f16175oOoOoOoO.getMeasuredWidth();
                this.f16145O0OOoO0OOo = this.f16175oOoOoOoO.getMeasuredHeight();
                this.f16175oOoOoOoO.setScaleX(this.f16147O0OooO0Ooo);
                this.f16175oOoOoOoO.setScaleY(this.f16147O0OooO0Ooo);
                break;
            case 3:
                this.f16175oOoOoOoO.setPivotX(r0.getMeasuredWidth() / 2);
                this.f16175oOoOoOoO.setPivotY(0.0f);
                this.f16145O0OOoO0OOo = this.f16175oOoOoOoO.getMeasuredHeight();
                this.f16175oOoOoOoO.setScaleY(this.f16147O0OooO0Ooo);
                break;
            case 4:
                this.f16175oOoOoOoO.setPivotX(r0.getMeasuredWidth());
                this.f16175oOoOoOoO.setPivotY(0.0f);
                this.f16144O0O0oO0O0o = -this.f16175oOoOoOoO.getMeasuredWidth();
                this.f16145O0OOoO0OOo = this.f16175oOoOoOoO.getMeasuredHeight();
                this.f16175oOoOoOoO.setScaleX(this.f16147O0OooO0Ooo);
                this.f16175oOoOoOoO.setScaleY(this.f16147O0OooO0Ooo);
                break;
            case 5:
                this.f16175oOoOoOoO.setPivotX(r0.getMeasuredWidth());
                this.f16175oOoOoOoO.setPivotY(r0.getMeasuredHeight() / 2);
                this.f16144O0O0oO0O0o = -this.f16175oOoOoOoO.getMeasuredWidth();
                this.f16175oOoOoOoO.setScaleX(this.f16147O0OooO0Ooo);
                break;
            case 6:
                this.f16175oOoOoOoO.setPivotX(r0.getMeasuredWidth());
                this.f16175oOoOoOoO.setPivotY(r0.getMeasuredHeight());
                this.f16144O0O0oO0O0o = -this.f16175oOoOoOoO.getMeasuredWidth();
                this.f16145O0OOoO0OOo = -this.f16175oOoOoOoO.getMeasuredHeight();
                this.f16175oOoOoOoO.setScaleX(this.f16147O0OooO0Ooo);
                this.f16175oOoOoOoO.setScaleY(this.f16147O0OooO0Ooo);
                break;
            case 7:
                this.f16175oOoOoOoO.setPivotX(r0.getMeasuredWidth() / 2);
                this.f16175oOoOoOoO.setPivotY(r0.getMeasuredHeight());
                this.f16145O0OOoO0OOo = -this.f16175oOoOoOoO.getMeasuredHeight();
                this.f16175oOoOoOoO.setScaleY(this.f16147O0OooO0Ooo);
                break;
            case 8:
                this.f16175oOoOoOoO.setPivotX(0.0f);
                this.f16175oOoOoOoO.setPivotY(r0.getMeasuredHeight());
                this.f16144O0O0oO0O0o = this.f16175oOoOoOoO.getMeasuredWidth();
                this.f16145O0OOoO0OOo = -this.f16175oOoOoOoO.getMeasuredHeight();
                this.f16175oOoOoOoO.setScaleX(this.f16147O0OooO0Ooo);
                this.f16175oOoOoOoO.setScaleY(this.f16147O0OooO0Ooo);
                break;
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m16070O0o0OO0o0O(float f) {
        switch (oOOoooOOoo.f16148oOooOoOooO[this.f16173O000oO000o.ordinal()]) {
            case 1:
            case 5:
                this.f16175oOoOoOoO.setScaleX(f);
                break;
            case 2:
            case 4:
            case 6:
            case 8:
                this.f16175oOoOoOoO.setScaleX(f);
                this.f16175oOoOoOoO.setScaleY(f);
                break;
            case 3:
            case 7:
                this.f16175oOoOoOoO.setScaleY(f);
                break;
        }
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo16071oOoOoOoO() {
        this.f16175oOoOoOoO.setAlpha(this.f16146O0Oo0O0Oo0);
        this.f16175oOoOoOoO.post(new RunnableC6150oOooOoOooO());
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo16072oOooOoOooO() {
        if (this.f16176oOooOoOooO) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        m16081oOOoooOOoo(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addUpdateListener(new oOoOoOoO());
        valueAnimatorOfFloat.setDuration(this.f16174oOOoooOOoo).setInterpolator(new FastOutSlowInInterpolator());
        valueAnimatorOfFloat.start();
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo16073oOooooOooo() {
        this.f16175oOoOoOoO.post(new RunnableC6151oOooooOooo());
    }
}
