package com.kwai.network.a;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class oq extends hq {

    @Nullable
    public List<t1> d;

    public oq(@NonNull bo boVar, @NonNull Map<Integer, sp> map) {
        super(boVar, map);
    }

    @Override // com.kwai.network.a.pq
    public void a() {
        if (this.d == null) {
            return;
        }
        nd.a("ADBrowserLogger", "ADTemplateTransitionExecutor mVisibilityTransitions" + aa.c((List<? extends e>) this.d));
        ArrayList arrayList = new ArrayList();
        for (t1 t1Var : this.d) {
            if (t1Var == null) {
                nd.c("ADBrowserLogger", "ADTemplateTransitionExecutor ADTemplateTransitionModel不合法");
            } else if (qp.b(t1Var.a)) {
                if (this.a.containsKey(Integer.valueOf(t1Var.a))) {
                    sp spVar = this.a.get(Integer.valueOf(t1Var.a));
                    int i = t1Var.c;
                    if (1 == i || 2 == i) {
                        boolean zD = aa.d();
                        View viewC = spVar.c();
                        ViewGroup.LayoutParams layoutParams = viewC.getLayoutParams();
                        int marginStart = (layoutParams instanceof RelativeLayout.LayoutParams ? ((RelativeLayout.LayoutParams) layoutParams).getMarginStart() : 0) + spVar.f();
                        float[] fArr = new float[2];
                        int canvasWidth = zD ? marginStart + this.b.b.getCanvasWidth() : -marginStart;
                        if (1 == t1Var.c) {
                            fArr[0] = canvasWidth;
                            fArr[1] = 0.0f;
                        } else {
                            fArr[0] = 0.0f;
                            fArr[1] = canvasWidth;
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewC, (Property<View, Float>) View.TRANSLATION_X, fArr);
                        objectAnimatorOfFloat.setDuration(t1Var.b);
                        objectAnimatorOfFloat.addListener(new nq(this, t1Var, spVar, viewC));
                        arrayList.add(objectAnimatorOfFloat);
                    } else {
                        nd.c("ADBrowserLogger", "ADTemplateTransitionExecutor 暂不支持的模板类型 transitionModel.template：" + t1Var.c);
                    }
                } else {
                    nd.f("ADBrowserLogger", "ADTemplateTransitionExecutor 无任何可执行的场景");
                }
            }
        }
        a(arrayList);
    }
}
