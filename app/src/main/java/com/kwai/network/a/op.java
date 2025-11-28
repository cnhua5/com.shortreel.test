package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class op {

    @NonNull
    public final bo a;

    @NonNull
    public final Map<Integer, sp> b;

    @NonNull
    public final Map<Integer, np<?>> c = new HashMap();

    public op(@NonNull bo boVar, @NonNull e1[] e1VarArr, @NonNull Map<Integer, sp> map) {
        this.a = boVar;
        this.b = map;
        a(e1VarArr);
    }

    @Nullable
    public String a(int i) {
        Object objA;
        if (!this.c.containsKey(Integer.valueOf(i)) || (objA = this.c.get(Integer.valueOf(i)).a()) == null) {
            return null;
        }
        return objA.toString();
    }

    public final void a(@Nullable e1[] e1VarArr) {
        Map<Integer, np<?>> map;
        Integer numValueOf;
        np<?> lpVar;
        if (e1VarArr == null) {
            return;
        }
        for (e1 e1Var : e1VarArr) {
            l1 l1Var = e1Var.a;
            if (l1Var != null) {
                map = this.c;
                numValueOf = Integer.valueOf(l1Var.a);
                lpVar = new pp(this.a, e1Var.a, this.b);
            } else {
                o0 o0Var = e1Var.b;
                if (o0Var != null) {
                    map = this.c;
                    numValueOf = Integer.valueOf(o0Var.a);
                    lpVar = new lp(this.a, e1Var.b);
                }
            }
            map.put(numValueOf, lpVar);
        }
    }
}
