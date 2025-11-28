package com.kwai.network.a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.bl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class mq extends hq {

    @Nullable
    public List<r1> d;

    public class a extends yo {
        public final /* synthetic */ dk a;

        public a(mq mqVar, dk dkVar) {
            this.a = dkVar;
        }

        @Override // com.kwai.network.a.yo, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator != null) {
                animator.removeAllListeners();
            }
            wl<?> wlVar = this.a.b;
            if (wlVar != null) {
                wlVar.a(wlVar.e);
            }
        }
    }

    public class b extends yo {
        public final /* synthetic */ sp a;

        public b(mq mqVar, sp spVar) {
            this.a = spVar;
        }

        @Override // com.kwai.network.a.yo, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator != null) {
                animator.removeAllListeners();
            }
            this.a.a(4);
        }
    }

    public class c extends yo {
        public final /* synthetic */ sp a;

        public c(mq mqVar, sp spVar) {
            this.a = spVar;
        }

        @Override // com.kwai.network.a.yo, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.a.a(0);
        }
    }

    public mq(@NonNull bo boVar, @NonNull Map<Integer, sp> map) {
        super(boVar, map);
    }

    @NonNull
    public final Animator a(@NonNull sp spVar, @NonNull sp spVar2, long j) {
        AnimatorSet animatorSet = new AnimatorSet();
        spVar2.d();
        View viewC = spVar.c();
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewC, (Property<View, Float>) property, 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new b(this, spVar));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(spVar2.c(), (Property<View, Float>) property, 0.0f, 1.0f);
        objectAnimatorOfFloat2.addListener(new c(this, spVar2));
        animatorSet.setDuration(j);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    @Override // com.kwai.network.a.pq
    public void a() throws JSONException {
        Iterator<r1> it;
        sp spVar;
        String str;
        ObjectAnimator objectAnimatorOfFloat;
        if (this.d == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        nd.a("ADBrowserLogger", "ADSceneShareTransitionmSceneShareTransitionModels:" + aa.c((List<? extends e>) this.d));
        Iterator<r1> it2 = this.d.iterator();
        while (it2.hasNext()) {
            r1 next = it2.next();
            if (next != null) {
                long j = next.c;
                int i = next.a;
                int i2 = next.b;
                if (qp.b(i) && qp.b(i2) && this.a.containsKey(Integer.valueOf(i)) && this.a.containsKey(Integer.valueOf(i2))) {
                    sp spVar2 = this.a.get(Integer.valueOf(i));
                    sp spVar3 = this.a.get(Integer.valueOf(i2));
                    if (spVar2 != null && spVar3 != null) {
                        dk dkVarJ = spVar2.j();
                        b3 b3VarG = spVar3.g();
                        if (dkVarJ == null || b3VarG == null) {
                            it = it2;
                            spVar = spVar2;
                            str = "ADSceneShareTransitionrenderCreatorStart和renderDataEnd有是空的，降级";
                        } else {
                            spVar3.a(dkVarJ, spVar2.h());
                            spVar3.a(0);
                            spVar2.a(4);
                            Context context = this.b.a;
                            tl tlVar = new tl();
                            tlVar.a = dkVarJ.c;
                            tlVar.b = dkVarJ.d;
                            HashMap map = new HashMap();
                            new ck().a(context, new om().a(context, dkVarJ.e, tlVar, b3VarG, map));
                            wl<?> wlVar = dkVarJ.b;
                            mn mnVar = wlVar == null ? null : (mn) ((fn) wlVar.c.h).a(mn.class);
                            Map<Integer, wl<?>> mapA = mnVar == null ? null : mnVar.a();
                            ArrayList arrayList2 = new ArrayList();
                            if (aa.a((Map<?, ?>) mapA) && aa.a((Map<?, ?>) map)) {
                                Iterator<Map.Entry<Integer, wl<?>>> it3 = mapA.entrySet().iterator();
                                while (it3.hasNext()) {
                                    Map.Entry<Integer, wl<?>> next2 = it3.next();
                                    if (map.get(next2.getKey()) != null) {
                                        wl<?> value = next2.getValue();
                                        wl wlVar2 = (wl) map.get(next2.getKey());
                                        if (value != null && wlVar2 != null) {
                                            T t = value.c.a;
                                            T t2 = wlVar2.c.a;
                                            float f = t.b;
                                            Iterator<r1> it4 = it2;
                                            float f2 = t2.b;
                                            boolean z = f != f2;
                                            Iterator<Map.Entry<Integer, wl<?>>> it5 = it3;
                                            Rect rect = value.a;
                                            boolean z2 = z;
                                            int i3 = rect.left;
                                            HashMap map2 = map;
                                            Rect rect2 = wlVar2.a;
                                            sp spVar4 = spVar2;
                                            boolean z3 = (i3 == rect2.left && rect.top == rect2.top) ? false : true;
                                            tl tlVar2 = value.b;
                                            int i4 = tlVar2.a;
                                            tl tlVar3 = wlVar2.b;
                                            boolean z4 = z3;
                                            boolean z5 = (i4 == tlVar3.a && tlVar2.b == tlVar3.b) ? false : true;
                                            if (z2 || z4 || z5) {
                                                value.e = new pn(tlVar3, t2.c, f2, rect2);
                                                arrayList2.add(value);
                                            }
                                            it2 = it4;
                                            it3 = it5;
                                            map = map2;
                                            spVar2 = spVar4;
                                        }
                                    }
                                }
                            }
                            it = it2;
                            spVar = spVar2;
                            if (arrayList2.size() == 0) {
                                str = "ADSceneShareTransitionrealViewWrappers是空的，降级";
                            } else {
                                Iterator it6 = arrayList2.iterator();
                                while (it6.hasNext()) {
                                    bl blVar = (bl) it6.next();
                                    if (blVar == null || blVar.d() == null) {
                                        str = "ADSceneShareTransitionrealViewWrapper或getRealView是空的，降级";
                                    } else {
                                        blVar.d().clearAnimation();
                                        Animator animatorB = aa.b(blVar, j);
                                        Animator animatorA = aa.a(blVar, j);
                                        View viewD = blVar.d();
                                        bl.a aVarB = blVar.b();
                                        bl.a aVarC = blVar.c();
                                        if (viewD == null || aVarC == null) {
                                            nd.c("ADBrowserLogger", "ADShareViewAnimationBuilder view为空或showingViewInfo为空");
                                            objectAnimatorOfFloat = null;
                                        } else {
                                            objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewD, (Property<View, Float>) View.ALPHA, aVarB.b(), aVarC.b());
                                            objectAnimatorOfFloat.setDuration(j);
                                        }
                                        if (animatorB == null || animatorA == null || objectAnimatorOfFloat == null) {
                                            str = "ADSceneShareTransitionsizeAnimator positionAnimator alphaAnimator 其中有空值，构建过渡动画失败，降级";
                                        } else {
                                            AnimatorSet animatorSet = new AnimatorSet();
                                            animatorSet.playTogether(animatorB, animatorB, animatorA, objectAnimatorOfFloat);
                                            animatorSet.addListener(new a(this, dkVarJ));
                                            arrayList.add(animatorSet);
                                        }
                                    }
                                }
                                it2 = it;
                            }
                        }
                        nd.c("ADBrowserLogger", str);
                        arrayList.add(a(spVar, spVar3, j));
                        it2 = it;
                    }
                } else {
                    it = it2;
                    nd.c("ADBrowserLogger", "ADSceneShareTransition sceneKey无效 sceneShareTransitionModel：" + aa.a((e) next));
                    it2 = it;
                }
            }
        }
        a(arrayList);
    }
}
