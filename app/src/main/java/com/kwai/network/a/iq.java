package com.kwai.network.a;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.sp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class iq extends hq {

    @Nullable
    public List<q0> d;
    public final List<bp> e;

    public iq(@NonNull bo boVar, @NonNull Map<Integer, sp> map) {
        super(boVar, map);
        this.e = new ArrayList();
    }

    @Override // com.kwai.network.a.pq
    public void a() {
        String str;
        List<q0> list = this.d;
        if (list == null) {
            return;
        }
        for (q0 q0Var : list) {
            if (q0Var != null) {
                long j = q0Var.f;
                int i = q0Var.a;
                int i2 = q0Var.b;
                if (qp.b(i) && qp.b(i2) && this.a.containsKey(Integer.valueOf(i)) && this.a.containsKey(Integer.valueOf(i2))) {
                    sp spVar = this.a.get(Integer.valueOf(i));
                    sp spVar2 = this.a.get(Integer.valueOf(i2));
                    if (spVar == null || spVar2 == null) {
                        str = "ADBezierTransitionModel 场景不存在 mADBezierTransitionModels：" + aa.c((List<? extends e>) this.d);
                        nd.c("ADBrowserLogger", str);
                    } else {
                        final bp bpVar = new bp(this.b.a, q0Var, spVar.c(), j);
                        this.e.add(bpVar);
                        spVar.a(new sp.a() { // from class: com.kwai.network.a.OoooOƟOoooOˡƟ
                            @Override // com.kwai.network.a.sp.a
                            public final void a(float f, float f2, int i3, int i4) {
                                bpVar.b(f, f2, i3, i4);
                            }
                        });
                        spVar2.a(new sp.a() { // from class: com.kwai.network.a.o0000Ơo0000ୋƠ
                            @Override // com.kwai.network.a.sp.a
                            public final void a(float f, float f2, int i3, int i4) {
                                bpVar.a(f, f2, i3, i4);
                            }
                        });
                    }
                } else {
                    str = "ADBezierTransitionModel sceneKey无效 mADBezierTransitionModels：" + aa.c((List<? extends e>) this.d);
                    nd.c("ADBrowserLogger", str);
                }
            }
        }
    }

    @Override // com.kwai.network.a.hq, com.kwai.network.a.pq
    public void b() {
        Iterator<bp> it = this.e.iterator();
        while (it.hasNext()) {
            ValueAnimator valueAnimator = it.next().k;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
    }
}
