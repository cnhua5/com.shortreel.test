package com.bytedance.sdk.component.rb.rb;

/* loaded from: classes3.dex */
public class kg implements jq {
    private byte[] fxn;
    private com.bytedance.sdk.component.rb.bh kg;

    public kg(byte[] bArr, com.bytedance.sdk.component.rb.bh bhVar) {
        this.fxn = bArr;
        this.kg = bhVar;
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public void fxn(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        jq rbVar;
        int iMvp = gffVar.mvp();
        gffVar.fxn(this.fxn.length);
        if (iMvp == 2) {
            rbVar = com.bytedance.sdk.component.utils.bh.fxn(this.fxn) ? new rb(this.fxn, this.kg) : this.kg == null ? new dgx() : new tw(1001, "not image format", null);
        } else if (iMvp != 3) {
            boolean zKg = com.bytedance.sdk.component.utils.bh.kg(this.fxn);
            rbVar = (!zKg && com.bytedance.sdk.component.utils.bh.fxn(this.fxn)) ? new rb(this.fxn, this.kg) : new rlu(this.fxn, this.kg, zKg);
        } else {
            byte[] bArr = this.fxn;
            rbVar = new rlu(bArr, this.kg, com.bytedance.sdk.component.utils.bh.kg(bArr));
        }
        gffVar.fxn(rbVar);
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public String fxn() {
        return "image_type";
    }
}
