package com.bytedance.sdk.component.rb.rb;

/* loaded from: classes3.dex */
public class mvp extends fxn {
    @Override // com.bytedance.sdk.component.rb.rb.jq
    public void fxn(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        byte[] bArrFxn = gffVar.je().kg(gffVar.ud()).fxn(gffVar.jq());
        if (bArrFxn == null) {
            gffVar.fxn(new bh());
        } else {
            gffVar.fxn(new kg(bArrFxn, null));
        }
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public String fxn() {
        return "raw_cache";
    }
}
