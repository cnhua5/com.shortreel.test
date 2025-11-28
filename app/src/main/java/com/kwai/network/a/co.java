package com.kwai.network.a;

import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class co {

    @NonNull
    public final e3 a;

    @NonNull
    public final bo c;

    @Nullable
    public final vp d;

    @NonNull
    public final ar e;
    public xo<a2> f;
    public xo<v0> g;
    public xo<t0> h;
    public xo<s0> i;

    @NonNull
    public final Map<Integer, sp> b = new LinkedHashMap();
    public final wo<a2> j = new a();
    public final wo<v0> k = new b();
    public final wo<t0> l = new c();
    public final wo<s0> m = new d();

    public class a implements wo<a2> {
        public a() {
        }

        @Override // com.kwai.network.a.wo
        public boolean a(@NonNull a2 a2Var) {
            int[] iArr = a2Var.a;
            return iArr != null && iArr.length > 0;
        }

        @Override // com.kwai.network.a.wo
        public boolean b(@NonNull a2 a2Var) {
            for (int i : a2Var.a) {
                co.this.e.a(i);
            }
            return true;
        }
    }

    public class b implements wo<v0> {
        public b() {
        }

        @Override // com.kwai.network.a.wo
        public boolean a(@NonNull v0 v0Var) {
            v0 v0Var2 = v0Var;
            x0 x0Var = v0Var2.a;
            return (x0Var == null || TextUtils.isEmpty(x0Var.a) || TextUtils.isEmpty(v0Var2.a.b)) ? false : true;
        }

        @Override // com.kwai.network.a.wo
        public boolean b(@NonNull v0 v0Var) {
            x0 x0Var = v0Var.a;
            String str = x0Var.a;
            String str2 = x0Var.b;
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return false;
            }
            fp fpVar = co.this.e.b.f;
            fpVar.getClass();
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return true;
            }
            fpVar.a.put(str, str2);
            return true;
        }
    }

    public class c implements wo<t0> {
        public c() {
        }

        @Override // com.kwai.network.a.wo
        public boolean a(@NonNull t0 t0Var) {
            return qp.b(t0Var.a);
        }

        @Override // com.kwai.network.a.wo
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public boolean b(@NonNull t0 t0Var) {
            zq zqVarB = co.this.e.b(t0Var.a);
            if (zqVarB == null) {
                return false;
            }
            zqVarB.b();
            return true;
        }
    }

    public class d implements wo<s0> {
        public d() {
        }

        @Override // com.kwai.network.a.wo
        public boolean a(@NonNull s0 s0Var) {
            return qp.b(s0Var.a);
        }

        @Override // com.kwai.network.a.wo
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public boolean b(@NonNull s0 s0Var) {
            zq zqVarB = co.this.e.b(s0Var.a);
            if (zqVarB == null) {
                return false;
            }
            zqVarB.b();
            return true;
        }
    }

    public co(@NonNull bo boVar, @NonNull e3 e3Var, @Nullable vp vpVar) throws JSONException {
        this.c = boVar;
        this.a = e3Var;
        this.d = vpVar;
        boVar.a().clear();
        this.e = new ar(boVar, e3Var);
        a();
    }

    public final void a() throws JSONException {
        zq vqVar;
        String string;
        RelativeLayout.LayoutParams layoutParams;
        up upVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        int i = 0;
        if (this.a.b != null) {
            int i2 = 0;
            while (true) {
                p1[] p1VarArr = this.a.b;
                if (i2 >= p1VarArr.length) {
                    nd.a("ADBrowserLogger", "ADDirector buildScene 耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis2));
                    break;
                }
                p1 p1Var = p1VarArr[i2];
                if (p1Var == null) {
                    break;
                }
                n1 n1Var = p1Var.b;
                if (n1Var == null || n1Var.a == null) {
                    nd.a("ADBrowserLogger", "ADDirector 是需要外接的场景 sceneKey:" + p1Var.a);
                    if (this.d != null) {
                        upVar = new up(this.c, p1Var);
                    } else {
                        nd.c("ADBrowserLogger", "ADDirector 是需要外接的场景 sceneKey:" + p1Var.a + " 但是没有传入自定义场景工厂");
                        upVar = null;
                    }
                } else {
                    upVar = new up(this.c, p1Var);
                }
                if (upVar != null) {
                    upVar.l();
                    this.b.put(Integer.valueOf(p1Var.a), upVar);
                } else {
                    nd.c("ADBrowserLogger", "ADDirector 场景创建失败 sceneKey:" + p1Var.a);
                }
                i2++;
            }
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (this.a.c != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("buildSceneRelation relationModelList");
            q1[] q1VarArr = this.a.c;
            if (q1VarArr == null || q1VarArr.length == 0) {
                string = "";
            } else {
                JSONArray jSONArray = new JSONArray();
                for (q1 q1Var : q1VarArr) {
                    jSONArray.put(q1Var);
                }
                string = jSONArray.toString();
            }
            sb.append(string);
            nd.a("ADBrowserLogger", sb.toString());
            int i3 = 0;
            while (true) {
                q1[] q1VarArr2 = this.a.c;
                if (i3 >= q1VarArr2.length) {
                    break;
                }
                q1 q1Var2 = q1VarArr2[i3];
                if (q1Var2 != null) {
                    if (this.b.containsKey(Integer.valueOf(q1Var2.a)) && (qp.a(q1Var2.b) || this.b.containsKey(Integer.valueOf(q1Var2.b)))) {
                        View viewC = this.b.get(Integer.valueOf(q1Var2.a)).c();
                        int iO = qp.a(q1Var2.b) ? -6661 : this.b.get(Integer.valueOf(q1Var2.b)).o();
                        if (viewC.getLayoutParams() == null) {
                            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                            layoutParams.addRule(15);
                            layoutParams.addRule(14);
                        } else {
                            layoutParams = (RelativeLayout.LayoutParams) viewC.getLayoutParams();
                        }
                        aa.a(layoutParams, q1Var2, iO);
                        aa.a(this.c.a, layoutParams, q1Var2);
                        viewC.setLayoutParams(layoutParams);
                    } else {
                        nd.c("ADBrowserLogger", "buildSceneRelation sceneRelationModel配置错误 sceneRelationModel：" + aa.a((e) q1Var2));
                    }
                }
                i3++;
            }
            Iterator<Map.Entry<Integer, sp>> it = this.b.entrySet().iterator();
            while (it.hasNext()) {
                this.c.b.a(it.next().getValue().c());
            }
            nd.a("ADBrowserLogger", "ADDirector buildSceneRelation 耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis3));
        }
        ar arVar = this.e;
        arVar.c = this.b;
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        Map<Integer, sp> map = arVar.c;
        if (map != null) {
            cr crVar = arVar.a;
            crVar.c.clear();
            nd.a("ADBrowserLogger", "buildActiveTrigger");
            if (crVar.a.d != null) {
                while (true) {
                    b2[] b2VarArr = crVar.a.d;
                    if (i >= b2VarArr.length) {
                        break;
                    }
                    b2 b2Var = b2VarArr[i];
                    if (b2Var != null) {
                        if (qp.b(qp.a(b2Var))) {
                            bo boVar = crVar.b;
                            f1 f1Var = b2Var.c;
                            if (f1Var != null) {
                                vqVar = new wq(boVar, map, f1Var);
                            } else {
                                u1 u1Var = b2Var.a;
                                if (u1Var != null) {
                                    vqVar = new yq(boVar, map, u1Var);
                                } else {
                                    g1 g1Var = b2Var.b;
                                    if (g1Var != null) {
                                        vqVar = new xq(boVar, map, g1Var);
                                    } else {
                                        y0 y0Var = b2Var.d;
                                        if (y0Var != null) {
                                            vqVar = new uq(boVar, map, y0Var);
                                        } else {
                                            g2 g2Var = b2Var.e;
                                            if (g2Var != null) {
                                                vqVar = new dr(boVar, map, g2Var);
                                            } else {
                                                b1 b1Var = b2Var.f;
                                                if (b1Var != null) {
                                                    vqVar = new vq(boVar, map, b1Var);
                                                } else {
                                                    nd.c("ADBrowserLogger", "ADTriggerFactory 创建触发器时，没有可创建的触发器 triggerModel:" + aa.a((e) b2Var));
                                                    vqVar = null;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (vqVar != null) {
                                crVar.c.put(Integer.valueOf(qp.a(b2Var)), vqVar);
                            }
                        } else {
                            nd.c("ADBrowserLogger", "Trigger triggerKey为空，不合法" + aa.a((e) b2Var));
                        }
                    }
                    i++;
                }
            }
        }
        nd.a("ADBrowserLogger", "ADTriggerOperatorbuildTrigger 耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis4));
        nd.a("ADBrowserLogger", "ADDirector build 耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis));
        kp kpVar = this.c.e;
        long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration_ms", jCurrentTimeMillis5);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        kpVar.a("BROW_DIRECT_BUILD_DURATION", jSONObject);
        bo boVar2 = this.c;
        boVar2.i = new op(boVar2, this.a.g, this.b);
        vo voVar = this.c.c;
        xo<a2> xoVar = new xo<>(a2.class, this.j);
        if (!voVar.a.contains(xoVar)) {
            voVar.a.add(xoVar);
        }
        this.f = xoVar;
        vo voVar2 = this.c.c;
        xo<v0> xoVar2 = new xo<>(v0.class, this.k);
        if (!voVar2.a.contains(xoVar2)) {
            voVar2.a.add(xoVar2);
        }
        this.g = xoVar2;
        vo voVar3 = this.c.c;
        xo<t0> xoVar3 = new xo<>(t0.class, this.l);
        if (!voVar3.a.contains(xoVar3)) {
            voVar3.a.add(xoVar3);
        }
        this.h = xoVar3;
        vo voVar4 = this.c.c;
        xo<s0> xoVar4 = new xo<>(s0.class, this.m);
        if (!voVar4.a.contains(xoVar4)) {
            voVar4.a.add(xoVar4);
        }
        this.i = xoVar4;
    }

    public final void b() {
        this.c.f.a.clear();
        this.c.g.a.clear();
        cr crVar = this.e.a;
        Iterator<Map.Entry<Integer, zq>> it = crVar.c.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().b();
        }
        crVar.c.clear();
        this.c.c.a(this.f);
        this.c.c.a(this.g);
        this.c.c.a(this.h);
        this.c.c.a(this.i);
        Iterator<Map.Entry<Integer, sp>> it2 = this.b.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().m();
        }
        this.b.clear();
        this.c.b.clear();
    }
}
