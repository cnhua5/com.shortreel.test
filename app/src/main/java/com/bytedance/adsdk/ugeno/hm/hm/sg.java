package com.bytedance.adsdk.ugeno.hm.hm;

import android.content.Context;
import java.util.Map;

/* loaded from: classes3.dex */
public class sg extends gff {
    public sg(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.hm.gff
    public boolean fxn(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iFxn = com.bytedance.adsdk.ugeno.sg.gff.fxn(String.valueOf(objArr[0]), 0);
            Map<String, String> map = this.rb;
            if (map == null || map.isEmpty() || iFxn == com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("type"), 0)) {
                this.fxn.fxn(this.kg, this.bh, this.gff.kg());
            }
        }
        return false;
    }
}
