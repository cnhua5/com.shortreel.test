package com.bytedance.sdk.openadsdk.core.jq;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.yws;

/* loaded from: classes4.dex */
public class bh extends com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn {
    private final com.bytedance.sdk.component.adexpress.kg.rlu fxn;
    private final com.bytedance.sdk.component.tw.tw gff;
    private final Runnable hm;
    private com.bytedance.sdk.component.adexpress.kg.sg kg;

    public bh(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.rb.tw twVar, com.bytedance.sdk.component.adexpress.kg.rlu rluVar, com.bytedance.sdk.component.adexpress.dynamic.bh.fxn fxnVar) {
        super(context, themeStatusBroadcastReceiver, z, twVar, rluVar, fxnVar);
        this.gff = new com.bytedance.sdk.component.tw.tw("dynamic_render_template") { // from class: com.bytedance.sdk.openadsdk.core.jq.bh.1
            @Override // java.lang.Runnable
            public void run() {
                bh.this.fxn.gff();
                com.bytedance.sdk.openadsdk.core.zu.gff().post(bh.this.hm);
            }
        };
        this.hm = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.bh.2
            @Override // java.lang.Runnable
            public void run() {
                if (bh.this.kg != null) {
                    bh bhVar = bh.this;
                    bh.super.fxn(bhVar.kg);
                }
            }
        };
        this.fxn = rluVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn
    public void kg() {
        super.kg();
        com.bytedance.sdk.openadsdk.core.zu.gff().removeCallbacks(this.hm);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn, com.bytedance.sdk.component.adexpress.kg.hm
    public void fxn(com.bytedance.sdk.component.adexpress.kg.sg sgVar) {
        this.kg = sgVar;
        yws.kg(this.gff);
    }
}
