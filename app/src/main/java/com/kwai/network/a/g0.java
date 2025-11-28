package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.interfaces.Service;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public interface g0 extends Service {
    int a(@NotNull j0 j0Var, int i);

    long a(@NotNull j0 j0Var, long j);

    @Nullable
    <T> T a(@NotNull j0 j0Var, @NotNull Type type, @Nullable T t);

    @Nullable
    String a(@NotNull j0 j0Var, @Nullable String str);

    boolean a(@NotNull j0 j0Var, boolean z);
}
