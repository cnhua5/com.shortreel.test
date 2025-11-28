package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class qo extends eo<x1> {

    @NonNull
    public final Map<Integer, sp> c;

    @NonNull
    public final List<pq> d;

    public qo(@NonNull bo boVar, @NonNull Map<Integer, sp> map, @NonNull x1 x1Var) {
        super(boVar, x1Var);
        this.d = new ArrayList();
        this.c = map;
        a(boVar, map);
    }

    @Override // com.kwai.network.a.Cdo
    public boolean a() {
        for (int i = 0; i < this.d.size(); i++) {
            this.d.get(i).a();
        }
        return true;
    }

    @Override // com.kwai.network.a.Cdo
    public void b() {
        for (int i = 0; i < this.d.size(); i++) {
            this.d.get(i).b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(@NonNull bo boVar, @NonNull Map<Integer, sp> map) {
        y1[] y1VarArr = ((x1) this.b).a;
        if (y1VarArr == null || y1VarArr.length <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        for (y1 y1Var : ((x1) this.b).a) {
            if (y1Var != null) {
                h2 h2Var = y1Var.a;
                if (h2Var != null) {
                    arrayList.add(h2Var);
                } else {
                    z1 z1Var = y1Var.c;
                    if (z1Var != null) {
                        arrayList2.add(z1Var);
                    } else {
                        t1 t1Var = y1Var.b;
                        if (t1Var != null) {
                            arrayList3.add(t1Var);
                        } else {
                            h1 h1Var = y1Var.d;
                            if (h1Var != null) {
                                arrayList4.add(h1Var);
                            } else {
                                k1 k1Var = y1Var.f;
                                if (k1Var != null) {
                                    arrayList5.add(k1Var);
                                } else {
                                    r1 r1Var = y1Var.e;
                                    if (r1Var != null) {
                                        arrayList6.add(r1Var);
                                    } else {
                                        m1 m1Var = y1Var.g;
                                        if (m1Var != null) {
                                            arrayList7.add(m1Var);
                                        } else {
                                            q0 q0Var = y1Var.h;
                                            if (q0Var != null) {
                                                arrayList8.add(q0Var);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            sq sqVar = new sq(this.a, map);
            sqVar.d = arrayList;
            this.d.add(sqVar);
        }
        if (arrayList2.size() > 0) {
            qq qqVar = new qq(this.a, this.c);
            qqVar.d = arrayList2;
            this.d.add(qqVar);
        }
        if (arrayList3.size() > 0) {
            oq oqVar = new oq(this.a, this.c);
            oqVar.d = arrayList3;
            this.d.add(oqVar);
        }
        if (arrayList4.size() > 0) {
            jq jqVar = new jq(boVar, map);
            jqVar.d = arrayList4;
            this.d.add(jqVar);
        }
        if (arrayList5.size() > 0) {
            kq kqVar = new kq(boVar, map);
            kqVar.d = arrayList5;
            this.d.add(kqVar);
        }
        if (arrayList6.size() > 0) {
            mq mqVar = new mq(boVar, map);
            mqVar.d = arrayList6;
            this.d.add(mqVar);
        }
        if (arrayList7.size() > 0) {
            lq lqVar = new lq(boVar, map);
            lqVar.d = arrayList7;
            this.d.add(lqVar);
        }
        if (arrayList8.size() > 0) {
            iq iqVar = new iq(this.a, map);
            iqVar.d = arrayList8;
            this.d.add(iqVar);
        }
    }
}
