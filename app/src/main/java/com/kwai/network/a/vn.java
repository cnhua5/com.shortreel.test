package com.kwai.network.a;

import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class vn extends ClickableSpan {
    public final /* synthetic */ ql a;
    public final /* synthetic */ nl b;
    public final /* synthetic */ in c;
    public final /* synthetic */ ln d;

    public vn(xn xnVar, ql qlVar, nl nlVar, in inVar, ln lnVar) {
        this.a = qlVar;
        this.b = nlVar;
        this.c = inVar;
        this.d = lnVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        kl klVar = this.a.a;
        nl nlVar = this.b;
        in inVar = this.c;
        ln lnVar = this.d;
        if (klVar.a == null || lnVar == null) {
            return;
        }
        aa.c(inVar, "key =  " + nlVar.a + " invalid action =  onClick");
        lnVar.a(0, nlVar, klVar.a);
    }
}
