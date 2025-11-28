package p081OOo0OOo0;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: OOo0ŻOOo0૭Ż.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1106oOooOoOooO extends ValueAnimator {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Set f2224oOOoooOOoo = new CopyOnWriteArraySet();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Set f2222O000oO000o = new CopyOnWriteArraySet();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Set f2223O00ooO00oo = new CopyOnWriteArraySet();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m1714O000oO000o() {
        Iterator it = this.f2223O00ooO00oo.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(this);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m1715O00ooO00oo(boolean z) {
        for (Animator.AnimatorListener animatorListener : this.f2222O000oO000o) {
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationStart(this, z);
            } else {
                animatorListener.onAnimationStart(this);
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m1716O0O0oO0O0o() {
        Iterator it = this.f2224oOOoooOOoo.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.f2222O000oO000o.add(animatorListener);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f2223O00ooO00oo.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f2224oOOoooOOoo.add(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m1717oOOoooOOoo() {
        Iterator it = this.f2222O000oO000o.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m1718oOoOoOoO() {
        Iterator it = this.f2223O00ooO00oo.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(this);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public void mo1656oOooOoOooO() {
        Iterator it = this.f2222O000oO000o.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m1719oOooooOooo(boolean z) {
        for (Animator.AnimatorListener animatorListener : this.f2222O000oO000o) {
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationEnd(this, z);
            } else {
                animatorListener.onAnimationEnd(this);
            }
        }
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.f2222O000oO000o.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.f2224oOOoooOOoo.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.f2222O000oO000o.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f2223O00ooO00oo.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f2224oOOoooOOoo.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
