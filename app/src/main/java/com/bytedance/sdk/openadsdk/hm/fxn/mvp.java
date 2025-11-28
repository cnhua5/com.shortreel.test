package com.bytedance.sdk.openadsdk.hm.fxn;

import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.uhw;
import com.bytedance.sdk.openadsdk.utils.yws;

/* loaded from: classes4.dex */
class mvp implements com.bytedance.sdk.openadsdk.ckl.gff.gff {
    public static final mvp fxn = new mvp();

    private mvp() {
    }

    @Override // com.bytedance.sdk.openadsdk.ckl.gff.gff
    public void fxn(com.bytedance.sdk.openadsdk.ckl.kg kgVar) {
        fxn(kgVar, false);
    }

    @Override // com.bytedance.sdk.openadsdk.ckl.gff.gff
    public void fxn(final com.bytedance.sdk.openadsdk.ckl.kg kgVar, final boolean z) {
        fxn(new com.bytedance.sdk.component.tw.tw("uploadLogEvent") { // from class: com.bytedance.sdk.openadsdk.hm.fxn.mvp.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.ckl.fxn.gff logStats = kgVar.getLogStats();
                    if (logStats == null) {
                        return;
                    }
                    com.bytedance.sdk.component.bh.fxn.hm.fxn.fxn fxnVar = new com.bytedance.sdk.component.bh.fxn.hm.fxn.fxn(uhw.fxn(), logStats.fxn());
                    fxnVar.gff((byte) 0);
                    fxnVar.kg(z ? (byte) 2 : (byte) 3);
                    fxnVar.fxn((byte) 1);
                    if (com.bytedance.sdk.component.bh.fxn.kg.kg()) {
                        hm.fxn(rmu.fxn(), com.bytedance.sdk.openadsdk.multipro.kg.gff());
                    }
                    com.bytedance.sdk.component.bh.fxn.kg.fxn(fxnVar);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void fxn(com.bytedance.sdk.component.tw.tw twVar) {
        if (twVar == null) {
            return;
        }
        if (!yws.sg()) {
            yws.kg(twVar, 5);
        } else {
            twVar.run();
        }
    }
}
