package com.bytedance.sdk.openadsdk.core.kg;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.rmu.gff;
import com.bytedance.sdk.openadsdk.rmu.hm;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.vungle.ads.internal.Constants;

/* loaded from: classes4.dex */
public class fxn implements iwp.fxn {
    private final iwp.fxn fxn;
    private final boolean gff;
    private final AdSlot kg;

    public fxn(iwp.fxn fxnVar, AdSlot adSlot, boolean z) {
        this.fxn = fxnVar;
        this.kg = adSlot;
        this.gff = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
    public void fxn(final int i, final String str) {
        AdSlot adSlot;
        if (this.fxn != null) {
            if (yws.bh() || !((adSlot = this.kg) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.ums.fxn.fxn("getads_callback_async", 0) != 1)) {
                this.fxn.fxn(i, str);
            } else {
                yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.kg.fxn.1
                    @Override // java.lang.Runnable
                    public void run() {
                        fxn.this.fxn.fxn(i, str);
                    }
                });
            }
            if (!this.gff || this.kg == null) {
                return;
            }
            gff.gff(new hm() { // from class: com.bytedance.sdk.openadsdk.core.kg.fxn.2
                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg(Constants.LOAD_AD);
                    fxnVar.gff(fxn.this.kg.getCodeId());
                    fxnVar.hm(qhf.gff(fxn.this.kg.getDurationSlotType()));
                    fxnVar.fxn(BuildConfig.VERSION_NAME);
                    fxnVar.sg(qhf.fxn(fxn.this.kg).toString());
                    return fxnVar;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
    public void fxn(final com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, final com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
        AdSlot adSlot;
        if (this.fxn != null) {
            if (!yws.bh() && ((adSlot = this.kg) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.ums.fxn.fxn("getads_callback_async", 0) != 1)) {
                yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.kg.fxn.3
                    @Override // java.lang.Runnable
                    public void run() {
                        fxn.this.fxn.fxn(fxnVar, gffVar);
                    }
                });
            } else {
                this.fxn.fxn(fxnVar, gffVar);
            }
            if (!this.gff || this.kg == null) {
                return;
            }
            gff.kg(new hm() { // from class: com.bytedance.sdk.openadsdk.core.kg.fxn.4
                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar2.kg(Constants.LOAD_AD);
                    fxnVar2.gff(fxn.this.kg.getCodeId());
                    fxnVar2.hm(qhf.gff(fxn.this.kg.getDurationSlotType()));
                    fxnVar2.fxn(BuildConfig.VERSION_NAME);
                    fxnVar2.sg(qhf.fxn(fxn.this.kg).toString());
                    return fxnVar2;
                }
            });
        }
    }
}
