package com.facebook.ads.redexgen.core;

import android.view.View;
import java.util.Arrays;
import kotlin.io.encoding.Base64;

/* renamed from: com.facebook.ads.redexgen.X.ad */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3750ad implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C29375f A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{53, 49, Base64.padSymbol, 59, 57};
    }

    public ViewOnClickListenerC3750ad(C29375f c29375f) {
        this.A00 = c29375f;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.getCtaButton().A0E(A00(0, 5, 34));
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
