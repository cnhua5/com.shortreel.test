package com.kwai.network.a;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public abstract class x3 extends wr {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(@NotNull y3 view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract void a(int i, @Nullable String str);

    @Nullable
    public abstract String g();
}
