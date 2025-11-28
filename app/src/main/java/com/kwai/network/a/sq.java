package com.kwai.network.a;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class sq extends hq {
    public List<h2> d;

    public sq(@NonNull bo boVar, @NonNull Map<Integer, sp> map) {
        super(boVar, map);
    }

    @Override // com.kwai.network.a.pq
    public void a() {
        if (this.d == null) {
            return;
        }
        nd.a("ADBrowserLogger", "ADVisibilityTransitionExecutor mVisibilityTransitions" + aa.c((List<? extends e>) this.d));
        ArrayList arrayList = new ArrayList();
        for (h2 h2Var : this.d) {
            if (h2Var != null) {
                if (this.a.containsKey(Integer.valueOf(h2Var.a))) {
                    sp spVar = this.a.get(Integer.valueOf(h2Var.a));
                    View viewC = spVar.c();
                    if (h2Var.b > 0) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewC, (Property<View, Float>) View.ALPHA, h2Var.c, h2Var.d);
                        objectAnimatorOfFloat.setDuration(h2Var.b);
                        objectAnimatorOfFloat.addListener(new rq(this, h2Var, spVar, viewC));
                        arrayList.add(objectAnimatorOfFloat);
                    } else if (h2Var.e) {
                        nd.a("ADBrowserLogger", "ADVisibilityTransitionExecutor 直接隐藏场景" + spVar.k());
                        spVar.a(4);
                    } else {
                        nd.a("ADBrowserLogger", "ADVisibilityTransitionExecutor 直接展示场景" + spVar.k());
                        spVar.a(0);
                    }
                } else {
                    nd.f("ADBrowserLogger", "ADVisibilityTransitionExecutor 无任何可执行的场景");
                }
            }
        }
        a(arrayList);
    }
}
