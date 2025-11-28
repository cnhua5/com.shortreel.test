package com.facebook.ads.redexgen.core;

import android.view.View;
import androidx.media3.common.PlaybackException;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* loaded from: assets/audience_network.dex */
public final class A8 implements SharedViewpointManager {
    public static boolean A07;
    public static byte[] A08;
    public static String[] A09 = {"BoSaZzMMCoBoab6kFzr2tWGVTni5", "Vk9jbaVPkS6rtGXBWv67wEIKcLe3GnXQ", "GJsVZyBqNYZRU43kGmqANe", "Uv9MZIJr", "GbPwVrzkFOEMxWNTB1P9oG5CUgrItJXy", "gWutc4DO", "1FOrRj10jdO8", "rnakDij4LZYpzXru71B"};
    public InterfaceC4647q2 A00;
    public InterfaceC4636pp A01;
    public C4623pb A02;
    public final InterfaceC4637pq A04;
    public final ViewpointQeConfig A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();
    public final InterfaceC4636pp A03 = new A9(this);

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) + PlaybackException.ERROR_CODE_NOT_AVAILABLE_IN_REGION);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A08 = new byte[]{-28};
    }

    static {
        A04();
        A07 = false;
    }

    public A8(ViewpointQeConfig viewpointQeConfig, InterfaceC4647q2 interfaceC4647q2, InterfaceC4637pq interfaceC4637pq) {
        this.A05 = viewpointQeConfig;
        this.A00 = interfaceC4647q2;
        this.A04 = interfaceC4637pq;
    }

    public static A8 A01() {
        return new A8(new ViewpointQeConfig(), new AC(), null);
    }

    private void A05(AbstractC4639ps abstractC4639ps, InterfaceC4644px interfaceC4644px, A6 a6) {
        this.A02 = C4623pb.A00(this.A05, abstractC4639ps, interfaceC4644px, a6);
        if (0 != 0) {
            this.A02.A01(null);
        }
        this.A02.A02(this.A03);
        String[] strArr = A09;
        if (strArr[4].charAt(11) == strArr[1].charAt(11)) {
            throw new RuntimeException();
        }
        A09[7] = "2MhPhimmgHBptxasGUILH2";
    }

    private void A06(DspViewableNode dspViewableNode, C4645q0 c4645q0) {
        C4623pb c4623pb = this.A02;
        if (c4623pb != null && dspViewableNode != null) {
            if (this.A05.A00 && c4645q0 != null) {
                c4623pb.A04(dspViewableNode, c4645q0);
            } else {
                c4623pb.A03(dspViewableNode);
            }
        }
    }

    private void A07(DspViewableNode dspViewableNode, C4645q0 c4645q0, C4641pu c4641pu) {
        C4623pb c4623pb = this.A02;
        if (c4623pb != null && dspViewableNode != null && c4641pu != null) {
            if (this.A05.A00 && c4645q0 != null) {
                c4641pu.A02 = dspViewableNode.hashCode() + A02(0, 1, 27) + c4641pu.A08 + c4645q0;
                c4623pb.A05(dspViewableNode, c4645q0, c4641pu);
            } else {
                c4623pb.A06(dspViewableNode, c4641pu);
            }
        }
    }

    public final void A08(View view) {
        A06(view != null ? ViewpointViewNode.A00(view) : null, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    public final void A09(View view, C4641pu<?, ?> c4641pu) {
        A07(view != null ? ViewpointViewNode.A00(view) : null, null, c4641pu);
    }

    public final void A0A(AbstractC4639ps abstractC4639ps, View view) {
        if (abstractC4639ps != null && view != null) {
            A05(abstractC4639ps, new AA(view, this.A00), new C1H(null));
        }
    }
}
