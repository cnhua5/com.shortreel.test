package com.bytedance.adsdk.ugeno.hm.kg;

import com.bytedance.adsdk.ugeno.hm.bh;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class kg extends fxn {
    private List<com.bytedance.adsdk.ugeno.hm.fxn.hm> jq;

    public kg(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
        super(gffVar, str, fxnVar);
        this.jq = new CopyOnWriteArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.hm.kg.fxn
    public void fxn() {
        com.bytedance.adsdk.ugeno.hm.fxn.gff gffVarFxn;
        Map<String, String> map = this.bh;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.bh.get("name");
        com.bytedance.adsdk.ugeno.hm.fxn.fxn fxnVarZk = this.gff.zk();
        if (fxnVarZk == null || (gffVarFxn = fxnVarZk.fxn(str)) == null) {
            return;
        }
        gffVarFxn.fxn(str);
    }
}
