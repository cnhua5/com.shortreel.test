package com.bytedance.sdk.openadsdk.core.dgx.rb.kg;

import android.content.Context;
import com.bytedance.adsdk.ugeno.hm.dgx;
import java.util.Map;

/* loaded from: classes4.dex */
public class gff extends com.bytedance.adsdk.ugeno.hm.hm.gff {
    private boolean dgx;

    public gff(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.hm.gff
    public boolean fxn(Object... objArr) {
        Map<String, String> map = this.rb;
        if (map == null || map.isEmpty()) {
            return false;
        }
        long jLongValue = ((Long) objArr[0]).longValue() / 1000;
        long jLongValue2 = ((Long) objArr[1]).longValue() / 1000;
        if (jLongValue <= 0) {
            this.dgx = false;
        }
        if (this.rb.containsKey("percent")) {
            float fFxn = com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("percent"), -1.0f);
            if (fFxn >= 0.0f && jLongValue >= (fFxn / 100.0f) * jLongValue2 && !this.dgx) {
                this.dgx = true;
                dgx dgxVar = this.fxn;
                if (dgxVar != null) {
                    dgxVar.fxn(this.kg, this.bh, this.gff.kg());
                }
            }
        } else if (jLongValue >= com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("interval"), -1) && !this.dgx) {
            this.dgx = true;
            dgx dgxVar2 = this.fxn;
            if (dgxVar2 != null) {
                dgxVar2.fxn(this.kg, this.bh, this.gff.kg());
            }
        }
        return true;
    }
}
