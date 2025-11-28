package com.bytedance.sdk.openadsdk.hm.fxn;

/* loaded from: classes4.dex */
class sg implements com.bytedance.sdk.component.bh.fxn.rb.gff {
    private final com.bytedance.sdk.component.sg.kg.kg fxn;

    public sg() {
        com.bytedance.sdk.component.sg.kg.kg kgVarGff = com.bytedance.sdk.openadsdk.je.kg.kg().gff().gff();
        this.fxn = kgVarGff;
        kgVarGff.fxn(7);
        kgVarGff.fxn("track_url");
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb.gff
    public void fxn(String str) {
        this.fxn.kg(str);
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb.gff
    public void fxn(String str, String str2) {
        this.fxn.kg(str, str2);
    }

    @Override // com.bytedance.sdk.component.bh.fxn.rb.gff
    public com.bytedance.sdk.component.bh.fxn.rb.hm fxn() {
        return new jq(this.fxn.fxn());
    }
}
