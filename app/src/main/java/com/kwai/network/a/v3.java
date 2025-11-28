package com.kwai.network.a;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes6.dex */
public final class v3 extends Lambda implements Function0<Long> {
    public final /* synthetic */ w3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(w3 w3Var) {
        super(0);
        this.a = w3Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public Long invoke() {
        w3 w3Var = this.a;
        if (w3Var.d > 0) {
            w3Var.e += SystemClock.elapsedRealtime() - w3Var.d;
            w3Var.d = SystemClock.elapsedRealtime();
        }
        return Long.valueOf(w3Var.e);
    }
}
