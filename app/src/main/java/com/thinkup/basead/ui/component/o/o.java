package com.thinkup.basead.ui.component.o;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.basead.ui.ScanningAnimButton;

/* loaded from: classes7.dex */
public abstract class o implements o0 {
    protected ScanningAnimButton m;
    protected ScanningAnimButton o;

    @Override // com.thinkup.basead.ui.component.o.o0
    public final View m() {
        return this.o;
    }

    @Override // com.thinkup.basead.ui.component.o.o0
    public final View n() {
        return this.m;
    }

    @Override // com.thinkup.basead.ui.component.o.o0
    public void o(ViewGroup viewGroup) {
    }

    @Override // com.thinkup.basead.ui.component.o.o0
    public final void o(Drawable drawable) {
        ScanningAnimButton scanningAnimButton = this.o;
        if (scanningAnimButton == null || drawable == null) {
            return;
        }
        try {
            scanningAnimButton.setBackground(drawable);
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.basead.ui.component.o.o0
    public final void o(String str) {
        ScanningAnimButton scanningAnimButton = this.o;
        if (scanningAnimButton != null) {
            scanningAnimButton.setText(str);
        }
    }

    @Override // com.thinkup.basead.ui.component.o.o0
    public final String o() {
        ScanningAnimButton scanningAnimButton = this.o;
        if (scanningAnimButton != null) {
            scanningAnimButton.getText().toString();
            return "";
        }
        return "";
    }
}
