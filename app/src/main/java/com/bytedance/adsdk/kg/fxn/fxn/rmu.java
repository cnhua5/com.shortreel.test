package com.bytedance.adsdk.kg.fxn.fxn;

import android.graphics.PointF;
import com.bytedance.adsdk.kg.fxn.kg.fxn;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class rmu implements ud, fxn.InterfaceC0131fxn {
    private final com.bytedance.adsdk.kg.jq fxn;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> gff;
    private com.bytedance.adsdk.kg.gff.kg.zu hm;
    private final String kg;

    public rmu(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.gff.kg.rlu rluVar) {
        this.fxn = jqVar;
        this.kg = rluVar.fxn();
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn = rluVar.kg().fxn();
        this.gff = fxnVarFxn;
        fxnVar.fxn(fxnVarFxn);
        fxnVarFxn.fxn(this);
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.gff
    public void fxn(List<gff> list, List<gff> list2) {
    }

    public com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> kg() {
        return this.gff;
    }

    private com.bytedance.adsdk.kg.gff.kg.zu kg(com.bytedance.adsdk.kg.gff.kg.zu zuVar) {
        List<com.bytedance.adsdk.kg.gff.fxn> listGff = zuVar.gff();
        boolean zKg = zuVar.kg();
        int size = listGff.size() - 1;
        int i = 0;
        while (size >= 0) {
            com.bytedance.adsdk.kg.gff.fxn fxnVar = listGff.get(size);
            com.bytedance.adsdk.kg.gff.fxn fxnVar2 = listGff.get(fxn(size - 1, listGff.size()));
            PointF pointFGff = (size != 0 || zKg) ? fxnVar2.gff() : zuVar.fxn();
            i = (((size != 0 || zKg) ? fxnVar2.kg() : pointFGff).equals(pointFGff) && fxnVar.fxn().equals(pointFGff) && !(!zuVar.kg() && size == 0 && size == listGff.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        com.bytedance.adsdk.kg.gff.kg.zu zuVar2 = this.hm;
        if (zuVar2 == null || zuVar2.gff().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new com.bytedance.adsdk.kg.gff.fxn());
            }
            this.hm = new com.bytedance.adsdk.kg.gff.kg.zu(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.hm.fxn(zKg);
        return this.hm;
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        this.fxn.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00a1  */
    @Override // com.bytedance.adsdk.kg.fxn.fxn.ud
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.adsdk.kg.gff.kg.zu fxn(com.bytedance.adsdk.kg.gff.kg.zu r19) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.kg.fxn.fxn.rmu.fxn(com.bytedance.adsdk.kg.gff.kg.zu):com.bytedance.adsdk.kg.gff.kg.zu");
    }

    private static int kg(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    private static int fxn(int i, int i2) {
        return i - (kg(i, i2) * i2);
    }
}
