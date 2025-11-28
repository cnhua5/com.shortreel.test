package com.kwai.network.a;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class b5 implements wp {
    public final w4 a;

    public b5(@Nullable w4 w4Var) {
        this.a = w4Var;
    }

    @Override // com.kwai.network.a.wp
    @NotNull
    public hn a() {
        return new a6();
    }

    @Override // com.kwai.network.a.wp
    @NotNull
    public gn b() {
        return new c5(this.a);
    }

    @Override // com.kwai.network.a.wp
    @NotNull
    public in c() {
        return new b6();
    }

    @Override // com.kwai.network.a.wp
    @NotNull
    public jn a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new c6(context);
    }
}
