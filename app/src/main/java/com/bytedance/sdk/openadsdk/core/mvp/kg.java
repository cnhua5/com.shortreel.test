package com.bytedance.sdk.openadsdk.core.mvp;

import com.bytedance.sdk.openadsdk.core.mvp.gff.fxn;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg extends gff {
    private long dgx;
    private long hie;

    public kg(int i, int i2, long j, long j2, fxn.EnumC0197fxn enumC0197fxn, fxn.kg kgVar, String str, List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list, List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list2, String str2) {
        super(i, i2, enumC0197fxn, kgVar, str, list, list2, str2);
        this.hie = j;
        this.dgx = j2;
        this.jq = "icon_click";
    }

    @Override // com.bytedance.sdk.openadsdk.core.mvp.gff
    public JSONObject fxn() throws JSONException {
        JSONObject jSONObjectFxn = super.fxn();
        if (jSONObjectFxn != null) {
            jSONObjectFxn.put("offset", this.hie);
            jSONObjectFxn.put("duration", this.dgx);
        }
        return jSONObjectFxn;
    }

    public static kg fxn(JSONObject jSONObject) {
        gff gffVarKg = gff.kg(jSONObject);
        if (gffVarKg == null) {
            return null;
        }
        return new kg(gffVarKg.fxn, gffVarKg.kg, jSONObject.optLong("offset", -1L), jSONObject.optLong("duration", -1L), gffVarKg.gff, gffVarKg.hm, gffVarKg.rb, gffVarKg.bh, gffVarKg.f20154sg, gffVarKg.tw);
    }
}
