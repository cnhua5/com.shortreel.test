package com.bytedance.adsdk.ugeno.hm.kg;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.hm.bh;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class rb extends fxn {
    public rb(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
        super(gffVar, str, fxnVar);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.kg.fxn
    public void fxn() throws JSONException {
        Map<String, String> map = this.bh;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.bh.get("id");
        if (TextUtils.isEmpty(str)) {
            fxn(this.gff);
            return;
        }
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.gff;
        com.bytedance.adsdk.ugeno.kg.gff gffVarKg = gffVar.kg(gffVar);
        if (gffVarKg == null) {
            return;
        }
        fxn(gffVarKg.hm(str));
    }

    private void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar) throws JSONException {
        if (gffVar == null) {
            return;
        }
        for (String str : this.bh.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id")) {
                gffVar.fxn(str, this.bh.get(str));
            }
        }
        gffVar.fxn(this.bh.containsKey("width"), this.bh.containsKey("height"));
        gffVar.kg();
    }
}
