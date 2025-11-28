package com.facebook.ads.redexgen.core;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.cy */
/* loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC3895cy implements View.OnTouchListener {
    public final /* synthetic */ C3896cz A00;

    public ViewOnTouchListenerC3895cy(C3896cz c3896cz) {
        this.A00 = c3896cz;
    }

    public /* synthetic */ ViewOnTouchListenerC3895cy(C3896cz c3896cz, C28953p c28953p) {
        this(c3896cz);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.A00.A01 = System.currentTimeMillis();
            C3896cz.A00(this.A00);
            this.A00.A07.ABJ(this.A00.A04.A25(), new C3702Zp().A03(this.A00.getViewabilityChecker()).A02(this.A00.getTouchDataRecorder()).A05());
            return false;
        }
        return false;
    }
}
