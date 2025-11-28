package com.bytedance.sdk.component.rb.hm.kg;

import com.bytedance.sdk.component.rb.je;
import com.bytedance.sdk.component.rb.ud;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class gff implements bh {
    private void kg(final com.bytedance.sdk.component.rb.kg kgVar, final com.bytedance.sdk.component.rb.hm.gff.bh bhVar, final String str, final byte[] bArr) {
        if (kgVar == null || !kgVar.sg()) {
            return;
        }
        bhVar.tw().submit(new Runnable() { // from class: com.bytedance.sdk.component.rb.hm.kg.gff.1
            @Override // java.lang.Runnable
            public void run() {
                bhVar.gff(kgVar).fxn(str, bArr);
            }
        });
    }

    @Override // com.bytedance.sdk.component.rb.hm.kg.bh
    public boolean fxn(com.bytedance.sdk.component.rb.hm.gff.gff gffVar, ud udVar, com.bytedance.sdk.component.rb.hm.gff.fxn fxnVar) {
        com.bytedance.sdk.component.rb.kg kgVarJe = gffVar.je();
        com.bytedance.sdk.component.rb.hm.gff.bh bhVarRmu = gffVar.rmu();
        if (kgVarJe != null && bhVarRmu != null) {
            if (kgVarJe.bh()) {
                if (udVar != null) {
                    udVar.fxn("data_cache", gffVar);
                }
                je jeVarKg = bhVarRmu.kg(kgVarJe);
                bArrFxn = jeVarKg != null ? jeVarKg.fxn(gffVar.jq()) : null;
                if (udVar != null) {
                    udVar.kg("data_cache", gffVar);
                }
                gffVar.jq();
                gffVar.fxn();
            }
            if (kgVarJe.sg() && bArrFxn == null) {
                if (udVar != null) {
                    udVar.fxn("disk_cache", gffVar);
                }
                byte[] bArrFxn = fxn(kgVarJe, bhVarRmu, gffVar.jq());
                if (bArrFxn != null) {
                    fxn(gffVar.je(), bhVarRmu, gffVar.jq(), bArrFxn);
                }
                if (udVar != null) {
                    udVar.kg("disk_cache", gffVar);
                }
                gffVar.jq();
                gffVar.fxn();
                bArrFxn = bArrFxn;
            }
        }
        if (bhVarRmu != null && bArrFxn == null) {
            if (udVar != null) {
                udVar.fxn("net_request", gffVar);
            }
            bArrFxn = fxn(bhVarRmu, gffVar, fxnVar);
            gffVar.jq();
            gffVar.fxn();
            if (udVar != null) {
                udVar.kg("net_request", gffVar);
            }
        }
        if (bArrFxn != null) {
            gffVar.fxn(bArrFxn);
            return true;
        }
        gffVar.jq();
        gffVar.fxn();
        return false;
    }

    @Override // com.bytedance.sdk.component.rb.hm.kg.bh
    public String fxn() {
        return "data_intercept";
    }

    private byte[] fxn(com.bytedance.sdk.component.rb.hm.gff.bh bhVar, com.bytedance.sdk.component.rb.hm.gff.gff gffVar, com.bytedance.sdk.component.rb.hm.gff.fxn fxnVar) {
        com.bytedance.sdk.component.rb.hm hmVarHm = bhVar.hm();
        gffVar.fxn(false);
        try {
            com.bytedance.sdk.component.rb.bh bhVarFxn = hmVarHm.fxn(new com.bytedance.sdk.component.rb.kg.kg(gffVar.fxn(), false, false, gffVar.ud()));
            if (bhVarFxn == null) {
                fxnVar.fxn(1004, "call is empty", new Exception("call is empty"));
                return null;
            }
            int iKg = bhVarFxn.kg();
            if (iKg == 200) {
                byte[] bArr = (byte[]) bhVarFxn.gff();
                if (bArr == null) {
                    fxnVar.fxn(iKg, bhVarFxn.hm(), new Exception("net data is empty"));
                    return null;
                }
                fxn(gffVar.je(), bhVar, gffVar.jq(), bArr);
                kg(gffVar.je(), bhVar, gffVar.jq(), bArr);
                return bArr;
            }
            Object objGff = bhVarFxn.gff();
            fxnVar.fxn(iKg, bhVarFxn.hm(), objGff instanceof Throwable ? (Throwable) objGff : null);
            return null;
        } catch (Throwable th) {
            fxnVar.fxn(1004, "net request failed!", th);
            return null;
        }
    }

    private byte[] fxn(com.bytedance.sdk.component.rb.kg kgVar, com.bytedance.sdk.component.rb.hm.gff.bh bhVar, String str) {
        bhVar.gff(kgVar);
        Collection<com.bytedance.sdk.component.rb.gff> collectionGff = bhVar.gff();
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

    private void fxn(com.bytedance.sdk.component.rb.kg kgVar, com.bytedance.sdk.component.rb.hm.gff.bh bhVar, String str, byte[] bArr) {
        if (kgVar == null || !kgVar.bh()) {
            return;
        }
        bhVar.kg(kgVar).fxn(str, bArr);
    }
}
