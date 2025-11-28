package com.bytedance.adsdk.kg.fxn.fxn;

import android.graphics.Path;
import com.bytedance.adsdk.kg.fxn.kg.fxn;

/* loaded from: classes3.dex */
public class je implements rlu, fxn.InterfaceC0131fxn {
    private boolean bh;
    private final boolean gff;
    private final com.bytedance.adsdk.kg.jq hm;
    private final String kg;
    private final com.bytedance.adsdk.kg.fxn.kg.rlu rb;
    private final Path fxn = new Path();

    /* renamed from: sg */
    private final kg f19874sg = new kg();

    public je(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.gff.kg.rmu rmuVar) {
        this.kg = rmuVar.fxn();
        this.gff = rmuVar.gff();
        this.hm = jqVar;
        com.bytedance.adsdk.kg.fxn.kg.rlu rluVarFxn = rmuVar.kg().fxn();
        this.rb = rluVarFxn;
        fxnVar.fxn(rluVarFxn);
        rluVarFxn.fxn(this);
    }

    private void kg() {
        this.bh = false;
        this.hm.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        kg();
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rlu
    public Path hm() {
        if (this.bh) {
            return this.fxn;
        }
        this.fxn.reset();
        if (this.gff) {
            this.bh = true;
            return this.fxn;
        }
        Path pathSg = this.rb.sg();
        if (pathSg == null) {
            return this.fxn;
        }
        this.fxn.set(pathSg);
        this.fxn.setFillType(Path.FillType.EVEN_ODD);
        this.f19874sg.fxn(this.fxn);
        this.bh = true;
        return this.fxn;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0026  */
    @Override // com.bytedance.adsdk.kg.fxn.fxn.gff
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(java.util.List<com.bytedance.adsdk.kg.fxn.fxn.gff> r6, java.util.List<com.bytedance.adsdk.kg.fxn.fxn.gff> r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            int r1 = r6.size()
            if (r0 >= r1) goto L39
            java.lang.Object r1 = r6.get(r0)
            com.bytedance.adsdk.kg.fxn.fxn.gff r1 = (com.bytedance.adsdk.kg.fxn.fxn.gff) r1
            boolean r2 = r1 instanceof com.bytedance.adsdk.kg.fxn.fxn.ums
            if (r2 == 0) goto L26
            r2 = r1
            com.bytedance.adsdk.kg.fxn.fxn.ums r2 = (com.bytedance.adsdk.kg.fxn.fxn.ums) r2
            com.bytedance.adsdk.kg.gff.kg.ud$fxn r3 = r2.kg()
            com.bytedance.adsdk.kg.gff.kg.ud$fxn r4 = com.bytedance.adsdk.kg.gff.kg.ud.fxn.SIMULTANEOUSLY
            if (r3 != r4) goto L26
            com.bytedance.adsdk.kg.fxn.fxn.kg r1 = r5.f19874sg
            r1.fxn(r2)
            r2.fxn(r5)
            goto L36
        L26:
            boolean r2 = r1 instanceof com.bytedance.adsdk.kg.fxn.fxn.ud
            if (r2 == 0) goto L36
            if (r7 != 0) goto L31
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L31:
            com.bytedance.adsdk.kg.fxn.fxn.ud r1 = (com.bytedance.adsdk.kg.fxn.fxn.ud) r1
            r7.add(r1)
        L36:
            int r0 = r0 + 1
            goto L2
        L39:
            com.bytedance.adsdk.kg.fxn.kg.rlu r6 = r5.rb
            r6.fxn(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.kg.fxn.fxn.je.fxn(java.util.List, java.util.List):void");
    }
}
