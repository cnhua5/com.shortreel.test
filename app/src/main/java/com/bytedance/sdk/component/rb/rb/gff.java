package com.bytedance.sdk.component.rb.rb;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public class gff extends fxn {
    @Override // com.bytedance.sdk.component.rb.rb.jq
    public void fxn(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        if (TextUtils.isEmpty(gffVar.hie())) {
            com.bytedance.sdk.component.rb.mvp mvpVarBh = gffVar.je().bh();
            gffVar.kg(mvpVarBh.fxn(gffVar));
            gffVar.fxn(mvpVarBh.kg(gffVar));
        }
        gffVar.fxn(new sg());
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public String fxn() {
        return "generate_key";
    }
}
