package com.kwai.network.a;

import android.animation.Animator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class kk implements zk, fk {

    @Nullable
    public final ml a;

    @NonNull
    public final yl b;

    @Nullable
    public final ln c;

    public kk(@Nullable ml mlVar, @NonNull yl ylVar, @Nullable ln lnVar) {
        this.b = ylVar;
        this.a = mlVar;
        this.c = lnVar;
    }

    @Override // com.kwai.network.a.zk
    public void a(int i) {
        ml mlVar;
        if (this.c == null || (mlVar = this.a) == null) {
            return;
        }
        switch (i) {
            case 8:
                a(i, mlVar.a);
                break;
            case 9:
                a(i, mlVar.b);
                break;
            case 10:
                a(i, mlVar.c);
                break;
            case 11:
                a(i, mlVar.d);
                break;
            default:
                aa.b(aa.a((wl<?>) this.b), "LottieHandlerImpl 无法识别的type类型 " + i);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        a(9);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        a(8);
    }

    public final void a(int i, @Nullable pl plVar) {
        ln lnVar = this.c;
        if (lnVar == null || plVar == null) {
            return;
        }
        lnVar.a(i, this.b.c.g, plVar);
    }
}
