package com.kwai.network.a;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes6.dex */
public final class s4 extends Lambda implements Function0<Long> {
    public final /* synthetic */ t4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(t4 t4Var) {
        super(0);
        this.a = t4Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public Long invoke() {
        t4 t4Var = this.a;
        if (t4Var.d > 0) {
            t4Var.e += SystemClock.elapsedRealtime() - t4Var.d;
            t4Var.d = SystemClock.elapsedRealtime();
        }
        return Long.valueOf(t4Var.e);
    }
}
