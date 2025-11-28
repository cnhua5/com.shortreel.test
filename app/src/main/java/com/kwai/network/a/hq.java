package com.kwai.network.a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class hq implements pq {

    @NonNull
    public final Map<Integer, sp> a;

    @NonNull
    public final bo b;

    @Nullable
    public AnimatorSet c;

    public hq(@NonNull bo boVar, @NonNull Map<Integer, sp> map) {
        this.b = boVar;
        this.a = map;
    }

    public void a(List<Animator> list) {
        if (list.size() <= 0) {
            return;
        }
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c = animatorSet2;
        animatorSet2.playTogether(list);
        try {
            this.c.start();
        } catch (IllegalStateException e) {
            nd.b("ADBaseTransition", "playAnimator: ", e);
        }
    }

    @Override // com.kwai.network.a.pq
    public void b() {
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
