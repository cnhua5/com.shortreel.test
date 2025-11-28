package com.kwai.network.a;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public abstract class e6 {
    @NotNull
    public abstract String a();

    public final void a(@Nullable String str, @Nullable String str2) {
        nd.c(a(), str2 + ", trackId: " + str);
    }

    public final void b(@Nullable String str, @Nullable String str2) {
        nd.d(a(), str2 + ", trackId: " + str);
    }

    public final void a(@Nullable String str, @Nullable String str2, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        nd.b(a(), str2 + ", trackId: " + str, throwable);
    }
}
