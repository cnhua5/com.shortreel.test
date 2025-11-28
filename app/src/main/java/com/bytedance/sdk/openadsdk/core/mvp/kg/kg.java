package com.bytedance.sdk.openadsdk.core.mvp.kg;

import com.bytedance.sdk.openadsdk.core.mvp.kg.gff;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg extends gff implements Comparable<kg> {
    private final float fxn;

    public static class fxn {
        private final String fxn;
        private gff.EnumC0199gff gff = gff.EnumC0199gff.TRACKING_URL;
        private boolean hm = false;
        private final float kg;

        public fxn(String str, float f) {
            this.fxn = str;
            this.kg = f;
        }

        public kg fxn() {
            return new kg(this.kg, this.fxn, this.gff, Boolean.valueOf(this.hm));
        }
    }

    public boolean fxn(float f) {
        return this.fxn <= f && !rb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.mvp.kg.gff
    public void j_() {
        super.j_();
    }

    public JSONObject kg() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", gff());
        jSONObject.put("trackingFraction", this.fxn);
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }

    private kg(float f, String str, gff.EnumC0199gff enumC0199gff, Boolean bool) {
        super(str, enumC0199gff, bool);
        this.fxn = f;
    }

    @Override // java.lang.Comparable
    /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
    public int compareTo(kg kgVar) {
        if (kgVar == null) {
            return 1;
        }
        float f = this.fxn;
        float f2 = kgVar.fxn;
        if (f > f2) {
            return 1;
        }
        return f < f2 ? -1 : 0;
    }
}
