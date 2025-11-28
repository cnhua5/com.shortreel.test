package com.kwai.network.a;

import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class zo extends yo {
    public final /* synthetic */ dk a;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public zo(dk dkVar, float[] fArr, String str, int i) {
        this.a = dkVar;
        this.b = fArr;
        this.c = str;
        this.d = i;
    }

    @Override // com.kwai.network.a.yo, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        float[] fArr;
        if (animator != null) {
            animator.removeAllListeners();
        }
        dk dkVar = this.a;
        if (dkVar == null || dkVar.b == null || (fArr = this.b) == null || fArr.length <= 0 || !TextUtils.equals(View.ALPHA.getName(), this.c)) {
            return;
        }
        j2 j2Var = new j2();
        o2 o2Var = new o2();
        j2Var.a = o2Var;
        o2Var.g = new s2();
        j2Var.a.g.a = this.b[r1.length - 1];
        this.a.b.a("attribute", Collections.singletonList(Integer.valueOf(this.d)), j2Var);
    }
}
