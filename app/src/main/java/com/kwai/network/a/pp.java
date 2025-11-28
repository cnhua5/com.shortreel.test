package com.kwai.network.a;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* loaded from: classes6.dex */
public class pp extends mp<l1, String> {

    @NonNull
    public final Map<Integer, sp> b;

    public pp(@NonNull bo boVar, @NonNull l1 l1Var, @NonNull Map<Integer, sp> map) {
        super(boVar, l1Var);
        this.b = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.np
    @Nullable
    public Object a() {
        long jG;
        Pair<sp, View> pairA = ao.a(this.b, ((l1) this.a).b);
        if (pairA == null || ((sp) pairA.first).j() == null || ((sp) pairA.first).j().b == null) {
            nd.c("ADBrowserLogger", "ADReadAttributeFunction 查找view失败，viewKey: " + ((l1) this.a).b);
            return null;
        }
        wl<?> wlVar = ((sp) pairA.first).j().b;
        l1 l1Var = (l1) this.a;
        int i = l1Var.c;
        if (i == 1) {
            return String.valueOf(aa.a(l1Var.b, i, wlVar));
        }
        if (i != 2) {
            return null;
        }
        int i2 = l1Var.b;
        in inVarA = aa.a(wlVar);
        mn mnVar = (mn) ((fn) wlVar.c.h).a(mn.class);
        if (i != 2 || mnVar == null) {
            jG = 0;
        } else {
            wl<?> wlVarA = mnVar.a(i2);
            if (wlVarA instanceof cm) {
                cm cmVar = (cm) wlVarA;
                jG = cmVar.k.g() + (cmVar.j.getLoopingCount() * cmVar.k.e());
            } else {
                aa.b(inVarA, "key doesn't match the node type");
                jG = 0;
            }
        }
        return String.valueOf(jG);
    }
}
