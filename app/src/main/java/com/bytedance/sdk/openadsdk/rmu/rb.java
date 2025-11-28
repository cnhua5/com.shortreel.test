package com.bytedance.sdk.openadsdk.rmu;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.zu;

/* loaded from: classes4.dex */
class rb implements hm {
    private hm fxn;
    private int gff;
    private int hm;
    private int kg;

    public rb(hm hmVar, int i, int i2, int i3) {
        this.fxn = hmVar;
        this.kg = i;
        this.gff = i2;
        this.hm = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.rmu.hm
    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVarGeneratorModel = this.fxn.generatorModel();
        fxnVarGeneratorModel.fxn(BuildConfig.VERSION_NAME);
        fxnVarGeneratorModel.fxn(this.kg);
        fxnVarGeneratorModel.kg(this.gff);
        fxnVarGeneratorModel.gff(this.hm);
        fxnVarGeneratorModel.bh(jq.kg().sg());
        fxnVarGeneratorModel.hm(zu.hm());
        return fxnVarGeneratorModel;
    }
}
