package com.bytedance.adsdk.ugeno.hm.hm;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes3.dex */
public class kg extends gff implements com.bytedance.adsdk.ugeno.fxn.kg {
    private String dgx;

    public kg(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.hm.gff
    public boolean fxn(Object... objArr) {
        com.bytedance.adsdk.ugeno.kg.gff gffVar;
        com.bytedance.adsdk.ugeno.kg.gff gffVarKg;
        com.bytedance.adsdk.ugeno.fxn.fxn fxnVarHie;
        Map<String, String> map = this.rb;
        if (map != null && map.size() > 0) {
            String str = this.rb.get("name");
            this.dgx = this.rb.get("state");
            if (!TextUtils.isEmpty(str) && (gffVarKg = (gffVar = this.kg).kg(gffVar)) != null && (fxnVarHie = gffVarKg.bh(str).hie(str)) != null) {
                fxnVarHie.fxn(this);
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg
    public void kg() {
        com.bytedance.adsdk.ugeno.hm.dgx dgxVar;
        if ((TextUtils.equals(this.dgx, "complete") || TextUtils.isEmpty(this.dgx)) && (dgxVar = this.fxn) != null) {
            dgxVar.fxn(this.kg, this.bh, this.gff.kg());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg
    public void fxn() {
        com.bytedance.adsdk.ugeno.hm.dgx dgxVar;
        if ((TextUtils.equals(this.dgx, "start") || TextUtils.isEmpty(this.dgx)) && (dgxVar = this.fxn) != null) {
            dgxVar.fxn(this.kg, this.bh, this.gff.kg());
        }
    }
}
