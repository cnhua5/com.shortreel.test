package com.bytedance.sdk.component.adexpress.dynamic.rb;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.rb.kg;
import com.bytedance.sdk.component.adexpress.kg.rlu;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class rb {
    public com.bytedance.sdk.component.adexpress.dynamic.hm.kg fxn;
    private com.bytedance.sdk.component.adexpress.dynamic.hm.tw gff;
    private fxn hm;
    protected kg kg;

    public static class fxn {
        float fxn;
        float gff;
        float kg;
    }

    public rb(double d, int i, double d2, String str, rlu rluVar) {
        this.kg = new kg(d, i, d2, str, rluVar);
    }

    public void fxn(fxn fxnVar) {
        this.hm = fxnVar;
    }

    public void fxn() {
        this.kg.fxn();
    }

    public void fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar, float f, float f2) {
        if (twVar != null) {
            this.gff = twVar;
        }
        com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar2 = this.gff;
        float fTw = twVar2.tw();
        float fJq = twVar2.jq();
        float f3 = TextUtils.equals(twVar2.hie().rb().mve(), "fixed") ? fJq : 65536.0f;
        this.kg.fxn();
        this.kg.gff(twVar2, fTw, f3);
        kg.gff gffVarFxn = this.kg.fxn(twVar2);
        com.bytedance.sdk.component.adexpress.dynamic.hm.kg kgVar = new com.bytedance.sdk.component.adexpress.dynamic.hm.kg();
        kgVar.fxn = f;
        kgVar.kg = f2;
        if (gffVarFxn != null) {
            fTw = gffVarFxn.fxn;
        }
        kgVar.gff = fTw;
        if (gffVarFxn != null) {
            fJq = gffVarFxn.kg;
        }
        kgVar.hm = fJq;
        kgVar.rb = "root";
        kgVar.jq = 1280.0f;
        kgVar.bh = twVar2;
        twVar2.gff(f);
        kgVar.bh.hm(kgVar.kg);
        kgVar.bh.rb(kgVar.gff);
        kgVar.bh.bh(kgVar.hm);
        com.bytedance.sdk.component.adexpress.dynamic.hm.kg kgVarFxn = fxn(kgVar, 0.0f);
        this.fxn = kgVarFxn;
        fxn(kgVarFxn);
    }

    public void fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.kg kgVar) {
        if (kgVar == null) {
            return;
        }
        kgVar.bh.hie().kg();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.hm.kg>> list = kgVar.f19973sg;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.hm.kg> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.hm.kg> it = list2.iterator();
                while (it.hasNext()) {
                    fxn(it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.sdk.component.adexpress.dynamic.hm.kg fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.kg r37, float r38) {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.rb.rb.fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.kg, float):com.bytedance.sdk.component.adexpress.dynamic.hm.kg");
    }

    private com.bytedance.sdk.component.adexpress.dynamic.hm.jq fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVar, kg.gff gffVar, kg.gff gffVar2) {
        float fIg = bhVar.ig();
        float fGs = bhVar.gs();
        float fMcr = bhVar.mcr();
        float fFa = bhVar.fa();
        boolean zZz = bhVar.zz();
        boolean zUws = bhVar.uws();
        boolean zQn = bhVar.qn();
        boolean zGaw = bhVar.gaw();
        if (!zZz) {
            if (zUws) {
                float f = this.hm.fxn;
                fIg = ((f != 0.0f ? Math.min(f, gffVar.fxn) : gffVar.fxn) - fMcr) - gffVar2.fxn;
            } else {
                fIg = 0.0f;
            }
        }
        if (!zQn) {
            if (zGaw) {
                float f2 = this.hm.kg;
                if (f2 == 0.0f) {
                    f2 = gffVar.kg;
                }
                fGs = (f2 - fFa) - gffVar2.kg;
            } else {
                fGs = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.hm.jq(fIg, fGs);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.hm.jq fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.kg kgVar, com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVar, float f, float f2) {
        float f3;
        float f4;
        float f5 = kgVar.fxn;
        float f6 = kgVar.kg;
        float fIg = bhVar.ig();
        float fGs = bhVar.gs();
        float fMcr = bhVar.mcr();
        float fFa = bhVar.fa();
        boolean zZz = bhVar.zz();
        boolean zUws = bhVar.uws();
        boolean zQn = bhVar.qn();
        boolean zGaw = bhVar.gaw();
        String strHb = bhVar.hb();
        float f7 = kgVar.gff;
        float f8 = kgVar.hm;
        if (TextUtils.equals(strHb, "0")) {
            if (zZz) {
                f5 = kgVar.fxn + fIg;
            } else if (zUws) {
                f5 = ((kgVar.fxn + f7) - fMcr) - f;
            }
            if (zQn) {
                f4 = kgVar.kg;
                f6 = f4 + fGs;
            } else if (zGaw) {
                f3 = kgVar.kg;
                f6 = ((f3 + f8) - fFa) - f2;
            }
        } else if (TextUtils.equals(strHb, "1")) {
            f5 = kgVar.fxn + ((f7 - f) / 2.0f);
            if (zQn) {
                f4 = kgVar.kg;
                f6 = f4 + fGs;
            } else if (zGaw) {
                f3 = kgVar.kg;
                f6 = ((f3 + f8) - fFa) - f2;
            }
        } else if (TextUtils.equals(strHb, "2")) {
            f6 = kgVar.kg + ((f8 - f2) / 2.0f);
            if (zZz) {
                f5 = kgVar.fxn + fIg;
            } else if (zUws) {
                f5 = ((kgVar.fxn + f7) - fMcr) - f;
            }
        } else if (TextUtils.equals(strHb, "3")) {
            f5 = kgVar.fxn + ((f7 - f) / 2.0f);
            f6 = kgVar.kg + ((f8 - f2) / 2.0f);
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.hm.jq(f5, f6);
    }
}
