package com.bytedance.adsdk.ugeno.fxn.fxn;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class fxn {
    protected JSONObject fxn;
    private String gff;
    protected com.bytedance.adsdk.ugeno.kg.gff kg;

    /* renamed from: com.bytedance.adsdk.ugeno.fxn.fxn.fxn$fxn, reason: collision with other inner class name */
    public static class C0135fxn {
        public static fxn fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, JSONObject jSONObject) {
            if (gffVar == null || jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("type");
            strOptString.getClass();
            switch (strOptString) {
                case "stretch":
                    return new rb(gffVar, jSONObject);
                case "ripple":
                    return new kg(gffVar, jSONObject);
                case "rub_in":
                    return new gff(gffVar, jSONObject);
                case "shine":
                    return new hm(gffVar, jSONObject);
                default:
                    return null;
            }
        }
    }

    public fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, JSONObject jSONObject) {
        this.fxn = jSONObject;
        this.kg = gffVar;
        fxn();
    }

    public void fxn() {
        this.gff = this.fxn.optString("type");
        kg();
    }

    public abstract void fxn(int i, int i2);

    public abstract void fxn(Canvas canvas);

    public abstract List<PropertyValuesHolder> gff();

    public String hm() {
        return this.gff;
    }

    public abstract void kg();

    public abstract void kg(Canvas canvas);
}
