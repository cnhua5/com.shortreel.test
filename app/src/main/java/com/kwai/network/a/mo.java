package com.kwai.network.a;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class mo extends eo<j1> {

    @NonNull
    public final Map<Integer, sp> c;

    public mo(@NonNull bo boVar, @NonNull Map<Integer, sp> map, @NonNull j1 j1Var) {
        super(boVar, j1Var);
        this.c = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.Cdo
    public boolean a() {
        String str;
        if (qp.b(((j1) this.b).b)) {
            Pair<sp, View> pairA = ao.a(this.c, ((j1) this.b).b);
            if (pairA == null || ((sp) pairA.first).j() == null || ((sp) pairA.first).j().b == null) {
                nd.c("ADBrowserLogger", "ADVideoAction 查找view失败，viewKey: " + ((j1) this.b).b);
                return false;
            }
            wl<?> wlVar = ((sp) pairA.first).j().b;
            List<Integer> listSingletonList = Collections.singletonList(Integer.valueOf(((j1) this.b).b));
            int i = ((j1) this.b).a;
            if (i == 1) {
                str = "LOTTIE_REPLAY";
            } else if (i == 2) {
                str = "LOTTIE_RESET";
            } else if (i == 3) {
                str = "LOTTIE_PAUSE";
            } else {
                if (i != 4) {
                    nd.f("ADBrowserLogger", "ADVideoAction 不支持的Lottie控制 type: " + ((j1) this.b).a);
                    return false;
                }
                str = "LOTTIE_PLAY";
            }
            wlVar.a(str, listSingletonList, null);
        }
        return true;
    }
}
