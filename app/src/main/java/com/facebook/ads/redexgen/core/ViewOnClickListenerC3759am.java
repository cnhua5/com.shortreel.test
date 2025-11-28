package com.facebook.ads.redexgen.core;

import android.view.View;
import com.thinkup.core.common.o0m.o.n;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.am */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3759am implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C29355d A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{95, n.m, 77, 76, 70};
    }

    public ViewOnClickListenerC3759am(C29355d c29355d) {
        this.A00 = c29355d;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.getCtaButton().A0E(A00(0, 5, 48));
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
