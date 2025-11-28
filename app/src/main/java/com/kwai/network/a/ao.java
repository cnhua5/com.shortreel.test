package com.kwai.network.a;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public class ao {

    @NonNull
    public co a;

    @NonNull
    public final ep b;

    @NonNull
    public final vo c;

    @NonNull
    public final bo d;

    @NonNull
    public final e3 e;

    @Nullable
    public final vp f;

    public ao(@NonNull Context context, @NonNull e3 e3Var, @NonNull ep epVar, @NonNull wp wpVar, @Nullable vp vpVar) {
        vo voVar = new vo();
        this.c = voVar;
        this.b = epVar;
        this.e = e3Var;
        this.f = vpVar;
        bo boVar = new bo(context, epVar, voVar, e3Var, wpVar);
        this.d = boVar;
        this.a = new co(boVar, e3Var, vpVar);
        aa.a("ADBrowserRIAID_MODEL_NAME riaidModel.key:" + e3Var.i);
    }

    @Nullable
    public static Pair<sp, View> a(@NonNull Map<Integer, sp> map, int i) {
        View viewB;
        Iterator<Map.Entry<Integer, sp>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            sp value = it.next().getValue();
            if (value != null && value.j() != null && (viewB = value.b(i)) != null) {
                return new Pair<>(value, viewB);
            }
        }
        return null;
    }

    public void b() {
        nd.a("ADBrowserLogger", "ADBrowser onDidAppear");
        co coVar = this.a;
        r0 r0Var = coVar.a.a;
        if (r0Var != null) {
            int[] iArr = r0Var.a;
            if (iArr.length > 0) {
                for (int i : iArr) {
                    coVar.e.a(i);
                }
            }
        }
    }

    public void c() {
        nd.a("ADBrowserLogger", "ADBrowser onDidDisappear");
        co coVar = this.a;
        r0 r0Var = coVar.a.a;
        if (r0Var != null) {
            int[] iArr = r0Var.b;
            if (iArr.length > 0) {
                for (int i : iArr) {
                    coVar.e.a(i);
                }
            }
        }
    }

    public void d() {
        nd.a("ADBrowserLogger", "ADBrowser onDidLoad");
        co coVar = this.a;
        coVar.getClass();
        nd.a("ADBrowserLogger", "ADDirector 首帧时长 onADEnter广告准备展示时间 ：" + System.currentTimeMillis());
        coVar.c.f.a(coVar.a.e);
        coVar.c.g.a(coVar.a.f);
        r0 r0Var = coVar.a.a;
        if (r0Var != null) {
            int[] iArr = r0Var.c;
            if (iArr.length > 0) {
                for (int i : iArr) {
                    coVar.e.a(i);
                }
            }
        }
    }

    public void e() {
        nd.a("ADBrowserLogger", "ADBrowser onDidUnload");
        this.c.a.clear();
        co coVar = this.a;
        r0 r0Var = coVar.a.a;
        if (r0Var != null) {
            int[] iArr = r0Var.d;
            if (iArr.length > 0) {
                for (int i : iArr) {
                    coVar.e.a(i);
                }
            }
        }
        coVar.b();
        this.a = new co(this.d, this.e, this.f);
    }

    public void a(@Nullable kp kpVar) {
        if (kpVar != null) {
            this.d.j.add(kpVar);
        }
    }

    public void a() {
        nd.a("ADBrowserLogger", "ADBrowser onDestroy");
        this.d.j.clear();
        this.c.a.clear();
        this.a.b();
    }
}
