package com.facebook.ads.redexgen.core;

/* loaded from: assets/audience_network.dex */
public class OC extends QT {
    public static String[] A01 = {"LeWmJ2AEMrGR8tgfwsG9m8UwM76zwmUz", "6Bm", "ck2sw", "Oj1Ntvfg6dck0NxJmQASjzaKZXVqT4Sf", "CtYf7ZmPdO", "plI1JnuA", "RZR4g54lk6KTwqItkRA6ECctcTUw", "cGd5igXf7vOVCpmuGQi5cRxrBgQCM2pW"};
    public final /* synthetic */ C28110h A00;

    public OC(C28110h c28110h) {
        this.A00 = c28110h;
    }

    @Override // com.facebook.ads.redexgen.core.QT
    public final void A0L(C29646g c29646g, int i) {
        int iA25;
        InterfaceC3655Xu interfaceC3655Xu;
        super.A0L(c29646g, i);
        C4097gI linearLayoutManager = this.A00.getLayoutManager();
        if (linearLayoutManager != null && (iA25 = linearLayoutManager.A25()) >= 0) {
            C28110h c28110h = this.A00;
            int scrollPosition = A01[3].charAt(13);
            if (scrollPosition == 48) {
                throw new RuntimeException();
            }
            A01[5] = "JmqJ93Os7fwoNBdh";
            if (c28110h.getAdapter() == null || iA25 >= this.A00.getAdapter().A0B() || (interfaceC3655Xu = (InterfaceC3655Xu) c29646g.A1F(iA25)) == null) {
                return;
            }
            interfaceC3655Xu.AIV();
        }
    }
}
