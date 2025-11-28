package com.chad.library.adapter4.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/chad/library/adapter4/animation/SlideInRightAnimation;", "Lcom/chad/library/adapter4/animation/ItemAnimator;", "", "duration", "<init>", "(J)V", "Landroid/view/View;", "view", "Landroid/animation/Animator;", "oOooOęoOooOၑę", "(Landroid/view/View;)Landroid/animation/Animator;", "J", "Landroid/view/animation/DecelerateInterpolator;", "oOoooĚoOoooюĚ", "Landroid/view/animation/DecelerateInterpolator;", "interpolator", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SlideInRightAnimation implements ItemAnimator {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final long duration;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final DecelerateInterpolator interpolator;

    @JvmOverloads
    public SlideInRightAnimation() {
        this(0L, 1, null);
    }

    @Override // com.chad.library.adapter4.animation.ItemAnimator
    /* renamed from: oOooOęoOooOၑę */
    public Animator mo7059oOooOoOooO(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getRootView().getWidth(), 0.0f);
        objectAnimatorOfFloat.setDuration(this.duration);
        objectAnimatorOfFloat.setInterpolator(this.interpolator);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public SlideInRightAnimation(long j) {
        this.duration = j;
        this.interpolator = new DecelerateInterpolator(1.8f);
    }

    public /* synthetic */ SlideInRightAnimation(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 400L : j);
    }
}
