package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.LinearLayout;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Nr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C3399Nr extends AbstractC3647Xm {
    public static byte[] A03;
    public C3917dL A00;
    public InterfaceC3646Xl A01;
    public final YQ A02;

    static {
        A05();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{-75, -34, -31, -27, -41, -110, -77, -42};
    }

    public C3399Nr(C3917dL c3917dL, InterfaceC3648Xn interfaceC3648Xn, C3560Ua c3560Ua, int i) {
        super(c3917dL);
        this.A00 = c3917dL;
        setGravity(16);
        A04();
        this.A02 = new YQ(this.A00, i);
        A03();
    }

    private void A03() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.A02.setContentDescription(A02(0, 8, 39));
        this.A02.setActionClickListener(new ViewOnClickListenerC3658Xx(this));
        addView(this.A02, layoutParams);
    }

    private void A04() {
        View view = new View(this.A00);
        view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
        addView(view);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public final void A06() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public final void A07() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public final void A08() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public final void A09(float f, int i) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public final void A0A(C3380My c3380My, boolean z) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public final boolean A0B() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public int getToolbarActionMode() {
        return this.A02.getToolbarActionMode();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public int getToolbarHeight() {
        return AbstractC3647Xm.A01;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public InterfaceC3646Xl getToolbarListener() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setAdReportingVisible(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setCTAClickListener(View.OnClickListener onClickListener) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setCTAClickListener(KE ke) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setFullscreen(boolean z) {
    }

    public void setInitialUnskippableSeconds(int i) {
        this.A02.setInitialUnskippableSeconds(i);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setPageDetails(N9 n9, String str, int i, NF nf) {
        this.A02.setInitialUnskippableSeconds(i);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setPageDetailsVisible(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setProgress(float f) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setProgressClickListener(View.OnClickListener onClickListener) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setProgressImage(XX xx) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setProgressImmediate(float f) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setProgressSpinnerInvisible(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setToolbarActionMessage(String str) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setToolbarActionMode(int i) {
        this.A02.setToolbarActionMode(i);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3647Xm
    public void setToolbarListener(InterfaceC3646Xl interfaceC3646Xl) {
        this.A01 = interfaceC3646Xl;
    }
}
