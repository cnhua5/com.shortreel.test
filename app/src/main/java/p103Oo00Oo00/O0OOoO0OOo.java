package p103Oo00Oo00;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* renamed from: Oo00̥Oo00ழ̥.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class O0OOoO0OOo {
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ObjectAnimator m2183oOOoooOOoo(View view, long j, float... fArr) {
        return ObjectAnimator.ofFloat(view, View.TRANSLATION_X.getName(), fArr).setDuration(j);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static AnimatorSet m2184oOoOoOoO(View view, long j, int i, int i2, int i3, int i4) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(view, View.TRANSLATION_X.getName(), i, i3)).with(ObjectAnimator.ofFloat(view, View.TRANSLATION_Y.getName(), i2, i4));
        animatorSet.setDuration(j);
        return animatorSet;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ObjectAnimator m2185oOooOoOooO(View view, long j) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, View.ROTATION.getName(), 0.0f, 359.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        return objectAnimatorOfFloat;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static AnimatorSet m2186oOooooOooo(View view, float f, float f2, long j) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(view, View.SCALE_X.getName(), f, f2)).with(ObjectAnimator.ofFloat(view, View.SCALE_Y.getName(), f, f2));
        animatorSet.setDuration(j);
        return animatorSet;
    }
}
