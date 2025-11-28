package com.chartboost.sdk.impl;

import com.thinkup.expressad.advanced.js.NativeAdvancedJsUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class cb {
    public final boolean a;
    public final Float b;
    public final boolean c;
    public final i8 d;

    public cb(boolean z, Float f, boolean z2, i8 i8Var) {
        this.a = z;
        this.b = f;
        this.c = z2;
        this.d = i8Var;
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.a);
            if (this.a) {
                jSONObject.put("skipOffset", this.b);
            }
            jSONObject.put(NativeAdvancedJsUtils.mn, this.c);
            jSONObject.put(com.thinkup.expressad.foundation.on.on.o.m.nom, this.d);
            return jSONObject;
        } catch (JSONException e) {
            bd.a("VastProperties: JSON error", e);
            return jSONObject;
        }
    }

    public static cb a(boolean z, i8 i8Var) {
        ld.a(i8Var, "Position is null");
        return new cb(false, null, z, i8Var);
    }

    public static cb a(float f, boolean z, i8 i8Var) {
        ld.a(i8Var, "Position is null");
        return new cb(true, Float.valueOf(f), z, i8Var);
    }
}
