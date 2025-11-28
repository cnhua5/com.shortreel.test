package com.bytedance.sdk.component.rb.rb;

/* loaded from: classes3.dex */
public class hm extends fxn {
    @Override // com.bytedance.sdk.component.rb.rb.jq
    public void fxn(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        com.bytedance.sdk.component.rb.kg kgVarUd = gffVar.ud();
        if (kgVarUd != null) {
            if (kgVarUd.rb()) {
                gffVar.fxn(new hie());
                return;
            } else if (kgVarUd.sg()) {
                gffVar.fxn(new bh());
                return;
            }
        }
        gffVar.fxn(new dgx());
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public String fxn() {
        return "cache_policy";
    }
}
