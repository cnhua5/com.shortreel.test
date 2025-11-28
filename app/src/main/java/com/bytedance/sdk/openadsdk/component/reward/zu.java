package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* loaded from: classes4.dex */
class zu implements TTClientBidding {
    private final bh fxn;

    public zu(Context context, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        this.fxn = new bh(context, fxnVar);
    }

    public bh fxn() {
        return this.fxn;
    }

    public void kg() {
        this.fxn.fxn();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d, String str, String str2) {
        this.fxn.loss(d, str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d) {
        this.fxn.win(d);
    }

    public void fxn(boolean z) {
        this.fxn.fxn(z);
    }
}
