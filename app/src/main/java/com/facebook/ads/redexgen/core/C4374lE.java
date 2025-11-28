package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.lE, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4374lE implements GP {
    public static String[] A03 = {"Qzrb2NyX11iip4M0Dun9HjrVhDBjGiaF", "S4lxERGEQHczdoRlIRLlXReEKfWFWSGc", "txU8e6wljbe290bqTydjfEMDFUDvEmx5", "ZB68ibpDVF3DEFIIdRwQIG37zRUG2jhG", "NKfzuQ6LKFKezVni40AKhLW9Qs", "gUOm4cnsv29C5J2bDVOWEpGrIAhYUn7e", "xRx4EoAOCCZ90h8tA3pJ1YmFxzetviZR", "6LlO7okteSZZNTbDPWq3J1SHLhykMwkf"};
    public final int A00;
    public final C3204Gc A01;
    public final C3209Gh A02;

    @Override // com.facebook.ads.redexgen.core.GP
    public final /* synthetic */ void AFA() {
    }

    public C4374lE(C3209Gh c3209Gh, int i) {
        this.A02 = c3209Gh;
        this.A00 = i;
        this.A01 = new C3204Gc();
    }

    private long A00(InterfaceC4383lN interfaceC4383lN) throws IOException {
        while (interfaceC4383lN.A8a() < interfaceC4383lN.A8G() - 6 && !AbstractC3205Gd.A09(interfaceC4383lN, this.A02, this.A00, this.A01)) {
            String[] strArr = A03;
            if (strArr[1].charAt(7) == strArr[7].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[6] = "MdA2mB0qiCN7NKRKcBY3aVGEnEzRIKP4";
            strArr2[3] = "Kp5wPJFyOGMB7tBJUi3Fl7WX9iQtExSk";
            interfaceC4383lN.A3z(1);
        }
        if (interfaceC4383lN.A8a() >= interfaceC4383lN.A8G() - 6) {
            interfaceC4383lN.A3z((int) (interfaceC4383lN.A8G() - interfaceC4383lN.A8a()));
            return this.A02.A09;
        }
        return this.A01.A00;
    }

    @Override // com.facebook.ads.redexgen.core.GP
    public final GN AIC(InterfaceC4383lN interfaceC4383lN, long j) throws IOException {
        long rightFrameFirstSampleNumber = interfaceC4383lN.A8f();
        long leftFrameFirstSampleNumber = A00(interfaceC4383lN);
        long jA8a = interfaceC4383lN.A8a();
        interfaceC4383lN.A3z(Math.max(6, this.A02.A06));
        long searchPosition = A00(interfaceC4383lN);
        long leftFramePosition = interfaceC4383lN.A8a();
        if (leftFrameFirstSampleNumber <= j && searchPosition > j) {
            return GN.A03(jA8a);
        }
        if (searchPosition <= j) {
            return GN.A05(searchPosition, leftFramePosition);
        }
        return GN.A04(leftFrameFirstSampleNumber, rightFrameFirstSampleNumber);
    }
}
