package com.kwai.network.a;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class qq extends hq {

    @Nullable
    public List<z1> d;

    public qq(@NonNull bo boVar, @NonNull Map<Integer, sp> map) {
        super(boVar, map);
    }

    @Override // com.kwai.network.a.pq
    public void a() {
        q1[] q1VarArr;
        if (this.d == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (z1 z1Var : this.d) {
            if (z1Var != null) {
                nd.a("ADBrowserLogger", "ADTranslationTransitionExecutor transitionModel:" + aa.a((e) z1Var));
                if (this.a.containsKey(Integer.valueOf(z1Var.a)) && (q1VarArr = z1Var.c) != null) {
                    for (q1 q1Var : q1VarArr) {
                        if (q1Var != null) {
                            if (this.a.containsKey(Integer.valueOf(q1Var.a)) && (this.a.containsKey(Integer.valueOf(q1Var.b)) || qp.a(q1Var.b))) {
                                sp spVar = this.a.get(Integer.valueOf(q1Var.a));
                                View viewC = spVar.c();
                                int iO = qp.a(q1Var.b) ? -6661 : this.a.get(Integer.valueOf(q1Var.b)).o();
                                if (viewC.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewC.getLayoutParams();
                                    aa.a(layoutParams, q1Var, iO);
                                    viewC.setTranslationX(0.0f);
                                    viewC.setTranslationY(0.0f);
                                    if (z1Var.b > 0) {
                                        nd.a("ADBrowserLogger", "ADTranslationTransitionExecutor 开始构建位移动画 sceneKey:" + spVar.k());
                                        ValueAnimator valueAnimatorA = aa.a(viewC, layoutParams, q1Var.d, aa.a(this.b.a, q1Var.c), z1Var.b);
                                        if (valueAnimatorA != null) {
                                            arrayList.add(valueAnimatorA);
                                        }
                                    } else {
                                        nd.a("ADBrowserLogger", "ADTranslationTransitionExecutor 不需要动画 直接改变位置关系，sceneKey:" + spVar.k());
                                        aa.a(this.b.a, layoutParams, q1Var);
                                        viewC.setLayoutParams(layoutParams);
                                    }
                                } else {
                                    nd.c("ADBrowserLogger", "ADTranslationTransitionExecutor sourceSceneView.getLayoutParams()不合法 sceneKey:" + spVar.k());
                                }
                            } else {
                                nd.c("ADBrowserLogger", "ADTranslationTransitionExecutor sceneRelationModel不合法 sceneRelationModel：" + aa.a((e) q1Var));
                            }
                        }
                    }
                }
            }
        }
        a(arrayList);
    }
}
