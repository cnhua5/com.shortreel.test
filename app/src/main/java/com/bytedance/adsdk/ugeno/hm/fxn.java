package com.bytedance.adsdk.ugeno.hm;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class fxn implements tw {
    @Override // com.bytedance.adsdk.ugeno.hm.tw
    public List<sg> fxn() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new sg("slide") { // from class: com.bytedance.adsdk.ugeno.hm.fxn.1
            @Override // com.bytedance.adsdk.ugeno.hm.sg
            public com.bytedance.adsdk.ugeno.hm.hm.gff fxn(Context context) {
                return new com.bytedance.adsdk.ugeno.hm.hm.rb(context);
            }
        });
        arrayList.add(new sg("tap") { // from class: com.bytedance.adsdk.ugeno.hm.fxn.2
            @Override // com.bytedance.adsdk.ugeno.hm.sg
            public com.bytedance.adsdk.ugeno.hm.hm.gff fxn(Context context) {
                return new com.bytedance.adsdk.ugeno.hm.hm.jq(context);
            }
        });
        arrayList.add(new sg("timer") { // from class: com.bytedance.adsdk.ugeno.hm.fxn.3
            @Override // com.bytedance.adsdk.ugeno.hm.sg
            public com.bytedance.adsdk.ugeno.hm.hm.gff fxn(Context context) {
                return new com.bytedance.adsdk.ugeno.hm.hm.hie(context);
            }
        });
        arrayList.add(new sg("touchStart") { // from class: com.bytedance.adsdk.ugeno.hm.fxn.4
            @Override // com.bytedance.adsdk.ugeno.hm.sg
            public com.bytedance.adsdk.ugeno.hm.hm.gff fxn(Context context) {
                return new com.bytedance.adsdk.ugeno.hm.hm.mvp(context);
            }
        });
        arrayList.add(new sg("touchEnd") { // from class: com.bytedance.adsdk.ugeno.hm.fxn.5
            @Override // com.bytedance.adsdk.ugeno.hm.sg
            public com.bytedance.adsdk.ugeno.hm.hm.gff fxn(Context context) {
                return new com.bytedance.adsdk.ugeno.hm.hm.dgx(context);
            }
        });
        arrayList.add(new sg("animateState") { // from class: com.bytedance.adsdk.ugeno.hm.fxn.6
            @Override // com.bytedance.adsdk.ugeno.hm.sg
            public com.bytedance.adsdk.ugeno.hm.hm.gff fxn(Context context) {
                return new com.bytedance.adsdk.ugeno.hm.hm.kg(context);
            }
        });
        return arrayList;
    }
}
