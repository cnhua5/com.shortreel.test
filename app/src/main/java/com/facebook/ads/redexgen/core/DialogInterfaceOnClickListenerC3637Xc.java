package com.facebook.ads.redexgen.core;

import android.content.DialogInterface;
import android.widget.EditText;

/* renamed from: com.facebook.ads.redexgen.X.Xc */
/* loaded from: assets/audience_network.dex */
public class DialogInterfaceOnClickListenerC3637Xc implements DialogInterface.OnClickListener {
    public final /* synthetic */ EditText A00;
    public final /* synthetic */ C3418Om A01;

    public DialogInterfaceOnClickListenerC3637Xc(C3418Om c3418Om, EditText editText) {
        this.A01 = c3418Om;
        this.A00 = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.A01.A03.execute(new C3421Op(this, dialogInterface));
    }
}
