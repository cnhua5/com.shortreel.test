package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import java.util.Locale;

/* loaded from: assets/audience_network.dex */
public abstract class Z9 {
    public static ImageView A00(final C3917dL c3917dL, final C3560Ua c3560Ua, final AbstractC4192hy abstractC4192hy, final InterfaceC3648Xn interfaceC3648Xn, final Z5 z5, Handler handler, Z6 z6) {
        c3917dL.A0F().AAv(z5.name().toLowerCase(Locale.US));
        return abstractC4192hy.A2F() ? new Z4(c3917dL, handler, z6, abstractC4192hy.A1y(), new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Z7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3917dL c3917dL2 = c3917dL;
                C3560Ua c3560Ua2 = c3560Ua;
                InterfaceC3648Xn interfaceC3648Xn2 = interfaceC3648Xn;
                Z5 z52 = z5;
                AbstractC4192hy abstractC4192hy2 = abstractC4192hy;
                Z9.A04(c3917dL2, c3560Ua2, interfaceC3648Xn2, z52, abstractC4192hy2.A25(), abstractC4192hy2.A23());
            }
        }) : new ZA(c3917dL, new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Z8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3917dL c3917dL2 = c3917dL;
                C3560Ua c3560Ua2 = c3560Ua;
                InterfaceC3648Xn interfaceC3648Xn2 = interfaceC3648Xn;
                Z5 z52 = z5;
                AbstractC4192hy abstractC4192hy2 = abstractC4192hy;
                Z9.A04(c3917dL2, c3560Ua2, interfaceC3648Xn2, z52, abstractC4192hy2.A25(), abstractC4192hy2.A23());
            }
        });
    }

    public static ImageView A01(C3917dL c3917dL, C3560Ua c3560Ua, AbstractC4192hy abstractC4192hy, Z5 z5, InterfaceC3648Xn interfaceC3648Xn, Handler handler) {
        return A00(c3917dL, c3560Ua, abstractC4192hy, interfaceC3648Xn, z5, handler, Z6.A03);
    }

    public static void A04(C3917dL c3917dL, C3560Ua c3560Ua, InterfaceC3648Xn interfaceC3648Xn, Z5 z5, String str, N9 n9) {
        if (c3560Ua != null) {
            c3560Ua.A04(UZ.A0A, null);
        }
        c3917dL.A0F().AAu(z5.name().toLowerCase(Locale.US));
        if (O3.A00(c3917dL.A02()).A0O(c3917dL.A02(), true)) {
            interfaceC3648Xn.AAf(str, n9);
        } else {
            if (TextUtils.isEmpty(n9.A00())) {
                return;
            }
            WN.A0O(new WN(), c3917dL, WQ.A00(n9.A00()), str);
        }
    }
}
