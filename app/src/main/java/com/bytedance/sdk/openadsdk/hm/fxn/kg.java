package com.bytedance.sdk.openadsdk.hm.fxn;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {
    public int hm;
    public AtomicInteger fxn = new AtomicInteger(0);
    public AtomicInteger kg = new AtomicInteger(0);
    public AtomicLong gff = new AtomicLong(0);
    public AtomicInteger rb = new AtomicInteger(0);
    public Map<Integer, Integer> bh = new HashMap();

    /* renamed from: sg, reason: collision with root package name */
    public AtomicBoolean f20195sg = new AtomicBoolean(false);

    public kg(int i) {
        this.hm = i;
    }

    public JSONObject fxn() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.fxn.get());
            jSONObject.put("fail", this.kg.get());
            jSONObject.put("type", this.hm);
            jSONObject.put("duration", this.gff.get() / this.fxn.get());
            JSONObject jSONObject2 = new JSONObject();
            if (this.bh.size() > 0) {
                for (Map.Entry<Integer, Integer> entry : this.bh.entrySet()) {
                    jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            jSONObject.put("fail_error_code", jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject kg() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.fxn.get());
            jSONObject.put("fail", this.kg.get());
            jSONObject.put("type", this.hm);
            jSONObject.put("time", this.rb.get());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
