package com.kwai.network.a;

import android.os.CountDownTimer;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class kq extends hq {

    @Nullable
    public List<k1> d;

    @NonNull
    public final List<CountDownTimer> e;

    public class a extends CountDownTimer {
        public final /* synthetic */ s2 a;
        public final /* synthetic */ k1 b;
        public final /* synthetic */ j2 c;
        public final /* synthetic */ wl d;
        public final /* synthetic */ List e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kq kqVar, long j, long j2, s2 s2Var, k1 k1Var, j2 j2Var, wl wlVar, List list) {
            super(j, j2);
            this.a = s2Var;
            this.b = k1Var;
            this.c = j2Var;
            this.d = wlVar;
            this.e = list;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            s2 s2Var = this.a;
            s2Var.a = 1.0f;
            j2 j2Var = this.c;
            j2Var.d.c = s2Var;
            this.d.a(this.b.b, this.e, j2Var);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            s2 s2Var = this.a;
            k1 k1Var = this.b;
            s2Var.a = (((r2 - j) * 1.0f) / k1Var.d) * 1.0f;
            j2 j2Var = this.c;
            j2Var.d.c = s2Var;
            this.d.a(k1Var.b, this.e, j2Var);
        }
    }

    public kq(@NonNull bo boVar, @NonNull Map<Integer, sp> map) {
        super(boVar, map);
        this.e = new ArrayList();
    }

    @Override // com.kwai.network.a.pq
    public void a() {
        String str;
        if (this.d == null) {
            nd.c("ADBrowserLogger", "ADLottieTransitionExecutor 执行失败 mADLottieTransitionModels 为空");
            return;
        }
        nd.a("ADBrowserLogger", "ADLottieTransitionExecutor mADLottieTransitionModels: " + aa.c((List<? extends e>) this.d));
        for (k1 k1Var : this.d) {
            if (k1Var == null) {
                str = "ADLottieTransitionExecutor adLottieTransitionModel为空";
            } else if (this.a.containsKey(Integer.valueOf(k1Var.a))) {
                sp spVar = this.a.get(Integer.valueOf(k1Var.a));
                dk dkVarJ = spVar.j();
                if (dkVarJ == null) {
                    str = "ADLottieTransitionExecutor 场景内的Render为空 key: " + spVar.k();
                } else {
                    wl<?> wlVar = dkVarJ.b;
                    if (wlVar != null) {
                        ArrayList arrayList = new ArrayList();
                        int[] iArr = k1Var.c;
                        if (iArr != null) {
                            for (int i : iArr) {
                                arrayList.add(Integer.valueOf(i));
                            }
                        }
                        j2 j2Var = new j2();
                        j2Var.d = new z2();
                        this.e.add(new a(this, k1Var.d, k1Var.e, new s2(), k1Var, j2Var, wlVar, arrayList).start());
                    }
                }
            }
            nd.c("ADBrowserLogger", str);
        }
    }

    @Override // com.kwai.network.a.hq, com.kwai.network.a.pq
    public void b() {
        Iterator<CountDownTimer> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }
}
