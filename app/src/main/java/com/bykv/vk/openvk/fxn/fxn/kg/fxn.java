package com.bykv.vk.openvk.fxn.fxn.kg;

import com.bykv.vk.openvk.fxn.fxn.fxn.fxn.kg;
import com.thinkup.expressad.foundation.on.o.om;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class fxn {
    public static int fxn = 10;
    public static int gff = 10;
    public static int hm = 10;
    public static int kg = 10;
    private static kg rb;

    public static void fxn(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            fxn = jSONObject.optInt(om.om, 10);
            kg = jSONObject.optInt("reward", 10);
            gff = jSONObject.optInt("brand", 10);
            int iOptInt = jSONObject.optInt("other", 10);
            hm = iOptInt;
            if (fxn < 0) {
                fxn = 10;
            }
            if (kg < 0) {
                kg = 10;
            }
            if (gff < 0) {
                gff = 10;
            }
            if (iOptInt < 0) {
                hm = 10;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static int gff() {
        return kg;
    }

    public static int hm() {
        return gff;
    }

    public static int kg() {
        return fxn;
    }

    public static int rb() {
        return hm;
    }

    public static void fxn(kg kgVar) {
        rb = kgVar;
    }

    public static void fxn() {
        kg kgVar = rb;
        if (kgVar != null) {
            kgVar.hm();
        }
    }
}
