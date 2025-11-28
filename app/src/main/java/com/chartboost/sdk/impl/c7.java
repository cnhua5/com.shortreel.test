package com.chartboost.sdk.impl;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class c7 {
    public final zb a;

    public c7(zb zbVar) {
        this.a = zbVar;
    }

    public void a(x6 x6Var) throws JSONException {
        ld.a(x6Var, "InteractionType is null");
        ld.a(this.a);
        JSONObject jSONObject = new JSONObject();
        vc.a(jSONObject, "interactionType", x6Var);
        this.a.f().a("adUserInteraction", jSONObject);
    }

    public void b() {
        ld.a(this.a);
        this.a.f().a("bufferStart");
    }

    public void c() {
        ld.a(this.a);
        this.a.f().a("complete");
    }

    public void d() {
        ld.a(this.a);
        this.a.f().a("firstQuartile");
    }

    public void e() {
        ld.a(this.a);
        this.a.f().a("midpoint");
    }

    public void f() {
        ld.a(this.a);
        this.a.f().a("pause");
    }

    public void g() {
        ld.a(this.a);
        this.a.f().a("resume");
    }

    public void h() {
        ld.a(this.a);
        this.a.f().a("skipped");
    }

    public void i() {
        ld.a(this.a);
        this.a.f().a("thirdQuartile");
    }

    public void a() {
        ld.a(this.a);
        this.a.f().a("bufferFinish");
    }

    public final void b(float f) {
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
    }

    public void c(float f) throws JSONException {
        b(f);
        ld.a(this.a);
        JSONObject jSONObject = new JSONObject();
        vc.a(jSONObject, "mediaPlayerVolume", Float.valueOf(f));
        vc.a(jSONObject, "deviceVolume", Float.valueOf(pd.c().b()));
        this.a.f().a("volumeChange", jSONObject);
    }

    public final void a(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Invalid Media duration");
        }
    }

    public static c7 a(p pVar) {
        zb zbVar = (zb) pVar;
        ld.a(pVar, "AdSession is null");
        ld.f(zbVar);
        ld.c(zbVar);
        ld.b(zbVar);
        ld.h(zbVar);
        c7 c7Var = new c7(zbVar);
        zbVar.f().a(c7Var);
        return c7Var;
    }

    public void a(g8 g8Var) throws JSONException {
        ld.a(g8Var, "PlayerState is null");
        ld.a(this.a);
        JSONObject jSONObject = new JSONObject();
        vc.a(jSONObject, "state", g8Var);
        this.a.f().a("playerStateChange", jSONObject);
    }

    public void a(float f, float f2) throws JSONException {
        a(f);
        b(f2);
        ld.a(this.a);
        JSONObject jSONObject = new JSONObject();
        vc.a(jSONObject, "duration", Float.valueOf(f));
        vc.a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        vc.a(jSONObject, "deviceVolume", Float.valueOf(pd.c().b()));
        this.a.f().a("start", jSONObject);
    }
}
