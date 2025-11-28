package com.kwai.network.a;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class lq extends hq {

    @Nullable
    public List<m1> d;

    public lq(@NonNull bo boVar, @NonNull Map<Integer, sp> map) {
        super(boVar, map);
    }

    @Override // com.kwai.network.a.pq
    public void a() throws JSONException {
        String str;
        if (this.d == null) {
            nd.c("ADBrowserLogger", "ADRenderContentTransitionExecutor 执行失败 mADRenderContentTransitionModels 为空");
            return;
        }
        nd.a("ADBrowserLogger", "ADRenderContentTransitionExecutor mADRenderContentTransitionModels: " + aa.c((List<? extends e>) this.d));
        for (m1 m1Var : this.d) {
            if (m1Var == null) {
                str = "ADRenderContentTransitionExecutor renderContentTransitionModel为空";
            } else {
                Pair<sp, View> pairA = ao.a(this.a, m1Var.a);
                if (pairA == null || ((sp) pairA.first).j() == null || ((sp) pairA.first).j().b == null) {
                    str = "ADRenderContentTransiti 查找view失败，viewKey: " + m1Var.a;
                } else {
                    dk dkVarJ = ((sp) pairA.first).j();
                    wl<?> wlVar = dkVarJ.b;
                    if (wlVar != null) {
                        wlVar.a("attribute", !qp.b(m1Var.a) ? new ArrayList<>() : Collections.singletonList(Integer.valueOf(m1Var.a)), m1Var.b);
                        if (dkVarJ.b != null) {
                            ck ckVar = new ck();
                            wl<?> wlVar2 = dkVarJ.b;
                            ckVar.c(wlVar2);
                            ckVar.a(wlVar2);
                            ckVar.b(wlVar2);
                        }
                    }
                }
            }
            nd.c("ADBrowserLogger", str);
        }
    }
}
