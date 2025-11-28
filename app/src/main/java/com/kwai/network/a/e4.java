package com.kwai.network.a;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class e4 implements wp {
    public final z3 a;

    public e4(@Nullable z3 z3Var) {
        this.a = z3Var;
    }

    @Override // com.kwai.network.a.wp
    @NotNull
    public hn a() {
        return new a6();
    }

    @Override // com.kwai.network.a.wp
    @NotNull
    public gn b() {
        return new f4(this.a);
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
