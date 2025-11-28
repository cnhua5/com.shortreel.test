package com.bytedance.adsdk.ugeno.hm.hm;

import android.content.Context;
import android.util.Log;

/* loaded from: classes3.dex */
public class hm extends gff implements com.bytedance.adsdk.ugeno.hm.fxn.hm {
    private com.bytedance.adsdk.ugeno.hm.fxn.gff dgx;

    public hm(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.hm.gff
    public boolean fxn(Object... objArr) {
        com.bytedance.adsdk.ugeno.hm.fxn.fxn fxnVarZk = this.kg.zk();
        if (fxnVarZk == null) {
            return false;
        }
        com.bytedance.adsdk.ugeno.hm.fxn.gff gffVarFxn = fxnVarZk.fxn(this.bh);
        this.dgx = gffVarFxn;
        if (gffVarFxn != null) {
            gffVarFxn.fxn(this);
            return false;
        }
        fxnVarZk.fxn(this.bh, new com.bytedance.adsdk.ugeno.hm.fxn.kg());
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.hm.fxn.hm
    public void fxn(String str) {
        Log.d("UGBaseEventMonitor", "receive: ");
        this.fxn.fxn(this.kg, this.bh, this.gff.kg());
    }
}
