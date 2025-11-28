package com.bytedance.sdk.component.rb.hm.kg;

import android.text.TextUtils;
import com.bytedance.sdk.component.rb.ud;
import com.bytedance.sdk.component.utils.xdg;

/* loaded from: classes3.dex */
public class kg implements bh {
    @Override // com.bytedance.sdk.component.rb.hm.kg.bh
    public boolean fxn(com.bytedance.sdk.component.rb.hm.gff.gff gffVar, ud udVar, com.bytedance.sdk.component.rb.hm.gff.fxn fxnVar) {
        if (TextUtils.isEmpty(gffVar.hie())) {
            String strFxn = fxn(gffVar);
            gffVar.kg(strFxn);
            gffVar.fxn(strFxn);
        }
        gffVar.fxn();
        return true;
    }

    @Override // com.bytedance.sdk.component.rb.hm.kg.bh
    public String fxn() {
        return "generate_key";
    }

    private String fxn(com.bytedance.sdk.component.rb.hm.gff.gff gffVar) {
        return xdg.fxn(gffVar.fxn());
    }
}
