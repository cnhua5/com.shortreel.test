package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* loaded from: classes4.dex */
class ckl implements TTClientBidding {
    private final tw fxn;

    public ckl(Context context, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, AdSlot adSlot) {
        this.fxn = new tw(context, fxnVar, adSlot);
    }

    public tw fxn() {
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
}
