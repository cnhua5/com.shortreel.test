package com.bytedance.sdk.component.rb.rb;

/* loaded from: classes3.dex */
public class dgx extends fxn {

    /* renamed from: com.bytedance.sdk.component.rb.rb.dgx$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ com.bytedance.sdk.component.rb.kg fxn;
        final /* synthetic */ com.bytedance.sdk.component.rb.gff.gff gff;
        final /* synthetic */ String hm;
        final /* synthetic */ com.bytedance.sdk.component.rb.gff.bh kg;
        final /* synthetic */ byte[] rb;

        public AnonymousClass1(com.bytedance.sdk.component.rb.kg kgVar, com.bytedance.sdk.component.rb.gff.bh bhVar, com.bytedance.sdk.component.rb.gff.gff gffVar, String str, byte[] bArr) {
            kgVar = kgVar;
            bhVar = bhVar;
            gffVar = gffVar;
            str = str;
            bArr = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (kgVar.sg()) {
                bhVar.gff(gffVar.ud()).fxn(str, bArr);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // com.bytedance.sdk.component.rb.rb.jq
    public void fxn(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        com.bytedance.sdk.component.rb.gff.gff gffVar2;
        com.bytedance.sdk.component.rb.gff.bh bhVarJe = gffVar.je();
        com.bytedance.sdk.component.rb.hm hmVarHm = bhVarJe.hm();
        gffVar.fxn(false);
        try {
            com.bytedance.sdk.component.rb.bh bhVarFxn = hmVarHm.fxn(new com.bytedance.sdk.component.rb.kg.kg(gffVar.fxn(), gffVar.rlu(), gffVar.zu(), gffVar.ums()));
            int iKg = bhVarFxn.kg();
            gffVar.fxn(bhVarFxn.fxn());
            gffVar2 = 200;
            try {
                if (bhVarFxn.kg() != 200) {
                    String.valueOf(bhVarFxn);
                    Object objGff = bhVarFxn.gff();
                    fxn(iKg, bhVarFxn.hm(), objGff instanceof Throwable ? (Throwable) objGff : null, gffVar);
                    return;
                }
                byte[] bArr = (byte[]) bhVarFxn.gff();
                gffVar.fxn(new kg(bArr, bhVarFxn));
                String strJq = gffVar.jq();
                com.bytedance.sdk.component.rb.kg kgVarUd = gffVar.ud();
                if (kgVarUd.rb()) {
                    bhVarJe.kg(gffVar.ud()).fxn(strJq, bArr);
                }
                com.bytedance.sdk.component.rb.gff.gff gffVar3 = gffVar;
                try {
                    bhVarJe.sg().submit(new Runnable() { // from class: com.bytedance.sdk.component.rb.rb.dgx.1
                        final /* synthetic */ com.bytedance.sdk.component.rb.kg fxn;
                        final /* synthetic */ com.bytedance.sdk.component.rb.gff.gff gff;
                        final /* synthetic */ String hm;
                        final /* synthetic */ com.bytedance.sdk.component.rb.gff.bh kg;
                        final /* synthetic */ byte[] rb;

                        public AnonymousClass1(com.bytedance.sdk.component.rb.kg kgVarUd2, com.bytedance.sdk.component.rb.gff.bh bhVarJe2, com.bytedance.sdk.component.rb.gff.gff gffVar32, String strJq2, byte[] bArr2) {
                            kgVar = kgVarUd2;
                            bhVar = bhVarJe2;
                            gffVar = gffVar32;
                            str = strJq2;
                            bArr = bArr2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (kgVar.sg()) {
                                bhVar.gff(gffVar.ud()).fxn(str, bArr);
                            }
                        }
                    });
                } catch (Throwable th) {
                    th = th;
                    gffVar2 = gffVar32;
                    fxn(1004, "net request failed!", th, gffVar2);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            gffVar2 = gffVar;
        }
    }

    private void fxn(int i, String str, Throwable th, com.bytedance.sdk.component.rb.gff.gff gffVar) {
        gffVar.fxn(new tw(i, str, th));
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public String fxn() {
        return "net_request";
    }
}
