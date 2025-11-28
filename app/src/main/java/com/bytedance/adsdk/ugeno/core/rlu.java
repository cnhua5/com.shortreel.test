package com.bytedance.adsdk.ugeno.core;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class rlu {
    private com.bytedance.adsdk.ugeno.kg.gff fxn;
    private JSONObject gff;
    private rlu hm;
    private int kg;
    private rlu rb;

    public com.bytedance.adsdk.ugeno.kg.gff fxn() {
        return this.fxn;
    }

    public JSONObject gff() {
        return this.gff;
    }

    public rlu hm() {
        return this.hm;
    }

    public int kg() {
        return this.kg;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.fxn + ", mEventType=" + this.kg + ", mEvent=" + this.gff + AbstractJsonLexerKt.END_OBJ;
    }

    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        this.fxn = gffVar;
    }

    public void kg(rlu rluVar) {
        this.rb = rluVar;
    }

    public void fxn(int i) {
        this.kg = i;
    }

    public void fxn(JSONObject jSONObject) {
        this.gff = jSONObject;
    }

    public void fxn(rlu rluVar) {
        this.hm = rluVar;
    }
}
