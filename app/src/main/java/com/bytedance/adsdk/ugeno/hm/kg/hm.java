package com.bytedance.adsdk.ugeno.hm.kg;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.hm.bh;
import java.util.Map;

/* loaded from: classes3.dex */
public class hm extends fxn {

    /* renamed from: com.bytedance.adsdk.ugeno.hm.kg.hm$1 */
    public class AnonymousClass1 implements com.bytedance.adsdk.ugeno.fxn.kg {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.adsdk.ugeno.fxn.kg
        public void fxn() {
        }

        @Override // com.bytedance.adsdk.ugeno.fxn.kg
        public void kg() {
            hm.this.gff();
        }
    }

    public hm(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
        super(gffVar, str, fxnVar);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.kg.fxn
    public void fxn() {
        com.bytedance.adsdk.ugeno.kg.gff gffVar;
        com.bytedance.adsdk.ugeno.kg.gff gffVarKg;
        com.bytedance.adsdk.ugeno.fxn.fxn fxnVarHie;
        Map<String, String> map = this.bh;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.bh.get("name");
        if (TextUtils.isEmpty(str) || (gffVarKg = (gffVar = this.gff).kg(gffVar)) == null || (fxnVarHie = gffVarKg.bh(str).hie(str)) == null) {
            return;
        }
        fxnVarHie.kg();
        fxnVarHie.fxn(new com.bytedance.adsdk.ugeno.fxn.kg() { // from class: com.bytedance.adsdk.ugeno.hm.kg.hm.1
            public AnonymousClass1() {
            }

            @Override // com.bytedance.adsdk.ugeno.fxn.kg
            public void fxn() {
            }

            @Override // com.bytedance.adsdk.ugeno.fxn.kg
            public void kg() {
                hm.this.gff();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.hm.kg.fxn
    public void kg() {
    }
}
