package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.aV */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3742aV {
    public static float A00(C3371Mp c3371Mp) {
        int height = c3371Mp.A0H().A01();
        int width = c3371Mp.A0H().A00();
        if (width > 0) {
            return height / width;
        }
        return -1.0f;
    }

    public static int A01(double d) {
        int availableWidth = (int) ((AbstractC3619Wk.A00().widthPixels - (AbstractC3751ae.A07 * 2)) / d);
        return availableWidth;
    }

    public static int A02(int bottomMargin) {
        int ctaMargin = XP.A01(16);
        int ctaTextHeight = AbstractC3722aB.A0D;
        int ctaSpacing = ctaTextHeight * 2;
        int ctaTextHeight2 = AbstractC3751ae.A07;
        int ctaMargin2 = ctaMargin + ctaSpacing + (ctaTextHeight2 * 2);
        int ctaTextHeight3 = AbstractC3619Wk.A00().heightPixels;
        return (ctaTextHeight3 - bottomMargin) - ctaMargin2;
    }

    public static ViewOnClickListenerC3741aU A03(KE ke, String str) {
        return new ViewOnClickListenerC3741aU(ke, str);
    }

    public static boolean A04(double d) {
        return d < 0.9d;
    }

    public static boolean A05(double d, int i) {
        return A02(i) < A01(d);
    }

    public static boolean A06(int i, int i2, double d) {
        return i == 2 || A05(d, i2);
    }
}
