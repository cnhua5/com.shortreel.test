package com.bytedance.adsdk.ugeno.hm;

import com.bytedance.adsdk.ugeno.hm.bh;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class rb implements gff {
    @Override // com.bytedance.adsdk.ugeno.hm.gff
    public List<kg> fxn() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kg("update") { // from class: com.bytedance.adsdk.ugeno.hm.rb.1
            @Override // com.bytedance.adsdk.ugeno.hm.kg
            public com.bytedance.adsdk.ugeno.hm.kg.fxn fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
                return new com.bytedance.adsdk.ugeno.hm.kg.rb(gffVar, str, fxnVar);
            }
        });
        arrayList.add(new kg("emit") { // from class: com.bytedance.adsdk.ugeno.hm.rb.2
            @Override // com.bytedance.adsdk.ugeno.hm.kg
            public com.bytedance.adsdk.ugeno.hm.kg.fxn fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
                return new com.bytedance.adsdk.ugeno.hm.kg.kg(gffVar, str, fxnVar);
            }
        });
        arrayList.add(new kg("startAnimate") { // from class: com.bytedance.adsdk.ugeno.hm.rb.3
            @Override // com.bytedance.adsdk.ugeno.hm.kg
            public com.bytedance.adsdk.ugeno.hm.kg.fxn fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
                return new com.bytedance.adsdk.ugeno.hm.kg.hm(gffVar, str, fxnVar);
            }
        });
        return arrayList;
    }
}
