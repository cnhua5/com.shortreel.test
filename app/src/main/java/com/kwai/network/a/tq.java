package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class tq<T> implements zq {

    @NonNull
    public final Map<Integer, sp> a;

    @NonNull
    public final List<Cdo> b = new ArrayList();
    public final br c;

    @NonNull
    public final bo d;

    public tq(@NonNull bo boVar, @NonNull Map<Integer, sp> map, @NonNull T t) {
        this.d = boVar;
        this.a = map;
        br brVar = new br(t);
        this.c = brVar;
        a(brVar.a());
    }

    public void a(m0[] m0VarArr) {
        Cdo joVar;
        List<Cdo> list;
        c();
        this.b.clear();
        if (m0VarArr == null || m0VarArr.length <= 0) {
            return;
        }
        for (m0 m0Var : m0VarArr) {
            if (m0Var != null) {
                x1 x1Var = m0Var.a;
                if (x1Var != null) {
                    list = this.b;
                    joVar = new qo(this.d, this.a, x1Var);
                } else {
                    w1 w1Var = m0Var.b;
                    if (w1Var != null) {
                        list = this.b;
                        joVar = new po(this.d, w1Var);
                    } else if (m0Var.s != null) {
                        w1 w1Var2 = new w1();
                        w1Var2.b = m0Var.s;
                        list = this.b;
                        joVar = new po(this.d, w1Var2);
                    } else {
                        f2 f2Var = m0Var.c;
                        if (f2Var != null) {
                            list = this.b;
                            joVar = new uo(this.d, this.a, f2Var);
                        } else {
                            c2 c2Var = m0Var.d;
                            if (c2Var != null) {
                                list = this.b;
                                joVar = new ro(this.d, c2Var);
                            } else {
                                z0 z0Var = m0Var.i;
                                if (z0Var != null) {
                                    list = this.b;
                                    joVar = new ho(this.d, z0Var);
                                } else {
                                    a1 a1Var = m0Var.g;
                                    if (a1Var != null) {
                                        list = this.b;
                                        joVar = new io(this.d, a1Var);
                                    } else {
                                        a2 a2Var = m0Var.h;
                                        if (a2Var != null) {
                                            list = this.b;
                                            joVar = new lo(this.d, a2Var);
                                        } else {
                                            t0 t0Var = m0Var.f;
                                            if (t0Var != null) {
                                                list = this.b;
                                                joVar = new ko(this.d, t0.class, t0Var);
                                            } else {
                                                s0 s0Var = m0Var.l;
                                                if (s0Var != null) {
                                                    list = this.b;
                                                    joVar = new ko(this.d, s0.class, s0Var);
                                                } else {
                                                    v0 v0Var = m0Var.e;
                                                    if (v0Var != null) {
                                                        list = this.b;
                                                        joVar = new ko(this.d, v0.class, v0Var);
                                                    } else {
                                                        d2 d2Var = m0Var.k;
                                                        if (d2Var != null) {
                                                            list = this.b;
                                                            joVar = new so(this.d, d2Var);
                                                        } else {
                                                            s1 s1Var = m0Var.j;
                                                            if (s1Var != null) {
                                                                list = this.b;
                                                                joVar = new no(this.d, s1Var);
                                                            } else {
                                                                p0 p0Var = m0Var.n;
                                                                if (p0Var != null) {
                                                                    list = this.b;
                                                                    joVar = new fo(this.d, p0Var);
                                                                } else {
                                                                    e2 e2Var = m0Var.m;
                                                                    if (e2Var != null) {
                                                                        list = this.b;
                                                                        joVar = new to(this.d, e2Var);
                                                                    } else {
                                                                        j1 j1Var = m0Var.o;
                                                                        if (j1Var != null) {
                                                                            list = this.b;
                                                                            joVar = new mo(this.d, this.a, j1Var);
                                                                        } else {
                                                                            u0 u0Var = m0Var.p;
                                                                            if (u0Var != null) {
                                                                                list = this.b;
                                                                                joVar = new go(this.d, this.a, u0Var);
                                                                            } else {
                                                                                v1 v1Var = m0Var.q;
                                                                                if (v1Var != null) {
                                                                                    list = this.b;
                                                                                    joVar = new oo(this.d, v1Var);
                                                                                } else {
                                                                                    d1 d1Var = m0Var.r;
                                                                                    if (d1Var != null) {
                                                                                        List<Cdo> list2 = this.b;
                                                                                        joVar = new jo(this.d, d1Var);
                                                                                        list = list2;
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
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                list.add(joVar);
            }
        }
    }

    public void c() {
        Iterator<Cdo> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public void d() {
        Iterator<Cdo> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public int e() {
        Object obj = this.c.a;
        if (obj instanceof f1) {
            return ((f1) obj).a;
        }
        if (obj instanceof u1) {
            return ((u1) obj).a;
        }
        if (obj instanceof g1) {
            return ((g1) obj).a;
        }
        if (obj instanceof y0) {
            return ((y0) obj).a;
        }
        if (obj instanceof b1) {
            return ((b1) obj).a;
        }
        return 0;
    }
}
