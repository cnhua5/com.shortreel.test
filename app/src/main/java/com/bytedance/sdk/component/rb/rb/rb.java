package com.bytedance.sdk.component.rb.rb;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public class rb extends fxn {
    private byte[] fxn;
    private com.bytedance.sdk.component.rb.bh kg;

    public rb(byte[] bArr, com.bytedance.sdk.component.rb.bh bhVar) {
        this.fxn = bArr;
        this.kg = bhVar;
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public void fxn(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        com.bytedance.sdk.component.rb.gff.bh bhVarJe = gffVar.je();
        com.bytedance.sdk.component.rb.gff.kg.fxn fxnVarFxn = bhVarJe.fxn(gffVar);
        try {
            gffVar.ums();
            Bitmap bitmapFxn = fxnVarFxn.fxn(this.fxn);
            if (bitmapFxn == null) {
                fxn(1002, "decode failed bitmap null", null, gffVar);
                return;
            }
            gffVar.fxn(new rlu(bitmapFxn, this.kg, false));
            bhVarJe.fxn(gffVar.ud()).fxn(gffVar.hie(), bitmapFxn);
        } catch (Throwable th) {
            fxn(1002, "decode failed:" + th.getMessage(), th, gffVar);
        }
    }

    private void fxn(int i, String str, Throwable th, com.bytedance.sdk.component.rb.gff.gff gffVar) {
        if (this.kg == null) {
            gffVar.fxn(new dgx());
        } else {
            gffVar.fxn(new tw(i, str, th));
        }
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public String fxn() {
        return "decode";
    }
}
