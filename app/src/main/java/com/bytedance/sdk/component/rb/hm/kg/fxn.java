package com.bytedance.sdk.component.rb.hm.kg;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.rb.ud;

/* loaded from: classes3.dex */
public class fxn<T> implements bh {
    @Override // com.bytedance.sdk.component.rb.hm.kg.bh
    public boolean fxn(com.bytedance.sdk.component.rb.hm.gff.gff gffVar, ud udVar, com.bytedance.sdk.component.rb.hm.gff.fxn fxnVar) {
        Bitmap bitmapFxn;
        String strHie = gffVar.hie();
        gffVar.fxn();
        com.bytedance.sdk.component.rb.kg kgVarJe = gffVar.je();
        com.bytedance.sdk.component.rb.hm.gff.bh bhVarRmu = gffVar.rmu();
        if (kgVarJe == null || bhVarRmu == null || !kgVarJe.rb() || !fxn(gffVar) || (bitmapFxn = bhVarRmu.fxn(kgVarJe).fxn(strHie)) == null) {
            return true;
        }
        gffVar.fxn();
        fxnVar.fxn(new com.bytedance.sdk.component.rb.hm.gff.hm().fxn(gffVar, bitmapFxn, null, false));
        return false;
    }

    private boolean fxn(com.bytedance.sdk.component.rb.hm.gff.gff gffVar) {
        int iMvp = gffVar.mvp();
        return iMvp == 1 || iMvp == 2;
    }

    @Override // com.bytedance.sdk.component.rb.hm.kg.bh
    public String fxn() {
        return "bitmap_cache";
    }
}
