package com.bytedance.sdk.component.rb.rb;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class bh extends fxn {
    private byte[] kg(com.bytedance.sdk.component.rb.gff.gff gffVar, String str) {
        com.bytedance.sdk.component.rb.gff gffVarGff = gffVar.je().gff(gffVar.ud());
        if (gffVarGff == null) {
            return null;
        }
        return gffVarGff.fxn((com.bytedance.sdk.component.rb.gff) str);
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public void fxn(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        String strJq = gffVar.jq();
        byte[] bArrFxn = (gffVar.dx() || gffVar.ud().jq()) ? fxn(gffVar, strJq) : kg(gffVar, strJq);
        if (bArrFxn == null) {
            gffVar.fxn(new dgx());
        } else {
            gffVar.fxn(new kg(bArrFxn, null));
            gffVar.je().kg(gffVar.ud()).fxn(strJq, bArrFxn);
        }
    }

    private byte[] fxn(com.bytedance.sdk.component.rb.gff.gff gffVar, String str) {
        gffVar.je().gff(gffVar.ud());
        Collection<com.bytedance.sdk.component.rb.gff> collectionGff = gffVar.je().gff();
        if (collectionGff == null) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.rb.gff> it = collectionGff.iterator();
        while (it.hasNext()) {
            byte[] bArrFxn = it.next().fxn((com.bytedance.sdk.component.rb.gff) str);
            if (bArrFxn != null) {
                return bArrFxn;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public String fxn() {
        return "disk_cache";
    }
}
