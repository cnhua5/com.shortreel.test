package com.chartboost.sdk.impl;

import androidx.annotation.VisibleForTesting;
import com.chartboost.sdk.impl.pc;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class oc implements pc.b {
    public JSONObject a;
    public final xc b;

    public oc(xc xcVar) {
        this.b = xcVar;
    }

    @Override // com.chartboost.sdk.impl.pc.b
    @VisibleForTesting
    public JSONObject a() {
        return this.a;
    }

    public void b() {
        this.b.b(new cd(this));
    }

    @Override // com.chartboost.sdk.impl.pc.b
    @VisibleForTesting
    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.b.b(new jd(this, hashSet, jSONObject, j));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.b.b(new gd(this, hashSet, jSONObject, j));
    }
}
