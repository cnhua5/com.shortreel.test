package com.facebook.ads.redexgen.core;

import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.bJ, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C3792bJ extends FrameLayout {
    public final int A00;
    public final RelativeLayout A01;
    public final KE A02;
    public static final int A05 = (int) (AbstractC3620Wl.A02 * 36.0f);
    public static final int A06 = (int) (AbstractC3620Wl.A02 * 36.0f);
    public static final int A03 = (int) (AbstractC3620Wl.A02 * 23.0f);
    public static final int A04 = (int) (AbstractC3620Wl.A02 * 3.0f);
    public static final int A07 = (int) (AbstractC3620Wl.A02 * 4.0f);

    public C3792bJ(C3917dL c3917dL, KE ke, AbstractC4192hy abstractC4192hy, US us, InterfaceC3648Xn interfaceC3648Xn, C3990eX c3990eX, XH xh, C3380My c3380My, InterfaceC3717a4 interfaceC3717a4) {
        super(c3917dL);
        this.A00 = c3380My.A09(true);
        this.A01 = new RelativeLayout(c3917dL);
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        this.A01.setClickable(false);
        A01(c3917dL, abstractC4192hy.A20().A0J().A04());
        if (ke == null) {
            this.A02 = new KE(c3917dL, abstractC4192hy.A0r(), (C3380My) null, us, interfaceC3648Xn, c3990eX, xh, abstractC4192hy.A21());
        } else {
            this.A02 = ke;
        }
        A03();
        this.A02.setCta(abstractC4192hy.A20().A0J(), abstractC4192hy.A25(), new HashMap(), interfaceC3717a4);
        this.A02.setIsInAppBrowser(true);
        FrameLayout.LayoutParams ctaButtonParams = new FrameLayout.LayoutParams(-1, -1);
        addView(this.A02, ctaButtonParams);
    }

    private void A00(C3917dL c3917dL, View view) {
        ImageView imageView = new ImageView(c3917dL);
        imageView.setImageBitmap(XY.A01(XX.MINIMIZE_ARROW));
        imageView.setRotation(180.0f);
        imageView.setClickable(false);
        imageView.setColorFilter(this.A00);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A03, A03);
        imageView.setPadding(A04, A04, A04, A04);
        layoutParams.addRule(2, view.getId());
        layoutParams.addRule(14);
        this.A01.addView(imageView, layoutParams);
    }

    private void A01(C3917dL c3917dL, String str) {
        Button button = new Button(c3917dL);
        XP.A0I(button);
        button.setPadding(A06, 0, A06, 0);
        button.setText(str.toUpperCase(Locale.getDefault()));
        button.setTextSize(14.0f);
        button.setTypeface(Typeface.defaultFromStyle(1));
        XP.A0M(button, this.A00, A07);
        button.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        RelativeLayout.LayoutParams ctaParams = new RelativeLayout.LayoutParams(-2, A05);
        ctaParams.addRule(12);
        ctaParams.addRule(14);
        this.A01.addView(button, ctaParams);
        A00(c3917dL, button);
    }

    public final ME A02(String str) {
        return this.A02.A0E(str);
    }

    public final void A03() {
        this.A02.setBackgroundColor(0);
        this.A02.setTextColor(0);
    }

    @Override // android.view.View
    public final boolean performClick() {
        return this.A02.performClick();
    }

    public void setAutoClickTime(AbstractC4192hy abstractC4192hy, AbstractC3647Xm abstractC3647Xm) {
        this.A02.A0F(abstractC4192hy, abstractC3647Xm);
    }

    public void setCta(C3381Mz c3381Mz, String str, HashMap<String, String> extras, InterfaceC3717a4 interfaceC3717a4) {
        this.A02.setCta(c3381Mz, str, extras, interfaceC3717a4);
    }
}
