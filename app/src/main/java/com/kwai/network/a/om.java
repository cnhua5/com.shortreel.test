package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.wl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class om {
    public final List<pm<?, ?>> a;

    public om() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(new qm());
        arrayList.add(new rm());
        arrayList.add(new sm());
        arrayList.add(new tm());
        arrayList.add(new um());
        arrayList.add(new wm());
        arrayList.add(new xm());
        arrayList.add(new zm());
        arrayList.add(new ym());
        arrayList.add(new an());
        arrayList.add(new cn());
        arrayList.add(new bn());
    }

    @Nullable
    public wl<?> a(@NonNull Context context, @NonNull cl clVar, @NonNull tl tlVar, @Nullable b3 b3Var, @NonNull Map<Integer, wl<?>> map) {
        ll llVar;
        vl vlVar;
        Map<Integer, wl<?>> map2;
        Context context2 = context;
        b3 b3Var2 = b3Var;
        ml mlVar = null;
        if (b3Var2 == null) {
            aa.d((in) ((fn) clVar).a(in.class), "解析的PB数据源异常，为空 null");
            return null;
        }
        if (b3Var2.a != 0) {
            for (pm<?, ?> pmVar : this.a) {
                if (b3Var2.a == pmVar.b()) {
                    int i = b3Var2.b;
                    nl nlVar = new nl(b3Var2, context2, tlVar);
                    nlVar.a = i;
                    y2 y2Var = b3Var2.c;
                    if (y2Var != null) {
                        llVar = new ll();
                        llVar.b = y2Var.b;
                        llVar.a = y2Var.a;
                        aa.a(context2, llVar.c, y2Var.c);
                        aa.a(context2, llVar.d, y2Var.d);
                        llVar.f = aa.b(context2, y2Var.e);
                        llVar.e = aa.b(context2, y2Var.f);
                        s2 s2Var = y2Var.g;
                        llVar.h = s2Var == null ? Integer.MAX_VALUE : aa.b(context2, s2Var.a);
                        s2 s2Var2 = y2Var.h;
                        llVar.g = s2Var2 != null ? aa.b(context2, s2Var2.a) : Integer.MAX_VALUE;
                    } else {
                        llVar = new ll();
                    }
                    wl.b<T> bVar = new wl.b<>(pmVar.a(nlVar, clVar, pmVar.a(), b3Var2.e, map), llVar, nlVar, clVar);
                    v2 v2Var = b3Var2.d;
                    bVar.c = v2Var != null ? aa.a(v2Var) : null;
                    l3 l3Var = b3Var2.g;
                    if (l3Var != null) {
                        vlVar = new vl();
                        vlVar.a = aa.a(l3Var.a);
                        vlVar.b = aa.a(l3Var.b);
                        vlVar.c = aa.a(l3Var.c);
                        vlVar.d = aa.a(l3Var.d);
                        vlVar.e = aa.a(l3Var.e);
                    } else {
                        vlVar = null;
                    }
                    bVar.d = vlVar;
                    a3 a3Var = b3Var2.h;
                    if (a3Var != null) {
                        mlVar = new ml();
                        mlVar.a = aa.a(a3Var.a);
                        mlVar.b = aa.a(a3Var.b);
                        mlVar.c = aa.a(a3Var.c);
                        mlVar.d = aa.a(a3Var.d);
                    }
                    bVar.e = mlVar;
                    t2[] t2VarArr = b3Var2.i;
                    List<jl> list = bVar.i;
                    if (t2VarArr != null) {
                        for (t2 t2Var : t2VarArr) {
                            jl jlVar = new jl();
                            list.add(jlVar);
                            if (t2Var != null && t2Var.a != null) {
                                ul ulVar = new ul();
                                jlVar.a = ulVar;
                                i3 i3Var = t2Var.a;
                                ulVar.a = i3Var.b;
                                int[] iArr = i3Var.a;
                                if (iArr != null && iArr.length > 0) {
                                    pl plVar = new pl();
                                    plVar.a = t2Var.a.a;
                                    jlVar.a.b = plVar;
                                }
                            }
                        }
                    }
                    wl<?> wlVarA = pmVar.a(bVar);
                    int i2 = nlVar.a;
                    if (i2 != 0) {
                        map2 = map;
                        map2.put(Integer.valueOf(i2), wlVarA);
                    } else {
                        map2 = map;
                    }
                    bVar.g.d = wlVarA;
                    pmVar.a(context2, clVar, tlVar, b3Var, wlVarA, map2);
                    return wlVarA;
                }
                context2 = context;
                b3Var2 = b3Var;
            }
        }
        return null;
    }
}
