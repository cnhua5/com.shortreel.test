package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class ok implements zk {

    @NonNull
    public final cm a;

    @Nullable
    public final ln b;

    public ok(@NonNull cm cmVar, @Nullable ln lnVar) {
        this.a = cmVar;
        this.b = lnVar;
    }

    @Override // com.kwai.network.a.zk
    public void a(int i) {
        cm cmVar = this.a;
        vl vlVar = cmVar.c.d;
        if (this.b == null || vlVar == null) {
            return;
        }
        if (i == 3) {
            a(i, vlVar.a);
            return;
        }
        if (i == 4) {
            a(i, vlVar.b);
            return;
        }
        if (i == 5) {
            a(i, vlVar.c);
            return;
        }
        if (i == 6) {
            a(i, vlVar.d);
            return;
        }
        if (i == 7) {
            a(i, vlVar.e);
            return;
        }
        aa.b(aa.a((wl<?>) cmVar), "MediaHandlerImpl 无法识别的type类型 " + i);
    }

    public final void a(int i, @Nullable pl plVar) {
        ln lnVar = this.b;
        if (lnVar == null || plVar == null) {
            return;
        }
        lnVar.a(i, this.a.c.g, plVar);
    }
}
