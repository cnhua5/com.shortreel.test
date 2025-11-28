package com.kwai.network.a;

import android.util.Log;
import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class dq implements ln {

    @NonNull
    public final vo a;

    public dq(@NonNull vo voVar) {
        this.a = voVar;
    }

    @Override // com.kwai.network.a.ln
    public void a(int i, @NonNull nl nlVar, @NonNull pl plVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("ResumeActionService resumeRenderEvent schemes:");
        int[] iArr = plVar.a;
        sb.append(iArr == null ? "" : String.valueOf(iArr));
        nd.a("ADBrowserLogger", sb.toString());
        if (plVar.a == null) {
            return;
        }
        Log.i("TextItemNode", "triggerKey = " + plVar.a);
        a2 a2Var = new a2();
        a2Var.a = plVar.a;
        this.a.a(a2.class, a2Var);
    }
}
