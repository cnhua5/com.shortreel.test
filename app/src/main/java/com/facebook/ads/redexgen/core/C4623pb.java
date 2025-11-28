package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;

/* renamed from: com.facebook.ads.redexgen.X.pb */
/* loaded from: assets/audience_network.dex */
public final class C4623pb {
    public static C4623pb A03 = null;
    public final ViewpointQeConfig A00;
    public final ViewpointRegistry A01;
    public final C4634pm A02;

    public C4623pb(ViewpointQeConfig viewpointQeConfig, AbstractC4639ps abstractC4639ps, C4634pm c4634pm, ViewpointRegistry viewpointRegistry) {
        this.A00 = viewpointQeConfig;
        this.A01 = viewpointRegistry;
        this.A02 = c4634pm;
        abstractC4639ps.A03(new A4(c4634pm));
    }

    public static C4623pb A00(ViewpointQeConfig viewpointQeConfig, AbstractC4639ps abstractC4639ps, InterfaceC4644px interfaceC4644px, A6 a6) {
        C4623pb localsTestInstance = A03;
        if (localsTestInstance != null) {
            return localsTestInstance;
        }
        ViewpointRegistry viewpointRegistry = new ViewpointRegistry(viewpointQeConfig);
        return new C4623pb(viewpointQeConfig, abstractC4639ps, new C4634pm(viewpointQeConfig, interfaceC4644px, C3080Bg.A00, a6, viewpointRegistry, new Handler(Looper.getMainLooper())), viewpointRegistry);
    }

    public final void A01(InterfaceC4638pr interfaceC4638pr) {
        this.A02.A0E(interfaceC4638pr);
    }

    public final void A02(InterfaceC4636pp interfaceC4636pp) {
        this.A02.A0F(interfaceC4636pp);
    }

    public final void A03(DspViewableNode dspViewableNode) {
        A04(dspViewableNode, null);
    }

    public final void A04(DspViewableNode dspViewableNode, C4645q0 c4645q0) {
        if (this.A00.A00 && c4645q0 != null) {
            this.A01.A06(dspViewableNode, c4645q0);
        } else {
            this.A01.A05(dspViewableNode);
        }
    }

    public final void A05(DspViewableNode dspViewableNode, C4645q0 c4645q0, C4641pu c4641pu) {
        if (this.A00.A00 && c4645q0 != null) {
            this.A01.A07(dspViewableNode, c4645q0, c4641pu);
        } else {
            this.A01.A08(dspViewableNode, c4641pu);
        }
    }

    public final void A06(DspViewableNode dspViewableNode, C4641pu c4641pu) {
        A05(dspViewableNode, null, c4641pu);
    }
}
