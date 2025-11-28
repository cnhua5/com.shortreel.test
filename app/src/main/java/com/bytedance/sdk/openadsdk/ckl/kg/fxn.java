package com.bytedance.sdk.openadsdk.ckl.kg;

import com.bytedance.sdk.component.tw.gff;
import com.bytedance.sdk.openadsdk.ckl.fxn.hm;
import com.bytedance.sdk.openadsdk.ckl.kg;
import com.bytedance.sdk.openadsdk.core.rmu;

/* loaded from: classes4.dex */
public class fxn implements gff {
    @Override // com.bytedance.sdk.component.tw.gff
    public void fxn(final com.bytedance.sdk.component.tw.kg.fxn fxnVar) {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn();
        com.bytedance.sdk.openadsdk.ckl.gff.fxn("stats_sdk_thread_num", false, new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.kg.fxn.1
            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                com.bytedance.sdk.component.tw.kg.fxn fxnVar2;
                if (!rmu.hm().deg() || (fxnVar2 = fxnVar) == null || fxnVar2.fxn() == null) {
                    return null;
                }
                return hm.kg().fxn("stats_sdk_thread_num").kg(fxnVar.fxn().toString());
            }
        });
    }
}
