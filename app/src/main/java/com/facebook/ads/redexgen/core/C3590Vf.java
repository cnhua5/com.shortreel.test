package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Vf, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C3590Vf implements ViewpointAction<UE, UJ> {
    public VN A00;

    public C3590Vf(VN vn) {
        this.A00 = vn;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.facebook.ads.redexgen.core.ViewpointAction
    public final void A6J(C4641pu<UE, UJ> c4641pu, InterfaceC4632pk interfaceC4632pk) {
        switch (interfaceC4632pk.A9M(c4641pu)) {
            case A02:
            case A04:
                this.A00.A02(c4641pu, interfaceC4632pk);
                break;
        }
    }
}
